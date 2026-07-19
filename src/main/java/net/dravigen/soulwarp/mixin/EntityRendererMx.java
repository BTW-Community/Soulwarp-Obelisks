package net.dravigen.soulwarp.mixin;

import net.minecraft.src.EntityRenderer;
import net.minecraft.src.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMx {
	@Shadow
	private Minecraft mc;
	
	@Shadow
	private float farPlaneDistance;
	
	@Shadow
	private float fogColorRed;
	
	@Shadow
	private float fogColorGreen;
	
	@Shadow
	private float fogColorBlue;
	/*
	@Inject(method = "updateFogColor", at = @At(value = "TAIL"))
	private void a(float par1, CallbackInfo ci) {
		if (this.mc.thePlayer instanceof ITeleportingEntity entity && entity.sw_$getIsTeleporting()) {
			WorldClient var2 = this.mc.theWorld;
			EntityLivingBase var3 = this.mc.renderViewEntity;
			
			double var14 = (var3.lastTickPosY + (var3.posY - var3.lastTickPosY) * (double) par1) *
					var2.provider.getVoidFogYFactor();
			
			var14 = var14 * (float) entity.sw_$getExpCost() / (entity.sw_$getTotalCost() * 2);
			
			if (var14 < 1.0) {
				if (var14 < 0.0) {
					var14 = 0.0;
				}
				
				var14 *= var14;
				this.fogColorRed = (float) ((double) this.fogColorRed * var14);
				this.fogColorGreen = (float) ((double) this.fogColorGreen * var14);
				this.fogColorBlue = (float) ((double) this.fogColorBlue * var14);
			}
		}
	}
	
	@Inject(method = "setupFog", at = @At(value = "INVOKE", target = "Lnet/minecraft/src/ActiveRenderInfo;getBlockIdAtEntityViewpoint(Lnet/minecraft/src/World;Lnet/minecraft/src/EntityLivingBase;F)I"))
	private void setupFog(int par1, float par2, CallbackInfo ci) {
		if (this.mc.thePlayer instanceof ITeleportingEntity entity && entity.sw_$getIsTeleporting()) {
			float var6 = 5.0f + (this.farPlaneDistance - 5.0f) * (1.0f - (float)entity.sw_$getExpCost() / entity.sw_$getTotalCost());
			
			GL11.glFogi(2917, 9729);
			if (par1 < 0) {
				GL11.glFogf(2915, 0.0f);
				GL11.glFogf(2916, var6 * 0.8f);
			} else {
				GL11.glFogf(2915, var6 * 0.25f);
				GL11.glFogf(2916, var6);
			}
			if (GLContext.getCapabilities().GL_NV_fog_distance) {
				GL11.glFogi(34138, 34139);
			}
		}
	}*/
}
