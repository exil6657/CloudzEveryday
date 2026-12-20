# Architecture

## Current foundation

The codebase is a Java 25 Fabric mod using Minecraft 26.3, split source sets and Fabric API. The common entrypoint is `dev.cloudz.everyday.CloudzEveryday`; client-only setup is in `src/client/java/dev/cloudz/everyday/client/CloudzEverydayClient`. There are no mixins or external runtime libraries in Sprint 01.

Startup currently performs three common tasks in order: load validated configuration, register items, then register the creative tab. `ModItems` owns item identity; `ModItemGroups` owns creative presentation. Future systems should preserve these ownership boundaries.

`CommonConfig` reads/writes `config/cloudzeveryday.properties`, applies bounded defaults, emits warnings on invalid values and uses a temporary file plus atomic replacement where supported. Its settings are groundwork only: feature toggles and limits do not yet control gameplay and are not yet network-synchronized.

## Target compatibility evidence

Checked on 2026-12-20 via Fabric-maintained GitHub sources:

- `FabricMC/fabric-example-mod` branch `26.3` has Minecraft `26.3`, Loader `0.20.1`, Fabric API `0.170.0+26.3`, Loom `1.20-SNAPSHOT`, Java release 25 and Gradle wrapper 9.9.4.
- `FabricMC/fabric-api` branch `26.3` contains matching test examples for `Identifier`, `ResourceKey`, item registration (`Item.Properties().setId(...)`) and `FabricCreativeModeTab`.
- The published Fabric API release list includes `0.170.0+26.3`.

These upstream compatibility signals support the chosen baseline; they do not replace a local dependency resolution and compile. This sandbox lacks Java/Gradle and cannot run the build. Revalidate the versions and APIs in a JDK 25 environment before declaring the foundation build verified.

## Boundaries

- **Common/server:** registrations, config policy, authoritative equipment/inventory, permission checks, persistence, packet codecs/validation, broadcast session lifecycle.
- **Client-only:** screens, rendering, camera capture, filesystem access, image/video decode/encode, audio output, local playback.
- **Shared abstractions:** identifiers/data contracts and source/device interfaces only; common code must not reference client classes.

Do not put client types into the common entrypoint, common registries, common config, or server packet paths. Test dedicated-server class loading at every milestone that adds client code.

## Planned module seams

```text
core/config + registry + permission + network + persistence
  ├─ equipment (slots → bag storage → attachment registry)
  ├─ camera → capture/gallery → managed photo store (client capture)
  ├─ recording → bounded capture queue → encoder worker (client)
  ├─ broadcast → authorized bounded sessions (server) ↔ capture client
  ├─ display → display controller → media manager → provider registry
  ├─ audio devices → shared audio service
  └─ cosmetics → equipment/device presentation only
```

Device implementations should depend on shared services, not on each other. A new provider registers with the media manager; a new display supplies a display surface/controller; a new attachment contributes metadata, validity and lifecycle behavior; cosmetic providers must not mutate gameplay stats.

## Registration and config decisions

- Use Minecraft/Fabric registries as the extension points; do not build a second static global registry without a concrete need.
- Item identifiers are stable and namespaced. Resource keys are associated with item properties before registration, following the 26.3 Fabric API test example.
- Config is common, version-tagged and validated. Client preference configuration will remain separate from server policy. Add migration when a schema changes rather than silently reinterpreting old fields.
- Keep the modular monolith until a real compile/dependency or lifecycle boundary justifies splitting modules.

## Decision records

- [ADR 0001 — project baseline](decisions/0001-project-baseline.md)
- [ADR 0002 — client/common split](decisions/0002-client-common-split.md)
