package com.tomea.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class TomeaItems {

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        // Create the item instance.
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static final FoodProperties TOMEA_APPLE_FOOD = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.3f)
            .alwaysEdible()
            .build();

    public static final Item TOMEA_APPLE = register(
            ModItemIds.TOMEA_APPLE,
            Item::new,
            new Item.Properties().food(TOMEA_APPLE_FOOD)
    );


    public static final Item TOMEA_COIN = register(
            ModItemIds.TOMEA_COIN,
            Item::new,
            new Item.Properties()
    );

    public static void initialize() {
    }
}
