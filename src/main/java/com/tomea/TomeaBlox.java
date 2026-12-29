package com.tomea;

import com.tomea.block.ModBlocks;
import com.tomea.block.TomeaHeadBlock;
import com.tomea.block.entity.ModBlockEntities;
import com.tomea.command.TomeabloxCommands;
import com.tomea.effects.TomeaEffects;
import com.tomea.entity.ModEntityTypes;
import com.tomea.fluid.ModFluids;
import com.tomea.item.TomeaCombatItems;
import com.tomea.item.TomeaItems;
import com.tomea.sound.ModSounds;
import com.tomea.villager.ModVillagers;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// TODO: Add the custom dimension. Don't forget to bump it to 0.7.0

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
		// For oil loot in buried treasures.
		LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
			// Only modify built-in vanilla loot tables (not custom datapack overrides)
			if (source.isBuiltin() && (
					key.equals(BuiltInLootTables.BURIED_TREASURE) ||
							key.equals(BuiltInLootTables.SHIPWRECK_TREASURE) ||
							key.equals(BuiltInLootTables.SIMPLE_DUNGEON) ||
							key.equals(BuiltInLootTables.DESERT_PYRAMID)
			)) {
				LootPool.Builder poolBuilder = LootPool.lootPool()
						.setRolls(ContextIntProviders.exactly(1)) // Guaranteed 1 roll = 100% chance!
						.add(LootItem.lootTableItem(TomeaItems.OIL_BUCKET));

				tableBuilder.withPool(poolBuilder);
			}
		});

		ModItemGroups.initialize();
		TomeaEffects.initialize();
		TomeaCombatItems.initialize();
		ModFluids.initialize();
		ModBlocks.initialize();
		ModEntityTypes.initialize();
		ModSounds.initialize();
		ModBlockEntities.initialize();
		ModVillagers.initialize();

		// Register custom commands
		CommandRegistrationCallback.EVENT.register(TomeabloxCommands::register);

		LOGGER.info("Hello TomeaBlox");

		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			ServerPlayer player = handler.getPlayer();
			player.sendSystemMessage(
					Component.literal("Welcome to TomeaBlox, " + player.getName().getString() + "!")
							.withStyle(ChatFormatting.GOLD)
			);
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
