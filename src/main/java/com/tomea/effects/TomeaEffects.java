package com.tomea.effects;

import com.tomea.TomeaBlox;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

public class TomeaEffects {

    public static final Holder<MobEffect> RICHNESS =
            Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, TomeaBlox.id("richness"), new RichnessEffect());

    public static void initialize() {
    }
}
