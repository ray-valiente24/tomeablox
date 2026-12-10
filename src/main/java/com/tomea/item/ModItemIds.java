package com.tomea.item;

import com.tomea.TomeaBlox;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {

    public static final ResourceKey<Item> TOMEA_COIN = create("tomea_coin");

    public static final ResourceKey<Item> TOMEA_APPLE = create("tomea_apple");

    public static final ResourceKey<Item> TOMEA_BONE_MEAL = create("tomea_bone_meal");

    public static final ResourceKey<Item> FIRO_SWORD = create("firo_sword");

    public static ResourceKey<Item> create(String name) {
        // Create the item key.
        return ResourceKey.create(Registries.ITEM, TomeaBlox.id(name));
    }
}