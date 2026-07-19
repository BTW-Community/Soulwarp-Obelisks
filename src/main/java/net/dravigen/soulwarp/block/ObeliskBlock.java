package net.dravigen.soulwarp.block;

import btw.block.BTWBlocks;
import btw.util.BTWSounds;
import net.dravigen.soulwarp.api.SWAdditions;
import net.dravigen.soulwarp.api.SWWorldData;
import net.dravigen.soulwarp.api.WarpDeviceInfo;
import net.dravigen.soulwarp.interfaces.ITeleportingEntity;
import net.dravigen.soulwarp.tileEntity.ObeliskTileEntity;
import net.dravigen.soulwarp.tileEntity.WarpingDeviceTile;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.src.*;

import java.util.Arrays;
import java.util.Random;

public class ObeliskBlock extends BlockContainer {
	
	public final static int TEXTURE_NUM = 16;
	private final String[] types = new String[TEXTURE_NUM];
	@Environment(value = EnvType.CLIENT)
	private Icon[] icons;
	
	public ObeliskBlock(int par1, String[] types) {
		super(par1, Material.rock);
		
		this.setHardness(25.0F);
		this.setPicksEffectiveOn();
		this.setStepSound(BTWBlocks.stoneBrickStepSound);
		this.setUnlocalizedName("obelisk");
		this.setTextureName("stone");
		this.setLightOpacity(0);
		System.arraycopy(types, 0, this.types, 0, types.length);
		this.initBlockBounds(0.0, 0.0, 0.0, 1, 1, 1);
	}
	
	public static void dropEmbeddedManuscript(World world, int x, int y, int z, int iFacing, WarpingDeviceTile device,
			int sideMeta) {
		if (device.code[sideMeta] != -1) {
			if (!world.isRemote) {
				ItemStack storedScript = new ItemStack(Item.enchantedBook.itemID, 1, device.code[sideMeta]);
				EntityItem itemEntity = new EntityItem(world,
													   x +
															   (iFacing == 5
																? 1.1
																: iFacing == 3 || iFacing == 2 ? 0.5 : -0.1),
													   y + 1.5,
													   z +
															   (iFacing == 3
																? 1.1
																: iFacing == 5 || iFacing == 4 ? 0.5 : -0.1),
													   storedScript);
				itemEntity.motionX = iFacing == 5 ? 0.1f : iFacing == 4 ? -0.1f : Math.random() * 0.1f - 0.05f;
				itemEntity.motionY = 0.2f;
				itemEntity.motionZ = iFacing == 3 ? 0.1f : iFacing == 2 ? -0.1f : Math.random() * 0.1f - 0.05f;
				itemEntity.delayBeforeCanPickup = 10;
				
				world.spawnEntityInWorld(itemEntity);
			}
			else {
				world.playSound(x,
								y + 1,
								z,
								BTWSounds.ITEM_FRAME_ITEM_ROTATE.sound(),
								0.5f,
								0.9f + world.rand.nextFloat() * 0.1f);
			}
		}
	}
	
	public static boolean handleRemoveCode(World world, int x, int y, int z, EntityPlayer player, int iFacing,
			WarpingDeviceTile device, int sideMeta, int yOff) {
		if (player.isSneaking() && sideMeta >= 0) {
			if (device.code[sideMeta] != -1) {
				dropEmbeddedManuscript(world, x, y - yOff, z, iFacing, device, sideMeta);
				
				if (!world.isRemote) {
					device.code[sideMeta] = -1;
					device.isActive = false;
					world.getData(SWWorldData.WARP_DEVICES_LIST).removeDeviceAt(x, y, z);
					
					Packet packet = device.getDescriptionPacket();
					((EntityPlayerMP) player).playerNetServerHandler.sendPacket(packet);
				}
				
			}
			
			return true;
		}
		return false;
	}
	
