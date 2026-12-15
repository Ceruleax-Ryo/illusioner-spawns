# Illusioner Spawns

Illusioner Spawns is a server-side Fabric mod that lets you encounter illusioners in woodland mansions and raids. They keep their vanilla behavior, stats, and drops.

## Woodland mansions

By default, each vindicator in a newly generated mansion has a **20% chance** of being replaced by an illusioner. Evokers are never replaced. Existing mansions stay as they are.

## Raids

By default, **one illusioner** joins each wave starting with **wave 5**. It fights alongside the usual raiders rather than replacing one of them.

| Difficulty | Waves with illusioners |
| --- | --- |
| Easy | None |
| Normal | Wave 5 + bonus wave |
| Hard | Waves 5–7 + bonus wave |

On Normal and Hard, the bonus wave occurs at Raid Omen level II or higher.

## Installation

Requires Minecraft 26.4, Fabric Loader 0.20.1 or later, and Java 25 or later. **Fabric API is not required.**

- **Multiplayer:** Put the mod JAR in the server's `mods` folder. Players can join with an unmodified client.
- **Single-player:** Put the JAR in your Fabric instance's `mods` folder.

## Configuration

The mod creates `config/illusioner-spawns.json` on first launch. Restart the game or server after editing the file.

You can configure mansions and raids separately. For example, to keep illusioners in mansions but leave raids unchanged, set `enabled` to `false` inside the `raid` object. Leave the top-level `enabled` set to `true`.

| Setting | Default | Description |
| --- | --- | --- |
| `enabled` | `true` | Set to `false` to disable both features. |
| `mansion.enabled` | `true` | Allow illusioners to replace vindicators in new mansions. |
| `mansion.chance` | `0.2` | Replacement chance per vindicator, from `0` (never) to `1` (always). |
| `raid.enabled` | `true` | Allow illusioners to join raids. |
| `raid.minWave` | `5` | First wave with illusioners, counting from `1`. The same rule applies to bonus waves. |
| `raid.count` | `1` | Number of illusioners added to each qualifying wave. The minimum is `0`. |

The mod clamps out-of-range values to the nearest valid value. If it can't read or parse the file, it logs an error and uses the defaults.

## Technical notes

- **Mansion generation:** The mod checks each `Warrior` marker independently. It leaves `Mage` markers, which spawn evokers, untouched.
- **Chest loot:** The mod uses Minecraft's world generation random number generator to decide which vindicators to replace. This can change the contents of chests generated later in the same chunk, even with the same seed. The loot tables themselves are unchanged.
- **Raid integration:** The mod adds illusioners through Minecraft's `Raid.joinRaid` method, so they count toward the raid just like other raiders.

## Building

```sh
./gradlew build
```

The JAR is written to `build/libs/`. Use `./gradlew runClient` or `./gradlew runServer` to launch a development instance.

## Releasing

1. Bump `version` in [gradle.properties](gradle.properties).
2. Add a `## <version>` section to [CHANGELOG.md](CHANGELOG.md). Its contents become the release notes.
3. Commit the changes, then run `git tag v<version>` and `git push origin v<version>`.

The [release workflow](.github/workflows/release.yml) builds the mod and publishes it to Modrinth, CurseForge, and GitHub Releases. Configure `MODRINTH_TOKEN` and `CURSEFORGE_API_KEY` as repository secrets. GitHub Actions supplies `GITHUB_TOKEN`.

When run locally, `./gradlew publishMods` performs a dry run unless all three environment variables are set.

## License

[MIT](LICENSE)
