package net.dravigen.soulwarp.api;

import btw.block.BTWBlocks;
import btw.crafting.recipe.RecipeManager;
import btw.item.BTWItems;
import net.dravigen.soulwarp.block.ObeliskBlock;
import net.dravigen.soulwarp.block.ObeliskInvBlock;
import net.dravigen.soulwarp.block.WarpAnchorBlock;
import net.dravigen.soulwarp.item.DimensionalCore;
import net.dravigen.soulwarp.item.ObeliskItem;
import net.dravigen.soulwarp.item.WarpAnchorItem;
import net.dravigen.soulwarp.render.ObeliskRenderer;
import net.dravigen.soulwarp.render.WarpAnchorRenderer;
import net.dravigen.soulwarp.tileEntity.ObeliskTileEntity;
import net.dravigen.soulwarp.tileEntity.WarpAnchorTileEntity;
import net.dravigen.soulwarp.tileEntity.WarpingDeviceTile;
import net.minecraft.src.*;

public class SWAdditions {
	
	public static Block obelisk;
	public static Block warpAnchor;
	public static Block invObelisk;
	
	public static Item obeliskItem;
	public static Item warpAnchorItem;
	public static Item dimensionalCore;
	
	public static String[] types = {
			"stone",
			"deepslate",
			"blackstone"
	};//, "whitestone", "sandstone", "brick", "nether_brick"};
	
	public static void registerBlocksAndItems() {
		int i = 3500;
		obelisk = new ObeliskBlock(i, types);
		obeliskItem = new ObeliskItem(i++ - 256, types);
		
		invObelisk = new ObeliskInvBlock(i++).hideFromEMI();
		initBlockItem(invObelisk.blockID);
		
		warpAnchor = new WarpAnchorBlock(i++);
		warpAnchorItem = new WarpAnchorItem(warpAnchor.blockID - 256);
		
		dimensionalCore = new DimensionalCore(i++);
	}
	
	public static void registerRecipes() {
		ItemStack[][] blockTypes = new ItemStack[][]{
				new ItemStack[]{
						new ItemStack(BTWBlocks.stoneSidingAndCorner), new ItemStack(Block.stoneBrick, 1, 0)
				}, new ItemStack[]{
				new ItemStack(BTWBlocks.midStrataStoneSidingAndCorner), new ItemStack(Block.stoneBrick, 1, 4)
		}, new ItemStack[]{
				new ItemStack(BTWBlocks.deepStrataStoneSidingAndCorner), new ItemStack(Block.stoneBrick, 1, 8)
		}
		};
		
		int j = 0;
		for (ItemStack[] blockType : blockTypes) {
			RecipeManager.addSoulforgeRecipe(new ItemStack(SWAdditions.obelisk, 1, j++), new Object[]{
					" XX ",
					" XX ",
					" OO ",
					"NUUN",
					'X', blockType[0],
					'O', BTWItems.soulUrn,
					'N', blockType[1],
					'U', Item.enderPearl
			});
		}
		
		RecipeManager.addRecipe(new ItemStack(SWAdditions.warpAnchor, 1, 0), new Object[]{
				" X ",
				"UOU",
				"VNV",
				'V', new ItemStack(Block.blockGold),
				'X', new ItemStack(BTWBlocks.stoneSlab),
				'O', BTWItems.soulUrn,
				'N', new ItemStack(Block.stoneBrick),
				'U', Item.enderPearl
		});
		
		RecipeManager.addRecipe(new ItemStack(dimensionalCore), new Object[]{
				"VXV",
				"XOX",
				"VXV",
				'V', BTWItems.soulforgedSteelIngot,
				'X', Item.eyeOfEnder,
				'O', Item.netherStar,
				});
	}
	
	public static void registerMappings() {
		TileEntity.addMapping(ObeliskTileEntity.class, "warpObelisk");
		TileEntity.addMapping(WarpingDeviceTile.class, "warpDevice");
		TileEntity.addMapping(WarpAnchorTileEntity.class, "warpAnchor");
		TileEntityRenderer.instance.addSpecialRendererForClass(ObeliskTileEntity.class, new ObeliskRenderer());
		TileEntityRenderer.instance.addSpecialRendererForClass(WarpAnchorTileEntity.class, new WarpAnchorRenderer());
	}
	
	private static void initBlockItem(int blockID) {
		if (Item.itemsList[blockID] == null) {
			Item.itemsList[blockID] = new ItemBlock(blockID - 256);
		}
		else {
			throw new RuntimeException("Item ID " + blockID + " is already occupied by " + Item.itemsList[blockID]);
		}
	}
	
	
}
