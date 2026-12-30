@echo off
setlocal enabledelayedexpansion

set NAME=%~1
if "%NAME%"=="" (
    echo usage: build_mod.bat ^<ModDirName^>
    exit /b 1
)

set SRC=mods\%NAME%
set OUT=dist\%NAME%.jar
set TMP=%TEMP%\ttml_%NAME%

if exist "%TMP%" rmdir /s /q "%TMP%"
mkdir "%TMP%"
if not exist dist mkdir dist

set SOURCES=
for /r "%SRC%" %%f in (*.java) do set SOURCES=!SOURCES! "%%f"

javac -cp "TTModLoader.jar;lib\*" -d "%TMP%" %SOURCES%
if errorlevel 1 exit /b 1

if exist "%SRC%\mod.json" copy /y "%SRC%\mod.json" "%TMP%\" >nul
jar cf "%OUT%" -C "%TMP%" .
rmdir /s /q "%TMP%"
echo [TTML] built %OUT%
