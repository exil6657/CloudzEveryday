# Cloudz Everyday+ — Master Plan

> **Everyday equipment. Unlimited possibilities.**
>
> This document is the durable product specification. Implementation is intentionally incremental; a listed capability is planned, not complete, unless the roadmap and test report say so explicitly.

## 1. Product objectives

Cloudz Everyday+ is a vanilla-inspired, modular monolithic Fabric mod for Minecraft Java Edition. It adds everyday equipment, wearable storage, photography, video, live broadcasting, displays, audio and quality-of-life features while preserving survival balance, supporting multiplayer where appropriate, and keeping optional external media integrations isolated.

### Project baseline

| Property | Decision |
|---|---|
| Minecraft | Java Edition 26.3 (target) |
| Loader | Fabric |
| Language/runtime | Java 25 |
| Mod ID | `cloudzeveryday` |
| Modelling | Blockbench; retain source models |
| Texture style | Vanilla-inspired pixel art |
| Architecture | Modular monolith with strict client/common boundaries |
| Delivery | Incremental milestones; verify actual functionality |

Dependency versions must be re-verified against the target Minecraft version before implementation or upgrades. Do not change the target without approval.

## 2. Non-negotiable development principles

1. Design interfaces and ownership boundaries before each feature.
2. Implement in independently testable milestones; keep this repository buildable.
3. Never claim an interface or static image is working functionality.
4. Keep client rendering, media, local files, capture and playback out of dedicated-server class loading.
5. The server owns authoritative inventories, permissions, equipment validation and broadcast sessions.
6. Bound work, memory, file sizes, packet payloads and media bandwidth. Never block the game thread for media processing.
7. Prefer data-driven registries/configuration and shared backends over device-specific implementations.
8. Validate all external data. Do not allow arbitrary paths, unsafe URL schemes, recursive bags, covert capture or unbounded network relays.
9. A module should fail independently where possible; a broken media provider must not break backpacks.
10. Maintain documentation, assets and honest test results throughout development.

## 3. Planned feature modules

### A. Core infrastructure — P0

Entrypoints, registration, creative tab, validated configuration and migration, networking, permissions, persistent data, shared UI/sounds, error handling, compatibility seams and version migration. New content should not require invasive central edits.

### B. Equipment and backpacks — P0/P1

- Hip pouch: 9 slots; shoulder bag: 18; large backpack: 36; boombox occupies the backpack slot without storage.
- Dedicated backpack and Elytra slots; normal chestplate remains unchanged so backpack and Elytra can coexist.
- Persistent inventory, custom GUI, quick-access key, transfer/drag-drop, death/drop rules, anti-duplication and cosmetic skins.
- Large backpack attachments: crafting table, furnace, lantern, speaker, camera mount and future utility types. Define an attachment API with compatibility, model offsets, limits and attach/detach lifecycle. Prevent nesting/recursive storage and preserve survival costs.

### C. Camera and photography

Digital and action cameras share a capture backend. Planned: actual-world capture, selfie, panorama, zoom, flash, timer, filters, tripod/remote shutter, gallery/albums/sharing, physical photo items and frames. Store image files in a managed media library, not chunk NBT; metadata includes ID, timestamp, world/player, camera, optional coordinates and image location. File paths, size, cleanup and migration must be safe.

### D. Video recording

Start/stop/pause/resume, indicator, configurable resolution/FPS, optional audio and first/third-person capture, configurable output directory and MP4 export. Investigate maintained encoder options, compatibility and licenses before choosing one. Use asynchronous encoding, bounded frame queues, clean shutdown and recoverable errors.

### E. GoPro and live broadcasting

Mountable/handheld/tripod perspectives; explicit start/stop, channel selection and visible consent. Support multiple broadcasters/viewers, discovery, permissions, disconnect/reconnect and configurable resolution/FPS/bitrate/viewer limits. Server validates rights and relays bounded encoded frames, never desktop recordings or arbitrary files. Initial scope: one active feed per player and one selected feed per display.

### F. Displays

Televisions, monitors, projectors and modular cinema panels use shared display/playback abstractions. TVs support power, volume, pairing, channels, live feeds, audio and cosmetics. Monitors support local media/live feeds/gallery. Modular panels auto-connect by orientation, share one controller and aspect ratio, validate placement/removal and enforce performance caps; a 10x10 display must not create 100 decoders. Projectors define direction, range, size and screen compatibility.

### G. Remotes and channels

Universal remote supports power, volume/mute, playback controls, channel/feed/source selection, pairing and display settings. Channels use a source registry, not hardcoded device branches. Planned initial sources: YouTube, Twitch, local video, GoPro, radio/audio and future providers.

### H. External media

