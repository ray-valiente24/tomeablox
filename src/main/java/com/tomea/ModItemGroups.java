package com.tomea;

import com.tomea.block.ModBlocks;
import com.tomea.block.TomeaHeadBlock;
import com.tomea.block.entity.CoinCrateBlockEntity;
import com.tomea.item.TomeaCombatItems;
import com.tomea.item.TomeaItems;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;

public class ModItemGroups {
    public static final CreativeModeTab TOMEAS_WINE_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            TomeaBlox.id("tomeablox_tab"),
            FabricCreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.tomeablox.tomeablox_tab"))
                    .icon(() -> new ItemStack(TomeaHeadBlock.TOMEA_HEAD_BLOCK))
                    .displayItems((context, entries) -> {

                        // Blocks
                        entries.accept(TomeaHeadBlock.TOMEA_HEAD_BLOCK);
                        entries.accept(TomeaItems.TOMEA_COIN);
                        entries.accept(TomeaItems.OIL_BUCKET);
                        entries.accept(ModBlocks.COIN_CRATE);
                        entries.accept(ModBlocks.TOMEA_LOG);
                        entries.accept(ModBlocks.STRIPPED_TOMEA_LOG);
                        entries.accept(ModBlocks.TOMEA_WOOD);
                        entries.accept(ModBlocks.STRIPPED_TOMEA_WOOD);
                        entries.accept(ModBlocks.TOMEA_PLANKS);
                        entries.accept(ModBlocks.TOMEA_LEAVES);
                        entries.accept(ModBlocks.TOMEA_SAPLING); // the sapling

                        // Culinary
                        entries.accept(TomeaItems.TOMEA_APPLE);
                        entries.accept(TomeaItems.TOMEA_BONE_MEAL);

                        // Potions
                        entries.accept(PotionContents.createItemStack(Items.POTION, TomeaItems.RICHNESS_POTION));
                        entries.accept(PotionContents.createItemStack(Items.POTION, TomeaItems.STRONG_RICHNESS_POTION));

                        // Combat
                        entries.accept(TomeaCombatItems.FIRO_SWORD);
                        entries.accept(TomeaCombatItems.FIRO_AXE);
                        entries.accept(TomeaCombatItems.FIRO_PICKAXE);
                        entries.accept(TomeaCombatItems.FIRO_SHOVEL);
                        entries.accept(TomeaCombatItems.FIRO_HOE);
                        entries.accept(TomeaCombatItems.FIRO_SPEAR);
                        entries.accept(TomeaCombatItems.FIRO_HELMET);
                        entries.accept(TomeaCombatItems.FIRO_CHESTPLATE);
                        entries.accept(TomeaCombatItems.FIRO_LEGGINGS);
                        entries.accept(TomeaCombatItems.FIRO_BOOTS);

                        // Eggs
                        entries.accept(TomeaItems.TOMEA_GOLEM_SPAWN_EGG);
                    })

                    .build()
    );

    public static void initialize() {

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.insertAfter(Items.NETHERITE_SWORD, TomeaCombatItems.FIRO_SWORD);
            entries.insertAfter(Items.NETHERITE_AXE, TomeaCombatItems.FIRO_AXE);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.insertAfter(Items.NETHERITE_SHOVEL, TomeaCombatItems.FIRO_SHOVEL);
            entries.insertAfter(Items.NETHERITE_PICKAXE, TomeaCombatItems.FIRO_PICKAXE);
            entries.insertAfter(Items.NETHERITE_AXE, TomeaCombatItems.FIRO_AXE);
            entries.insertAfter(Items.NETHERITE_HOE, TomeaCombatItems.FIRO_HOE);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.insertAfter(Items.NETHERITE_SWORD, TomeaCombatItems.FIRO_SWORD);
            entries.insertAfter(Items.NETHERITE_SPEAR, TomeaCombatItems.FIRO_SPEAR);
            entries.insertAfter(Items.NETHERITE_AXE, TomeaCombatItems.FIRO_AXE);
            entries.insertAfter(Items.NETHERITE_BOOTS,
                    TomeaCombatItems.FIRO_HELMET,
                    TomeaCombatItems.FIRO_CHESTPLATE,
                    TomeaCombatItems.FIRO_LEGGINGS,
                    TomeaCombatItems.FIRO_BOOTS
            );
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
            entries.insertAfter(Items.IRON_GOLEM_SPAWN_EGG, TomeaItems.TOMEA_GOLEM_SPAWN_EGG);
        });

        TomeaBlox.LOGGER.info("Registering Creative Tabs for " + TomeaBlox.MOD_ID);
    }
}