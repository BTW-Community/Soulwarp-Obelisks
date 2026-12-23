package net.dravigen.soulwarp.block;

import btw.block.BTWBlocks;
import net.dravigen.soulwarp.api.SWAdditions;
import net.minecraft.src.*;

import java.util.Random;

public class ObeliskInvBlock extends Block {
	public ObeliskInvBlock(int par1) {
		super(par1, Material.rock);
		this.setLightOpacity(0);
		this.setPicksEffectiveOn();
		this.setStepSound(BTWBlocks.stoneBrickStepSound);
		this.setHardness(25);
		this.setTextureName("stone");
	}
	
	private static Block getBlock(World world, int x, int y, int z) {
		return Block.blocksList[world.getBlockId(x, y, z)];
	}
	
	private static int getYOff(int meta) {
		return meta == 0 ? 1 : 2;
	}
	
	private static boolean isObeliskBase(World world, int x, int y, int z) {
		return getBlock(world, x, y, z) instanceof ObeliskBlock;
	}
	
	@Override
	public boolean isOpaqueCube() {
		return false;
	}
	
	@Override
	public void onNeighborBlockChange(World world, int x, int y, int z, int neighborID) {
		if (neighborID == this.blockID || neighborID == SWAdditions.obelisk.blockID) return;
		
		int meta = world.getBlockMetadata(x, y, z);
		int yOff = getYOff(meta);
		
		if (!isObeliskBase(world, x, y - yOff, z)) {
			world.setBlockToAir(x, y, z);
			world.notifyBlocksOfNeighborChange(x, y, z, 0);
		}
		else if (meta == 0 && world.getBlockId(x, y + 1, z) != SWAdditions.invObelisk.blockID) {
			world.setBlockToAir(x, y, z);
			world.notifyBlocksOfNeighborChange(x, y, z, 0);
		}
		else if (meta == 1 && world.getBlockId(x, y - 1, z) != SWAdditions.invObelisk.blockID) {
			world.setBlockToAir(x, y, z);
			world.notifyBlocksOfNeighborChange(x, y, z, 0);
		}
	}
	
	@Override
	public int idDropped(int par1, Random par2Random, int par3) {
		return 0;
	}
	
	@Override
	public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int iFacing, float fXClick,
			float fYClick, float fZClick) {
		int meta = world.getBlockMetadata(x, y, z);
		int yOff = getYOff(meta);
		
		return getBlock(world, x, y - yOff, z).onBlockActivated(world,
																x,
																y - yOff,
																z,
																player,
																iFacing,
																fXClick,
																fYClick,
																fZClick);
	}
	
	@Override
	public int idPicked(World world, int x, int y, int z) {
		int meta = world.getBlockMetadata(x, y, z);
		int yOff = getYOff(meta);
		
		return world.getBlockId(x, y - yOff, z);
	}
	
	@Override
	public int getDamageValue(World world, int x, int y, int z) {
		int meta = world.getBlockMetadata(x, y, z);
		int yOff = getYOff(meta);
		
		return world.getBlockMetadata(x, y - yOff, z);
	}
	
	@Override
	public void onBlockHarvested(World world, int x, int y, int z, int meta, EntityPlayer player) {
		int yOff = getYOff(meta);
		
		if ((player.getHeldItem() != null || player.capabilities.isCreativeMode) &&
				isObeliskBase(world, x, y - yOff, z)) {
			Block block = getBlock(world, x, y - yOff, z);
			
			if (player.capabilities.isCreativeMode ||
					player.getHeldItem().canHarvestBlock(world, block, x, y - yOff, z)) {
				block.onBlockHarvested(world, x, y - yOff, z, world.getBlockMetadata(x, y - yOff, z), player);
			}
		}
		
		if (isObeliskBase(world, x, y - yOff, z)) {
			world.setBlockToAir(x, y - yOff, z);
		}
		
		if (meta == 0 && world.getBlockId(x, y + 1, z) == SWAdditions.invObelisk.blockID) {
			world.setBlockToAir(x, y + 1, z);
		}
		else if (meta == 1 && world.getBlockId(x, y - 1, z) == SWAdditions.invObelisk.blockID) {
			world.setBlockToAir(x, y - 1, z);
		}
	}
	
	@Override
	public int getHarvestToolLevel(IBlockAccess world, int x, int y, int z) {
		int meta = world.getBlockMetadata(x, y, z);
		int yOff = getYOff(meta);
		
		return super.getHarvestToolLevel(world, x, y - yOff, z);
	}
	
	@Override
	public boolean shouldSideBeRendered(IBlockAccess blockAccess, int iNeighborI, int iNeighborJ, int iNeighborK,
			int iSide) {
		return false;
	}
}
