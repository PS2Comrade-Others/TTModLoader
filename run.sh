#!/bin/sh
set -e

JAVA="${JAVA_HOME:+$JAVA_HOME/bin/}java"
TTML_DIR="$(cd "$(dirname "$0")" && pwd)"
GAME_DIR="${1:-.}"

cd "$GAME_DIR"

LBY=""
for f in *.lby; do
    [ -f "$f" ] && LBY="$f" && break
done

if [ -z "$LBY" ]; then
    echo "Error: No .lby file found in $GAME_DIR" >&2
    exit 1
fi

exec "$JAVA" \
    -Dttml.dump=true \
    -javaagent:"$TTML_DIR/TTModLoader.jar=$TTML_DIR/dist" \
    -cp "$LBY" \
    info.flowersoft.theotown.desktop.DesktopLauncher
