package com.tomea.fluid;

import com.tomea.TomeaBlox;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

public class ModFluidTags {
    public static final TagKey<Fluid> OIL = TagKey.create(
            Registries.FLUID,
            TomeaBlox.id("oil")
    );
}