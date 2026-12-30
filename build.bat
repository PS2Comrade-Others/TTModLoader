@echo off
setlocal enabledelayedexpansion

if exist build rmdir /s /q build
mkdir build

for %%f in (lib\*.jar) do (
    pushd build
    jar xf "..\%%f"
    popd
)
if exist build\META-INF rmdir /s /q build\META-INF

set SOURCES=
for /r src %%f in (*.java) do set SOURCES=!SOURCES! "%%f"

javac -cp "lib\*" -d build %SOURCES%
if errorlevel 1 exit /b 1

jar cfm TTModLoader.jar META-INF\MANIFEST.MF -C build .
echo [TTML] built TTModLoader.jar
