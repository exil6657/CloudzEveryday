# ADR 0001 — Project baseline

- **Status:** Accepted for foundation; compile gate pending.
- **Date:** 2026-12-20

## Decision

Target Minecraft 26.3 and Java 25 with Fabric Loader 0.20.1, Fabric API 0.170.0+26.3 and Loom 1.20-SNAPSHOT. Use Fabric's maintained 26.3 example project baseline, Gradle wrapper 9.9.4 and split main/client source sets.

## Rationale

The user explicitly named Minecraft 26.3 / Java 25. Fabric's 26.3 example branch and 26.3 API release metadata expose matching compatible versions and Java/API examples. Pinning the known target avoids accidental drift.

## Consequences

This is a rapidly changing version line: re-check upstream compatibility before builds/upgrades. The sandbox had no Java executable, so no dependency resolution or compile result is claimed. Verify with JDK 25 and report any upstream/API mismatch before changing the target.
