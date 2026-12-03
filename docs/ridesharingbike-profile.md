# ridesharingbike profile

Fork-only profile. `ridesharing.json` + `RidesharingAverageSpeedParser` give an OSM-import-time
speed for narrow roads where the highway type says nothing useful, and record *why* each edge
got its speed in the `speed_source` encoded value.

## Speed priority

Highest wins; a value from a higher source is never clamped by a lower one.

1. `speed:ridesharingbike` — used as given (`30 mph` style values are parsed), capped at 150 km/h
   (`MaxSpeed.MAXSPEED_150`). Not touched by the width bands.
2. `maxspeed` — `0.9 * maxspeed` (the car parser's derating), minimum 1 km/h.
3. width-derived — `10 * width_m` clamped to 130 km/h, then the width band:

   | width | speed |
   |---|---|
   | `< 3 m` | 10 |
   | `3–6 m` | 20 |
   | `6–9 m` | 30 |
   | `>= 9 m` | 40 |

Width comes from `WidthParser.parseWidth` (`core/.../util/parsers/WidthParser.java`), which returns
an **effective per-direction width in metres** — see the next section.

## Width parsing

Resolution order, first match wins.

1. **`width:lanes`** — split on `|` or `/`, each part parsed as metres (`4`, `3.5 m`, `4 metre`);
   any unparsable part → `DEFAULT_WIDTH`. The parts are **summed**: return the total for `oneway`,
   otherwise half of it. Lanes are not divided again — the value is already per-direction.
   Example: `width:lanes=3|3` on a two-way road → 3 m; `oneway` → 6 m.
2. **`width`** — parsed as metres, then:
   - `lanes > 1` **and** `width > 4 m` → `width / lanes` (per-lane share),
   - otherwise → `max(width, 4 m)` (floor). So `width=2` and `width=3.5` both become 4 m, which
     is why the "no useful width" band still lands on 20 km/h, not 10.
3. **Nothing parses** → `DEFAULT_WIDTH = 2.0 m` → 10 km/h.

Details that trip people up:

- `MIN_WIDTH = 4.0` is a **floor on the plain `width`** value only; `width:lanes` is not floored.
- Metric only — imperial `5'8"` values fail to parse and fall through to the next source.
- `lanes` that is not a plain integer (`2;3`, `2.5`) counts as absent.
- The parsed width is also written to the `width` encoded value (capped at the EV max), so the
  routing-graph popup shows exactly the number that chose the speed.

The bands live in `RidesharingAverageSpeedParser.applyBadSurfaceSpeed` (import time), not in the
custom model — that is what lets `speed:ridesharingbike` survive. The model only holds the base
(ferry → `ferry_speed`, otherwise `limit_to: ridesharing_average_speed`) and blocks `!car_access`.

## speed_source

`SpeedSource` (`core/.../routing/ev/SpeedSource.java`), key `speed_source`, 2-bit `IntEncodedValue`,
registered with no TagParser because `RidesharingAverageSpeedParser` writes it next to the speed:

| value | meaning |
|---|---|
| 0 | none (no speed written) |
| 1 | `speed:ridesharingbike` |
| 2 | `maxspeed` |
| 3 | width-derived |

The MVT `routing_graph` layer renders the label (`speed:ridesharingbike` / `maxspeed` /
`width-derived`) in the maps-UI "Show routing graph" popup. The UI bundle is a prebuilt artifact
with no source in the repo, so the popup tweak is a byte patch applied to the fat jar by
`scripts/patch-maps-bundle.sh` — re-run it after every `mvn clean install` (which overwrites the
jar). Patched and pristine copies of the bundle live in `scripts/maps-bundle/`.

## Files

- `core/.../routing/util/parsers/RidesharingAverageSpeedParser.java`
- `core/.../routing/util/parsers/WidthParser.java` (`DEFAULT_WIDTH`, `MIN_WIDTH`, static `parseWidth`)
- `core/.../routing/ev/SpeedSource.java`, `core/.../routing/ev/DefaultImportRegistry.java`
- `core/src/main/resources/com/graphhopper/custom_models/ridesharing.json`
- `web-bundle/.../resources/MVTResource.java` (popup label)
- tests: `RidesharingAverageSpeedParserTest`, `RidesharingProfileTest` (`mvn test -pl core -Dtest='Ridesharing*Test'`)

## Required config

`graph.encoded_values` must contain `speed_source` plus `ridesharing_average_speed, max_speed,
ferry_speed, road_environment, width, car_access`. Changing the encoded values means a full
re-import — the profile hash changes and old `graph-cache/` graphs have no `speed_source`.
