# Chaos Cubed Backport

A community Fabric backport project targeting **Minecraft Java 1.21.11**.

## Current implementation

- Sulfur Block, Cinnabar Block, Potent Sulfur, and Sulfur Spike block registrations.
- Sulfur Spike uses Minecraft's pointed-dripstone block behavior (placement, shape states, and falling support); its current cube texture is a temporary placeholder.
- Polished Sulfur, Sulfur Bricks, Chiseled Sulfur.
- Polished Cinnabar, Cinnabar Bricks, Chiseled Cinnabar.
- Stairs, slabs, and walls for polished and brick Sulfur/Cinnabar variants.
- English and Arabic block names.
- Basic block models, blockstates, and loot tables.
- Experimental server-side Potent Sulfur effects: bubble particles, nausea gas that spreads across connected surface water up to three blocks from the source, and geyser-style upward impulses when water is above it and magma/lava is below.
- Crafting recipes for Polished Sulfur, Sulfur Bricks, Potent Sulfur (from 9 Sulfur Blocks), Polished Cinnabar, Cinnabar Bricks, and stonecutter recipes for both Chiseled blocks.

## Chaos Menu

- Open the client menu with **Right Shift**.
- The Flight button sends the vanilla `/gamemode creative` command in a singleplayer world. Cheats/commands must be enabled; this is not a separate flight ability.
- Training mode is a placeholder for a future update. No automatic player-targeting combat feature is included.
- The menu and its labels are available in Arabic and English.

## Important status

This is an early work-in-progress, not a complete 26.2 backport. The current decorative blocks use temporary vanilla textures and still need in-game verification.

The Potent Sulfur behavior is still an approximation and needs in-game testing. Connected-water gas spread and water-style geyser particles are implemented, but eruption timing, sounds, sculk game events, and exact vanilla behavior are not complete.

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
