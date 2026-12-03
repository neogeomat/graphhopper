#!/usr/bin/env python3
"""Export a running GraphHopper's edges (with the graph's own speeds) to a GPKG for QGIS/QNEAT3.

Edges come from /mvt?render_all=true, so width / max_speed / ridesharing_average_speed are the
values the engine actually routed with - nothing is re-derived in QGIS.

  python3 scripts/export-network.py --url http://localhost:8991 \
      --bbox 85.28,27.68,85.31,27.71 --out /tmp/od-network.gpkg

--z >= 14 is required: GraphHopper simplifies tile geometry below z=14.
Each tile is read by GDAL as a 0..4096 pixel square, so the tile origin is added by hand.
"""
import argparse, json, math, os, subprocess, tempfile
from urllib.error import HTTPError
from urllib.request import urlopen

W = 40075016.685578488  # web mercator world width (EPSG:3857)


def tile_xy(lat, lon, z):
    n = 1 << z
    return (int((lon + 180) / 360 * n),
            int((1 - math.asinh(math.tan(math.radians(lat))) / math.pi) / 2 * n))


def num(prop, side=0):
    """'30.0 | 28.0' -> float of the fwd/bwd half; 'Infinity' -> None."""
    if not prop:
        return None
    parts = str(prop).split("|")
    try:
        f = float(parts[side if side < len(parts) else 0].strip())
    except ValueError:
        return None
    return f if math.isfinite(f) else None


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--url", default="http://localhost:8989")
    ap.add_argument("--z", type=int, default=14)
    ap.add_argument("--bbox", required=True, help="minlon,minlat,maxlon,maxlat")
    ap.add_argument("--out", required=True)
    a = ap.parse_args()
    if a.z < 14:
        raise SystemExit("use --z 14 or more: GraphHopper simplifies geometry below z14")
    minlon, minlat, maxlon, maxlat = map(float, a.bbox.split(","))
    x0, y0 = tile_xy(maxlat, minlon, a.z)
    x1, y1 = tile_xy(minlat, maxlon, a.z)
    n = 1 << a.z
    km = math.cos(math.radians((minlat + maxlat) / 2))  # mercator metres -> ground metres

    tmp = tempfile.mkdtemp()
    feats, tiles = [], 0
    for tx in range(x0, x1 + 1):
        for ty in range(y0, y1 + 1):
            mvt = os.path.join(tmp, f"{tx}_{ty}.mvt")
            gj = os.path.join(tmp, f"{tx}_{ty}.json")
            try:
                with urlopen(f"{a.url}/mvt/{a.z}/{tx}/{ty}.mvt?render_all=true") as r, open(mvt, "wb") as f:
                    f.write(r.read())
            except HTTPError as e:  # outside the imported area
                print(f"skip {tx}/{ty}: HTTP {e.code}")
                continue
            res = subprocess.run(["ogr2ogr", "-f", "GeoJSON", gj, mvt], capture_output=True, text=True)
            if res.returncode != 0:
                raise SystemExit(f"ogr2ogr failed on {tx}/{ty}: {res.stderr.strip()[:400]}")
            with open(gj) as f:
                data = json.load(f)
            tiles += 1
            for ft in data["features"]:
                g = ft["geometry"]
                if not g or g["type"] not in ("LineString", "MultiLineString"):
                    continue
                p = ft["properties"]
                sp_f = num(p.get("ridesharing_average_speed"), 0)
                sp_b = num(p.get("ridesharing_average_speed"), 1)
                if sp_f is None and sp_b is None:
                    continue
                lines = g["coordinates"] if g["type"] == "MultiLineString" else [g["coordinates"]]
                for line in lines:  # a tile clips a long edge at its border: keep the clipped halves
                    if len(line) < 2:
                        continue
                    pts = [((tx + x / 4096) / n - 0.5) * W for x, _ in line]
                    yps = [(0.5 - (ty + y / 4096) / n) * W for _, y in line]
                    length = sum(math.hypot(pts[i + 1] - pts[i], yps[i + 1] - yps[i]) for i in range(len(pts) - 1)) * km
                    feats.append({
                        "type": "Feature",
                        "geometry": {"type": "LineString", "coordinates": list(zip(pts, yps))},
                        "properties": {
                            "edge_id": p.get("edge_id"),
                            "road_class": p.get("road_class"),
                            "width": num(p.get("width")),
                            "max_speed": num(p.get("max_speed")),
                            "speed": sp_f if sp_f else sp_b,       # QNEAT3 speed field (km/h)
                            "speed_bwd": sp_b,
                            "length_m": round(length, 1),
                            "cost": round(length / (sp_f / 3.6), 1) if sp_f else None,  # QNEAT3 cost (s)
                            "oneway": "both" if (sp_f and sp_b) else ("reverse" if sp_b and not sp_f else "oneway"),
                        },
                    })

    merged = os.path.join(tmp, "all.json")
    with open(merged, "w") as f:
        json.dump({"type": "FeatureCollection", "features": feats}, f)
    tmp_gpkg = a.out + ".tmp.gpkg"
    for p in (tmp_gpkg, a.out):
        if os.path.exists(p):
            os.remove(p)
    subprocess.run(["ogr2ogr", "-f", "GPKG", tmp_gpkg, merged, "-s_srs", "EPSG:3857",
                    "-t_srs", "EPSG:4326", "-nln", "network", "-lco", "SPATIAL_INDEX=YES"], check=True)
    os.rename(tmp_gpkg, a.out)
    print(f"{tiles} tiles -> {len(feats)} edges -> {a.out}")


if __name__ == "__main__":
    main()
