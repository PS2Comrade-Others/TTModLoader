#!/bin/sh
set -e
JDK=/usr/lib/jvm/java-21-openjdk/bin
NAME="$1"
[ -z "$NAME" ] && echo "usage: ./build_mod.sh <ModDirName>" && exit 1

SRC="mods/$NAME"
OUT="dist/$NAME.jar"
TMP="/tmp/ttml_$NAME"

rm -rf "$TMP" && mkdir -p "$TMP" dist
$JDK/javac -cp "TTModLoader.jar:lib/*" -d "$TMP" $(find "$SRC" -name "*.java")
[ -f "$SRC/mod.json" ] && cp "$SRC/mod.json" "$TMP/"
$JDK/jar cf "$OUT" -C "$TMP" .
rm -rf "$TMP"
echo "[TTML] built $OUT"