Optional providers behind a common media-provider contract: local MP4/audio and playlists, YouTube, Twitch and internet radio. Test real playback and communicate unsupported URLs, DRM, authentication and provider-policy limits; never promise universal embedding. Provider failures must not impact unrelated modules. Local access is restricted to configured directories. External playback remains client-side; do not send copyrighted streams through Minecraft networking.

### I. Audio and entertainment

Portable radio with configurable presets/search/URL, station metadata and reconnect behavior; boombox with controls/playlists/skins/equipped animation; backpack speaker attachment with range/volume and optional battery; cosmetic headphones with optional private listening/filtering. Devices share an audio service rather than owning unrelated playback stacks.

### J. Models and cosmetics

Custom models for cameras, bags, boombox, radio, headphones, speaker, remote, TV, monitor, projector, panels, tripod and attachments. Skins/model variants/color palettes/accessories/unlocks are cosmetic and independent of gameplay stats. Keep editable Blockbench sources and test inventory, held, worn and placed states against player/Elytra/armor animations.

### K. Optional QoL

Independently configurable sitting, journals, mailboxes, decorative signs, Minecraft calendar, emotes, ambience, portable clock, calculator and photo frames.

## 4. Architecture requirements

Logical packages are introduced when needed; do not create empty scaffolding for the entire future product. Suggested boundaries:

- `core`: config, registries, networking, permissions, persistence, compatibility.
- `equipment`: slots, bags, attachments, rendering.
- `camera`, `recording`, `broadcast`.
- `display`, `media`, `audio`, `cosmetics`, `extras`.
- `client` source set: renderers, screens, capture, local library and playback.

Shared media flow: `MediaSource` → provider registry/manager → playback controller → renderer/audio output. Devices select sources; they do not implement each provider. New camera models reuse capture/gallery services; display types reuse playback; attachments use a registration contract; cosmetics never change gameplay attributes.

## 5. Multiplayer, security and data

Packets must be validated, size-limited, authorized, rate-limited and version-aware where needed. Never trust client-supplied inventory contents. Sync only world/gameplay state (bag/equipment, display power/config/channel, pairing, feed selection); keep local files and external streams on clients. Require explicit broadcast consent; enforce ownership/access, bitrate, FPS, resolution and viewer limits. Tear down sessions on disconnect.

Never accept server-provided local file paths; reject unsafe URL schemes; keep files within configured media roots; do not disclose local paths; limit file sizes and cleanup; handle malformed inputs/media safely; offer an external-media kill switch; avoid nested inventory recursion and duplicate transfers.

## 6. Configuration and UX

Use validated, versioned configuration with defaults, migrations, useful diagnostics, reset-to-default and eventual in-game UI. Distinguish client preferences from server-authoritative settings and synchronize only necessary server rules. Feature toggles must fail closed for disabled modules. UI should use Minecraft-compatible typography, pixel art, consistent spacing, GUI-scale support, keyboard/mouse navigation and tooltips.

## 7. Milestones and acceptance gates

| Milestone | Goal | Gate |
|---|---|---|
| 0 | Fabric foundation | Clean build, client and dedicated server load, creative content, config and docs |
| 1 | Equipment infrastructure | 9/18/36 persistent bags, safe transfers, bag+Elytra coexistence, no nested bags, boombox slot |
| 2 | Models | Correct inventory/held/worn views and preserved Blockbench sources |
| 3 | Attachments | Validated/persistent attachment behavior and multiplayer synchronization |
| 4 | Photography | Images capture the real Minecraft view, survive reload and display safely |
| 5 | Recording | Standard-player-readable output, no game freeze, safe stop and bounded resources |
| 6 | Displays | Usable devices/remotes, unified panels and one controller per assembly |
| 7 | Broadcasting | Authorized player feed to another display, multiple feed selection, disconnect cleanup and bounded bandwidth |
| 8 | External media/audio | Actual supported local/radio/provider playback; failures isolated; devices use shared audio/media services |
| 9 | Cosmetics/QoL | Persistent cosmetics and independently testable optional features |
| 10 | Release | Regression, multiplayer, dedicated server, performance, license and install-doc review |

No milestone passes by compilation alone where the gate demands functional verification.

## 8. Definition of done

A feature is **complete** only when functionality, assets/UI, config, relevant multiplayer behavior, persistence, error handling, performance/security review, automated and integration tests, and docs are complete with no critical known regressions. Status labels are **Planned**, **In progress**, **Implemented**, **Tested**, and **Complete**. Report limitations explicitly.

## 9. Version control and project records

Keep generated builds and private media out of Git; retain source models and authored assets; never store credentials. Use descriptive changes. Required living records: this master plan, architecture, roadmap, API reference, networking, media design, asset guidelines, testing, changelog and known issues. GitHub issues are recommended for feature/bug tracking.
