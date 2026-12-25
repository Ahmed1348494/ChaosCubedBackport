# Chaos Cubed Backport

A community Fabric project targeting **Minecraft Java 1.21.11**. It is an experimental, partial backport inspired by Minecraft 26.2 content, not a complete recreation.

## Implemented content

- 22 registered Sulfur/Cinnabar blocks, including polished, brick, chiseled, stair, slab, and wall variants.
- Arabic and English translations, blockstates, models, loot tables, and crafting/stonecutter recipes.
- Sulfur Powder and Cinnabar Shards, with item models and reversible 9-to-1 block crafting recipes.
- Potent Sulfur experimental behavior: bubbles, connected-water nausea spread, and geyser-style impulses near magma/lava.
- Sulfur Cube entity registration, spawn egg, custom texture/renderer, tuned attributes, Overworld spawn entries, and fire immunity.
- Sulfur Cube can absorb a held block item and return it when sheared; container-like blocks with block-entity data are refused.
- Chaos Menu opens with Right Shift.
- Survival Flight toggle: the server-side /chaosflight command grants or revokes the player's actual allowFlying ability without changing game mode. Jump to ascend and sneak to descend. The menu invokes it in singleplayer without requiring cheats.
- Survival, training, night vision, fire resistance, heal, and clear-effects menu actions remain command-based and are limited to singleplayer.

## Known limitations

- The flight toggle is registered by this mod on the integrated server. It is not exposed in multiplayer menu sessions; a multiplayer server would need the mod installed server-side.
- The carried-block visual, Sulfur Spike behavior/model, placeholder block textures, and Potent Sulfur balance still need in-game testing or further work.
- Sulfur Caves world generation, exact entity archetypes/splitting/bucket/dispenser behavior, original sounds/music/advancement, and other 26.2 details remain incomplete.

## Build and verification

- Java 21, Fabric Loader, Fabric API, Minecraft 1.21.11.
- GitHub Actions runs gradle build and uploads the resulting JAR. The check task validates every JSON resource under src/main/resources.
- A successful CI build confirms compilation, resource processing, and JSON syntax validation. It does not replace launching Minecraft and testing the mod in a real client/server.
