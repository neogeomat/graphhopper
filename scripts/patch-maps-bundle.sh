#!/usr/bin/env bash
# Re-apply the speed_source popup sorting to the built maps bundle.
# The web UI is a prebuilt artifact (no source in this repo), so the patch is a
# byte-for-byte replacement of the road-attribute popup code, kept here as a
# pristine copy + patched copy. The server serves the bundle from inside the
# fat jar, so re-run this after every `mvn clean install`.
set -euo pipefail
SRC="$(cd "$(dirname "$0")" && pwd)/maps-bundle"
BUNDLE="bundle.336d4e32fb5f630ea872.js"
JAR="$(cd "$(dirname "$0")/.." && pwd)/web/target/graphhopper-web-12.0-SNAPSHOT.jar"
[ -f "$SRC/${BUNDLE%.js}.patched.js" ] || { echo "missing $SRC/${BUNDLE%.js}.patched.js"; exit 1; }
[ -f "$JAR" ] || { echo "missing $JAR - run mvn clean install first"; exit 1; }
# the server serves the bundle from inside the fat jar, so patch it there
TMP=$(mktemp -d)
mkdir -p "$TMP/com/graphhopper/maps"
cp "$SRC/${BUNDLE%.js}.patched.js" "$TMP/com/graphhopper/maps/$BUNDLE"
(cd "$TMP" && jar uf "$JAR" "com/graphhopper/maps/$BUNDLE")
rm -rf "$TMP"
echo "patched $JAR!com/graphhopper/maps/$BUNDLE (speed_source popup ordering)"
