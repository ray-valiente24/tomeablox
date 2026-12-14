package com.tomea.fluid;

import com.tomea.TomeaBlox;
import com.tomea.fluid.custom.OilFluid;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.FlowingFluid;

public class ModFluids {
    public static final FlowingFluid OIL_FLOWING = Registry.register(
            BuiltInRegistries.FLUID,
            ModFluidIds.OIL_FLOWING,
            new OilFluid.Flowing()
    );

    public static final FlowingFluid OIL_STILL = Registry.register(
            BuiltInRegistries.FLUID,
            ModFluidIds.OIL_STILL,
            new OilFluid.Source()
    );

    public static void initialize() {
        TomeaBlox.LOGGER.info("Registering Fluids for " + TomeaBlox.MOD_ID);
    }
}
