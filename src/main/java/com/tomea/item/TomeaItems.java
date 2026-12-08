package com.tomea.item;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.level.storage.loot.providers.number.ints.BinomialDistributionGenerator;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

import java.util.function.Function;

public class TomeaItems {

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        // Create the item instance.
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    // Custom Food (Compostable)
    public static final FoodProperties TOMEA_APPLE_FOOD = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.3f)
            .alwaysEdible() // Makes it edible even in full hunger bar.
            .build();

    public static final Item TOMEA_APPLE = register(
            ModItemIds.TOMEA_APPLE,
            Item::new,
            new Item.Properties()
                    .food(TOMEA_APPLE_FOOD)
                    .compostable(ContextIntProviders.COMPOSTABLE_MEDIUM) // Change .COMPOSTABLE to how much range you want it in composter.
    );

    // Custom Item
    public static final Item TOMEA_COIN = register(
            ModItemIds.TOMEA_COIN,
            Item::new,
            new Item.Properties()
    );

    // Custom Bonemeal
    public static final Item TOMEA_BONE_MEAL = register(
            ModItemIds.TOMEA_BONE_MEAL,
            Item::new,
            new Item.Properties()
                    .compostable(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE)
    );

    public static void initialize() {
    }
}
