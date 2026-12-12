package com.tomea.item;

import com.tomea.TomeaBlox;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.Map;

public class FiroArmorMaterial {

    // Base durability multiplier (Diamond = 33, Netherite = 37, Iron = 15)
    public static final int BASE_DURABILITY = 33;

    // Equipment asset key (points to assets/tomeablox/equipment/firo.json)
    public static final ResourceKey<EquipmentAsset> FIRO_ARMOR_MATERIAL_KEY = ResourceKey.create(
            EquipmentAssets.ROOT_ID,
            TomeaBlox.id("firo")
    );

    // Custom repair ingredient tag (data/tomeablox/tags/item/repairs_firo_armor.json)
    public static final TagKey<Item> REPAIRS_FIRO_ARMOR = TagKey.create(
            BuiltInRegistries.ITEM.key(),
            TomeaBlox.id("repairs_firo_armor")
    );

    // ArmorMaterial instance
    public static final ArmorMaterial INSTANCE = new ArmorMaterial(
            BASE_DURABILITY,
            Map.of(
                    ArmorType.HELMET, 3,
                    ArmorType.CHESTPLATE, 8,
                    ArmorType.LEGGINGS, 6,
                    ArmorType.BOOTS, 3
            ),
            22, // enchantment value
            SoundEvents.ARMOR_EQUIP_DIAMOND,
            2.0F, // toughness
            0.0F, // knockback resistance
            REPAIRS_FIRO_ARMOR,
            FIRO_ARMOR_MATERIAL_KEY
    );
}