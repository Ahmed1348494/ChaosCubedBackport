package dev.ahmed1348494.chaoscubedbackport;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item SULFUR_CUBE_SPAWN_EGG = Registry.register(
            Registries.ITEM,
            Identifier.of(ChaosCubedBackport.MOD_ID, "sulfur_cube_spawn_egg"),
            new SpawnEggItem(new Item.Settings().spawnEgg(ModEntities.SULFUR_CUBE))
    );

    private ModItems() {}

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(entries ->
                entries.add(SULFUR_CUBE_SPAWN_EGG)
        );
        ChaosCubedBackport.LOGGER.info("Registered Chaos Cubed spawn eggs.");
    }
}
