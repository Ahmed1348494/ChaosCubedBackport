package dev.ahmed1348494.chaoscubedbackport;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.PointedDripstoneBlock;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.WallBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModBlocks {
    public static final Block SULFUR_BLOCK = registerBlock("sulfur_block");
    public static final Block CINNABAR_BLOCK = registerBlock("cinnabar_block");
    public static final Block POTENT_SULFUR_BLOCK = register("potent_sulfur_block",
            new PotentSulfurBlock(settings("potent_sulfur_block")));
    public static final Block SULFUR_SPIKE = register("sulfur_spike",
            new PointedDripstoneBlock(settings("sulfur_spike")));

    public static final Block POLISHED_SULFUR = registerBlock("polished_sulfur");
    public static final Block SULFUR_BRICKS = registerBlock("sulfur_bricks");
    public static final Block CHISELED_SULFUR = registerBlock("chiseled_sulfur");
    public static final Block POLISHED_CINNABAR = registerBlock("polished_cinnabar");
    public static final Block CINNABAR_BRICKS = registerBlock("cinnabar_bricks");
    public static final Block CHISELED_CINNABAR = registerBlock("chiseled_cinnabar");

    public static final Block POLISHED_SULFUR_STAIRS = registerStairs("polished_sulfur_stairs", POLISHED_SULFUR);
    public static final Block POLISHED_SULFUR_SLAB = registerSlab("polished_sulfur_slab");
    public static final Block POLISHED_SULFUR_WALL = registerWall("polished_sulfur_wall");
    public static final Block SULFUR_BRICK_STAIRS = registerStairs("sulfur_brick_stairs", SULFUR_BRICKS);
    public static final Block SULFUR_BRICK_SLAB = registerSlab("sulfur_brick_slab");
    public static final Block SULFUR_BRICK_WALL = registerWall("sulfur_brick_wall");

    public static final Block POLISHED_CINNABAR_STAIRS = registerStairs("polished_cinnabar_stairs", POLISHED_CINNABAR);
    public static final Block POLISHED_CINNABAR_SLAB = registerSlab("polished_cinnabar_slab");
    public static final Block POLISHED_CINNABAR_WALL = registerWall("polished_cinnabar_wall");
    public static final Block CINNABAR_BRICK_STAIRS = registerStairs("cinnabar_brick_stairs", CINNABAR_BRICKS);
    public static final Block CINNABAR_BRICK_SLAB = registerSlab("cinnabar_brick_slab");
    public static final Block CINNABAR_BRICK_WALL = registerWall("cinnabar_brick_wall");

    private ModBlocks() {}

    private static AbstractBlock.Settings settings(String name) {
        Identifier id = Identifier.of(ChaosCubedBackport.MOD_ID, name);
        RegistryKey<Block> key = RegistryKey.of(RegistryKeys.BLOCK, id);
        return AbstractBlock.Settings.copy(Blocks.STONE)
                .strength(3.0f, 6.0f)
                .registryKey(key);
    }

    private static Block registerBlock(String name) {
        return register(name, new Block(settings(name)));
    }

    private static Block registerStairs(String name, Block base) {
        return register(name, new StairsBlock(base.getDefaultState(), settings(name)));
    }

    private static Block registerSlab(String name) {
        return register(name, new SlabBlock(settings(name)));
    }

    private static Block registerWall(String name) {
        return register(name, new WallBlock(settings(name)));
    }

    private static Block register(String name, Block block) {
        Identifier id = Identifier.of(ChaosCubedBackport.MOD_ID, name);
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, id);
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, id);

        Registry.register(Registries.BLOCK, blockKey, block);
        Item.Settings itemSettings = new Item.Settings()
                .useBlockPrefixedTranslationKey()
                .registryKey(itemKey);
        Registry.register(Registries.ITEM, itemKey, new BlockItem(block, itemSettings));
        return block;
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(SULFUR_BLOCK);
            entries.add(CINNABAR_BLOCK);
            entries.add(POTENT_SULFUR_BLOCK);
            entries.add(SULFUR_SPIKE);
            entries.add(POLISHED_SULFUR);
            entries.add(SULFUR_BRICKS);
            entries.add(CHISELED_SULFUR);
            entries.add(POLISHED_CINNABAR);
            entries.add(CINNABAR_BRICKS);
            entries.add(CHISELED_CINNABAR);
            entries.add(POLISHED_SULFUR_STAIRS);
            entries.add(POLISHED_SULFUR_SLAB);
            entries.add(POLISHED_SULFUR_WALL);
            entries.add(SULFUR_BRICK_STAIRS);
            entries.add(SULFUR_BRICK_SLAB);
            entries.add(SULFUR_BRICK_WALL);
            entries.add(POLISHED_CINNABAR_STAIRS);
            entries.add(POLISHED_CINNABAR_SLAB);
            entries.add(POLISHED_CINNABAR_WALL);
            entries.add(CINNABAR_BRICK_STAIRS);
            entries.add(CINNABAR_BRICK_SLAB);
            entries.add(CINNABAR_BRICK_WALL);
        });
        ChaosCubedBackport.LOGGER.info("Registered Chaos Cubed block sets.");
    }
}
