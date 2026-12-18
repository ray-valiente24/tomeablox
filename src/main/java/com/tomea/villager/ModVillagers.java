package com.tomea.villager;

import com.google.common.collect.ImmutableSet;
import com.tomea.TomeaBlox;
import com.tomea.block.ModBlocks;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.item.trading.TradeSet;

public class ModVillagers {
    public static final ResourceKey<PoiType> COIN_CRATE_POI_KEY = ResourceKey.create(
            Registries.POINT_OF_INTEREST_TYPE,
            Identifier.fromNamespaceAndPath(TomeaBlox.MOD_ID, "coin_crate_poi")
    );

    public static final PoiType COIN_CRATE_POI = PoiTypes.register(
            BuiltInRegistries.POINT_OF_INTEREST_TYPE,
            COIN_CRATE_POI_KEY,
            ImmutableSet.copyOf(ModBlocks.COIN_CRATE.getStateDefinition().getPossibleStates()),
            1,
            1
    );

    public static final VillagerProfession TOMEA_MERCHANT = Registry.register(
            BuiltInRegistries.VILLAGER_PROFESSION,
            Identifier.fromNamespaceAndPath(TomeaBlox.MOD_ID, "tomea_merchant"),
            new VillagerProfession(
                    Component.translatable("entity.minecraft.villager.tomeablox.tomea_merchant"),
                    holder -> holder.is(COIN_CRATE_POI_KEY),
                    holder -> holder.is(COIN_CRATE_POI_KEY),
                    ImmutableSet.of(),
                    ImmutableSet.of(),
                    SoundEvents.VILLAGER_WORK_FISHERMAN,
                    createMerchantTradeSets()
            )
    );

    private static Int2ObjectMap<ResourceKey<TradeSet>> createMerchantTradeSets() {
        Int2ObjectMap<ResourceKey<TradeSet>> map = new Int2ObjectOpenHashMap<>();
        map.put(1, ResourceKey.create(Registries.TRADE_SET, Identifier.fromNamespaceAndPath(TomeaBlox.MOD_ID, "tomea_merchant/level_1")));
        map.put(2, ResourceKey.create(Registries.TRADE_SET, Identifier.fromNamespaceAndPath(TomeaBlox.MOD_ID, "tomea_merchant/level_2")));
        return map;
    }

    public static void initialize() {
        TomeaBlox.LOGGER.info("Registering Villagers for " + TomeaBlox.MOD_ID);
    }
}
