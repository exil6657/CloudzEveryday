# Development roadmap

Status key: **Planned** · **In progress** · **Implemented** · **Tested** · **Complete**

## Current milestone — Sprint 01 / Milestone 0: foundation

| Task | Status | Evidence / remaining gate |
|---|---|---|
| Verify MC 26.3 Fabric version baseline | Implemented | Cross-checked Fabric 26.3 example branch/API release; local Gradle resolution still required |
| Fabric/Loom/Java project config | Implemented | Gradle 9.9.4 wrapper, Loom 1.20-SNAPSHOT, Java 25, Fabric 0.20.1 / API 0.170.0+26.3 |
| Common and client entrypoints | Implemented | Split source sets; dedicated server launch not yet run |
| Core package structure | Implemented | Only packages needed for the foundation exist |
| Creative tab and five starter items | Implemented | Digital camera, hip pouch, shoulder bag, large backpack, boombox; static item content only |
| Initial validated config and logging | Implemented | Properties file with bounds and safe defaults; settings not yet connected to features |
| Foundation docs and asset workflow | Implemented | Docs in `docs/`; five authored 16x16 icons |
| Clean build / launch acceptance | In progress | Not executed: no Java or Gradle executable is installed in this sandbox |
| Dedicated-server load acceptance | Planned | Run `./gradlew runServer` under JDK 25 |

## Upcoming

1. **Close Milestone 0 gate:** run Gradle wrapper with JDK 25; fix compile/resource issues; launch development client and dedicated server; retain logs and actual test report.
2. **Milestone 1:** decide equipment-slot integration (native/custom vs optional slot API), item-owned inventory persistence and server-authoritative menu flow before coding. Implement pouches/bags, Elytra coexistence, duplicate-resistant transfers and nesting prevention.
3. **Milestone 2:** establish Blockbench-to-game model pipeline and player worn/held rendering, keeping editable model sources.
4. Continue with attachment framework, photography, recording, displays, broadcast, shared media/audio, cosmetics/QoL and release gates in the [master plan](MASTER_PLAN.md).

No camera capture, inventory storage, equipment slots, streaming or media playback is marked implemented in this milestone.
