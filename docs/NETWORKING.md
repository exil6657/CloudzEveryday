# Networking plan

## Sprint 01

No custom packets or synchronization are implemented. Fabric Loader/API handles mod discovery and entrypoints. The starter item registrations are local content definitions; the common config is not yet synchronized or authoritative server policy.

## Rules for later features

- The server owns equipment validity, backpack contents, attachments, permissions, broadcast sessions and display world state.
- Client requests describe an action; server rechecks player identity, current item/slot, distance, permissions, cooldown/rate limits and data bounds before changing state.
- Never accept client-declared inventory contents as truth.
- Bound packet lengths, collection counts, strings, image/video frame dimensions, FPS and per-session bitrate. Validate enum/identifier values and reject malformed values without crashing.
- Separate protocol payloads from implementation objects; version/gate optional capabilities where needed.
- Do not transfer third-party media or local files through Minecraft packets. External playback is client-local.
- Disconnect/stop/logout/world-unload tears down broadcast state and viewer subscriptions.

## Broadcast proposal

Capture is explicit and visible on the broadcaster's client. The server authorizes a session and relays bounded encoded frames only to permitted viewers; it does not capture arbitrary desktops or persist video. Initial limits: one active stream per player, configurable cap on resolution/FPS/bitrate/viewers, one selected feed per display. Reconnection must use server-issued session/feed identities and revalidate access.

Before implementation, define packet schema, maximum encoded frame size, aggregate server bandwidth budget, back-pressure/drop behavior, anti-spam policy and privacy UX. Never allow network streaming unless an administrator and the broadcaster have enabled it.
