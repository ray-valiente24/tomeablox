package com.tomea.entity;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntityTypes {
    public static final EntityType<TomeaGolemEntity> TOMEA_GOLEM = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ModEntityTypeIds.TOMEA_GOLEM,
            EntityType.Builder.<TomeaGolemEntity>of(TomeaGolemEntity::new, MobCategory.MISC)
                    .sized(1.4f, 2.7f)
                    .build(ModEntityTypeIds.TOMEA_GOLEM)
    );

}
