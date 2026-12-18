package com.tomea.block.entity;

import com.tomea.TomeaBlox;
import com.tomea.block.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {
    public static final BlockEntityType<CoinCrateBlockEntity> COIN_CRATE = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(TomeaBlox.MOD_ID, "coin_crate"),
            FabricBlockEntityTypeBuilder.create(CoinCrateBlockEntity::new, ModBlocks.COIN_CRATE).build()
    );

    public static void initialize() {
        TomeaBlox.LOGGER.info("Registering Block Entities for " + TomeaBlox.MOD_ID);
    }
}
