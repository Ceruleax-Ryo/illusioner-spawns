# Mod Template

One-line description of what the mod does and the problem it solves.

## Requirements

- Minecraft 26.4
- Fabric Loader 0.20.1 or newer
- Fabric API
- Java 25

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

## Using this template

Delete this section after setup.

- Replace `modid` in `settings.gradle`, `fabric.mod.json` and `ExampleMod.MOD_ID`.
- Rename the `com.example` package and update `group` in `gradle.properties`.
- Fill in the name, description and `OWNER/REPO` links in `fabric.mod.json`.
- Set `modrinth_project_id` and `curseforge_project_id` in `gradle.properties`.
- Set `environment` in `fabric.mod.json` (`server` for server-only, `client` for client-only) and `client` / `server` in the CurseForge block of `build.gradle`.

## License

MIT, see [LICENSE](LICENSE).
