# Media system plan

## Current status

No image capture, video recording, browser, decoder, audio playback or media-provider code is present. Sprint 01 registers only a static camera item icon; it is not a working camera.

## Target shared design

```text
MediaSource (validated descriptor)
        ↓
MediaManager / provider registry
        ↓
PlaybackController (lifecycle, state, errors, bounded resources)
   ↙             ↘
video renderer   audio output
  ↓                  ↓
TV / monitor /     radio / boombox /
projector / panels backpack speaker / headphones
```

Provider contracts should cover capability detection, asynchronous preparation, playback controls, status/error reporting and deterministic disposal. Displays and audio devices consume controllers; they do not each embed a provider. Multi-panel screens share one controller/decoder.

## Source categories

- Local files inside user-configured media roots (client-only; reject traversal and symlink escapes as appropriate).
- Explicitly supported internet streams or optional YouTube/Twitch adapters, subject to provider policy, authentication, DRM and runtime availability.
- Authorized GoPro feed (bounded in-game stream state relayed by server).
- Minecraft radio/station sources.

External media is optional and client-side. A failed/absent provider must not disable local media, equipment, camera or other audio providers. URLs must be validated; never accept arbitrary file URLs. Never send local paths or copyrighted external playback frames through the game server.

## Recording and capture

Photography and gameplay recording are distinct systems. Keep captures out of chunk NBT. A managed library will need unique IDs, bounded dimensions/sizes, metadata, safe cleanup and an explicit output root. Video encoding uses a bounded producer/consumer queue and worker thread, backpressure/drop policy, graceful stop and encoder recovery. Evaluate maintenance, platform support, compatibility and licensing before selecting a decoder/encoder/browser dependency. Benchmark actual performance; do not promise support before testing playback on target OS/runtime.
