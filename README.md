# Chaos Cubed Backport

A community Fabric backport project targeting **Minecraft Java 1.21.11**.

## Current implementation

- Sulfur Block, Cinnabar Block, and Potent Sulfur block registrations.
- Polished Sulfur, Sulfur Bricks, Chiseled Sulfur.
- Polished Cinnabar, Cinnabar Bricks, Chiseled Cinnabar.
- Stairs, slabs, and walls for polished and brick Sulfur/Cinnabar variants.
- English and Arabic block names.
- Basic block models, blockstates, and loot tables.
- Crafting recipes for Polished Sulfur, Sulfur Bricks, Potent Sulfur (from 9 Sulfur Blocks), Polished Cinnabar, and Cinnabar Bricks.

## Important status

This is an early work-in-progress, not a complete 26.2 backport. The current decorative blocks use temporary vanilla textures and still need in-game verification.

The following major 26.2 features are **not implemented yet**:

- Sulfur Cube entity, AI, block absorption, physical archetypes, splitting, buckets, and dispenser interactions.
- Sulfur Caves biome and natural world generation.
- Sulfur Spikes and their growth/falling behavior.
- Potent Sulfur bubbles, gas, and geysers.
- Custom sounds, the new music disc, and the related advancement.

The build passing on GitHub Actions confirms compilation and artifact upload only. It does not replace testing in a Minecraft client or dedicated server.

## Build

- Java 21
- Fabric Loader
- Fabric API
- Minecraft 1.21.11

Use the GitHub Actions workflow to build the mod.
