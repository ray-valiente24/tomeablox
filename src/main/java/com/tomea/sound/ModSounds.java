package com.tomea.sound;

import com.tomea.TomeaBlox;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent TOMEA_GOLEM_ATTACK = register("entity.tomea_golem.attack");

    private static SoundEvent register(String name) {
        Identifier id = TomeaBlox.id(name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void initialize() {
        TomeaBlox.LOGGER.info("Registering Sounds for " + TomeaBlox.MOD_ID);
    }
}
