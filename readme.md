<img src="https://github.com/PS2Comrade/pictures/blob/master/ttml.png" alt="TTML">

# TTModLoader

TTML (TTModLoader) is a lightweight bytecode modloader for TheoTown.

## Setup

Download ASM 9.7.1 from [https://repo1.maven.org/maven2/org/ow2/asm/asm/9.7.1/asm-9.7.1.jar](https://repo1.maven.org/maven2/org/ow2/asm/asm/9.7.1/asm-9.7.1.jar) and place `asm-9.7.1.jar` in `lib/`.
> [!NOTE]
> **JDK 21** is recommended. You can change the JDK version in the build shell scripts if needed, though proceed with caution.

## Build
### *Nix
From the repo directory:

```
./build.sh                  # build the modloader
```

Place your mods inside `mods`, then build them individually:

```
./build_mod.sh <ModDir>     # build a specific mod
```
### Windows
Quite similar to *nix platforms
```
.\build.bat                  # build the modloader
```

Place your mods inside `mods`, then build them individually:

```
.\build_mod.bat <ModDir>     # build a specific mod
```
## Run

Placing `TTModLoader.jar` directly inside your game folder alongside `mods/` makes launching much simpler—you can skip long absolute paths and just pass `TTModLoader.jar=mods`.

**Using the script:**

```
./run.sh
```
Or, for Windows
```
.\run.bat
```
**Manual launch:**

```
java -Dttml.dump=true -javaagent:/path/to/TTModLoader.jar=/path/to/mods -cp TheoTown66_win.lby info.flowersoft.theotown.desktop.DesktopLauncher <token>
```

*(Omit `-Dttml.dump=true` if you don't need transformed `.class` files dumped to `ttml_dump/`.)*

## Steam Launch

1. Put `TTModLoader.jar` and your `mods/` folder inside the TheoTown game directory (Steam → right-click TheoTown → **Manage → Browse local files**).
2. In Steam, right-click TheoTown → **Properties → General → Launch Options**.
3. Add the agent flag so it loads automatically:
-javaagent:TTModLoader.jar=mods %command%
> [!NOTE]
> *If Steam's bundled launcher ignores the flag directly, add `-javaagent:TTModLoader.jar=mods` to the game's launch config/JVM args instead.*

## Docs

Full API and hook documentation is available on the [official site](https://ps2comrade.cc.cd/ttml/docs).

## Licensing

This project is licensed under the Apache License 2.0.

<a href="https://www.apache.org/licenses/LICENSE-2.0" rel="license" aria-label="Licensed under Apache License, Version 2.0">
  <img src="https://github.com/PS2Comrade/pictures/blob/master/image_2b4d9abc.jpg" alt="Licensed under Apache 2.0" height="60" width="auto" loading="lazy">
</a>
