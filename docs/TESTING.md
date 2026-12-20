# Testing and quality assurance

## Sprint 01 automated checks

Run the resource sanity validator:

```sh
python3 scripts/validate-assets.py
```

Run Gradle checks and build with JDK 25:

```sh
./gradlew clean build
```

The Gradle test task is available through the build, but this foundation does not yet include a Java unit-test framework or feature unit tests. Add tests alongside the feature and choose tooling only after verifying its compatibility with this version baseline.

## Acceptance checks for this sprint

1. `./gradlew clean build` succeeds from a fresh checkout and produces the remapped mod JAR.
2. `./gradlew runClient` launches; the mod is logged and the five starter items appear in its creative tab with names and textures.
3. `./gradlew runServer` starts a dedicated server without client class-loading errors.
4. First launch writes a complete config. Invalid booleans/numbers use safe defaults and out-of-range integers are bounded with a warning.
5. Close/reopen world/server and confirm configuration remains parseable.
6. Inspect the final launch/build logs for errors; save actual output in the task report rather than claiming unrun checks.

## Sprint 01 session report — 2026-12-20

- **Passed:** `python3 scripts/validate-assets.py` — all five item definitions, model references, 16x16 RGBA PNG headers, translations and mod entrypoint metadata validated.
- **Passed:** Python parsed every resource JSON file; `bash -n gradlew` passed; the Gradle wrapper JAR opened as a ZIP and contained `GradleWrapperMain`; `git diff --check` passed.
- **Not run / blocked:** `./gradlew build` was attempted and exited before Gradle startup because this environment has no `JAVA_HOME` and no `java` executable. No Gradle dependency resolution, compile, development-client launch or dedicated-server launch is claimed.
- **Next action:** install/select JDK 25 and run the acceptance steps above. Fix any API/resource/compiler issues revealed before marking Milestone 0 tested.

## Future test matrix

- Unit: capacity/transfer, attachment compatibility, config migration/validation, source URL/path policy, permission checks, channel selection and persistence.
- Integration: backpack + Elytra, every attachment, camera + gallery/frame, GoPro + TV, TV + remote, multiple cinema panels sharing one controller, boombox + playlist, radio + supported stream.
- Multiplayer: single player, LAN, dedicated server with multiple players, disconnect/restart during broadcast, invalid packets, large screen assemblies and permissions.
- Performance: bounded recording queues, decode off the game thread, display scaling, media cleanup, packet/rate limits and failure recovery.

Document OS/runtime/dependency versions and measured outcomes. Never report a check as passed unless actually run.
