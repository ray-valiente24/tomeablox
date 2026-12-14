package com.tomea.fluid;

import com.tomea.TomeaBlox;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.material.Fluid;

public class ModFluidIds {
    public static final ResourceKey<Fluid> OIL_FLOWING = create("flowing_oil");
    public static final ResourceKey<Fluid> OIL_STILL = create("oil");

    public static ResourceKey<Fluid> create(String name) {
        // Create the fluid key.
        return ResourceKey.create(Registries.FLUID, TomeaBlox.id(name));
    }
}
