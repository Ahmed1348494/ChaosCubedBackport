# Chaos Cubed Backport

A community Fabric backport project targeting **Minecraft Java 1.21.11**.

## Current implementation

- Sulfur Block, Cinnabar Block, and Potent Sulfur block registrations.
- Polished Sulfur, Sulfur Bricks, Chiseled Sulfur.
- Polished Cinnabar, Cinnabar Bricks, Chiseled Cinnabar.
- English and Arabic block names.
- Basic block models, blockstates, and explosion-safe loot tables.
- Crafting recipes for compressing Sulfur Blocks into Potent Sulfur and converting Potent Sulfur back into Sulfur Blocks.

## Important status

This is an early work-in-progress. The current decorative blocks use temporary vanilla textures. The following major 26.2 features are **not implemented yet**:

- Sulfur Cube entity, AI, block absorption, archetypes, splitting, buckets, and dispenser interactions.
- Sulfur Caves biome and natural world generation.
- Sulfur Spikes and their growth/falling behavior.
- Potent Sulfur bubbles, gas, and geysers.
- Complete block families (stairs, slabs, and walls), custom sounds, music disc, and advancements.

The project should not be considered a complete backport or server-ready release until the build and in-game tests pass.

## Build

- Java 21
- Fabric Loader
- Fabric API
- Minecraft 1.21.11

Use the GitHub Actions workflow to build the mod.