	private static boolean handleAddCode(World world, int x, int y, int z, EntityPlayer player, int iFacing,
			ObeliskTileEntity device, int sideMeta, ItemStack heldStack) {
		if (sideMeta >= 0 &&
				(heldStack != null && heldStack.getItem() == Item.enchantedBook) &&
				device.code[sideMeta] != heldStack.getItemDamage()) {
			if (Arrays.stream(device.code).noneMatch(value -> value == heldStack.getItemDamage())) {
				dropEmbeddedManuscript(world, x, y, z, iFacing, device, sideMeta);
				
				if (!world.isRemote) {
					int prevCode = device.code[sideMeta];
					device.code[sideMeta] = heldStack.getItemDamage();
					
					if (device.isActive && world.getData(SWWorldData.WARP_DEVICES_LIST).getDevice(x, y, z) != null) {
						world.getData(SWWorldData.WARP_DEVICES_LIST).updateDevice(x, y, z, device.code);
					}
					else if (Arrays.stream(device.code).noneMatch(value -> value == -1)) {
						world.getData(SWWorldData.WARP_DEVICES_LIST).addDevice(x, y, z, false, device.code);
						device.isActive = true;
						device.isDormant = false;
						
						if (prevCode == -1) {
							world.playSoundAtEntity(player, BTWSounds.SOUL_SCREAM.sound(), 1f, 0.1f);
							world.playSoundAtEntity(player, BTWSounds.SOUL_SPREAD.sound(), 0.25f, 0.1f);
							world.playSoundAtEntity(player, "mob.wither.spawn", 0.6f, 0.1f);
						}
					}
					
					heldStack.stackSize--;
				}
				else {
					world.playSound(x,
									y + 1,
									z,
									BTWSounds.ITEM_FRAME_ITEM_ADD.sound(),
									0.5f,
									0.9f + world.rand.nextFloat() * 0.1f);
				}
			}
			else {
				if (!world.isRemote)
					player.sendChatToPlayer(ChatMessageComponent.createFromTranslationKey("soulwarp.device.duplicate"));
			}
			
			if (!world.isRemote) {
				Packet packet = device.getDescriptionPacket();
				((EntityPlayerMP) player).playerNetServerHandler.sendPacket(packet);
			}
			
			return true;
		}
		return false;
	}
	
	
	private static boolean handleAddCodeDormant(World world, int x, int y, int z, EntityPlayer player, int iFacing,
			ObeliskTileEntity device, int sideMeta, ItemStack heldStack) {
		if (sideMeta >= 0 &&
				(heldStack != null && heldStack.getItem() == Item.enchantedBook) &&
				device.dormantCode[sideMeta] == heldStack.getItemDamage()) {
			world.playSound(x, y, z, "random.levelup", 0.2f, player.rand.nextFloat(0.2f) + 0.8f);
		
			handleAddCode(world, x, y, z, player, iFacing, device, sideMeta, heldStack);
		}
		else {
			if (!world.isRemote) player.sendChatToPlayer(ChatMessageComponent.createFromTranslationKey("soulwarp.device.dormant.active"));
		}
		
		return true;
	}
	
