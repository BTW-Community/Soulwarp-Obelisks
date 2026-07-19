package net.dravigen.soulwarp.render;

import net.dravigen.soulwarp.tileEntity.WarpingDeviceTile;
import net.minecraft.src.ResourceLocation;
import net.minecraft.src.TileEntity;
import net.minecraft.src.TileEntitySpecialRenderer;
import org.lwjgl.opengl.GL11;

public class WarpAnchorRenderer extends TileEntitySpecialRenderer {
	private final WarpAnchorModel model = new WarpAnchorModel();
	
	@Override
	public void renderTileEntityAt(TileEntity tileEntity, double x, double y, double z, float partialTicks) {
		GL11.glPushMatrix();
		GL11.glTranslatef((float) x + 0.5F, (float) y + 1.5F, (float) z + 0.5F);
		GL11.glRotatef(180F, 0.0F, 0.0F, 1.0F);
		
		WarpingDeviceTile device = (WarpingDeviceTile) tileEntity;
		
		this.bindTexture(new ResourceLocation("soulwarp:textures/blocks/" +
													  device.getBlockType()
															  .getBlockTexture(device.worldObj,
																			   device.xCoord,
																			   device.yCoord,
																			   device.zCoord,
																			   0)
															  .getIconName()
															  .split("soulwarp:")[1] +
													  ".png"));
		
		this.model.render(null, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F);
		
		GL11.glPopMatrix();
	}
}
