package com.tomea;

import com.tomea.block.ModBlocks;
import com.tomea.block.TomeaHeadBlock;
import com.tomea.item.TomeaCombatItems;
import com.tomea.item.TomeaItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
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
                    })

                    .build()
    );

    public static void initialize() {
        TomeaBlox.LOGGER.info("Registering Creative Tabs for " + TomeaBlox.MOD_ID);
    }
}