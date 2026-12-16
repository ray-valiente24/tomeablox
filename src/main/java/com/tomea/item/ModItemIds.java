package com.tomea.item;

import com.tomea.TomeaBlox;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {

    public static final ResourceKey<Item> TOMEA_COIN = create("tomea_coin");

    public static final ResourceKey<Item> TOMEA_APPLE = create("tomea_apple");

    public static final ResourceKey<Item> TOMEA_BONE_MEAL = create("tomea_bone_meal");

    public static final ResourceKey<Item> FIRO_SWORD = create("firo_sword");
    public static final ResourceKey<Item> FIRO_AXE = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath("tomeablox", "firo_axe")
    );
    public static final ResourceKey<Item> FIRO_PICKAXE = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath("tomeablox", "firo_pickaxe")
    );
    public static final ResourceKey<Item> FIRO_SHOVEL = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath("tomeablox", "firo_shovel")
    );
    public static final ResourceKey<Item> FIRO_HOE = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath("tomeablox", "firo_hoe")
    );
    public static final ResourceKey<Item> FIRO_SPEAR = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath("tomeablox", "firo_spear")
    );

    public static final ResourceKey<Item> FIRO_HELMET = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath("tomeablox", "firo_helmet")
    );
    public static final ResourceKey<Item> FIRO_CHESTPLATE = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath("tomeablox", "firo_chestplate")
    );
    public static final ResourceKey<Item> FIRO_LEGGINGS = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath("tomeablox", "firo_leggings")
    );
    public static final ResourceKey<Item> FIRO_BOOTS = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath("tomeablox", "firo_boots")
    );

    public static final ResourceKey<Item> OIL_BUCKET = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath("tomeablox", "oil_bucket")
    );

    public static final ResourceKey<Item> TOMEA_GOLEM_SPAWN_EGG = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath("tomeablox", "tomea_golem_spawn_egg")
    );


    public static ResourceKey<Item> create(String name) {
        // Create the item key.
        return ResourceKey.create(Registries.ITEM, TomeaBlox.id(name));
    }
}