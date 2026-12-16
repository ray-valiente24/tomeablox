package com.tomea.item;

import com.tomea.TomeaBlox;
import com.tomea.effects.TomeaEffects;
import com.tomea.entity.ModEntityTypes;
import com.tomea.fluid.ModFluids;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.crafting.Ingredient;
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
    public static final Consumable TOMEA_APPLE_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    new MobEffectInstance(TomeaEffects.RICHNESS, 20 * 20, 0), 1.0f))
            .build();
    public static final Item TOMEA_APPLE = register(
            ModItemIds.TOMEA_APPLE,
            Item::new,
            new Item.Properties()
                    .food(TOMEA_APPLE_FOOD)
                    .component(DataComponents.CONSUMABLE, TOMEA_APPLE_CONSUMABLE)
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

    // Custom Potion with Custom Effect
    // Richness I (12.5 seconds)
    public static final Holder<Potion> RICHNESS_POTION = Registry.registerForHolder(
            BuiltInRegistries.POTION,
            TomeaBlox.id("richness"),
            new Potion("richness",
                    new MobEffectInstance(TomeaEffects.RICHNESS, 250, 0)
            )
    );
    // Richness II (6 seconds & amplifier = 1)
    public static final Holder<Potion> STRONG_RICHNESS_POTION = Registry.registerForHolder(
            BuiltInRegistries.POTION,
            TomeaBlox.id("strong_richness"),
            new Potion("richness",
                    new MobEffectInstance(TomeaEffects.RICHNESS, 120, 1)
            )
    );

    // Oil
    public static final Item OIL_BUCKET = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.OIL_BUCKET,
            new BucketItem(
                    ModFluids.OIL_STILL,
                    new Item.Properties()
                            .setId(ModItemIds.OIL_BUCKET)
                            .craftRemainder(Items.BUCKET)
                            .stacksTo(1)
            )
    );

    // Tomea Golem Spawn Egg
    public static final Item TOMEA_GOLEM_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.TOMEA_GOLEM_SPAWN_EGG,
            new SpawnEggItem(new Item.Properties()
                    .setId(ModItemIds.TOMEA_GOLEM_SPAWN_EGG)
                    .spawnEgg(ModEntityTypes.TOMEA_GOLEM)
            )
    );

    public static void initialize() {
        // If you are looking for ingredients of the potions look into ./src/main/resources/data/tomeablox/recipe
    }
}
