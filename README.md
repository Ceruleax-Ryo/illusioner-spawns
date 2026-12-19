<div align="center">

<img src="src/main/resources/assets/illusioner-spawns/icon.png" width="112" alt="Illusioner Spawns icon">

# Illusioner Spawns

**Meet Minecraft's illusioner in woodland mansions and village raids.**

[![Build](https://github.com/Ceruleax-Ryo/illusioner-spawns/actions/workflows/build.yml/badge.svg?branch=main)](https://github.com/Ceruleax-Ryo/illusioner-spawns/actions/workflows/build.yml)
![Minecraft Java](https://img.shields.io/badge/Minecraft-Java%20Edition-497446?style=flat-square)
![Fabric Loader](https://img.shields.io/badge/Fabric-Server--side-695586?style=flat-square)
[![License MIT](https://img.shields.io/badge/License-MIT-385876?style=flat-square)](LICENSE)

[**CurseForge**](https://www.curseforge.com/minecraft/mc-mods/illusioner-spawns) · [**GitHub Releases**](https://github.com/Ceruleax-Ryo/illusioner-spawns/releases/latest) · [Configuration](#configuration) · [Changelog](CHANGELOG.md) · [Report an issue](https://github.com/Ceruleax-Ryo/illusioner-spawns/issues)

</div>

Open a mansion door and you might face a room full of mirror images where you'd usually find a vindicator. Illusioner Spawns brings the vanilla illusioner into survival with its original spells, stats, and drops.

**On a server, only the host needs the mod.** Players can join with vanilla clients. In singleplayer, install it in your own Fabric instance.

## Where to find illusioners

### Woodland mansions

Each vindicator in a newly generated mansion has a **20% chance** of being replaced by an illusioner. Each roll is independent, so you might find several illusioners in one mansion and none in the next. Evokers keep their usual spots.

You can keep your existing world. Previously generated mansions stay as they are, so explore new terrain to find one with illusioners.

### Village raids

By default, **one extra illusioner** joins each wave from **wave 5** onward. It fights alongside the usual raiders and counts toward raid progress. This works in existing worlds as soon as the mod is installed.

| Difficulty | Regular waves with illusioners | Extra illusioners in a bonus wave |
| --- | --- | --- |
| Easy | None | 0 |
| Normal | Wave 5 | 1 |
| Hard | Waves 5–7 | 1 |

On Normal and Hard, Raid Omen II or higher triggers a bonus wave. To include illusioners on Easy, lower `raid.minWave` to `3`.

## Installation

For current Minecraft and Fabric Loader compatibility, check the supported versions on the latest release download page. Use the Java version required by your Minecraft version. You don't need Fabric API.

1. Download the JAR from [CurseForge](https://www.curseforge.com/minecraft/mc-mods/illusioner-spawns) or [GitHub Releases](https://github.com/Ceruleax-Ryo/illusioner-spawns/releases/latest).
2. Put it in the `mods` folder of your Fabric server or singleplayer instance.
3. Start the server or game. The default settings work immediately.

## Configuration

The first launch creates `config/illusioner-spawns.json`. On multiplayer servers, edit the server's copy. Restart the server or game to apply changes.

```json
{
  "enabled": true,
  "mansion": {
    "enabled": true,
    "chance": 0.2
  },
  "raid": {
    "enabled": true,
    "minWave": 5,
    "count": 1
  }
}
```

| Setting | Default | What it controls |
| --- | --- | --- |
| `enabled` | `true` | Set to `false` to disable both features. |
| `mansion.enabled` | `true` | Allow replacements in new mansions. |
| `mansion.chance` | `0.2` | Chance per vindicator, from `0` (never) to `1` (always). |
| `raid.enabled` | `true` | Allow illusioners to join raids. |
| `raid.minWave` | `5` | First qualifying wave, counting from `1`. Bonus waves follow the same rule. |
| `raid.count` | `1` | Number of extra illusioners per qualifying wave. Minimum of `0`. |

### Common changes

- **Mansions only** — Set `"enabled": false` inside `raid` and keep the top-level `enabled` set to `true`.
- **Rarer encounters** — Set `"chance": 0.05` inside `mansion` for a 5% chance per vindicator.
- **Tougher raids** — Set `"minWave": 3` and `"count": 2` inside `raid` to add two illusioners to every wave from the third onward.

The mod clamps out-of-range numbers to the closest allowed value. If it can't read or parse the file, it logs an error and uses the defaults.

## Technical notes

<details>
<summary>Structure generation, chest loot, and raid integration</summary>

- [Mansion generation](src/main/java/io/github/ceruleaxryo/illusionerspawns/mixin/WoodlandMansionPieceMixin.java) checks each `Warrior` marker independently. It leaves `Mage` markers, which spawn evokers, untouched.
- Replacement rolls use Minecraft's world generation random number generator. This can affect the contents of chests generated later in the same chunk, even with the same seed. The loot tables themselves are unchanged.
- [Raid integration](src/main/java/io/github/ceruleaxryo/illusionerspawns/mixin/RaidMixin.java) adds illusioners through `Raid.joinRaid` after the regular wave spawns.

</details>

## Development

<details>
<summary>Build and run</summary>

| Task | macOS / Linux | Windows PowerShell |
| --- | --- | --- |
| Build | `./gradlew build` | `.\gradlew.bat build` |
| Start a client | `./gradlew runClient` | `.\gradlew.bat runClient` |
| Start a server | `./gradlew runServer` | `.\gradlew.bat runServer` |

The playable JAR is in `build/libs/`. The `-sources.jar` contains source code for developers.

</details>

<details>
<summary>Publish a release</summary>

1. Update `version` in [gradle.properties](gradle.properties).
2. Add a matching `## <version>` section to [CHANGELOG.md](CHANGELOG.md). Its contents become the release notes.
3. Commit and push the changes. Tag that commit with `git tag v<version>` and push it with `git push origin v<version>`.

The [release workflow](.github/workflows/release.yml) publishes to Modrinth, CurseForge, and GitHub Releases. Configure `MODRINTH_TOKEN` and `CURSEFORGE_API_KEY` as repository secrets. GitHub Actions supplies `GITHUB_TOKEN`.

Local runs of `./gradlew publishMods` use dry-run mode unless all three environment variables are set.

</details>

## Feedback and license

[Report a bug](https://github.com/Ceruleax-Ryo/illusioner-spawns/issues) with your Minecraft, Fabric Loader, and mod versions. Include the relevant settings and log entries.

Illusioner Spawns is released under the [MIT License](LICENSE). You can include it in modpacks.
