package dev.ahmed1348494.chaoscubedbackport;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.world.World;

public final class SulfurCubeEntity extends SlimeEntity {
    public SulfurCubeEntity(EntityType<? extends SlimeEntity> type, World world) {
        super(type, world);
        this.setSize(2, true);
    }

    /**
     * Sulfur Cubes are adapted to the hot environments around sulfur deposits.
     * They cannot be damaged by fire or lava.
     */
    @Override
    public boolean isFireImmune() {
        return true;
    }
}
