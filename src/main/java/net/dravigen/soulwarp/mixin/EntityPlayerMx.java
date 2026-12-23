package net.dravigen.soulwarp.mixin;

import api.inventory.InventoryUtils;
import api.world.BlockPos;
import btw.item.BTWItems;
import btw.util.BTWSounds;
import net.dravigen.soulwarp.SoulwarpAddon;
import net.dravigen.soulwarp.api.SWWorldData;
import net.dravigen.soulwarp.api.WarpDeviceInfo;
import net.dravigen.soulwarp.block.ObeliskBlock;
import net.dravigen.soulwarp.block.ObeliskInvBlock;
import net.dravigen.soulwarp.block.WarpAnchorBlock;
import net.dravigen.soulwarp.interfaces.ITeleportingEntity;
import net.dravigen.soulwarp.tileEntity.WarpingDeviceTile;
import net.minecraft.server.MinecraftServer;
import net.minecraft.src.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;

@Mixin(EntityPlayer.class)
public abstract class EntityPlayerMx extends EntityLivingBase implements ITeleportingEntity {
	@Shadow
	public PlayerCapabilities capabilities;
	@Unique
	boolean isTeleporting = false;
	@Unique
	int expCost = 0;
	@Unique
	int totalCost = 0;
	@Unique
	double teleportPosX = 0;
	@Unique
	double teleportPosY = 0;
	@Unique
	double teleportPosZ = 0;
	@Unique
	int teleportDimensionID = 0;
	@Unique
	boolean bDimensionTeleport = false;
	
	@Unique
	BlockPos obeliskPos = new BlockPos();
	
	public EntityPlayerMx(World par1World) {
		super(par1World);
	}
	
	@Shadow
	public abstract void addExperienceLevel(int par1);
	
	@Override
	public void sw_$teleport(int dimensionID, boolean bInterDimension, int xOb, int yOb, int zOb, double xDest,
			double yDest, double zDest, int expCost) {
		this.isTeleporting = true;
		teleportPosX = xDest;
		teleportPosY = yDest;
		teleportPosZ = zDest;
		this.obeliskPos = new BlockPos(xOb, yOb, zOb);
		this.expCost = expCost;
		this.totalCost = expCost;
		this.teleportDimensionID = dimensionID;
		this.bDimensionTeleport = bInterDimension;
	}
	
	@Override
	public boolean sw_$getIsTeleporting() {
		return this.isTeleporting;
	}
	
	@Override
	public int sw_$getTotalCost() {
		return this.totalCost;
	}
	
	@Override
	public BlockPos sw_$getCoords() {
		return obeliskPos;
	}
	
