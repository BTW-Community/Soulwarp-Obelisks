package net.dravigen.soulwarp.mixin;

import net.dravigen.soulwarp.SoulwarpAddon;
import net.dravigen.soulwarp.interfaces.IManuscriptCode;
import net.minecraft.src.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ItemEnchantedBook.class)
public abstract class ItemEnchantedBookMx extends Item implements IManuscriptCode {
	public ItemEnchantedBookMx(int par1) {
		super(par1);
	}
	
	@Inject(method = "<init>", at = @At("TAIL"))
	private void init(int par1, CallbackInfo ci) {
		this.setHasSubtypes(true);
		this.setMaxDamage(0);
		this.setCreativeTab(CreativeTabs.tabMisc);
	}
	
	@Inject(method = "addInformation", at = @At("TAIL"))
	private void addInformation(ItemStack stack, EntityPlayer player, List infoList, boolean bAdvamcedToolTips,
			CallbackInfo ci) {
		infoList.add(SoulwarpAddon.specialKey +
							 SoulwarpAddon.letterCodes.get(stack.getItemDamage() > SoulwarpAddon.letterCodes.size()
														   ? 0
														   : stack.getItemDamage()));
	}
	
	@Override
	public void getSubItems(int par1, CreativeTabs tab, List list) {
		for (int i = 0; i < SoulwarpAddon.wordList.length; i++) {
			list.add(new ItemStack(par1, 1, i));
		}
	}
}
