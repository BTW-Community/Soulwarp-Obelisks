package net.dravigen.soulwarp.item;

import net.minecraft.src.CreativeTabs;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;

public class DimensionalCore extends Item {
	public DimensionalCore(int par1) {
		super(par1);
		this.setCreativeTab(CreativeTabs.tabMaterials);
		this.setMaxStackSize(16);
		this.setUnlocalizedName("dimensional_core");
		this.setTextureName("soulwarp:dimensional_core");
	}
	
	@Override
	public boolean hasEffect(ItemStack par1ItemStack) {
		return true;
	}
}
