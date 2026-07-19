package net.dravigen.soulwarp.mixin;

import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import net.minecraft.src.MerchantRecipe;
import net.minecraft.src.MerchantRecipeList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MerchantRecipeList.class)
public class MerchantRecipeListMx {
	@Inject(method = "isStackValidForFirstSlotOfRecipe", at = @At("RETURN"), cancellable = true)
	private void customManuscriptTrade(ItemStack stack, MerchantRecipe recipe, CallbackInfoReturnable<Boolean> cir) {
		if (stack.itemID == recipe.getItemToBuy().itemID && stack.stackSize >= recipe.getItemToBuy().stackSize) {
			if (recipe.getItemToBuy().itemID == Item.enchantedBook.itemID) {
				cir.setReturnValue(true);
			}
		}
	}
}
