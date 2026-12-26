package dev.ahmed1348494.chaoscubedbackport;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item SULFUR_POWDER = register("sulfur_powder");
    public static final Item CINNABAR_SHARD = register("cinnabar_shard");
    public static final Item SULFUR_CUBE_SPAWN_EGG = registerSpawnEgg(
            "sulfur_cube_spawn_egg", ModEntities.SULFUR_CUBE);

    private ModItems() {}

    private static Item register(String name) {
        Identifier id = Identifier.of(ChaosCubedBackport.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        return Registry.register(Registries.ITEM, key,
                new Item(new Item.Settings().registryKey(key)));
    }

    private static Item registerSpawnEgg(String name, net.minecraft.entity.EntityType<?> entityType) {
        Identifier id = Identifier.of(ChaosCubedBackport.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        Item.Settings settings = new Item.Settings()
                .spawnEgg(entityType)
                .registryKey(key);
        return Registry.register(Registries.ITEM, key, new SpawnEggItem(settings));
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(SULFUR_POWDER);
            entries.add(CINNABAR_SHARD);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(entries ->
                entries.add(SULFUR_CUBE_SPAWN_EGG)
        );
        ChaosCubedBackport.LOGGER.info("Registered Chaos Cubed materials and spawn eggs.");
    }
}
