package dev.ahmed1348494.chaoscubedbackport;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.world.World;

/**
 * First playable Sulfur Cube prototype.
 *
 * This currently reuses vanilla slime movement, jumping and target selection.
 * Custom absorption, splitting and sulfur-cave behaviors are intentionally
 * left for later iterations.
 */
public final class SulfurCubeEntity extends SlimeEntity {
    public SulfurCubeEntity(EntityType<? extends SlimeEntity> type, World world) {
        super(type, world);
        this.setSize(2, true);
    }
}