	private static boolean handleTeleport(World world, int x, int y, int z, EntityPlayer player,
			ObeliskTileEntity device) {
		if (device.isActive) {
			if (world.getData(SWWorldData.WARP_DEVICES_LIST).getDevice(x, y, z) != null) {
				if (player.getDistance(x, y, z) > 5) {
					if (!world.isRemote)
						player.sendChatToPlayer(ChatMessageComponent.createFromTranslationWithSubstitutions(
								"soulwarp.device.tooFar"));
					
					return true;
				}
				
				WarpDeviceInfo destinationDevice = world.getData(SWWorldData.WARP_DEVICES_LIST)
						.findDestination(device.code);
				
				if (destinationDevice != null) {
					int expCost = MathHelper.ceiling_double_int(Math.sqrt(Math.pow(Math.abs(x - destinationDevice.posX),
																				   2) +
																				  Math.pow(Math.abs(y -
																											destinationDevice.posY),
																						   2) +
																				  Math.pow(Math.abs(z -
																											destinationDevice.posZ),
																						   2)) / 100);
					if (player.capabilities.isCreativeMode) {
						expCost = 0;
					}
					
					if (player.experienceLevel >= expCost) {
						((ITeleportingEntity) player).sw_$teleport(x,
																   y,
																   z,
																   destinationDevice.posX + 0.5,
																   destinationDevice.posY + 1.5,
																   destinationDevice.posZ + 0.5,
																   expCost);
					}
					else {
						if (!world.isRemote)
							player.sendChatToPlayer(ChatMessageComponent.createFromTranslationWithSubstitutions(
									"soulwarp.device.notEnoughExp",
									player.experienceLevel,
									expCost));
					}
				}
				else {
					//if (!world.isRemote) player.sendChatToPlayer(ChatMessageComponent.createFromTranslationKey("soulwarp.device.noAnchor"));
				}
			}
			else {
				if (!world.isRemote) player.sendChatToPlayer(ChatMessageComponent.createFromTranslationKey(
						"soulwarp.device.dormant.active"));
				
			}
		}
		else {
			if (!world.isRemote)
				player.sendChatToPlayer(ChatMessageComponent.createFromTranslationKey("soulwarp.device.dormant.inactive"));
		}
		return false;
	}
	
	@Override
	public TileEntity createNewTileEntity(World par1World) {
		return new ObeliskTileEntity();
	}
	
	@Override
	public int idDropped(int par1, Random par2Random, int par3) {
		return 0;
	}
	
	@Override
	public void onBlockHarvested(World world, int x, int y, int z, int meta,
			EntityPlayer player) {
		if (!world.isRemote && world.getGameRules().getGameRuleBooleanValue("doTileDrops")) {
			ItemStack stack = new ItemStack(this.blockID, 1, this.damageDropped(meta));
			
			TileEntity tile = world.getBlockTileEntity(x, y, z);
			
			if (tile instanceof WarpingDeviceTile device) {
				if (device.isDormant) {
					if (stack.stackTagCompound == null) {
						stack.stackTagCompound = new NBTTagCompound();
					}
					
					stack.stackTagCompound.setIntArray("dormantCode", device.dormantCode);
				}
				
				dropAllManuscripts(world, x, y, z, player, device);
			}
			
			if (!player.capabilities.isCreativeMode) {
				float var6 = 0.7f;
				double var7 = (double) (world.rand.nextFloat() * var6) + (double) (1.0f - var6) * 0.5;
				double var9 = (double) (world.rand.nextFloat() * var6) + (double) (1.0f - var6) * 0.5;
				double var11 = (double) (world.rand.nextFloat() * var6) + (double) (1.0f - var6) * 0.5;
				
				EntityItem var13 = new EntityItem(world,
												  (double) x + var7,
												  (double) y + var9,
												  (double) z + var11,
												  stack);
				
				var13.delayBeforeCanPickup = 10;
				world.spawnEntityInWorld(var13);
			}
		}
	}
	
	public static void dropAllManuscripts(World world, int x, int y, int z, EntityPlayer player, WarpingDeviceTile device) {
		for (int i = 2; i < 6; i++) {
			dropEmbeddedManuscript(world, x, y, z, i, device, i - 2);
		}
		
		if (device.isActive) {
			if (player != null) {
				world.playSoundAtEntity(player, BTWSounds.GEM_BREAK.sound(), 0.3f, 0.1f);
				world.playSoundAtEntity(player, BTWSounds.GEM_BREAK.sound(), 0.3f, 0.2f);
				world.playSoundAtEntity(player, BTWSounds.SOUL_POSSESSION_COMPLETE.sound(), 0.5f, 0.5f);
			}
			else {
				world.playSound(x, y, z, BTWSounds.GEM_BREAK.sound(), 0.3f, 0.1f);
				world.playSound(x, y, z, BTWSounds.GEM_BREAK.sound(), 0.3f, 0.2f);
				world.playSound(x, y, z, BTWSounds.SOUL_POSSESSION_COMPLETE.sound(), 0.5f, 0.5f);
			}
		}
	}
	
