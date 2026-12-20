# Changelog

## 1.1.0

Now supports Minecraft Java Edition 26.1, 26.1.1, 26.1.2, and 26.2. One download covers every version from 26.1 through 26.4.1.

These versions store their entity type constants in a differently named class, which the mod now resolves at runtime. The mansion and raid encounters, default settings, and behavior are unchanged.

Use Fabric Loader 0.20.1 or later and Java 25 or later, as required by these Minecraft versions. Fabric API is still not required. On multiplayer servers, only the server needs the mod.

## 1.0.1

Now supports Minecraft Java Edition 26.3 and 26.4.1 alongside 26.4. One download covers all three versions, so pick the same file whichever of them you play.

Use Fabric Loader 0.20.1 or later and Java 25 or later, as required by these Minecraft versions. Fabric API is still not required. On multiplayer servers, only the server needs the mod.

The encounters, default settings, and behavior are unchanged from 1.0.0.

## 1.0.0

Initial release of Illusioner Spawns for Minecraft Java Edition 26.4.

### Encounters

- Each vindicator in a newly generated woodland mansion has a 20% chance of being replaced by an illusioner. Evokers are unaffected.
- One extra illusioner joins each raid wave from wave 5 onward, including a bonus wave if triggered.
- Illusioners keep their vanilla abilities, stats, and drops.

### Setup

Use Fabric Loader 0.20.1 or later and Java 25 or later. Fabric API is not required. On multiplayer servers, only the server needs the mod.

The first launch creates `config/illusioner-spawns.json`. [Configure mansion and raid encounters independently](https://github.com/Ceruleax-Ryo/illusioner-spawns#configuration), then restart the game or server.
