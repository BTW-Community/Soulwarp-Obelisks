package net.dravigen.soulwarp.render;

import net.dravigen.soulwarp.tileEntity.WarpingDeviceTile;
import net.minecraft.src.*;
import org.lwjgl.opengl.GL11;

import java.util.function.Function;

public class WarpAnchorRenderer extends TileEntitySpecialRenderer {
	private final WarpAnchorModel model = new WarpAnchorModel();
	private final ResourceLocation activeLetterTexture = new ResourceLocation("soulwarp",
																			  "textures/blocks/gold_letters.png");
	private final ResourceLocation letterOutlineTexture = new ResourceLocation("soulwarp",
																			   "textures/blocks/letters_outline.png");
	private final ResourceLocation slotTexture = new ResourceLocation("soulwarp", "textures/blocks/slot.png");
	private final ResourceLocation slotOutlineTexture = new ResourceLocation("soulwarp",
																			 "textures/blocks/slot_outline.png");
	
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
		
		GL11.glPushMatrix();
		
		Tessellator tess = Tessellator.instance;
		
		Function<Double, Double[][][]> offsets = off -> new Double[][][]{
				{{1.0, off}, {1.0, off}, {0.0, off}, {0.0, off}},
				{{0.0, off}, {0.0, off}, {1.0, off}, {1.0, off}},
				{{off, 0.0}, {off, 0.0}, {off, 1.0}, {off, 1.0}},
				{{off, 1.0}, {off, 1.0}, {off, 0.0}, {off, 0.0}},
				};
		
		double baseSideOff = 0.95 / 16f;
		double baseYoff;
		double sideOff;
		Double[][] offset;
		boolean emptySide;
		ResourceLocation letter;
		ResourceLocation outline;
		double textureOff;
		double textureXSize;
		
		for (int i = 0; i < 4; i++) {
			sideOff = i % 2 == 1 ? 1 - baseSideOff : baseSideOff;
			offset = offsets.apply(sideOff)[i];
			emptySide = device.code[i] == -1;
			letter = emptySide ? slotTexture : activeLetterTexture;
			outline = emptySide ? slotOutlineTexture : letterOutlineTexture;
			textureXSize = emptySide ? 16 : 128;
			textureOff = emptySide ? 0 : device.code[i] * 16;
			baseYoff = emptySide ? 3.0 / 16 : 4.0 / 16.0;
			
			this.bindTexture(letter);
			tess.startDrawingQuads();
			tess.addVertexWithUV(x + offset[0][0], y + 1 - baseYoff, z + offset[0][1], textureOff / textureXSize, 0);
			tess.addVertexWithUV(x + offset[1][0], y - baseYoff, z + offset[1][1], textureOff / textureXSize, 1);
			tess.addVertexWithUV(x + offset[2][0], y - baseYoff, z + offset[2][1], (textureOff + 16) / textureXSize, 1);
			tess.addVertexWithUV(x + offset[3][0],
								 y + 1 - baseYoff,
								 z + offset[3][1],
								 (textureOff + 16) / textureXSize,
								 0);
			tess.draw();
			
			this.bindTexture(outline);
			GL11.glEnable(GL11.GL_BLEND);
			GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
			GL11.glColor4d(1.0, 1.0, 1.0, 75.0 / 255.0);
			tess.startDrawingQuads();
			tess.addVertexWithUV(x + offset[0][0], y + 1 - baseYoff, z + offset[0][1], textureOff / textureXSize, 0);
			tess.addVertexWithUV(x + offset[1][0], y - baseYoff, z + offset[1][1], textureOff / textureXSize, 1);
			tess.addVertexWithUV(x + offset[2][0], y - baseYoff, z + offset[2][1], (textureOff + 16) / textureXSize, 1);
			tess.addVertexWithUV(x + offset[3][0],
								 y + 1 - baseYoff,
								 z + offset[3][1],
								 (textureOff + 16) / textureXSize,
								 0);
			tess.draw();
			GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
			GL11.glDisable(GL11.GL_BLEND);
		}
		
		GL11.glPopMatrix();
		
		if (device.bInterDimension) {
			GL11.glPushMatrix();
			float thickness = 0.0625f;
			EntityClientPlayerMP player = Minecraft.getMinecraft().thePlayer;
			float v = player.ticksExisted / 40.0f + device.unique;
			double yOff = (Math.cos(v) + 0.75) * 0.025f;
			GL11.glTranslatef((float) x + 0.5f, (float) (y + 0.35 + 8 / 16.0 + yOff), (float) z + 0.5F);
			
			double dx = player.posX - (device.xCoord + 0.5);
			double dz = player.posZ - (device.zCoord + 0.5);
			
			double angleXZ = Math.toDegrees(Math.atan2(dz, dx));
			
			GL11.glRotated(-angleXZ - 90, 0.0F, 1.0F, 0.0F);
			
			GL11.glRotated(90, 1.0F, 0.0F, 0.0F);
			
			GL11.glScalef(0.75f, 0.75f, 0.75f);
			GL11.glTranslated(-0.5 + 1 / 32.0, -8 / 16.0, thickness / 2);
			
			this.bindTexture(new ResourceLocation("minecraft", "textures/items/ender_eye.png"));
			
			GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
			ItemRenderer.renderItemIn2D(tess, 1, 0, 0, 1, 16, 16, thickness);
			
			
			GL11.glPopMatrix();
		}
	}
}
