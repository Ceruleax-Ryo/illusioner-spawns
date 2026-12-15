# Illusioner Spawns

Adds the Illusioner to vanilla survival. It can replace some of the vindicators in newly generated woodland mansions and join raids from a configurable wave. The mod is server-side only, so players do not need to install it to join a server.

## Requirements

- Minecraft 26.4
- Fabric Loader 0.20.1 or newer
- Java 25

Fabric API is not required.

## Configuration

On first launch the mod creates `config/illusioner-spawns.json` and reads it once at startup. Restart the game or server after editing it. Out-of-range values are clamped, and an unreadable file falls back to the defaults.

| Field | Default | Description |
| --- | --- | --- |
| `enabled` | `true` | Enables both features. |
| `mansion.enabled` | `true` | Replaces some vindicators in woodland mansions. |
| `mansion.chance` | `0.2` | Chance, from 0 to 1, that a `Warrior` marker spawns an Illusioner instead of a Vindicator. |
| `raid.enabled` | `true` | Adds Illusioners to raids. |
| `raid.minWave` | `5` | First wave that includes Illusioners; later waves and the bonus wave also get them. |
| `raid.count` | `1` | Illusioners added to each qualifying wave. |

## Behavior

- Only woodland mansions generated after the mod is installed are affected.
- With the default config, Easy raids (three waves) never contain Illusioners, Normal raids get them from wave 5, and Hard raids from wave 5 through wave 7. The bonus wave, when the raid omen level is at least 2, is included.
- Illusioners keep their vanilla behavior, stats and drops; the mod does not add or change loot. They can drop the bow they spawn with under the normal equipment drop rules (8.5% chance, increased by Looting) and drop experience when killed by a player or a tamed wolf.
- Mansion chest loot in the same chunk can differ from vanilla because the replacement consumes the worldgen random source.

## Building

```
./gradlew build
```

The jar is written to `build/libs/`. Use `./gradlew runClient` or `./gradlew runServer` for a development instance.

## Releasing

1. Bump `version` in `gradle.properties`.
2. Add a `## <version>` section to `CHANGELOG.md`; its content becomes the release notes.
3. Commit, then tag and push: `git tag v<version>` and `git push origin v<version>`.

The `release` workflow builds the mod and publishes it to Modrinth, CurseForge and GitHub Releases. It needs the repository secrets `MODRINTH_TOKEN` and `CURSEFORGE_API_KEY`. Running `./gradlew publishMods` locally without those tokens is a dry run and uploads nothing.

## License

MIT, see [LICENSE](LICENSE).
