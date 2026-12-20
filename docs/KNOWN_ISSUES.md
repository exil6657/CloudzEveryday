# Known issues and limitations

- No Java runtime or Gradle installation exists in the implementation sandbox, so project compilation, dependency resolution, game launch and dedicated-server launch could not be run. The tracked Gradle wrapper is present; verify with JDK 25 before calling Sprint 01 complete.
- Five starter items are registration/content scaffolding only. They do not provide inventory storage, equipment slots, camera capture, playback, streaming or other implied gameplay behavior.
- The starter common config is persisted and value-validated, but its feature flags/limits do not affect gameplay, have no in-game editor, and are not synchronized between client and server.
- No automated Java unit tests or game integration tests are present yet.
- Item models are basic generated item sprites, not custom 3D equipment/player-worn models.
- Fabric dependency/API choices were verified against Fabric-maintained GitHub metadata/examples; a successful local Gradle resolution is still needed to validate the full dependency graph.
