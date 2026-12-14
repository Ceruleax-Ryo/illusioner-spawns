# Illusioner Spawns

Adds the Illusioner to vanilla survival. It can replace some of the vindicators in newly generated woodland mansions and join raids from a configurable wave. The mod is server-side only, so players do not need to install it to join a server.

## Requirements

- Minecraft 26.4
- Fabric Loader 0.20.1 or newer
- Java 25

Fabric API is not required.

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
