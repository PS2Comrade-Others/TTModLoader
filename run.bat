@echo off
setlocal

set TTML_DIR=%~dp0
set GAME_DIR=%~1
if "%GAME_DIR%"=="" set GAME_DIR=.

pushd "%GAME_DIR%" || exit /b 1

set LBY=
for %%f in (*.lby) do (
    set LBY=%%f
    goto :found
)

echo Error: No .lby file found in %GAME_DIR%
popd
exit /b 1

:found
java -Dttml.dump=true -javaagent:"%TTML_DIR%TTModLoader.jar=%TTML_DIR%dist" -cp "%LBY%" info.flowersoft.theotown.desktop.DesktopLauncher
popd