	@Inject(method = "onUpdate", at = @At("HEAD"))
	private void onUpdate(CallbackInfo ci) {
		
		if ((Object) this instanceof EntityPlayerMP playerMP) {
			Vec3 playerEyePosition = this.getPosition(1).addVector(0, this.getEyeHeight(), 0);
			Vec3 lookVector = this.getLook(1);
			Vec3 endVector = playerEyePosition.addVector(lookVector.xCoord * 5,
														 lookVector.yCoord * 5,
														 lookVector.zCoord * 5);
			MovingObjectPosition mop = worldObj.mouseOverRayTrace(playerEyePosition, endVector);
			
			if (mop != null) {
				int x = mop.blockX;
				int y = mop.blockY;
				int z = mop.blockZ;
				
				Block block = Block.blocksList[worldObj.getBlockId(x, y, z)];
				
				if (block instanceof ObeliskBlock ||
						block instanceof ObeliskInvBlock ||
						block instanceof WarpAnchorBlock) {
					if (block instanceof ObeliskInvBlock) {
						y -= worldObj.getBlockMetadata(x, y, z) == 0 ? 1 : 2;
					}
					
					WarpingDeviceTile device = (WarpingDeviceTile) worldObj.getBlockTileEntity(x, y, z);
					
					if (device != null &&
							(block instanceof ObeliskBlock || block instanceof ObeliskInvBlock) &&
							device.isActive) {
						WarpDeviceInfo senderInfo = SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
								.getDevice(x, y, z, worldObj.provider.dimensionId);
						
						if (senderInfo != null) {
							try {
								NBTTagCompound sendTag = new NBTTagCompound();
								senderInfo.writeToNBT(sendTag);
								sendTag.setBoolean("bReceiver", false);
								
								ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
								
								try (DataOutputStream dataOutputStream = new DataOutputStream(new GZIPOutputStream(
										byteArrayOutputStream))) {
									CompressedStreamTools.write(sendTag, dataOutputStream);
								}
								
								Packet250CustomPayload packet = new Packet250CustomPayload(SoulwarpAddon.warpDeviceInfoChannel,
																						   byteArrayOutputStream.toByteArray());
								playerMP.playerNetServerHandler.sendPacket(packet);
							} catch (IOException e) {
								throw new RuntimeException(e);
							}
							
							try {
								WarpDeviceInfo destInfo = SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
										.findDestination(senderInfo);

								ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
								
								NBTTagCompound receiveTag = new NBTTagCompound();
								
								if (destInfo != null) {
									destInfo.writeToNBT(receiveTag);
									receiveTag.setBoolean("bReceiver", true);
								}
								else {
									receiveTag.setBoolean("empty", true);
								}
								
								try (DataOutputStream dataOutputStream = new DataOutputStream(new GZIPOutputStream(
										byteArrayOutputStream))) {
									CompressedStreamTools.write(receiveTag, dataOutputStream);
								}
								
								Packet250CustomPayload packet = new Packet250CustomPayload(SoulwarpAddon.warpDeviceInfoChannel,
																						   byteArrayOutputStream.toByteArray());
								playerMP.playerNetServerHandler.sendPacket(packet);
							} catch (IOException e) {
								throw new RuntimeException(e);
							}
						}
					}
				}
			}
		}
		
		if (this.isTeleporting) {
			if (this.getDistance(obeliskPos.x, obeliskPos.y, obeliskPos.z) > 5) {
				breakWarp();
			}
			else {
				if (!this.worldObj.isRemote && !bDimensionTeleport && this.worldObj instanceof WorldServer server) {
					server.theChunkProviderServer.loadChunk(obeliskPos.x >> 4, obeliskPos.z >> 4);
				}
				
				if (this.capabilities.isCreativeMode) {
					teleport();
				}
				else if (this.ticksExisted % 20 == 0) {
					expCost--;
					
					if (!this.worldObj.isRemote) this.addExperienceLevel(-1);
					
					if (expCost <= 0) {
						teleport();
					}
					else if (!this.worldObj.isRemote) {
						float par4 = (float) (expCost * 2.5) / totalCost;
						this.worldObj.playSoundAtEntity(this,
														"random.levelup",
														0.1f + 0.25f * (1 - (float) (expCost) / totalCost),
														par4);
					}
				}
				
				if (worldObj.isRemote) {
					if (this.ticksExisted % 5 == 0) {
						for (int i = 0; i < 10; i++) {
							Vec3 velocity = Vec3.createVectorHelper(this.posX - obeliskPos.x,
																	this.posY - obeliskPos.y,
																	this.posZ - obeliskPos.z);
							
							double v1 = this.rand.nextDouble(0.8) - 0.4;
							double v2 = this.rand.nextDouble(1.75) - 1.0;
							double v3 = this.rand.nextDouble(0.8) - 0.4;
							
							worldObj.spawnParticle("enchantmenttable",
												   obeliskPos.x + 0.5,
												   obeliskPos.y + 2,
												   obeliskPos.z + 0.5,
												   velocity.xCoord - 0.5 + v1,
												   velocity.yCoord - 2.5 + v2,
												   velocity.zCoord - 0.5 + v3);
						}
					}
				}
				else {
					float v = (float) ((Math.sin(this.ticksExisted / 15f) + 1) * 0.5 +
							(Math.cos(this.ticksExisted / 10f) + 1) * 0.5);
					
					this.worldObj.playSoundAtEntity(this, BTWSounds.SOUL_SPREAD.sound(), 0.5f, v);
				}
				
				this.addPotionEffect(new PotionEffect(Potion.blindness.getId(), 25, 1));
			}
		}
		
	}
	
	@Unique
	private void breakWarp() {
		this.worldObj.playSoundAtEntity(this, BTWSounds.GEM_BREAK.sound(), 0.3f, 0.1f);
		this.worldObj.playSoundAtEntity(this, BTWSounds.GEM_BREAK.sound(), 0.3f, 0.2f);
		this.worldObj.playSoundAtEntity(this, BTWSounds.SOUL_POSSESSION_COMPLETE.sound(), 0.5f, 0.5f);
		this.resetTeleport();
	}
	
