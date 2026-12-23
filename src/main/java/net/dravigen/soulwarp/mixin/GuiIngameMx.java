package net.dravigen.soulwarp.mixin;

import api.inventory.InventoryUtils;
import api.world.BlockPos;
import btw.item.BTWItems;
import net.dravigen.soulwarp.SoulwarpAddon;
import net.dravigen.soulwarp.api.WarpDeviceInfo;
import net.dravigen.soulwarp.block.ObeliskBlock;
import net.dravigen.soulwarp.block.ObeliskInvBlock;
import net.dravigen.soulwarp.block.WarpAnchorBlock;
import net.dravigen.soulwarp.interfaces.ITeleportingEntity;
import net.dravigen.soulwarp.tileEntity.WarpingDeviceTile;
import net.minecraft.src.*;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Arrays;

@Mixin(GuiIngame.class)
public abstract class GuiIngameMx {
	@Shadow
	@Final
	private Minecraft mc;
	
	@Shadow
	private int remainingHighlightTicks;
	
	@Shadow
	private ItemStack highlightingItemStack;
	
	@Inject(method = "renderGameOverlay", at = @At("TAIL"))
	private void renderExtraHighlight(float par1, boolean par2, int par3, int par4, CallbackInfo ci) {
		MovingObjectPosition objectMouseOver = this.mc.objectMouseOver;
		StringBuilder text = new StringBuilder();
		int color = 0xFFFFFF;
		
		if (objectMouseOver != null) {
			if (objectMouseOver.typeOfHit == EnumMovingObjectType.TILE) {
				int x = objectMouseOver.blockX;
				int y = objectMouseOver.blockY;
				int z = objectMouseOver.blockZ;
				
				WorldClient world = this.mc.theWorld;
				Block block = Block.blocksList[world.getBlockId(x, y, z)];
				
				if (this.mc.thePlayer.getDistance(x, y, z) <= 5 &&
						(block instanceof ObeliskBlock ||
						block instanceof ObeliskInvBlock ||
						block instanceof WarpAnchorBlock) ) {
					if (block instanceof ObeliskInvBlock) {
						y -= world.getBlockMetadata(x, y, z) == 0 ? 1 : 2;
					}
					
					WarpingDeviceTile device = (WarpingDeviceTile) world.getBlockTileEntity(x, y, z);
					
					if (device == null) return;
					
					if ((block instanceof ObeliskBlock || block instanceof ObeliskInvBlock)) {
						if (device.isActive) {
							WarpDeviceInfo deviceInfo = SoulwarpAddon.senderInfo;
							
							if (deviceInfo != null) {
								WarpDeviceInfo destinationDevice = SoulwarpAddon.receiverInfo;
								
								if (destinationDevice != null) {
									int expCost = MathHelper.ceiling_double_int(Math.sqrt(Math.pow(Math.abs(deviceInfo.posX -
																													destinationDevice.posX),
																								   2) +
																								  Math.pow(Math.abs(
																												   deviceInfo.posY -
																														   destinationDevice.posY),
																										   2) +
																								  Math.pow(Math.abs(
																												   deviceInfo.posZ -
																														   destinationDevice.posZ),
																										   2)) /
																						SoulwarpAddon.distancePerLvl);
									
									if (deviceInfo.bInterDimension) {
										expCost = SoulwarpAddon.dimensionTravelExpCost;
										text.append(I18n.getStringParams("soulwarp.device.dimensionCost",
																		 expCost,
																		 SoulwarpAddon.dimensionTravelUrnCost));
										
										if (!this.mc.thePlayer.capabilities.isCreativeMode &&
												(expCost > this.mc.thePlayer.experienceLevel ||
														InventoryUtils.countItemsInInventory(this.mc.thePlayer.inventory,
																							 BTWItems.soulUrn.itemID,
																							 0) <
																SoulwarpAddon.dimensionTravelUrnCost)) {
											color = 0xFF0000;
										}
									}
									else {
										text.append(I18n.getStringParams("soulwarp.device.expCost", expCost));
										
										if (!this.mc.thePlayer.capabilities.isCreativeMode &&
												expCost > this.mc.thePlayer.experienceLevel) {
											color = 0xFF0000;
										}
									}
								}
								else {
									text.append(I18n.getString("soulwarp.device.noAnchor"));
								}
							}
						}
						else if (device.isDormant) {
							text.append(I18n.getString("soulwarp.device.dormant"));
						}
					}
					
					if (this.mc.objectMouseOver.sideHit - 2 >= 0) {
						ItemStack heldStack = this.mc.thePlayer.getHeldItem();
						
						if (heldStack != null &&
								heldStack.getItem() == Item.enchantedBook &&
								Arrays.stream(device.code).anyMatch(value -> value == heldStack.getItemDamage())) {
							text = new StringBuilder(I18n.getString("soulwarp.device.duplicate"));
							color = 0xFF0000;
						}
					}
					
					if (text.isEmpty() && !device.isActive) {
						text = new StringBuilder(I18n.getStringParams("soulwarp.device.dormant.inactive"));
					}
				}
			}
		}
		else {
			SoulwarpAddon.senderInfo = null;
			SoulwarpAddon.receiverInfo = null;
		}
		
		if (this.mc.thePlayer instanceof ITeleportingEntity teleporting) {
			if (teleporting.sw_$getIsTeleporting()) {
				text = new StringBuilder(I18n.getStringParams("soulwarp.device.teleport"));
				
				BlockPos coords = teleporting.sw_$getCoords();
				
				if (this.mc.thePlayer.getDistance(coords.x, coords.y, coords.z) > 3.5) {
					text = new StringBuilder(I18n.getString("soulwarp.device.almostTooFar"));
					color = 0xFF0000;
				}
			}
		}
		
		ScaledResolution var5 = new ScaledResolution(mc.gameSettings, mc.displayWidth, mc.displayHeight);
		int var6 = var5.getScaledWidth();
		int var7 = var5.getScaledHeight();
		FontRenderer var8 = mc.fontRenderer;
		int brightness = 255;
		
		String string = text.toString();
		
		if (string.contains(SoulwarpAddon.specialKey)) {
			var8 = mc.standardGalacticFontRenderer;
			string = string.replace(SoulwarpAddon.specialKey, "");
		}
		
		int x1 = (var6 - var8.getStringWidth(string)) / 2;
		int y1 = var7 - 64 - var8.FONT_HEIGHT;
		
		if (!(this.remainingHighlightTicks > 0 && this.highlightingItemStack != null)) {
			y1 += 14;
		}
		
		if (!this.mc.playerController.shouldDrawHUD()) {
			y1 += 14;
		}
		
		GL11.glPushMatrix();
		GL11.glEnable(3042);
		GL11.glBlendFunc(770, 771);
		var8.drawStringWithShadow(string, x1, y1, color + (brightness << 24));
		GL11.glDisable(3042);
		GL11.glPopMatrix();
		
	}
	
