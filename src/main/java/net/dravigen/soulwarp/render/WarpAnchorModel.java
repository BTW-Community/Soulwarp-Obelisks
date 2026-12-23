// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.5.2
// Paste this class into your mod and call render() in your Entity Render class
// Note: You may need to adjust the y values of the 'setRotationPoint's

package net.dravigen.soulwarp.render;

import net.minecraft.src.Entity;
import net.minecraft.src.ModelBase;
import net.minecraft.src.ModelRenderer;

public class WarpAnchorModel extends ModelBase {
	private final ModelRenderer bb_main;
	private final ModelRenderer cube_r1;
	private final ModelRenderer cube_r2;
	private final ModelRenderer cube_r3;
	
	public WarpAnchorModel() {
		textureWidth = 64;
		textureHeight = 64;
		
		bb_main = new ModelRenderer(this);
		bb_main.setRotationPoint(0.0F, 24.0F, 0.0F);
		this.bb_main.setTextureOffset(0, 0).addBox(-7.0F, -11.0F, -7.0F, 14, 11, 14, 0.0F);
		this.bb_main.setTextureOffset(0, 25).addBox(-6.0F, -13.0F, -6.0F, 12, 2, 12, 0.0F);
		this.bb_main.setTextureOffset(0, 47).addBox(4.0F, -4.0F, -8.0F, 4, 4, 4, 0.0F);
		
		cube_r1 = new ModelRenderer(this);
		cube_r1.setRotationPoint(0.0F, 0.0F, 0.0F);
		bb_main.addChild(cube_r1);
		setRotation(cube_r1, 0.0F, 1.5708F, 0.0F);
		this.cube_r1.setTextureOffset(32, 39).addBox(4.0F, -4.0F, -8.0F, 4, 4, 4, 0.0F);
		
		cube_r2 = new ModelRenderer(this);
		cube_r2.setRotationPoint(0.0F, 0.0F, 0.0F);
		bb_main.addChild(cube_r2);
		setRotation(cube_r2, 0.0F, 3.1416F, 0.0F);
		this.cube_r2.setTextureOffset(16, 39).addBox(4.0F, -4.0F, -8.0F, 4, 4, 4, 0.0F);
		
		cube_r3 = new ModelRenderer(this);
		cube_r3.setRotationPoint(0.0F, 0.0F, 0.0F);
		bb_main.addChild(cube_r3);
		setRotation(cube_r3, 0.0F, -1.5708F, 0.0F);
		this.cube_r3.setTextureOffset(0, 39).addBox(4.0F, -4.0F, -8.0F, 4, 4, 4, 0.0F);
	}
	
	/**
	 * Sets the models various rotation angles then renders the model.
	 */
	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
		this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		bb_main.render(f5);
	}
	
	/**
	 * Sets the model's various rotation angles. For bipeds, f and f1 are used for animating the movement of arms
	 * and legs, where f represents the time(so that arms and legs swing back and forth) and f1 represents how
	 * "far" arms and legs can swing at most.
	 */
	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
	
	}
	
	/**
	 * Sets the rotation of a ModelRenderer. Only called if the ModelRenderer has a rotation
	 */
	public void setRotation(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}
}