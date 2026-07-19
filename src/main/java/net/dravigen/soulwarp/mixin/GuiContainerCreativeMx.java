package net.dravigen.soulwarp.mixin;

import net.minecraft.src.Enchantment;
import net.minecraft.src.GuiContainerCreative;
import net.minecraft.src.ItemEnchantedBook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.List;

@Mixin(GuiContainerCreative.class)
public abstract class GuiContainerCreativeMx {
	@Redirect(method = "updateCreativeSearch", at = @At(value = "INVOKE", target = "Lnet/minecraft/src/ItemEnchantedBook;func_92113_a(Lnet/minecraft/src/Enchantment;Ljava/util/List;)V"))
	private void removeUselessManuscripts(ItemEnchantedBook instance, Enchantment enchantment, List par1Enchantment) {
	}
}
