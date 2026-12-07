package com.tomea.block;

import com.tomea.TomeaBlox;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {
    public static final Block TOMEA_HEAD_BLOCK = registerBlock(
            "tomea_head_block",
            TomeaHeadBlock::new,
            BlockBehaviour.Properties.of()
                    .strength(2.5f)
                    .sound(SoundType.STONE)
                    .strength(2.0f)
    );

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, TomeaBlox.id(name));
        Block block = factory.apply(properties.setId(blockKey));

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, TomeaBlox.id(name));
        Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix()));

        return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
    }

    public static void initialize() {
        TomeaBlox.LOGGER.info("Registering Blocks for " + TomeaBlox.MOD_ID);
    }
}
