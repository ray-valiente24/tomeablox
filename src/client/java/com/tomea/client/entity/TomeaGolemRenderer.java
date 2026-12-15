package com.tomea.client.entity;

import com.geckolib.renderer.GeoEntityRenderer;
import com.geckolib.renderer.base.GeoRenderState;
import com.tomea.entity.TomeaGolemEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class TomeaGolemRenderer<R extends LivingEntityRenderState & GeoRenderState> extends GeoEntityRenderer<TomeaGolemEntity, R> {
    public TomeaGolemRenderer(EntityRendererProvider.Context context) {
        super(context, new TomeaGolemModel());
        this.shadowRadius = 0.7f;
    }
}