	@Inject(method = "damageEntity", at = @At("HEAD"))
	private void breakTeleportOnDamage(DamageSource par1DamageSource, float par2, CallbackInfo ci) {
		if (this.isTeleporting) {
			breakWarp();
		}
	}
	
	@Unique
	private void teleport() {
		if ((Object) this instanceof EntityPlayerMP playerMP) {
			World world;
			if (bDimensionTeleport) {
				world = transferPlayerToDimension(playerMP, teleportDimensionID);
				InventoryUtils.consumeItemsInInventory(playerMP.inventory,
													   BTWItems.soulUrn.itemID,
													   0,
													   SoulwarpAddon.dimensionTravelUrnCost);
			}
			else {
				this.setPositionAndUpdate(teleportPosX, teleportPosY, teleportPosZ);
				world = this.worldObj;
			}
			
			world.playSoundAtEntity(this, BTWSounds.ENDERMAN_CHANGE_DIMENSION.sound(), 1.0f, 0.1f);
			world.playSoundAtEntity(this, BTWSounds.SOUL_POSSESSION_COMPLETE.sound(), 1.0f, 0.1f);
			world.playSoundAtEntity(this, BTWSounds.SOUL_POSSESSION_COMPLETE.sound(), 0.5f, 3.0f);
			world.playSoundAtEntity(this, BTWSounds.SOUL_SCREAM.sound(), 2.0f, 3.0f);
			world.playSoundAtEntity(this, BTWSounds.SOUL_SCREAM.sound(), 2.0f, 0.1f);
			world.playSoundAtEntity(this, BTWSounds.VILLAGER_PRIEST_INFUSE.sound(), 2.0f, 1.5f);
			
			this.resetTeleport();
		}
	}
	
	@Unique
	private void resetTeleport() {
		this.isTeleporting = false;
		this.bDimensionTeleport = false;
		this.expCost = 0;
	}
	
	@Unique
	public World transferPlayerToDimension(EntityPlayerMP playerMP, int dimID) {
		ServerConfigurationManager manager = MinecraftServer.getServer().getConfigurationManager();
		
		WorldServer originDim = MinecraftServer.getServer().worldServerForDimension(playerMP.dimension);
		playerMP.dimension = dimID;
		WorldServer destDim = MinecraftServer.getServer().worldServerForDimension(playerMP.dimension);
		playerMP.playerNetServerHandler.sendPacketToPlayer(new Packet9Respawn(playerMP.dimension,
																			  (byte) playerMP.worldObj.difficultySetting,
																			  destDim.getWorldInfo().getTerrainType(),
																			  destDim.getHeight(),
																			  playerMP.theItemInWorldManager.getGameType()));
		originDim.removePlayerEntityDangerously(playerMP);
		playerMP.isDead = false;
		transferEntityToWorld(playerMP, destDim);
		manager.func_72375_a(playerMP, originDim);
		playerMP.playerNetServerHandler.setPlayerLocation(playerMP.posX,
														  playerMP.posY,
														  playerMP.posZ,
														  playerMP.rotationYaw,
														  playerMP.rotationPitch);
		playerMP.theItemInWorldManager.setWorld(destDim);
		manager.updateTimeAndWeatherForPlayer(playerMP, destDim);
		manager.syncPlayerInventory(playerMP);
		
		for (Object var7 : playerMP.getActivePotionEffects()) {
			playerMP.playerNetServerHandler.sendPacketToPlayer(new Packet41EntityEffect(playerMP.entityId,
																						(PotionEffect) var7));
		}
		
		playerMP.flagAllWatchedObjectsDirty();
		playerMP.timeOfLastDimensionSwitch = destDim.getWorldTime();
		
		return destDim;
	}
	
	
	@Unique
	public void transferEntityToWorld(Entity player, WorldServer destDim) {
		double destX = teleportPosX;
		double destZ = teleportPosZ;
		
		if (player.isEntityAlive()) {
			player.setLocationAndAngles(destX, teleportPosY, destZ, 90, 0);
			destDim.spawnEntityInWorld(player);
			destDim.updateEntityWithOptionalForce(player, false);
		}
		
		player.setWorld(destDim);
	}
}
