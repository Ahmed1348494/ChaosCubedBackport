package dev.ahmed1348494.chaoscubedbackport;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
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
        ChaosCubedBackport.LOGGER.info("Registering Chaos Cubed entities");
    }

    private ModEntities() {}
}
