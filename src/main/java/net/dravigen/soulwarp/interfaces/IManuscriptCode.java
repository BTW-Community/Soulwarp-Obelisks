package net.dravigen.soulwarp.interfaces;

import net.minecraft.src.ItemStack;

public interface IManuscriptCode {
	default int getCode(ItemStack stack) {
		if (stack.getTagCompound() != null && stack.getTagCompound().hasKey("Code")) {
			return stack.getTagCompound().getInteger("Code");
		}
		
		return 0;
	}
	
	int getCode();
}
