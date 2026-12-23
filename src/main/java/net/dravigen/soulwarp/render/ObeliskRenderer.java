package net.dravigen.soulwarp.render;

import net.dravigen.soulwarp.tileEntity.ObeliskTileEntity;
import net.minecraft.src.ResourceLocation;
import net.minecraft.src.Tessellator;
import net.minecraft.src.TileEntity;
import net.minecraft.src.TileEntitySpecialRenderer;
import org.lwjgl.opengl.GL11;

import java.util.function.Function;

public class ObeliskRenderer extends TileEntitySpecialRenderer {
	private final ObeliskModel model = new ObeliskModel();
	private final ResourceLocation activeLetterTexture = new ResourceLocation("soulwarp",
																			  "textures/blocks/gold_letters.png");
	private final ResourceLocation dormantLetterTexture = new ResourceLocation("soulwarp",
																			   "textures/blocks/empty_letters.png");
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
		
		ObeliskTileEntity obelisk = (ObeliskTileEntity) tileEntity;
		
		this.bindTexture(new ResourceLocation("soulwarp:textures/blocks/" +
													  obelisk.getBlockType()
															  .getBlockTexture(obelisk.worldObj,
																			   obelisk.xCoord,
																			   obelisk.yCoord,
																			   obelisk.zCoord,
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
		
		double baseSideOff = 1.95 / 16f;
		double sideOff;
		Double[][] offset;
		boolean emptySide;
		ResourceLocation letter;
		ResourceLocation outline;
		double textureOff;
		double textureXSize;
		boolean isDormant = obelisk.isDormant;
		
		for (int i = 0; i < 4; i++) {
			sideOff = i % 2 == 1 ? 1 - baseSideOff : baseSideOff;
			offset = offsets.apply(sideOff)[i];
			emptySide = obelisk.code[i] == -1;
			letter = emptySide ? isDormant ? dormantLetterTexture : slotTexture : activeLetterTexture;
			outline = emptySide && !isDormant ? slotOutlineTexture : letterOutlineTexture;
			textureXSize = emptySide && !isDormant ? 16 : 128;
			textureOff = emptySide ? isDormant ? obelisk.dormantCode[i] * 16 : 0 : obelisk.code[i] * 16;
			
			this.bindTexture(letter);
			tess.startDrawingQuads();
			tess.addVertexWithUV(x + offset[0][0], y + 2, z + offset[0][1], textureOff / textureXSize, 0);
			tess.addVertexWithUV(x + offset[1][0], y + 1, z + offset[1][1], textureOff / textureXSize, 1);
			tess.addVertexWithUV(x + offset[2][0], y + 1, z + offset[2][1], (textureOff + 16) / textureXSize, 1);
			tess.addVertexWithUV(x + offset[3][0], y + 2, z + offset[3][1], (textureOff + 16) / textureXSize, 0);
			tess.draw();
			
			this.bindTexture(outline);
			GL11.glEnable(GL11.GL_BLEND);
			GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
			GL11.glColor4d(1.0, 1.0, 1.0, 75.0 / 255.0);
			tess.startDrawingQuads();
			tess.addVertexWithUV(x + offset[0][0], y + 2, z + offset[0][1], textureOff / textureXSize, 0);
			tess.addVertexWithUV(x + offset[1][0], y + 1, z + offset[1][1], textureOff / textureXSize, 1);
			tess.addVertexWithUV(x + offset[2][0], y + 1, z + offset[2][1], (textureOff + 16) / textureXSize, 1);
			tess.addVertexWithUV(x + offset[3][0], y + 2, z + offset[3][1], (textureOff + 16) / textureXSize, 0);
			tess.draw();
			GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
			GL11.glDisable(GL11.GL_BLEND);
		}
		
		GL11.glPopMatrix();
	}
}
