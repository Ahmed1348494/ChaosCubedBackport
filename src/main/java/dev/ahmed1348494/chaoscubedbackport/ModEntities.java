package dev.ahmed1348494.chaoscubedbackport;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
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
    public static final EntityType<SulfurCubeEntity> SULFUR_CUBE = Registry.register(
            Registries.ENTITY_TYPE,
            Identifier.of(ChaosCubedBackport.MOD_ID, "sulfur_cube"),
            EntityType.Builder.create(SulfurCubeEntity::new, SpawnGroup.MONSTER)
                    .dimensions(1.04F, 1.04F)
                    .maxTrackingRange(8)
                    .build(RegistryKey.of(RegistryKeys.ENTITY_TYPE,
                            Identifier.of(ChaosCubedBackport.MOD_ID, "sulfur_cube")))
    );

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(
                SULFUR_CUBE,
                MobEntity.createMobAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 24.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.22)
                        .add(EntityAttributes.ATTACK_DAMAGE, 4.0)
                        .add(EntityAttributes.KNOCKBACK_RESISTANCE, 0.15)
                        .add(EntityAttributes.FOLLOW_RANGE, 24.0)
        );

        // Natural appearance in Overworld biomes; spawn egg remains available too.
        BiomeModifications.addSpawn(
                BiomeSelectors.foundInOverworld(),
                SpawnGroup.MONSTER,
                SULFUR_CUBE,
                10,
                1,
                2
        );

        ChaosCubedBackport.LOGGER.info("Registering Chaos Cubed entities");
    }

    private ModEntities() {}
}
