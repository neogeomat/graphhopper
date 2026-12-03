#!/bin/sh
# RAM-only run for small extracts: no graph-cache, re-imported on every start.
# Usage: scripts/gh-ram.sh [pbf] [port]   (default port 8991 so the real server on 8989 keeps running)
set -eu
PBF=${1:-/tmp/ktm.osm.pbf}
PORT=${2:-8991}
MAX_MB=${MAX_MB:-100}
SIZE_MB=$(( $(stat -c%s "$PBF") / 1024 / 1024 ))
if [ "$SIZE_MB" -ge "$MAX_MB" ]; then
    echo "$PBF is ${SIZE_MB}MB (>= ${MAX_MB}MB): too big for a throwaway in-memory graph. Use the graph-cache path." >&2
    exit 1
fi
echo "RAM-only import of $PBF (${SIZE_MB}MB) on :$PORT"
exec java -Xmx4g \
    -Ddw.graphhopper.datareader.file="$PBF" \
    -Ddw.graphhopper.graph.dataaccess.default_type=RAM \
    -Ddw.graphhopper.graph.location=/tmp/gh-ram-"$(basename "$PBF" .osm.pbf)" \
    -Ddw.server.application_connectors[0].port="$PORT" \
    -Ddw.server.admin_connectors[0].port=$((PORT + 1)) \
    -jar web/target/graphhopper-web-12.0-SNAPSHOT.jar server config.yml
