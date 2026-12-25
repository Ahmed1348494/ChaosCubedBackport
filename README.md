# Chaos Cubed Backport

A community Fabric project targeting **Minecraft Java 1.21.11**. It is an experimental, partial backport inspired by Minecraft 26.2 content, not a complete recreation.

## Implemented content

- 22 registered Sulfur/Cinnabar blocks, including polished, brick, chiseled, stair, slab, and wall variants.
- Arabic and English block/item translations, blockstates, models, loot tables, and crafting/stonecutter recipes.
- Update 3 materials: Sulfur Powder and Cinnabar Shards, with item models, bilingual names, and reversible 9-to-1 block crafting recipes.
- Potent Sulfur experimental behavior: bubbles, connected-water nausea spread, and geyser-style impulses near magma/lava.
- Sulfur Cube entity registration, spawn egg, custom texture/renderer, tuned health/movement/attack/follow-range/knockback attributes, Overworld spawn entries, and fire immunity.
- Sulfur Cube absorption/release interactions now have slime-block feedback sounds.
- Sulfur Cube can absorb a held block item, store it, and return it when sheared. The carried block is now submitted for rendering above the entity. Blocks containing block-entity data (such as containers) are refused to avoid losing stored data.
- Chaos Menu opens with **Right Shift**.
- Training button grants Speed and Jump Boost for 60 seconds in singleplayer (requires cheats).
- The menu's “Flight” button currently sends `/gamemode creative` in singleplayer (requires cheats); it is not a standalone flight toggle.

## Known limitations

- The carried-block visual is implemented in the renderer, but its exact in-game position/appearance still needs visual testing.
- Sulfur Spike currently reuses pointed-dripstone behavior with a placeholder cube model; its growth/falling appearance and behavior are not recreated.
- Several block textures are temporary vanilla placeholders.
- Potent Sulfur is an approximation and needs in-game balance/behavior testing.
- Sulfur Caves world generation, exact entity archetypes/splitting/bucket/dispenser behavior, original sounds/music/advancement, and other 26.2 details remain incomplete.

## Build and verification

- Java 21
- Fabric Loader and Fabric API
- Minecraft 1.21.11

GitHub Actions runs `gradle build` and uploads the resulting JAR. The `check` task also validates every JSON resource under `src/main/resources`.

A successful CI build confirms compilation, resource processing, and JSON syntax validation. It does **not** replace launching Minecraft and testing the mod in a real client/server.
