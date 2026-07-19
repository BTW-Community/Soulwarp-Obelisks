package net.dravigen.soulwarp.mixin;

import net.dravigen.soulwarp.SoulwarpAddon;
import net.minecraft.src.IInventory;
import net.minecraft.src.ItemEnchantedBook;
import net.minecraft.src.ItemStack;
import net.minecraft.src.WeightedRandomChestContent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Random;

@Mixin(WeightedRandomChestContent.class)
public abstract class WeightedRandomChestContentMx {
	@Redirect(method = "generateChestContents", at = @At(value = "INVOKE", target = "Lnet/minecraft/src/IInventory;setInventorySlotContents(ILnet/minecraft/src/ItemStack;)V", ordinal = 0))
	private static void randomManuscriptInChest1(IInventory instance, int i, ItemStack stack) {
		if (stack.getItem() instanceof ItemEnchantedBook) {
			stack.setItemDamage((new Random()).nextInt(SoulwarpAddon.wordList.length));
		}
		
		instance.setInventorySlotContents(i, stack);
	}
	
	@Redirect(method = "generateChestContents", at = @At(value = "INVOKE", target = "Lnet/minecraft/src/IInventory;setInventorySlotContents(ILnet/minecraft/src/ItemStack;)V", ordinal = 1))
	private static void randomManuscriptInChest2(IInventory instance, int i, ItemStack stack) {
		if (stack.getItem() instanceof ItemEnchantedBook) {
			stack.setItemDamage((new Random()).nextInt(SoulwarpAddon.wordList.length));
		}
		
		instance.setInventorySlotContents(i, stack);
	}
}
