package com.tomea.mixin;

import com.mojang.datafixers.util.Pair;
import com.tomea.TomeaBlox;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

@Mixin(MultiNoiseBiomeSourceParameterList.Preset.class)
public class OverworldBiomeMixin {

    @Inject(method = "generateOverworldBiomes", at = @At("RETURN"), cancellable = true)
    private static <T> void tomeablox$addOverworldBiomes(Function<ResourceKey<Biome>, T> function, CallbackInfoReturnable<Climate.ParameterList<T>> cir) {
        ResourceKey<Biome> tomeaForest = ResourceKey.create(Registries.BIOME, TomeaBlox.id("tomea_forest"));
        T biomeEntry = function.apply(tomeaForest);
        if (biomeEntry == null) return;

        List<Pair<Climate.ParameterPoint, T>> entries = new ArrayList<>(cir.getReturnValue().values());
        // Places Tomea Forest in temperate, medium-humidity continental regions
        entries.add(Pair.of(
                Climate.parameters(
                        Climate.Parameter.span(-0.15f, 0.2f),  // temperature
                        Climate.Parameter.span(0.1f, 0.3f),    // humidity
                        Climate.Parameter.span(0.03f, 0.3f),   // continentalness
                        Climate.Parameter.span(-0.375f, 0.05f),// erosion
                        Climate.Parameter.point(0.0f),         // depth (surface)
                        Climate.Parameter.span(-0.4f, 0.4f),   // weirdness
                        0.0f                                   // offset
                ),
                biomeEntry
        ));
        cir.setReturnValue(new Climate.ParameterList<>(entries));
    }
}
