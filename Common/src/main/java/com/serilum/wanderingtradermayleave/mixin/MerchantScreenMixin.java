package com.serilum.wanderingtradermayleave.mixin;

import com.serilum.wanderingtradermayleave.util.Util;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MerchantMenu;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = MerchantScreen.class, priority = 1001)
public abstract class MerchantScreenMixin extends AbstractContainerScreen<MerchantMenu> {
	public MerchantScreenMixin(MerchantMenu merchantMenu, Inventory inventory, Component component) {
		super(merchantMenu, inventory, component);
	}

	@Override
	protected void init() {
		super.init();

		MerchantScreen merchantScreen = (MerchantScreen)(Object)this;
		Entity merchant = Util.getLeavingMerchant(merchantScreen);
		if (merchant != null) {
			Util.addLeaveButton(merchantScreen, merchant);
		}
	}
}
