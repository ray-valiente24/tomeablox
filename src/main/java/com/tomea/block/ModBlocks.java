package com.tomea.block;

import com.tomea.TomeaBlox;

import com.tomea.fluid.ModFluids;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.Feature;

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

    // for Wood type
    public static final Block TOMEA_LOG = registerBlock(
            "tomea_log",
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
    );
    public static final Block STRIPPED_TOMEA_LOG = registerBlock(
            "stripped_tomea_log",
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)
    );
    public static final Block TOMEA_WOOD = registerBlock(
            "tomea_wood",
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)
    );
    public static final Block STRIPPED_TOMEA_WOOD = registerBlock(
            "stripped_tomea_wood",
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)
    );
    public static final Block TOMEA_PLANKS = registerBlock(
            "tomea_planks",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
    );
    public static final Block TOMEA_LEAVES = registerBlock(
            "tomea_leaves",
            properties -> new UntintedParticleLeavesBlock(
                    0.01f,
                    ParticleTypes.PALE_OAK_LEAVES,
                    AmbientLeavesBlockSoundPlayer.noAmbientSound(),
                    properties
            ),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
    );
    // Sapling
    public static final ResourceKey<Feature> TOMEA_TREE_KEY = ResourceKey.create(
            Registries.FEATURE,
            TomeaBlox.id("tomea_tree")
    );
    public static final TreeGrower TOMEA_TREE_GROWER = new TreeGrower(
            "tomea",
            WeightedList.of(TOMEA_TREE_KEY),
            WeightedList.of(),
            WeightedList.of(),
            null
    );
    public static final Block TOMEA_SAPLING = registerBlock(
            "tomea_sapling",
            properties -> new SaplingBlock(TOMEA_TREE_GROWER, properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)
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
