#!/bin/sh
set -e
JDK=/usr/lib/jvm/java-21-openjdk/bin
rm -rf build && mkdir -p build

for f in lib/*.jar; do
    [ -f "$f" ] && (cd build && $JDK/jar xf "../$f")
done
rm -rf build/META-INF

$JDK/javac -cp "lib/*" -d build $(find src -name "*.java")
$JDK/jar cfm TTModLoader.jar META-INF/MANIFEST.MF -C build .
