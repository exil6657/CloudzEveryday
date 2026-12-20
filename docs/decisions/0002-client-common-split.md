# ADR 0002 — Separate common and client code at source-set level

- **Status:** Accepted.
- **Date:** 2026-12-20

## Decision

Use Loom split environment source sets. Keep server-safe registrations, config and future authority in `src/main`; keep render/UI/media/capture code in `src/client`. The common entrypoint must not reference client classes.

## Rationale

Dedicated-server classloading is a core compatibility and reliability requirement, especially before adding file access, video/audio libraries, capture or renderers.

## Consequences

Client-only dependencies and registrations must be isolated and tested on a dedicated server. Add only module folders/classes when their implementation begins.
