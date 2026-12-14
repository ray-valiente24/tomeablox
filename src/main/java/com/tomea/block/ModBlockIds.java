package com.tomea.block;

import com.tomea.TomeaBlox;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

public class ModBlockIds {
    public static final ResourceKey<Block> OIL = create("oil");

    public static ResourceKey<Block> create(String name) {
        return ResourceKey.create(Registries.BLOCK, TomeaBlox.id(name));
    }
}
