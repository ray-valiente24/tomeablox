package com.tomea.client;

import com.tomea.block.ModBlocks;
import com.tomea.client.entity.TomeaGolemRenderer;
import com.tomea.entity.ModEntityTypes;
import com.tomea.fluid.ModFluids;
import com.tomea.item.TomeaItems;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;

public class TomeaBloxClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.

		FluidRenderingRegistry.register(
				ModFluids.OIL_STILL,
				ModFluids.OIL_FLOWING,
				new FluidModel.Unbaked(
						new Material(Identifier.withDefaultNamespace("block/water_still")),
						new Material(Identifier.withDefaultNamespace("block/water_flow")),
						new Material(Identifier.withDefaultNamespace("block/water_overlay")),
						BlockTintSources.constant(ARGB.opaque(0x1C1814)) // Deep dark oil color
				)
		);

		ItemTooltipCallback.EVENT.register((itemStack, tooltipContext, tooltipType, list) -> {
			if (itemStack.is(TomeaItems.TOMEA_COIN)) {
				list.add(Component.translatable("itemTooltip.tomeablox.tomea_coin").withStyle(ChatFormatting.GOLD));
			}
		});


		EntityRenderers.register(ModEntityTypes.TOMEA_GOLEM, TomeaGolemRenderer::new);
	}
}