package com.tomea.entity;

import com.tomea.TomeaBlox;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.animal.golem.IronGolem;

public class ModEntityTypes {

    public static final EntityType<TomeaGolemEntity> TOMEA_GOLEM = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ModEntityTypeIds.TOMEA_GOLEM,
            EntityType.Builder.<TomeaGolemEntity>of(TomeaGolemEntity::new, MobCategory.MISC)
                    .sized(1.4f, 2.7f)
                    .build(ModEntityTypeIds.TOMEA_GOLEM)
    );

    public static void initialize() {

        TomeaBlox.LOGGER.info("Registering Entities for " + TomeaBlox.MOD_ID);

        FabricDefaultAttributeRegistry.register(TOMEA_GOLEM, TomeaGolemEntity.createTomeaGolemAttributes());

        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity instanceof IronGolem ironGolem && !ironGolem.isPlayerCreated()) {
                // Checks the Iron Golem's saved NBT "Tags" list so it only rolls once ever
                if (!ironGolem.entityTags().contains("tomeablox:checked_village_spawn")) {
                    ironGolem.addTag("tomeablox:checked_village_spawn");

                    if (world.getRandom().nextFloat() < 0.25f) { // 25% chance
                        TomeaGolemEntity tomeaGolem = TOMEA_GOLEM.create(world, EntitySpawnReason.STRUCTURE);
                        if (tomeaGolem != null) {
                            tomeaGolem.snapTo(ironGolem.getX() + 1.5, ironGolem.getY(), ironGolem.getZ(), ironGolem.getYRot(), 0.0F);
                            world.addFreshEntity(tomeaGolem);
                        }
                    }
                }
            }
        });


    }
}
