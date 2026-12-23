package net.dravigen.soulwarp.mixin;

import net.dravigen.soulwarp.SoulwarpAddon;
import net.minecraft.src.FontRenderer;
import net.minecraft.src.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FontRenderer.class)
public abstract class FontRendererMx {
	@Inject(method = "drawString(Ljava/lang/String;IIIZ)I", at = @At("HEAD"), cancellable = true)
	private void replaceSpecialString(String string, int par2, int par3, int par4, boolean par5,
			CallbackInfoReturnable<Integer> cir) {
		if ((Object) this == Minecraft.getMinecraft().standardGalacticFontRenderer) return;
		
		if (string.contains(SoulwarpAddon.specialKey)) {
			cir.setReturnValue(Minecraft.getMinecraft().standardGalacticFontRenderer.drawString(string.replace(
					SoulwarpAddon.specialKey,
					""), par2, par3, par4, par5));
		}
	}
}
