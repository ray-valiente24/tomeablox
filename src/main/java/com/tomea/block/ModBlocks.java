package com.tomea.block;

import com.tomea.TomeaBlox;

import com.tomea.fluid.ModFluids;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {

    // for Oil
    public static final Block OIL = Registry.register(
            BuiltInRegistries.BLOCK,
            ModBlockIds.OIL,
            new LiquidBlock(
                    ModFluids.OIL_STILL,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).setId(ModBlockIds.OIL)
            )
    );

    // for Workstation
    public static final Block COIN_CRATE = registerBlock(
            "coin_crate",
            CoinCrate::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BARREL)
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
