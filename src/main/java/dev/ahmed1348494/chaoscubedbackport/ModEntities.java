package dev.ahmed1348494.chaoscubedbackport;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModEntities {
    public static final RegistryKey<EntityType<?>> SULFUR_CUBE_KEY =
            RegistryKey.of(RegistryKeys.ENTITY_TYPE,
                    Identifier.of(ChaosCubedBackport.MOD_ID, "sulfur_cube"));

    public static final EntityType<SulfurCubeEntity> SULFUR_CUBE = Registry.register(
            Registries.ENTITY_TYPE,
            SULFUR_CUBE_KEY,
            EntityType.Builder.create(SulfurCubeEntity::new, SpawnGroup.MONSTER)
                    .dimensions(1.4f, 1.4f)
                    .trackingTickInterval(3)
                    .build(SULFUR_CUBE_KEY)
    );

    private ModEntities() {}

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(
                SULFUR_CUBE,
                MobEntity.createMobAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 24.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.22)
                        .add(EntityAttributes.ATTACK_DAMAGE, 4.0)
        );
        ChaosCubedBackport.LOGGER.info("Registered the Sulfur Cube prototype.");
    }
}
