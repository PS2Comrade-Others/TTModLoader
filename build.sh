#!/bin/sh
set -e

JAVAC="${JAVA_HOME:+$JAVA_HOME/bin/}javac"
JAR="${JAVA_HOME:+$JAVA_HOME/bin/}jar"

rm -rf build && mkdir -p build

for f in lib/*.jar; do
    [ -f "$f" ] && (cd build && "$JAR" xf "../$f")
done
rm -rf build/META-INF

"$JAVAC" -cp "lib/*" -d build $(find src -name "*.java")
"$JAR" cfm TTModLoader.jar META-INF/MANIFEST.MF -C build .
echo "[TTML] built TTModLoader.jar"
