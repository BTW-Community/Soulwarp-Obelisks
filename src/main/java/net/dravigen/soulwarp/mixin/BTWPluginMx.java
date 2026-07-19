package net.dravigen.soulwarp.mixin;

import api.inventory.InventoryUtils;
import emi.dev.emi.emi.api.EmiRegistry;
import emi.dev.emi.emi.api.plugin.BTWPlugin;
import net.dravigen.soulwarp.SoulwarpAddon;
import net.dravigen.soulwarp.api.SWAdditions;
import net.minecraft.src.Block;
import net.minecraft.src.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = BTWPlugin.class, remap = false)
public abstract class BTWPluginMx {
	@Shadow
	protected abstract void info(EmiRegistry registry, Item item, String info);
	
	@Shadow
	protected abstract void info(EmiRegistry registry, Item item, int metadata, String info);
	
	@Inject(method = "addInfoRecipes", at = @At("TAIL"))
	private void addInfoRecipes(EmiRegistry registry, CallbackInfo ci) {
		for (int i = 0; i < SWAdditions.types.length; i++) {
			this.info(registry, SWAdditions.obeliskItem, i, "soulwarp.obelisk.info");
		}
		
		this.info(registry, SWAdditions.warpAnchorItem, "soulwarp.warpAnchor.info");
		
		for (int i = 0; i < SoulwarpAddon.wordList.length; i++) {
			this.info(registry, Item.enchantedBook, i, "soulwarp.manuscript.info");
		}
	}
}
