package net.dravigen.soulwarp.item;

import api.achievement.AchievementEventDispatcher;
import api.achievement.AchievementEvents;
import api.world.BlockPos;
import net.minecraft.src.*;

public class WarpAnchorItem extends Item {
	public WarpAnchorItem(int par1) {
		super(par1);
		this.maxStackSize = 1;
		this.setUnlocalizedName("warpAnchor");
		this.setTextureName("soulwarp:warp_anchor");
		this.setCreativeTab(CreativeTabs.tabTransport);
	}
	
	@Override
	public boolean onItemUse(ItemStack itemStack, EntityPlayer player, World world, int i, int j, int k, int iFacing,
			float fClickX, float fClickY, float fClickZ) {
		int iNewBlockID = this.itemID;
		if (itemStack.stackSize == 0 ||
				player != null && !player.canPlayerEdit(i, j, k, iFacing, itemStack) ||
				j == 255 && Block.blocksList[iNewBlockID].blockMaterial.isSolid()) {
			return false;
		}
		BlockPos targetPos = new BlockPos(i, j, k);
		int iOldBlockID = world.getBlockId(i, j, k);
		Block oldBlock = Block.blocksList[iOldBlockID];
		if (oldBlock != null) {
			if (oldBlock.isGroundCover()) {
				iFacing = 1;
			}
			else if (!oldBlock.blockMaterial.isReplaceable()) {
				targetPos.addFacingAsOffset(iFacing);
			}
		}
		if (this.isTargetFreeOfObstructingEntities(world, targetPos.x, targetPos.y, targetPos.z) &&
				world.canPlaceEntityOnSide(iNewBlockID,
										   targetPos.x,
										   targetPos.y,
										   targetPos.z,
										   false,
										   iFacing,
										   player,
										   itemStack)) {
			Block newBlock = Block.blocksList[iNewBlockID];
			int iNewMetadata = this.getMetadata(itemStack.getItemDamage());
			iNewMetadata = newBlock.onBlockPlaced(world,
												  targetPos.x,
												  targetPos.y,
												  targetPos.z,
												  iFacing,
												  fClickX,
												  fClickY,
												  fClickZ,
												  iNewMetadata);
			if (world.setBlockAndMetadataWithNotify(targetPos.x,
													targetPos.y,
													targetPos.z,
													iNewBlockID,
													iNewMetadata = newBlock.preBlockPlacedBy(world,
																							 targetPos.x,
																							 targetPos.y,
																							 targetPos.z,
																							 iNewMetadata,
																							 player))) {
				if (world.getBlockId(targetPos.x, targetPos.y, targetPos.z) == iNewBlockID) {
					newBlock.onBlockPlacedBy(world, targetPos.x, targetPos.y, targetPos.z, player, itemStack);
					AchievementEventDispatcher.triggerEvent(AchievementEvents.BlockPlacedEvent.class,
															player,
															new AchievementEvents.BlockEventData(newBlock.blockID,
																								 iNewMetadata));
					newBlock.onPostBlockPlaced(world, targetPos.x, targetPos.y, targetPos.z, iNewMetadata);
					world.notifyNearbyAnimalsOfPlayerBlockAddOrRemove(player,
																	  newBlock,
																	  targetPos.x,
																	  targetPos.y,
																	  targetPos.z);
				}
				this.playPlaceSound(world, targetPos.x, targetPos.y, targetPos.z, newBlock);
				--itemStack.stackSize;
			}
			return true;
		}
		return false;
	}
	
	@Override
	public boolean canItemBeUsedByPlayer(World world, int i, int j, int k, int iFacing, EntityPlayer player,
			ItemStack stack) {
		return this.canPlaceItemBlockOnSide(world, i, j, k, iFacing, stack);
	}
	
	protected void playPlaceSound(World world, int i, int j, int k, Block block) {
		String placeSound = block.getPlaceSoundName(world, i, j, k);
		world.playSoundEffect((double) i + 0.5, (double) j + 0.5, (double) k + 0.5, placeSound, 1.0f, 0.8f);
	}
	
	protected boolean isTargetFreeOfObstructingEntities(World world, int i, int j, int k) {
		AxisAlignedBB blockBounds = AxisAlignedBB.getAABBPool().getAABB(i, j, k, i + 1, j + 1, k + 1);
		return world.checkNoEntityCollision(blockBounds);
	}
	
	public boolean canPlaceItemBlockOnSide(World world, int i, int j, int k, int iFacing, ItemStack stack) {
		int iTargetBlockID = world.getBlockId(i, j, k);
		Block iTargetBlock = Block.blocksList[iTargetBlockID];
		BlockPos targetPos = new BlockPos(i, j, k);
		if (iTargetBlock != null) {
			if (iTargetBlock.isGroundCover()) {
				iFacing = 1;
			}
			else if (!iTargetBlock.blockMaterial.isReplaceable()) {
				targetPos.addFacingAsOffset(iFacing);
			}
		}
		return world.canPlaceEntityOnSide(this.itemID,
										  targetPos.x,
										  targetPos.y,
										  targetPos.z,
										  false,
										  iFacing,
										  null,
										  stack);
	}
}
