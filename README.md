# Cloudz Everyday+

**Everyday equipment. Unlimited possibilities.**

A modular Fabric mod for everyday equipment and entertainment in Minecraft Java Edition. This repository is at **Sprint 01 — Foundation**: it establishes the build, common/client entrypoints, a validated common configuration, five registered starter items, and the initial documentation. The starter items are registered content only; bag storage, equipment slots, camera capture, audio playback, video, and broadcasting are **not implemented yet**.

## Compatibility baseline

- Minecraft Java Edition **26.3**
- Fabric Loader **0.20.1**
- Fabric API **0.170.0+26.3**
- Java **25**
- Fabric Loom **1.20-SNAPSHOT**

The versions were cross-checked against the Fabric example mod's `26.3` branch and Fabric API's `26.3` release metadata on 2026-12-20. See [the architecture notes](docs/ARCHITECTURE.md) for sources and compatibility caveats. Versions are pinned in `gradle.properties`; re-check Fabric's current release compatibility before upgrading them.

## Build and run

Install a JDK 25 distribution, then:

```sh
./gradlew build
./gradlew runClient
./gradlew runServer
```

On Windows, use `gradlew.bat` instead. Gradle Wrapper downloads the configured Gradle distribution the first time it is run. Loom then downloads Minecraft and Fabric dependencies. `build/libs/cloudzeveryday-0.1.0.jar` is the distributable development build (including the remapped mod JAR, as configured by Loom).

## First sprint contents

The **Cloudz Everyday+** creative tab contains:

- Digital Camera
- Hip Pouch
- Shoulder Bag
- Large Backpack
- Boombox

Their pixel-art inventory icons and names are included. Item names are deliberately honest: these items are foundation placeholders and do not yet imply functional cameras, storage, wearable slots, or music playback.

A validated `config/cloudzeveryday.properties` file is created at first launch. It defines future feature switches, storage capacities and broadcast limits; settings are not yet wired into feature behavior or synchronized as server rules.

## Project documents

- [Master plan](docs/MASTER_PLAN.md) — permanent product specification and scope.
- [Architecture](docs/ARCHITECTURE.md) — modules, entrypoint boundaries and decisions.
- [Roadmap](docs/ROADMAP.md) — milestone state and next work.
- [Extension API](docs/API_REFERENCE.md) — current APIs and planned extension points.
- [Networking](docs/NETWORKING.md) — multiplayer principles and planned protocol.
- [Media system](docs/MEDIA_SYSTEM.md) — staged shared media design.
- [Asset guidelines](docs/ASSET_GUIDELINES.md) — resource and Blockbench workflow.
- [Testing](docs/TESTING.md) — validation commands and acceptance checks.
- [Changelog](docs/CHANGELOG.md) and [known issues](docs/KNOWN_ISSUES.md).

## License

Project source code is licensed under the MIT License. See [LICENSE](LICENSE).
