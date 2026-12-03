# RAM-only test graphs + QGIS/QNEAT3 cross-check

Two throwaway tools for checking the ridesharing speed model without touching `graph-cache/`.

## 1. RAM-only GraphHopper (PBF < 100 MB)

    sh scripts/gh-ram.sh /tmp/ktm.osm.pbf 8991

Re-imports into `/tmp/gh-ram-<name>` with `-Ddw.graphhopper.graph.dataaccess=RAM`, serves
`:8991` (app) and `:8992` (admin). The script refuses anything >= 100 MB — for bigger extracts
use the normal `graph-cache` path (`config.yml` + fat jar). Stop it with
`pgrep -f 'gh-ram.sh' | xargs kill`.

Extract a clip first when the PBF is too big:

    osmium extract -b 85.20,27.60,85.47,27.83 --set-bounds -o /tmp/ktm.osm.pbf Nepal_data.v07172026.osm.pbf

## 2. Export the routing graph to GPKG

    python3 scripts/export-network.py --url http://localhost:8991 \
        --bbox 85.283,27.684,85.308,27.708 --out /tmp/od-network.gpkg

Reads `/mvt?render_all=true`, so every field is what the engine actually routed with - no
speed model is re-derived in QGIS. Layer `network`, EPSG:4326, one row per edge (tile-clipped
pieces stay separate):

| field | meaning |
|---|---|
| `width` | parsed `width` / `width:lanes` in metres (display only) |
| `max_speed` | `maxspeed` as stored in the graph |
| `speed` | `ridesharing_average_speed`, forward (fallback backward) - the QNEAT3 speed field |
| `speed_bwd` | backward speed, null for oneways |
| `length_m` | length measured from the exported geometry |
| `cost` | `length_m / speed` in seconds |
| `oneway` | `oneway` / `reverse` / `both` - QNEAT3's default direction values |

`--z` must be >= 14; GraphHopper simplifies geometry below that and the lengths go wrong.

## 3. QNEAT3 setup

QNEAT3 1.0.8 is installed in profile `kll` (Processing toolbox -> QNEAT3 -> Distance Matrices ->
*OD Matrix from Points as Table (n:n)*). Use:

- Optimization Criterion: **Fastest Path (time optimization)**
- Speed field: `speed`, Default speed: `30`
- Direction field: `oneway`, values `oneway` / `reverse` / `both` (the defaults)
- Topology tolerance: `4` metres (tile borders duplicate nodes)
- Entry Cost calculation method: Ellipsoidal

## 4. What matches and what does not

Speeds match exactly, e.g. export grouped by width at the Kalimati end of the test OD pair:

    width 15.5  -> 130 km/h      width 18.75 -> 130 km/h
    width 16    -> 130 km/h      width 22    ->  28 km/h   (maxspeed caps it)

Route results do **not** match exactly: on 27.695267,85.289632 -> 27.698144,85.301312 the
GPKG graph gives 1334 m / 1.81 min while `/route` gives 1559 m / 1.65 min. Cause: the tile
render rebuilds topology (532 of 9203 nodes sit on tile borders, geometry is quantised to
1/4096 of a tile ~ 0.3 m), and the fast arterial loses its connections there, so the network
prefers a shorter, slower path. Use `/route` as the truth for times; the GPKG/QNEAT3 layer is
for inspecting the speed model, iso-areas and OD matrices where that offset does not matter.