	@Inject(method = "renderGameOverlay", at = @At(value = "INVOKE", target = "Lnet/minecraft/src/FontRenderer;drawStringWithShadow(Ljava/lang/String;III)I", ordinal = 0, shift = At.Shift.AFTER))
	private void addSpecialCharacterToManuscriptHighlight(float par1, boolean par2, int par3, int par4,
			CallbackInfo ci) {
		if (this.highlightingItemStack.getItem() instanceof ItemEnchantedBook) {
			FontRenderer font = this.mc.fontRenderer;
			
			String displayName = this.highlightingItemStack.getDisplayName();
			
			ScaledResolution resolution = new ScaledResolution(this.mc.gameSettings,
															   this.mc.displayWidth,
															   this.mc.displayHeight);
			int width = resolution.getScaledWidth();
			int height = resolution.getScaledHeight();
			int xOff = (width - font.getStringWidth(displayName)) / 2;
			int yOff = height - 59;
			int opacity;
			if (!this.mc.playerController.shouldDrawHUD()) {
				yOff += 14;
			}
			if ((opacity = (int) ((float) this.remainingHighlightTicks * 256.0f / 10.0f)) > 255) {
				opacity = 255;
			}
			if (opacity > 0) {
				GL11.glPushMatrix();
				GL11.glEnable(3042);
				GL11.glBlendFunc(770, 771);
				String character = " " +
						SoulwarpAddon.specialKey +
						SoulwarpAddon.letterCodes.get(this.highlightingItemStack.getItemDamage() >
															  SoulwarpAddon.letterCodes.size()
													  ? 0
													  : this.highlightingItemStack.getItemDamage());
				
				font.drawStringWithShadow(character,
										  xOff + font.getStringWidth(displayName),
										  yOff,
										  0xFFFFFF + (opacity << 24));
				GL11.glDisable(3042);
				GL11.glPopMatrix();
			}
		}
	}
}
