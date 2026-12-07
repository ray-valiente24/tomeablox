package com.tomea.client;

import com.tomea.item.TomeaItems;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

public class TomeaBloxClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.

		ItemTooltipCallback.EVENT.register((itemStack, tooltipContext, tooltipType, list) -> {
			if (itemStack.is(TomeaItems.TOMEA_COIN)) {
				list.add(Component.translatable("itemTooltip.tomeablox.tomea_coin").withStyle(ChatFormatting.GOLD));
			}
		});
	}
}