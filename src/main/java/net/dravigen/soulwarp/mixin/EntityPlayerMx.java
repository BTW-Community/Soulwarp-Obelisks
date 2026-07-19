package net.dravigen.soulwarp.mixin;

import api.world.BlockPos;
import btw.util.BTWSounds;
import net.dravigen.soulwarp.interfaces.ITeleportingEntity;
import net.minecraft.src.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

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
	BlockPos obeliskPos = new BlockPos();
	public EntityPlayerMx(World par1World) {
		super(par1World);
	}

	@Shadow
	public abstract void addExperienceLevel(int par1);
	
	@Override
	public void sw_$teleport(int xOb, int yOb, int zOb, double xDest, double yDest, double zDest, int expCost) {
		this.isTeleporting = true;
		teleportPosX = xDest;
		teleportPosY = yDest;
		teleportPosZ = zDest;
		this.obeliskPos = new BlockPos(xOb, yOb, zOb);
		this.expCost = expCost;
		this.totalCost = expCost;
	}
	
	@Override
	public boolean sw_$getIsTeleporting() {
		return this.isTeleporting;
	}
	
	@Override
	public int sw_$getExpCost() {
		return this.expCost;
	}
	
	@Override
	public int sw_$getTotalCost() {
		return this.totalCost;
	}
	
	
	@Inject(method = "onUpdate", at = @At("HEAD"))
	private void onUpdate(CallbackInfo ci) {
		if (this.isTeleporting) {
			if (this.getDistance(obeliskPos.x, obeliskPos.y, obeliskPos.z) > 5) {
				breakWarp();
			}
			else {
				if (!this.worldObj.isRemote && this.worldObj instanceof WorldServer server) {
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
		if (!this.worldObj.isRemote) {
			this.setPositionAndUpdate(teleportPosX, teleportPosY, teleportPosZ);
			this.worldObj.playSoundAtEntity(this, BTWSounds.ENDERMAN_CHANGE_DIMENSION.sound(), 1.0f, 0.1f);
			this.worldObj.playSoundAtEntity(this, BTWSounds.SOUL_POSSESSION_COMPLETE.sound(), 1.0f, 0.1f);
			this.worldObj.playSoundAtEntity(this, BTWSounds.SOUL_POSSESSION_COMPLETE.sound(), 0.5f, 3.0f);
			this.resetTeleport();
		}
	}
	
	@Unique
	private void resetTeleport() {
		this.isTeleporting = false;
		this.expCost = 0;
	}
}
