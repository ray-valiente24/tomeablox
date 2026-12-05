package com.tomea.block;

import com.tomea.TomeaBlox;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class TomeaHeadBlock extends Block{

    public static final Block TOMEA_HEAD_BLOCK = register(
            BlockItemId.create(TomeaBlox.id("tomea_head_block"), TomeaBlox.id("tomea_head_block")),
            TomeaHeadBlock::new,
            BlockBehaviour.Properties.of().sound(SoundType.STONE)
    );

    public TomeaHeadBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    private static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        // Create the block instance
        Block block = Registry.register(BuiltInRegistries.BLOCK, id.block(), blockFactory.apply(properties.setId(id.block())));

        BlockItem blockItem = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));
        Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);

        return block;
    }
    public static void initialize() {

    }
}
