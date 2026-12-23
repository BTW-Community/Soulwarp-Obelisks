package net.dravigen.soulwarp.item;

import api.achievement.AchievementEventDispatcher;
import api.achievement.AchievementEvents;
import api.world.BlockPos;
import net.dravigen.soulwarp.api.SWAdditions;
import net.dravigen.soulwarp.block.ObeliskBlock;
import net.dravigen.soulwarp.tileEntity.WarpingDeviceTile;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.src.*;

import java.util.List;

public class ObeliskItem extends Item {
	private final String[] types = new String[ObeliskBlock.TEXTURE_NUM];
	protected int blockID;
	@Environment(value = EnvType.CLIENT)
	private Icon[] icons;
	
	public ObeliskItem(int par1, String[] types) {
		super(par1);
		System.arraycopy(types, 0, this.types, 0, types.length);
		this.maxStackSize = 1;
		this.blockID = par1 + 256;
		this.setCreativeTab(CreativeTabs.tabTransport);
		this.setUnlocalizedName("obelisk");
		this.setHasSubtypes(true);
	}
	
	protected void playPlaceSound(World world, int i, int j, int k, Block block) {
		String placeSound = block.getPlaceSoundName(world, i, j, k);
		world.playSoundEffect((double) i + 0.5, (double) j + 0.5, (double) k + 0.5, placeSound, 1.0f, 0.8f);
	}
	
	protected boolean isTargetFreeOfObstructingEntities(World world, int i, int j, int k) {
		AxisAlignedBB blockBounds = AxisAlignedBB.getAABBPool().getAABB(i, j, k, i + 1, j + 4, k + 1);
		return world.checkNoEntityCollision(blockBounds);
	}
	
	@Override
	@Environment(value = EnvType.CLIENT)
	public Icon getIconFromDamage(int itemDamage) {
		return this.icons[itemDamage];
	}
	
	@Override
	public boolean onItemUse(ItemStack itemStack, EntityPlayer player, World world, int i, int j, int k, int iFacing,
			float fClickX, float fClickY, float fClickZ) {
		int iNewBlockID = this.blockID;
		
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
			int iNewMetadata = itemStack.getItemDamage();
			
			if (world.setBlockAndMetadata(targetPos.x, targetPos.y, targetPos.z, iNewBlockID, iNewMetadata)) {
				if (world.getBlockId(targetPos.x, targetPos.y, targetPos.z) == iNewBlockID) {
					AchievementEventDispatcher.triggerEvent(AchievementEvents.BlockPlacedEvent.class,
															player,
															new AchievementEvents.BlockEventData(newBlock.blockID,
																								 iNewMetadata));
					world.notifyNearbyAnimalsOfPlayerBlockAddOrRemove(player,
																	  newBlock,
																	  targetPos.x,
																	  targetPos.y,
																	  targetPos.z);
					
					world.setBlockAndMetadata(targetPos.x,
											  targetPos.y + 1,
											  targetPos.z,
											  SWAdditions.invObelisk.blockID,
											  0);
					world.setBlockAndMetadata(targetPos.x,
											  targetPos.y + 2,
											  targetPos.z,
											  SWAdditions.invObelisk.blockID,
											  1);
					world.notifyBlocksOfNeighborChange(targetPos.x, targetPos.y, targetPos.z, this.blockID);
					world.notifyBlocksOfNeighborChange(targetPos.x,
													   targetPos.y + 1,
													   targetPos.z,
													   SWAdditions.invObelisk.blockID);
					world.notifyBlocksOfNeighborChange(targetPos.x,
													   targetPos.y + 2,
													   targetPos.z,
													   SWAdditions.invObelisk.blockID);
					
					if (itemStack.stackTagCompound != null && itemStack.stackTagCompound.hasKey("dormantCode")) {
						TileEntity tile = world.getBlockTileEntity(targetPos.x, targetPos.y, targetPos.z);
						
						if (tile instanceof WarpingDeviceTile device) {
							device.isDormant = true;
							device.dormantCode = itemStack.stackTagCompound.getIntArray("dormantCode");
						}
					}
				}
				
				this.playPlaceSound(world, targetPos.x, targetPos.y, targetPos.z, newBlock);
				--itemStack.stackSize;
			}
			
			return true;
		}
		
		return false;
	}
	
	@Override
	public int getMetadata(int i) {
		return i;
	}
	
	@Override
	public String getUnlocalizedName(ItemStack itemStack) {
		int n = itemStack.getItemDamage();
		if (n < 0 || n >= this.types.length) {
			n = 0;
		}
		return super.getUnlocalizedName() + "." + this.types[n];
	}
	
	@Override
	@Environment(value = EnvType.CLIENT)
	public void getSubItems(int itemID, CreativeTabs creativeTabs, List list) {
		for (int i = 0; i < this.types.length; ++i) {
			if (this.types[i] != null) {
				list.add(new ItemStack(itemID, 1, i));
			}
		}
	}
	
	@Override
	@Environment(value = EnvType.CLIENT)
	public void registerIcons(IconRegister register) {
		this.icons = new Icon[ObeliskBlock.TEXTURE_NUM];
		
		for (int i = 0; i < this.icons.length; ++i) {
			String type = types[i];
			
			if (type == null) continue;
			
			this.icons[i] = register.registerIcon("soulwarp:" + type + "_obelisk");
		}
	}
}
