# Asset guidelines

## Current assets

Five original 16x16 RGBA pixel-art icons are authored by `scripts/generate_starter_textures.py` and committed under `src/main/resources/assets/cloudzeveryday/textures/item/`. The same script deterministically regenerates the initial icons. English item/tab names live in `assets/cloudzeveryday/lang/en_us.json`; item definitions and vanilla generated-item models are kept under `items/` and `models/item/`.

## Art direction

- Vanilla-inspired, readable silhouettes and restrained palettes.
- Pixel-aligned edges; avoid noisy gradients and excessively fine detail at small GUI scale.
- Keep textures, model sources, exports and generated assets clearly separated and retain editable originals.
- Use consistent pivots, scale and transform conventions across held, worn and placed forms.

## Future Blockbench pipeline

1. Keep the editable `.bbmodel` source in a categorized `models/` subdirectory.
2. Set documented texture resolution, pivots and animation bones.
3. Export the selected Minecraft/Fabric-supported format and record its settings.
4. Integrate resource models/textures and register renderer/model loaders only in the client source set.
5. Test inventory, first-person, third-person, worn, placed and animation states; check backpack/Elytra/armor overlap.
6. Run asset validation and inspect the target-game render before marking complete.

Avoid copying third-party reference imagery/models without compatible licenses. Keep cosmetic variants independent of gameplay stats. Add alternate textures/model definitions through data/resource registration rather than equipment behavior branches.
