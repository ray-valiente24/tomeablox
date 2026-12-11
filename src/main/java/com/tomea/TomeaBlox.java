package com.tomea;

import com.tomea.block.TomeaHeadBlock;
import com.tomea.effects.TomeaEffects;
import com.tomea.item.TomeaCombatItems;
import com.tomea.item.TomeaItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TomeaBlox implements ModInitializer {
	public static final String MOD_ID = "tomeablox";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		TomeaHeadBlock.initialize();
		TomeaItems.initialize();
		ModItemGroups.initialize();
		TomeaEffects.initialize();
		TomeaCombatItems.initialize();

		LOGGER.info("Hello TomeaBlox");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
