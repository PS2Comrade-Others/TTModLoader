#!/bin/sh
set -e
TTML_DIR="$(cd "$(dirname "$0")" && pwd)"
GAME_DIR="/data/Goyims/tt/TheoTown"

cd "$GAME_DIR"
exec /usr/lib/jvm/java-21-openjdk/bin/java \
  -Dttml.dump=true \
  -javaagent:"$TTML_DIR/TTModLoader.jar=$TTML_DIR/dist" \
  -cp TheoTown66_win.lby \
  info.flowersoft.theotown.desktop.DesktopLauncher b0c1116b7cae1e988007a54718e15126
