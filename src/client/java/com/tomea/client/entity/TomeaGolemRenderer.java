package com.tomea.client.entity;

import com.tomea.TomeaBlox;
import com.tomea.entity.TomeaGolemEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class TomeaGolemRenderer extends MobRenderer<TomeaGolemEntity, TomeaGolemRenderState, TomeaGolemModel> {

    // Points to src/main/resources/assets/tomeablox/textures/entity/tomea_golem.png
    private static final Identifier TEXTURE = TomeaBlox.id("textures/entity/tomea_golem.png");

    public TomeaGolemRenderer(EntityRendererProvider.Context context) {
        // Bakes the 3D model layer and sets the ground shadow radius to 0.375 blocks
        super(context, new TomeaGolemModel(context.bakeLayer(ModEntityModelLayers.TOMEA_GOLEM)), 0.375f);
    }

    @Override
    public TomeaGolemRenderState createRenderState() {
        // Creates a blank render state container each frame
        return new TomeaGolemRenderState();
    }

    @Override
    public Identifier getTextureLocation(TomeaGolemRenderState state) {
        // Tells Minecraft which texture PNG to wrap onto the model
        return TEXTURE;
    }
}