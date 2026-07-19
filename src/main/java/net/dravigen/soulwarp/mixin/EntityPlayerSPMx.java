package net.dravigen.soulwarp.mixin;

import net.dravigen.soulwarp.interfaces.ITeleportingEntity;
import net.minecraft.src.EntityPlayerSP;
import net.minecraft.src.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityPlayerSP.class)
public abstract class EntityPlayerSPMx {
	
	@Shadow
	protected Minecraft mc;
	@Unique
	float fov = 1;
	
	@Inject(method = "updateGloomFOVMultiplier", at = @At("RETURN"), cancellable = true)
	private void updateGloomFOVMultiplier(CallbackInfoReturnable<Float> cir) {
		if (this instanceof ITeleportingEntity teleporting) {
			if (teleporting.sw_$getIsTeleporting()) {
				this.fov += 0.5f / teleporting.sw_$getTotalCost() / 40;
				
				if (this.fov > 1.5f) {
					this.fov = 1.5f;
				}
			}
			else {
				this.fov = 1;
			}
			
			cir.setReturnValue(Math.min(fov * cir.getReturnValue(), 1.5F));
		}
	}
}