	@Override
	public void breakBlock(World world, int i, int j, int k, int l, int m) {
		super.breakBlock(world, i, j, k, l, m);
		world.notifyBlocksOfNeighborChange(i, j, k, 0);
		
		world.getData(SWWorldData.WARP_DEVICES_LIST).removeDeviceAt(i, j, k);
	}
	
	@Override
	public Icon getBlockTexture(IBlockAccess world, int x, int y, int z, int iFacing) {
		int meta = world.getBlockMetadata(x, y, z);
		WarpingDeviceTile device = (WarpingDeviceTile) world.getBlockTileEntity(x, y, z);
		
		return this.icons[meta + (device.isActive ? 16 : 0)];
	}
	
	@Override
	public boolean isOpaqueCube() {
		return false;
	}
	
	@Override
	public void onNeighborBlockChange(World world, int x, int y, int z, int neighborID) {
		if (neighborID == this.blockID || neighborID == SWAdditions.invObelisk.blockID) return;
		
		if (world.getBlockId(x, y + 1, z) != SWAdditions.invObelisk.blockID ||
				world.getBlockId(x, y + 1, z) != SWAdditions.invObelisk.blockID) {
			world.setBlockToAir(x, y, z);
			world.notifyBlocksOfNeighborChange(x, y, z, 0);
		}
	}
	
	@Override
	public int damageDropped(int meta) {
		return meta;
	}
	
	@Override
	public boolean canPlaceBlockAt(World world, int par2, int par3, int par4) {
		return par3 < 255 &&
				world.doesBlockHaveSolidTopSurface(par2, par3 - 1, par4) &&
				super.canPlaceBlockAt(world, par2, par3, par4) &&
				super.canPlaceBlockAt(world, par2, par3 + 1, par4) &&
				super.canPlaceBlockAt(world, par2, par3 + 2, par4);
	}
	
	@Override
	public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int iFacing, float fXClick,
			float fYClick, float fZClick) {
		TileEntity te = world.getBlockTileEntity(x, y, z);
		ItemStack heldStack = player.getHeldItem();
		
		if (te instanceof ObeliskTileEntity device) {
			int sideMeta = iFacing - 2;
			
			if (device.isDormant && !device.isActive) {
				if (handleAddCodeDormant(world, x, y, z, player, iFacing, device, sideMeta, heldStack)) return true;
			}
			else {
				if (handleRemoveCode(world, x, y, z, player, iFacing, device, sideMeta, 0)) return true;
				
				if (handleAddCode(world, x, y, z, player, iFacing, device, sideMeta, heldStack)) return true;
				
				if (handleTeleport(world, x, y, z, player, device)) return true;
			}
		}
		
		return true;
	}
	
	@Override
	public int getMobilityFlag() {
		return 2;
	}
	
	@Override
	public void registerIcons(IconRegister register) {
		this.icons = new Icon[ObeliskBlock.TEXTURE_NUM * 2];
		
		for (int i = 0; i < this.icons.length; ++i) {
			String type = types[i & 15];
			
			if (type == null) continue;
			
			this.icons[i] = register.registerIcon("soulwarp:" + type + "_obelisk" + ((i & 16) != 0 ? "_active" : ""));
		}
		
		super.registerIcons(register);
	}
	
	@Override
	public int getHarvestToolLevel(IBlockAccess blockAccess, int i, int j, int k) {
		return 3;
	}
	
	@Override
	public boolean shouldSideBeRendered(IBlockAccess blockAccess, int x, int y, int z, int side) {
		return false;
	}
}
