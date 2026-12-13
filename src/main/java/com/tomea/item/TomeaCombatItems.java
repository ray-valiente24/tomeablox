package com.tomea.item;

import com.tomea.TomeaBlox;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorType;

public class TomeaCombatItems {


    /*
    *  Don't Forget the JSONs in
    *  .\src\main\resources\data\minecraft\tags\item
    */

    // Custom Sword
    public static final ToolMaterial FIRO_SWORD_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL, // or your own TagKey<Block>
            512, // durability
            5.0F, // speed
            496.0F, // attack damage bonus (1.0 base + 496.0 + 3.0 sword = 500.0 total damage)
            22, // enchantment value
            ItemTags.DIAMOND_TOOL_MATERIALS // or your own TagKey<Item> for anvil repairs
    );
    public static final Item FIRO_SWORD = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.FIRO_SWORD,
            new Item(new Item.Properties()
                    .setId(ModItemIds.FIRO_SWORD) // <-- and changed here
                    .sword(FIRO_SWORD_MATERIAL, 3.0F, -2.4F)
            )
    );

    // Custom Axe
    public static final ToolMaterial FIRO_AXE_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            512,   // durability
            8.0F,  // mining speed (Diamond is 8.0F, Iron is 6.0F)
            3.0F,  // attack damage bonus (1.0 base + 3.0 material + 5.0 axe = 9.0 total attack damage, matching Diamond Axe)
            22,    // enchantment value
            ItemTags.DIAMOND_TOOL_MATERIALS
    );
    public static final Item FIRO_AXE = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.FIRO_AXE,
            new Item(new Item.Properties()
                    .setId(ModItemIds.FIRO_AXE)
                    .axe(FIRO_AXE_MATERIAL, 5.0F, -3.0F)
            )
    );

    // Custom Pickaxe
    public static final ToolMaterial FIRO_PICKAXE_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, // allows mining Obsidian & Ancient Debris (use INCORRECT_FOR_DIAMOND_TOOL for Diamond tier)
            1561,  // durability (1561 = Diamond, 512 = your Axe)
            9.0F,  // mining speed (8.0F = Diamond, 9.0F = Netherite)
            1.0F,  // attack damage bonus (1.0 base + 1.0 material + 1.0 pickaxe = 3.0 total damage)
            22,    // enchantment value
            ItemTags.DIAMOND_TOOL_MATERIALS // repair item tag
    );
    public static final Item FIRO_PICKAXE = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.FIRO_PICKAXE,
            new Item(new Item.Properties()
                    .setId(ModItemIds.FIRO_PICKAXE)
                    .pickaxe(FIRO_PICKAXE_MATERIAL, 1.0F, -2.8F)
            )
    );

    // Custom Shovel
    public static final ToolMaterial FIRO_SHOVEL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL, // mining tier
            512,   // durability
            8.0F,  // digging speed (8.0F = Diamond, 9.0F = Netherite)
            1.5F,  // attack damage bonus
            22,    // enchantment value
            ItemTags.DIAMOND_TOOL_MATERIALS // anvil repair item tag
    );
    public static final Item FIRO_SHOVEL = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.FIRO_SHOVEL,
            new Item(new Item.Properties()
                    .setId(ModItemIds.FIRO_SHOVEL)
                    .shovel(FIRO_SHOVEL_MATERIAL, 1.5F, -3.0F) // <-- Connected right here!
            )
    );

    // Custom Hoe
    public static final ToolMaterial FIRO_HOE_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            512,   // durability
            8.0F,  // mining speed (for leaves, hay bales, sponges, sculk)
            0.0F,  // attack damage bonus
            22,    // enchantment value
            ItemTags.DIAMOND_TOOL_MATERIALS
    );
    public static final Item FIRO_HOE = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.FIRO_HOE,
            new Item(new Item.Properties()
                    .setId(ModItemIds.FIRO_HOE)
                    .hoe(FIRO_HOE_MATERIAL, 0.0F, 0.0F)
            )
    );

    // Custom Spear
    public static final ToolMaterial FIRO_SPEAR_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1561,  // durability (Diamond = 1561, Netherite = 2031)
            8.0F,  // mining speed
            3.0F,  // attack damage bonus
            22,    // enchantment value
            FiroArmorMaterial.REPAIRS_FIRO_ARMOR // repairs with Tomea Coins in an anvil
    );
    public static final Item FIRO_SPEAR = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.FIRO_SPEAR,
            new Item(new Item.Properties()
                    .setId(ModItemIds.FIRO_SPEAR)
                    .spear(
                            FIRO_SPEAR_MATERIAL,
                            0.85F,  // attack speed modifier
                            1.0F,   // kinetic damage multiplier
                            0.5F,   // charge delay (seconds before kinetic attack activates)
                            3.5F,   // max dismount time (seconds)
                            7.5F,   // min dismount speed (blocks/sec)
                            7.0F,   // max knockback time (seconds)
                            5.1F,   // min knockback speed (blocks/sec)
                            10.5F,  // max kinetic damage time (seconds)
                            4.6F    // min kinetic damage speed (blocks/sec)
                    )
            )
    );

    // Custom Armor
    public static final Item FIRO_HELMET = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.FIRO_HELMET,
            new Item(new Item.Properties()
                    .setId(ModItemIds.FIRO_HELMET)
                    .humanoidArmor(FiroArmorMaterial.INSTANCE, ArmorType.HELMET)
                    .durability(ArmorType.HELMET.getDurability(FiroArmorMaterial.BASE_DURABILITY))
            )
    );
    public static final Item FIRO_CHESTPLATE = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.FIRO_CHESTPLATE,
            new Item(new Item.Properties()
                    .setId(ModItemIds.FIRO_CHESTPLATE)
                    .humanoidArmor(FiroArmorMaterial.INSTANCE, ArmorType.CHESTPLATE)
                    .durability(ArmorType.CHESTPLATE.getDurability(FiroArmorMaterial.BASE_DURABILITY))
            )
    );
    public static final Item FIRO_LEGGINGS = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.FIRO_LEGGINGS,
            new Item(new Item.Properties()
                    .setId(ModItemIds.FIRO_LEGGINGS)
                    .humanoidArmor(FiroArmorMaterial.INSTANCE, ArmorType.LEGGINGS)
                    .durability(ArmorType.LEGGINGS.getDurability(FiroArmorMaterial.BASE_DURABILITY))
            )
    );
    public static final Item FIRO_BOOTS = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.FIRO_BOOTS,
            new Item(new Item.Properties()
                    .setId(ModItemIds.FIRO_BOOTS)
                    .humanoidArmor(FiroArmorMaterial.INSTANCE, ArmorType.BOOTS)
                    .durability(ArmorType.BOOTS.getDurability(FiroArmorMaterial.BASE_DURABILITY))
            )
    );


    public static void initialize() {
        TomeaBlox.LOGGER.info("Registering Combat Items for " + TomeaBlox.MOD_ID);
    }
}
