<img src="https://github.com/PS2Comrade/pictures/blob/master/ttml.png" alt="TTML">

# TTModLoader

TTML or TTModLoader is just a modloader for your favourite city builder.

## setup
donwload asm from https://repo1.maven.org/maven2/org/ow2/asm/asm/9.7.1/asm-9.7.1.jar and place `asm-9.7.1.jar` in `lib/`. 
and jdk21 is recommended (change the jdk version in build shell scripts if you want to use a separate jdk version, note do at your own precautions)
## build

``sh
./build.sh
./build_mod.sh
``

## run 
`` ./run.sh ``
or 
``java -Dttml.dump=true -javaagent:/path/to/TTModLoader.jar=/path/to/mods -cp TheoTown66_win.lby info.flowersoft.theotown.desktop.DesktopLauncher <token>``


