package dev.ahmed1348494.chaoscubedbackport;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModBlocks {
    public static final Block SULFUR_BLOCK = registerBlock("sulfur_block");
    public static final Block CINNABAR_BLOCK = registerBlock("cinnabar_block");
    public static final Block POTENT_SULFUR_BLOCK = registerBlock("potent_sulfur_block");

    private ModBlocks() {}

    private static Block registerBlock(String name) {
        Identifier id = Identifier.of(ChaosCubedBackport.MOD_ID, name);
        Block block = new Block(AbstractBlock.Settings.copy(Blocks.STONE).strength(3.0f, 6.0f));
        Registry.register(Registries.BLOCK, id, block);
        Registry.register(Registries.ITEM, id, new BlockItem(block, new Item.Settings()));
        return block;
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(SULFUR_BLOCK);
            entries.add(CINNABAR_BLOCK);
            entries.add(POTENT_SULFUR_BLOCK);
        });
        ChaosCubedBackport.LOGGER.info("Registered initial Chaos Cubed blocks.");
    }
}
