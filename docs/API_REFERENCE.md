# API reference and extension policy

## APIs present now

- `CloudzEveryday.MOD_ID` and `CloudzEveryday.id(path)` provide the stable mod namespace/identifier helper.
- `ModItems` registers the five first-sprint `Item` instances. Add new item identity here or in a future narrowly scoped module registry; keep behavior in item/system classes rather than centralizing it here.
- `ModItemGroups.initialize()` creates the equipment tab and controls its visible entries.
- `CommonConfig.get()` returns an immutable `CommonConfig.Settings` snapshot with validated limits. Do not treat these values as server-synchronized gameplay policy until a config-sync design is implemented.

These are internal foundation APIs, not a promised stable third-party API yet.

## Planned contracts (not implemented)

### Backpack attachment

A future attachment definition should provide a stable identifier, accepted backpack types, attachment limit/slot metadata, model transform, validation, and attach/detach lifecycle. Mutable attachment state belongs to the authoritative server-owned backpack instance, not a global singleton. Invalid/nested storage must be rejected on both inventory mutation and load/migration.

### Media providers

A provider should identify supported `MediaSource` kinds and own prepare/play/pause/stop/dispose lifecycle. The media manager chooses a provider; devices only select the source/controller. Provider failure must be isolated and dispose resources. Do not run decode, URL access or file IO on the game thread.

### Display devices

A display contributes a stable device identity and a render surface/controller binding. It must not hardcode YouTube/Twitch or own a decoder per panel. A multi-panel assembly resolves to one logical controller and bounded render target.

### Cosmetic providers

Cosmetic definitions are data/presentation only and cannot alter stack identity, equipment capacity, combat values or other gameplay statistics. Validate cosmetic compatibility on the server where ownership/persistence is relevant.

## Compatibility policy

Use Fabric/Minecraft 26.3 registries and lifecycle APIs. Keep optional integrations behind optional entrypoints/adapters and never make core equipment require a large unrelated mod. Before advertising an extension contract as stable, add API docs, compatibility tests and a supported registration lifecycle.
