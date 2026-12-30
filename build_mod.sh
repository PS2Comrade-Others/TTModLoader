#!/bin/sh
set -e

JAVAC="${JAVA_HOME:+$JAVA_HOME/bin/}javac"
JAR="${JAVA_HOME:+$JAVA_HOME/bin/}jar"

NAME="$1"
[ -z "$NAME" ] && echo "usage: ./build_mod.sh <ModDirName>" && exit 1

SRC="mods/$NAME"
OUT="dist/$NAME.jar"
TMP="/tmp/ttml_$NAME"

rm -rf "$TMP" && mkdir -p "$TMP" dist
"$JAVAC" -cp "TTModLoader.jar:lib/*" -d "$TMP" $(find "$SRC" -name "*.java")
[ -f "$SRC/mod.json" ] && cp "$SRC/mod.json" "$TMP/"
"$JAR" cf "$OUT" -C "$TMP" .
rm -rf "$TMP"
echo "[TTML] built $OUT"
