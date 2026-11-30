<p align="center">
  <a href="https://modrinth.com/mod/mowzies-mobs">
    <img src="https://cdn.modrinth.com/data/cached_images/0af73e1d9af56d47917a5ab3948cd37a24bc6f21_0.webp" width="500" alt="Mowzie's Mobs splash art featuring Umvuthi, Frostmaw, and the Ferrous Wroughtnaut">
  </a>
</p>

# Mowzie’s Mobs for Fabric

[![Minecraft Java Edition 26.1](https://img.shields.io/badge/Minecraft_Java-26.1-3C8527)](#usage)
[![Fabric Loader](https://img.shields.io/badge/Loader-Fabric-DBD0B4)](#usage)
[![Java 25](https://img.shields.io/badge/Java-25-E76F00)](#usage)
[![Build from source](https://img.shields.io/badge/Build-from_source-6F42C1)](#build-from-source)

Mowzie’s Mobs adds creatures and bosses with their own animations and combat
behaviors. Find Frostmaw in snowy terrain, the Ferrous Wroughtnaut underground,
and Umvuthi the Sunbird in savanna groves.

This unofficial backport brings Mowzie’s Mobs 1.9.0 to **Minecraft Java Edition
26.1** on Fabric. It is based on [roggy666’s Fabric 26.2 port](https://github.com/roggy666/MowziesMobs-26.3/tree/fabric-26.2).

[![Frostmaw in an ice spikes biome](https://cdn.modrinth.com/data/BFbX9xcm/images/8ab59f2868b4c112b7a75dd0a813aab70a15d055.png)](https://modrinth.com/mod/mowzies-mobs/gallery)

## Usage

1. Install [Fabric Loader](https://fabricmc.net/use/installer/) 0.20.1 or newer for
   Minecraft 26.1 and run the game with Java 25.
2. [Build the mod JAR from source](#build-from-source). Copy it into your
   instance’s `mods` folder along with the dependencies below.
3. For multiplayer, install the same mod and dependencies on the dedicated
   server and on every client.

| Dependency | Tested version |
| --- | --- |
| [Fabric API](https://modrinth.com/mod/fabric-api/version/3dM0X6ou) | 0.155.3+26.1.2 |
| [GeckoLib](https://modrinth.com/mod/geckolib/version/yUpAp23B) | 5.5 for Fabric 26.1 |
| [Forge Config API Port](https://modrinth.com/mod/forge-config-api-port/version/jUe0ucoE) | 26.1.5 for Fabric |

The first launch creates `config/mowziesmobs-common.toml` for settings such as
mob spawning and structure generation. On an existing world, explore newly
generated chunks to find the mod’s boss structures.

## Build from source

Set `JAVA_HOME` to a JDK 25 installation and run the Gradle wrapper from the
repository root.

**Windows**

```powershell
.\gradlew.bat clean build
```

**macOS and Linux**

```sh
./gradlew clean build
```

The playable JAR is `build/libs/mowziesmobs-fabric-26.1-1.9.0.jar`.

## Credits and license

Bob Mowzie and the Mowzie’s Mobs team created the original mod and its artwork.
See the [official CurseForge page](https://www.curseforge.com/minecraft/mc-mods/mowzies-mobs)
and [original source](https://github.com/BobMowzie/MowziesMobs-Public). The splash
art and Frostmaw screenshot are from the official
[Mowzie’s Mobs Modrinth page](https://modrinth.com/mod/mowzies-mobs).

The original project is **All Rights Reserved** unless otherwise stated. See
[License.txt](License.txt) for the full terms.
