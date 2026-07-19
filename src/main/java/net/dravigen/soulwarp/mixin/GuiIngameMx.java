package net.dravigen.soulwarp.mixin;

import net.dravigen.soulwarp.SoulwarpAddon;
import net.dravigen.soulwarp.api.SWWorldData;
import net.dravigen.soulwarp.api.WarpDeviceInfo;
import net.dravigen.soulwarp.block.ObeliskBlock;
import net.dravigen.soulwarp.block.ObeliskInvBlock;
import net.dravigen.soulwarp.block.WarpAnchorBlock;
import net.dravigen.soulwarp.interfaces.ITeleportingEntity;
import net.dravigen.soulwarp.tileEntity.WarpAnchorTileEntity;
import net.dravigen.soulwarp.tileEntity.WarpingDeviceTile;
import net.minecraft.src.*;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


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
		
		if (objectMouseOver != null) {
			if (objectMouseOver.typeOfHit == EnumMovingObjectType.TILE) {
				int x = objectMouseOver.blockX;
				int y = objectMouseOver.blockY;
				int z = objectMouseOver.blockZ;
				
				Block block = Block.blocksList[this.mc.theWorld.getBlockId(x, y, z)];
				
				
				if (block instanceof ObeliskBlock ||
						block instanceof ObeliskInvBlock ||
						block instanceof WarpAnchorBlock) {
					if (block instanceof ObeliskInvBlock) {
						y -= this.mc.theWorld.getBlockMetadata(x, y, z) == 0 ? 1 : 2;
					}
					
					WarpingDeviceTile device = (WarpingDeviceTile) this.mc.theWorld.getBlockTileEntity(x, y, z);
					
					if (device == null) return;
					
					if (this.mc.thePlayer.isSneaking() && objectMouseOver.sideHit - 2 >= 0) {
						
						int index = device.isDormant ? device.dormantCode[objectMouseOver.sideHit - 2] : device.code[objectMouseOver.sideHit - 2];

						if (index != -1) {
							text.append(SoulwarpAddon.specialKey);
							text.append(SoulwarpAddon.letterCodes.get(index));
						}
						else {
							text.append(I18n.getString("soulwarp.device.noCharacter"));
						}
					}
					else if (device.isActive && (block instanceof ObeliskBlock || block instanceof ObeliskInvBlock)) {
						WarpDeviceInfo destinationDevice = this.mc.theWorld.getData(SWWorldData.WARP_DEVICES_LIST)
								.findDestination(device.code);
						
						if (destinationDevice != null) {
							int expCost = MathHelper.ceiling_double_int(Math.sqrt(Math.pow(Math.abs(x -
																											destinationDevice.posX),
																						   2) +
																						  Math.pow(Math.abs(y -
																													destinationDevice.posY),
																								   2) +
																						  Math.pow(Math.abs(z -
																													destinationDevice.posZ),
																								   2)) / 100);
							
							text.append(I18n.getStringParams("soulwarp.device.expCost", expCost));
						}
						else {
							text.append(I18n.getStringParams("soulwarp.device.noAnchor"));
						}
					}
					else if (device.isDormant) {
						text.append(I18n.getStringParams("soulwarp.device.dormant"));
					}
				}
			}
		}
		
		if (this.mc.thePlayer instanceof ITeleportingEntity teleporting) {
			if (teleporting.sw_$getIsTeleporting()) {
				text = new StringBuilder(I18n.getStringParams("soulwarp.device.teleport"));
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
		var8.drawStringWithShadow(string, x1, y1, 0xFFFFFF + (brightness << 24));
		GL11.glDisable(3042);
		GL11.glPopMatrix();
		
	}
}
