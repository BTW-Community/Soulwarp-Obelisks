package net.dravigen.soulwarp.mixin;

import net.dravigen.soulwarp.interfaces.IManuscriptCode;
import net.minecraft.src.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityVillager.class)
public class EntityVillagerMx {
	@Shadow
	protected MerchantRecipeList buyingList;
	
	@Inject(method = "getRecipes", at = @At("RETURN"), cancellable = true)
	private void addSpecialManuscript(EntityPlayer player, CallbackInfoReturnable<MerchantRecipeList> cir) {
		if (this instanceof IManuscriptCode lib) {
			MerchantRecipeList recipeList = new MerchantRecipeList();
			
			this.buyingList.iterator().forEachRemaining(item -> {
				if (item instanceof MerchantRecipe trade) {
					if (trade.getItemToSell().itemID == Item.enchantedBook.itemID) {
						recipeList.add(new MerchantRecipe(trade.getItemToBuy(),
														  trade.getSecondItemToBuy(),
														  new ItemStack(Item.enchantedBook, 1, lib.getCode())));
					}
					else {
						recipeList.add(trade);
					}
				}
			});
			
			cir.setReturnValue(recipeList);
		}
	}
}
