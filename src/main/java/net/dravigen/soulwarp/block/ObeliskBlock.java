package net.dravigen.soulwarp.block;

import api.inventory.InventoryUtils;
import btw.block.BTWBlocks;
import btw.item.BTWItems;
import btw.util.BTWSounds;
import net.dravigen.soulwarp.SoulwarpAddon;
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
			ItemStack storedScript = new ItemStack(Item.enchantedBook.itemID, 1, device.code[sideMeta]);
			EntityItem itemEntity = new EntityItem(world,
												   x + (iFacing == 5 ? 1.1 : iFacing == 3 || iFacing == 2 ? 0.5 : -0.1),
												   y + 1.5,
												   z + (iFacing == 3 ? 1.1 : iFacing == 5 || iFacing == 4 ? 0.5 : -0.1),
												   storedScript);
			itemEntity.motionX = iFacing == 5 ? 0.1f : iFacing == 4 ? -0.1f : Math.random() * 0.1f - 0.05f;
			itemEntity.motionY = 0.2f;
			itemEntity.motionZ = iFacing == 3 ? 0.1f : iFacing == 2 ? -0.1f : Math.random() * 0.1f - 0.05f;
			itemEntity.delayBeforeCanPickup = 10;
			
			world.spawnEntityInWorld(itemEntity);
			world.playSoundEffect(x,
								  y + 1,
								  z,
								  BTWSounds.ITEM_FRAME_ITEM_ROTATE.sound(),
								  0.5f,
								  0.9f + world.rand.nextFloat() * 0.1f);
		}
	}
	
	public static boolean handleRemoveCode(World world, int x, int y, int z, EntityPlayer player, int iFacing,
			WarpingDeviceTile device, int sideMeta, int yOff) {
		if (player.isSneaking() && sideMeta >= 0) {
			WarpDeviceInfo deviceInfo = SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
					.getDevice(x, y, z, world.provider.dimensionId);
			if (!world.isRemote) {
				if (deviceInfo != null && deviceInfo.bInterDimension) {
					deviceInfo.bInterDimension = false;
					device.bInterDimension = false;
					
					EntityItem itemEntity = new EntityItem(world,
														   x + (iFacing == 5 ? 1.1 : iFacing == 3 || iFacing == 2 ? 0.5 : -0.1),
														   y + 1.5 - yOff,
														   z + (iFacing == 3 ? 1.1 : iFacing == 5 || iFacing == 4 ? 0.5 : -0.1),
														   new ItemStack(SWAdditions.dimensionalCore));
					itemEntity.motionX = iFacing == 5 ? 0.1f : iFacing == 4 ? -0.1f : Math.random() * 0.1f - 0.05f;
					itemEntity.motionY = 0.2f;
					itemEntity.motionZ = iFacing == 3 ? 0.1f : iFacing == 2 ? -0.1f : Math.random() * 0.1f - 0.05f;
					itemEntity.delayBeforeCanPickup = 10;
					
					world.spawnEntityInWorld(itemEntity);
					world.playSoundEffect(x, y + 3 - yOff * 2, z, BTWSounds.GEM_BREAK.sound(), 0.3f, 0.1f);
					world.playSoundEffect(x, y + 3 - yOff * 2, z, "mob.wither.death", 0.5f, 3f);
				}
				else if (device.code[sideMeta] != -1) {
					dropEmbeddedManuscript(world, x, y - yOff, z, iFacing, device, sideMeta);
					
					device.code[sideMeta] = -1;
					
					if (device.isActive) {
						device.isActive = false;
						SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
								.removeDeviceAt(x, y, z, world.provider.dimensionId);
						world.playSoundEffect(x, y + 1 - yOff, z, BTWSounds.SOUL_POSSESSION_COMPLETE.sound(), 1.0f, 1.5f);
						world.playSoundEffect(x, y + 1 - yOff, z, BTWSounds.SOUL_SCREAM.sound(), 2.0f, 0.1f);
						world.playSoundEffect(x, y + 1 - yOff, z, BTWSounds.GEM_BREAK.sound(), 2.0f, 0.5f);
					
					}
				}
				
				Packet packet = device.getDescriptionPacket();
				((EntityPlayerMP) player).playerNetServerHandler.sendPacket(packet);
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
			if (!world.isRemote) {
				if (Arrays.stream(device.code).noneMatch(value -> value == heldStack.getItemDamage())) {
					dropEmbeddedManuscript(world, x, y, z, iFacing, device, sideMeta);
					
					int prevCode = device.code[sideMeta];
					device.code[sideMeta] = heldStack.getItemDamage();
					
					if (device.isActive &&
							SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
									.getDevice(x, y, z, world.provider.dimensionId) != null) {
						SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
								.updateDevice(x, y, z, device.code, world.provider.dimensionId);
					}
					else if (Arrays.stream(device.code).noneMatch(value -> value == -1)) {
						SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
								.addDevice(x, y, z, false, device.code, world.provider.dimensionId);
						device.isActive = true;
						device.isDormant = false;
						
						if (prevCode == -1) {
							world.playSoundEffect(x, y + 1, z, BTWSounds.SOUL_SCREAM.sound(), 1f, 0.1f);
							world.playSoundEffect(x, y + 1, z, BTWSounds.VILLAGER_PRIEST_INFUSE.sound(), 1f, 0.1f);
							world.playSoundEffect(x, y + 1, z, BTWSounds.SOUL_SAND_STEP.sound(), 2f, 0.1f);
						}
					}
					
					heldStack.stackSize--;
					world.playSoundEffect(x,
										  y + 1,
										  z,
										  BTWSounds.ITEM_FRAME_ITEM_ADD.sound(),
										  0.5f,
										  0.9f + world.rand.nextFloat() * 0.1f);
				}
				else {
					fail(world, x, y + 1, z);
				}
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
			
			world.playSoundEffect(x, y + 1, z, "random.levelup", 0.2f, player.rand.nextFloat(0.2f) + 0.8f);
			
			handleAddCode(world, x, y, z, player, iFacing, device, sideMeta, heldStack);
		}
		
		return true;
	}
	
	private static boolean handleTeleport(World world, int x, int y, int z, EntityPlayer player,
			ObeliskTileEntity device) {
		if (device.isActive) {
			WarpDeviceInfo sender = SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
					.getDevice(x, y, z, world.provider.dimensionId);
			
			if (sender != null) {
				if (player.getDistance(x, y, z) > 5) {
					fail(world, x, y + 1, z);
					
					return true;
				}
				
				WarpDeviceInfo receiver = SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST).findDestination(sender);
				
				if (receiver != null) {
					int expCost = MathHelper.ceiling_double_int(Math.sqrt(Math.pow(Math.abs(sender.posX -
																									receiver.posX), 2) +
																				  Math.pow(Math.abs(sender.posY -
																											receiver.posY),
																						   2) +
																				  Math.pow(Math.abs(sender.posZ -
																											receiver.posZ),
																						   2)) /
																		SoulwarpAddon.distancePerLvl);
					if (sender.bInterDimension) {
						expCost = SoulwarpAddon.dimensionTravelExpCost;
					}
					
					if (player.capabilities.isCreativeMode) {
						expCost = 0;
					}
					
					if (player.experienceLevel >= expCost && (!sender.bInterDimension ||
							InventoryUtils.countItemsInInventory(player.inventory, BTWItems.soulUrn.itemID, 0) >=
									SoulwarpAddon.dimensionTravelUrnCost)) {
						((ITeleportingEntity) player).sw_$teleport(receiver.dimensionID,
																   sender.bInterDimension,
																   x,
																   y,
																   z,
																   receiver.posX + 0.5,
																   receiver.posY + 1.5,
																   receiver.posZ + 0.5,
																   expCost);
					}
					else {
						fail(world, x, y + 1, z);
					}
					
					return true;
				}
				else {
					fail(world, x, y + 1, z);
				}
			}
		}
		
		return false;
	}
	
	private static void fail(World world, int x, int y, int z) {
		world.playSoundEffect(x, y, z, BTWSounds.BLOOD_WOOD_STEP.sound(), 1.0f, 0.1f);
		world.playSoundEffect(x, y, z, BTWSounds.SQUID_DEATH.sound(), 0.5f, 0.1f);
		world.playSoundEffect(x, y, z, BTWSounds.WITCH_HURT.sound(), 0.25f, 0.1f);
	}
	
	public static boolean handleAddDimensionPower(World world, int x, int y, int z, EntityPlayer player,
			WarpingDeviceTile device, ItemStack heldStack) {
		if (heldStack != null && heldStack.getItem() == SWAdditions.dimensionalCore && device.isActive) {
			if (!world.isRemote) {
				WarpDeviceInfo deviceInfo = SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
						.getDevice(x, y, z, world.provider.dimensionId);
				
				if (deviceInfo != null && !deviceInfo.bInterDimension) {
					if (deviceInfo.bReceiver &&
							SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
									.findDestination(device.code, deviceInfo.dimensionID, true) != null) {
						player.sendChatToPlayer(ChatMessageComponent.createFromTranslationKey(
								"soulwarp.device.duplicateAnchor"));
						
						return true;
					}
					
					deviceInfo.bInterDimension = true;
					device.bInterDimension = true;
					
					if (!player.capabilities.isCreativeMode) {
						heldStack.stackSize--;
					}
					
					world.playSoundEffect(x, y + 3, z, BTWSounds.GEM_PLACE.sound(), 0.3f, 0.1f);
					world.playSoundEffect(x, y + 3, z, BTWSounds.GEM_BREAK.sound(), 0.3f, 0.2f);
					world.playSoundEffect(x, y + 3, z, BTWSounds.VILLAGER_PRIEST_INFUSE.sound(), 3f, 1.75f);
					
					Packet packet = device.getDescriptionPacket();
					((EntityPlayerMP) player).playerNetServerHandler.sendPacket(packet);
				}
			}
			
			return true;
		}
		
		return false;
	}
	
	public static void dropAllManuscripts(World world, int x, int y, int z, WarpingDeviceTile device) {
		for (int i = 2; i < 6; i++) {
			dropEmbeddedManuscript(world, x, y, z, i, device, i - 2);
		}
		
		if (device.isActive) {
			world.playSoundEffect(x, y + 1, z, BTWSounds.GEM_BREAK.sound(), 0.3f, 0.1f);
			world.playSoundEffect(x, y + 1, z, BTWSounds.GEM_BREAK.sound(), 0.3f, 0.2f);
			world.playSoundEffect(x, y + 1, z, BTWSounds.SOUL_POSSESSION_COMPLETE.sound(), 0.5f, 0.5f);
			world.playSoundEffect(x, y + 1, z, BTWSounds.SOUL_SCREAM.sound(), 1f, 0.1f);
		}
	}
	
	@Override
	public TileEntity createNewTileEntity(World par1World) {
		return new ObeliskTileEntity();
	}
	
	@Override
	public void breakBlock(World world, int i, int j, int k, int l, int m) {
		super.breakBlock(world, i, j, k, l, m);
		world.notifyBlocksOfNeighborChange(i, j, k, 0);
		
		SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST).removeDeviceAt(i, j, k, world.provider.dimensionId);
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
	public int idDropped(int par1, Random par2Random, int par3) {
		return 0;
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
				if (handleRemoveCode(world, x, y, z, player, iFacing, device, sideMeta, 0)) return true;
				
				if (handleAddCodeDormant(world, x, y, z, player, iFacing, device, sideMeta, heldStack)) return true;
			}
			else {
				if (handleRemoveCode(world, x, y, z, player, iFacing, device, sideMeta, 0)) return true;
				
				if (handleAddCode(world, x, y, z, player, iFacing, device, sideMeta, heldStack)) return true;
				
				if (handleAddDimensionPower(world, x, y, z, player, device, heldStack)) return true;
				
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
	public void onBlockHarvested(World world, int x, int y, int z, int meta, EntityPlayer player) {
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
				
				dropAllManuscripts(world, x, y, z, device);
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
	
	@Override
	public void randomDisplayTick(World world, int x, int y, int z, Random rand) {
		if (world.getBlockTileEntity(x, y, z) instanceof ObeliskTileEntity device && device.isActive) {
			if (rand.nextInt(40) == 0) {
				world.playSound((double) x + 0.5,
								(double) y + 0.5,
								(double) z + 0.5,
								"portal.portal",
								0.35f,
								rand.nextFloat() * 0.2f + 0.1f,
								false);
			}
			
			for (int var6 = 0; var6 < 4; ++var6) {
				float v = (rand.nextFloat() * 1.5f) - 0.75f;
				float v1 = (rand.nextFloat() * 3.0f) + 1.0f;
				float v2 = (rand.nextFloat() * 1.5f) - 0.75f;
				
				double destX = (float)x + 0.5 + v;
				double destY = (float)y - 0.75 + v1;
				double destZ = (float)z + 0.5 + v2;

				EntityFX particleEntity = new EntityReddustFX(world, destX, destY, destZ, 0f, 1, 1);
				particleEntity.setRBGColorF(rand.nextFloat(), 0, 0);
				
				Minecraft.getMinecraft().effectRenderer.addEffect(particleEntity);
			}
			
			if (device.bInterDimension) {
				double yOff = (Math.cos(Minecraft.getMinecraft().thePlayer.ticksExisted / 40.0f + device.unique) - 1.25) * 0.1f;
				
				for (int var6 = 0; var6 < 2; ++var6) {
					float v = (rand.nextFloat() * 1.5f) - 0.75f;
					float v1 = (rand.nextFloat() * 0.5f) + 0.25f;
					float v2 = (rand.nextFloat() * 1.5f) - 0.75f;
					
					double destX = (float) x + 0.5 + v;
					double destY = (float) y + 3.5 + yOff + v1;
					double destZ = (float) z + 0.5 + v2;
					
					double dx = -v * 0.9;
					double dy = -v1;
					double dz = -v2 * 0.9;
					
					EntityFX particleEntity = new EntityEnchantmentTableParticleFX(world,
																				   destX,
																				   destY,
																				   destZ,
																				   dx,
																				   dy,
																				   dz);
					particleEntity.setRBGColorF(rand.nextFloat() * 0.25f + 0.5f,
												rand.nextFloat() * 0.5f,
												rand.nextFloat() * 0.25f + 0.5f);
					
					Minecraft.getMinecraft().effectRenderer.addEffect(particleEntity);
				}
			}
		}
	}
}
