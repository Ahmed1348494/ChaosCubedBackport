package dev.ahmed1348494.chaoscubedbackport;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.world.World;

public final class SulfurCubeEntity extends SlimeEntity {
    public SulfurCubeEntity(EntityType<? extends SlimeEntity> type, World world) {
        super(type, world);
        this.setSize(2, true);
    }

    @Override
    public void tick() {
        super.tick();
    }
}
