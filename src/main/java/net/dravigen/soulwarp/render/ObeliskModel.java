// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.5.2
// Paste this class into your mod and call render() in your Entity Render class
// Note: You may need to adjust the y values of the 'setRotationPoint's

package net.dravigen.soulwarp.render;

import net.minecraft.src.Entity;
import net.minecraft.src.ModelBase;
import net.minecraft.src.ModelRenderer;

public class ObeliskModel extends ModelBase {
	private final ModelRenderer bb_main;
	private final ModelRenderer cube_r1;
	private final ModelRenderer cube_r2;
	private final ModelRenderer cube_r3;
	private final ModelRenderer cube_r4;
	private final ModelRenderer cube_r5;
	private final ModelRenderer cube_r6;
	private final ModelRenderer cube_r7;
	private final ModelRenderer cube_r8;
	private final ModelRenderer cube_r9;
	private final ModelRenderer cube_r10;
	private final ModelRenderer cube_r11;
	private final ModelRenderer cube_r12;
	private final ModelRenderer cube_r13;
	private final ModelRenderer cube_r14;
	private final ModelRenderer cube_r15;
	private final ModelRenderer cube_r16;
	private final ModelRenderer cube_r17;
	private final ModelRenderer cube_r18;
	private final ModelRenderer cube_r19;
	private final ModelRenderer cube_r20;
	private final ModelRenderer cube_r21;
	private final ModelRenderer cube_r22;
	private final ModelRenderer cube_r23;
	private final ModelRenderer cube_r24;
	private final ModelRenderer cube_r25;
	private final ModelRenderer cube_r26;
	private final ModelRenderer cube_r27;
	private final ModelRenderer cube_r28;
	private final ModelRenderer cube_r29;
	private final ModelRenderer cube_r30;
	private final ModelRenderer cube_r31;
	
	public ObeliskModel() {
		textureWidth = 128;
		textureHeight = 128;
		
		bb_main = new ModelRenderer(this);
		bb_main.setRotationPoint(0.0F, 24.0F, 0.0F);
		this.bb_main.setTextureOffset(0, 47).addBox(-8.0F, -4.0F, -8.0F, 16, 4, 16, 0.0F);
		this.bb_main.setTextureOffset(0, 0).addBox(-6.0F, -43.0F, -6.0F, 12, 35, 12, 0.0F);
		this.bb_main.setTextureOffset(48, 42).addBox(-4.0F, -45.0F, 2.0F, 6, 3, 2, 0.0F);
		this.bb_main.setTextureOffset(32, 67).addBox(-7.0F, -43.0F, -1.0F, 1, 12, 2, 0.0F);
		this.bb_main.setTextureOffset(38, 67).addBox(-7.0F, -20.0F, -1.0F, 1, 12, 2, 0.0F);
		this.bb_main.setTextureOffset(86, 71).addBox(-7.0F, -43.0F, 4.0F, 1, 5, 1, 0.0F);
		this.bb_main.setTextureOffset(78, 79).addBox(-7.0F, -39.0F, 3.0F, 1, 7, 1, 0.0F);
		this.bb_main.setTextureOffset(44, 67).addBox(-7.0F, -33.0F, 4.0F, 1, 15, 1, 0.0F);
		this.bb_main.setTextureOffset(30, 81).addBox(-7.0F, -19.0F, 3.0F, 1, 7, 1, 0.0F);
		this.bb_main.setTextureOffset(86, 77).addBox(-7.0F, -13.0F, 4.0F, 1, 5, 1, 0.0F);
		this.bb_main.setTextureOffset(50, 83).addBox(6.0F, -39.0F, 3.0F, 1, 7, 1, 0.0F);
		this.bb_main.setTextureOffset(88, 48).addBox(6.0F, -43.0F, 4.0F, 1, 5, 1, 0.0F);
		this.bb_main.setTextureOffset(4, 72).addBox(6.0F, -33.0F, 4.0F, 1, 15, 1, 0.0F);
		this.bb_main.setTextureOffset(54, 83).addBox(6.0F, -19.0F, 3.0F, 1, 7, 1, 0.0F);
		this.bb_main.setTextureOffset(88, 54).addBox(6.0F, -13.0F, 4.0F, 1, 5, 1, 0.0F);
		this.bb_main.setTextureOffset(48, 0).addBox(-7.0F, -8.0F, -7.0F, 14, 4, 14, 0.0F);
		this.bb_main.setTextureOffset(64, 42).addBox(-5.0F, -44.0F, -4.0F, 1, 1, 11, 0.0F);
		this.bb_main.setTextureOffset(42, 91).addBox(-7.0F, -44.0F, 4.0F, 2, 1, 1, 0.0F);
		this.bb_main.setTextureOffset(72, 39).addBox(-7.0F, -44.0F, -1.0F, 3, 1, 2, 0.0F);
		this.bb_main.setTextureOffset(86, 18).addBox(-5.0F, -46.0F, -1.0F, 2, 2, 2, 0.0F);
		this.bb_main.setTextureOffset(86, 22).addBox(3.0F, -46.0F, -1.0F, 2, 2, 2, 0.0F);
		
		cube_r1 = new ModelRenderer(this);
		cube_r1.setRotationPoint(0.0F, -42.0F, 0.0F);
		bb_main.addChild(cube_r1);
		setRotation(cube_r1, 0.0F, 1.5708F, 0.0F);
		this.cube_r1.setTextureOffset(16, 67).addBox(-4.0F, -3.0F, 2.0F, 6, 3, 2, 0.0F);
		this.cube_r1.setTextureOffset(76, 25).addBox(-7.0F, -2.0F, -1.0F, 3, 1, 2, 0.0F);
		
		cube_r2 = new ModelRenderer(this);
		cube_r2.setRotationPoint(0.0F, -42.0F, 0.0F);
		bb_main.addChild(cube_r2);
		setRotation(cube_r2, -3.1416F, 0.0F, 3.1416F);
		this.cube_r2.setTextureOffset(0, 67).addBox(-4.0F, -3.0F, 2.0F, 6, 3, 2, 0.0F);
		
		cube_r3 = new ModelRenderer(this);
		cube_r3.setRotationPoint(0.0F, -42.0F, 0.0F);
		bb_main.addChild(cube_r3);
		setRotation(cube_r3, 0.0F, -1.5708F, 0.0F);
		this.cube_r3.setTextureOffset(64, 66).addBox(-4.0F, -3.0F, 2.0F, 6, 3, 2, 0.0F);
		this.cube_r3.setTextureOffset(76, 22).addBox(-7.0F, -2.0F, -1.0F, 3, 1, 2, 0.0F);
		
		cube_r4 = new ModelRenderer(this);
		cube_r4.setRotationPoint(0.0F, -44.0F, -10.0F);
		bb_main.addChild(cube_r4);
		setRotation(cube_r4, 0.0F, 1.5708F, 0.0F);
		this.cube_r4.setTextureOffset(86, 26).addBox(-7.0F, -2.0F, -1.0F, 2, 2, 2, 0.0F);
		
		cube_r5 = new ModelRenderer(this);
		cube_r5.setRotationPoint(0.0F, -44.0F, -2.0F);
		bb_main.addChild(cube_r5);
		setRotation(cube_r5, 0.0F, 1.5708F, 0.0F);
		this.cube_r5.setTextureOffset(8, 86).addBox(-7.0F, -2.0F, -1.0F, 2, 2, 2, 0.0F);
		
		cube_r6 = new ModelRenderer(this);
		cube_r6.setRotationPoint(0.0F, -43.0F, 0.0F);
		bb_main.addChild(cube_r6);
		setRotation(cube_r6, -3.1416F, 0.0F, 3.1416F);
		this.cube_r6.setTextureOffset(76, 28).addBox(-7.0F, -1.0F, -1.0F, 3, 1, 2, 0.0F);
		
		cube_r7 = new ModelRenderer(this);
		cube_r7.setRotationPoint(0.0F, -43.0F, 0.0F);
		bb_main.addChild(cube_r7);
		setRotation(cube_r7, 0.0F, -1.5708F, 0.0F);
		this.cube_r7.setTextureOffset(64, 54).addBox(-5.0F, -1.0F, -4.0F, 1, 1, 11, 0.0F);
		this.cube_r7.setTextureOffset(48, 91).addBox(-7.0F, -1.0F, 4.0F, 2, 1, 1, 0.0F);
		
		cube_r8 = new ModelRenderer(this);
		cube_r8.setRotationPoint(0.0F, -43.0F, 0.0F);
		bb_main.addChild(cube_r8);
		setRotation(cube_r8, 0.0F, 1.5708F, 0.0F);
		this.cube_r8.setTextureOffset(48, 30).addBox(-5.0F, -1.0F, -4.0F, 1, 1, 11, 0.0F);
		this.cube_r8.setTextureOffset(24, 91).addBox(-7.0F, -1.0F, 4.0F, 2, 1, 1, 0.0F);
		
		cube_r9 = new ModelRenderer(this);
		cube_r9.setRotationPoint(0.0F, -43.0F, 0.0F);
		bb_main.addChild(cube_r9);
		setRotation(cube_r9, -3.1416F, 0.0F, 3.1416F);
		this.cube_r9.setTextureOffset(48, 18).addBox(-5.0F, -1.0F, -4.0F, 1, 1, 11, 0.0F);
		this.cube_r9.setTextureOffset(90, 86).addBox(-7.0F, -1.0F, 4.0F, 2, 1, 1, 0.0F);
		
		cube_r10 = new ModelRenderer(this);
		cube_r10.setRotationPoint(-4.0F, 30.0F, 10.0F);
		bb_main.addChild(cube_r10);
		setRotation(cube_r10, 0.0F, 1.5708F, 0.0F);
		this.cube_r10.setTextureOffset(72, 71).addBox(3.0F, -73.0F, 3.0F, 1, 12, 2, 0.0F);
		this.cube_r10.setTextureOffset(24, 72).addBox(3.0F, -50.0F, 3.0F, 1, 12, 2, 0.0F);
		
		cube_r11 = new ModelRenderer(this);
		cube_r11.setRotationPoint(0.0F, 64.0F, 3.0F);
		bb_main.addChild(cube_r11);
		setRotation(cube_r11, 0.0F, -1.5708F, 0.0F);
		this.cube_r11.setTextureOffset(38, 89).addBox(3.0F, -77.0F, 4.0F, 1, 5, 1, 0.0F);
		this.cube_r11.setTextureOffset(20, 72).addBox(3.0F, -97.0F, 4.0F, 1, 15, 1, 0.0F);
		this.cube_r11.setTextureOffset(34, 89).addBox(3.0F, -107.0F, 4.0F, 1, 5, 1, 0.0F);
		
		cube_r12 = new ModelRenderer(this);
		cube_r12.setRotationPoint(1.0F, 55.0F, 3.0F);
		bb_main.addChild(cube_r12);
		setRotation(cube_r12, 0.0F, -1.5708F, 0.0F);
		this.cube_r12.setTextureOffset(66, 85).addBox(3.0F, -74.0F, 4.0F, 1, 7, 1, 0.0F);
		this.cube_r12.setTextureOffset(62, 85).addBox(3.0F, -94.0F, 4.0F, 1, 7, 1, 0.0F);
		
		cube_r13 = new ModelRenderer(this);
		cube_r13.setRotationPoint(0.0F, 64.0F, 10.0F);
		bb_main.addChild(cube_r13);
		setRotation(cube_r13, 0.0F, 1.5708F, 0.0F);
		this.cube_r13.setTextureOffset(30, 89).addBox(3.0F, -77.0F, 4.0F, 1, 5, 1, 0.0F);
		this.cube_r13.setTextureOffset(72, 18).addBox(3.0F, -97.0F, 4.0F, 1, 15, 1, 0.0F);
		this.cube_r13.setTextureOffset(88, 60).addBox(3.0F, -107.0F, 4.0F, 1, 5, 1, 0.0F);
		
		cube_r14 = new ModelRenderer(this);
		cube_r14.setRotationPoint(-1.0F, 55.0F, 10.0F);
		bb_main.addChild(cube_r14);
		setRotation(cube_r14, 0.0F, 1.5708F, 0.0F);
		this.cube_r14.setTextureOffset(58, 85).addBox(3.0F, -74.0F, 4.0F, 1, 7, 1, 0.0F);
		this.cube_r14.setTextureOffset(84, 31).addBox(3.0F, -94.0F, 4.0F, 1, 7, 1, 0.0F);
		
		cube_r15 = new ModelRenderer(this);
		cube_r15.setRotationPoint(10.0F, 30.0F, 4.0F);
		bb_main.addChild(cube_r15);
		setRotation(cube_r15, -3.1416F, 0.0F, 3.1416F);
		this.cube_r15.setTextureOffset(14, 72).addBox(3.0F, -73.0F, 3.0F, 1, 12, 2, 0.0F);
		
		cube_r16 = new ModelRenderer(this);
		cube_r16.setRotationPoint(10.0F, 53.0F, 4.0F);
		bb_main.addChild(cube_r16);
		setRotation(cube_r16, -3.1416F, 0.0F, 3.1416F);
		this.cube_r16.setTextureOffset(8, 72).addBox(3.0F, -73.0F, 3.0F, 1, 12, 2, 0.0F);
		
		cube_r17 = new ModelRenderer(this);
		cube_r17.setRotationPoint(10.0F, 64.0F, 0.0F);
		bb_main.addChild(cube_r17);
		setRotation(cube_r17, -3.1416F, 0.0F, 3.1416F);
		this.cube_r17.setTextureOffset(88, 42).addBox(3.0F, -77.0F, 4.0F, 1, 5, 1, 0.0F);
		
		cube_r18 = new ModelRenderer(this);
		cube_r18.setRotationPoint(10.0F, 55.0F, 1.0F);
		bb_main.addChild(cube_r18);
		setRotation(cube_r18, -3.1416F, 0.0F, 3.1416F);
		this.cube_r18.setTextureOffset(46, 83).addBox(3.0F, -74.0F, 4.0F, 1, 7, 1, 0.0F);
		
		cube_r19 = new ModelRenderer(this);
		cube_r19.setRotationPoint(10.0F, 50.0F, 0.0F);
		bb_main.addChild(cube_r19);
		setRotation(cube_r19, -3.1416F, 0.0F, 3.1416F);
		this.cube_r19.setTextureOffset(0, 72).addBox(3.0F, -83.0F, 4.0F, 1, 15, 1, 0.0F);
		
		cube_r20 = new ModelRenderer(this);
		cube_r20.setRotationPoint(10.0F, 34.0F, 1.0F);
		bb_main.addChild(cube_r20);
		setRotation(cube_r20, -3.1416F, 0.0F, 3.1416F);
		this.cube_r20.setTextureOffset(42, 83).addBox(3.0F, -73.0F, 4.0F, 1, 7, 1, 0.0F);
		
		cube_r21 = new ModelRenderer(this);
		cube_r21.setRotationPoint(10.0F, 34.0F, 0.0F);
		bb_main.addChild(cube_r21);
		setRotation(cube_r21, -3.1416F, 0.0F, 3.1416F);
		this.cube_r21.setTextureOffset(88, 30).addBox(3.0F, -77.0F, 4.0F, 1, 5, 1, 0.0F);
		
		cube_r22 = new ModelRenderer(this);
		cube_r22.setRotationPoint(4.0F, 30.0F, -10.0F);
		bb_main.addChild(cube_r22);
		setRotation(cube_r22, 0.0F, -1.5708F, 0.0F);
		this.cube_r22.setTextureOffset(66, 71).addBox(3.0F, -73.0F, 3.0F, 1, 12, 2, 0.0F);
		this.cube_r22.setTextureOffset(60, 71).addBox(3.0F, -50.0F, 3.0F, 1, 12, 2, 0.0F);
		
		cube_r23 = new ModelRenderer(this);
		cube_r23.setRotationPoint(0.0F, 64.0F, -3.0F);
		bb_main.addChild(cube_r23);
		setRotation(cube_r23, 0.0F, 1.5708F, 0.0F);
		this.cube_r23.setTextureOffset(20, 88).addBox(3.0F, -77.0F, 4.0F, 1, 5, 1, 0.0F);
		this.cube_r23.setTextureOffset(56, 67).addBox(3.0F, -97.0F, 4.0F, 1, 15, 1, 0.0F);
		this.cube_r23.setTextureOffset(4, 88).addBox(3.0F, -107.0F, 4.0F, 1, 5, 1, 0.0F);
		
		cube_r24 = new ModelRenderer(this);
		cube_r24.setRotationPoint(-1.0F, 55.0F, -3.0F);
		bb_main.addChild(cube_r24);
		setRotation(cube_r24, 0.0F, 1.5708F, 0.0F);
		this.cube_r24.setTextureOffset(82, 82).addBox(3.0F, -74.0F, 4.0F, 1, 7, 1, 0.0F);
		this.cube_r24.setTextureOffset(82, 74).addBox(3.0F, -94.0F, 4.0F, 1, 7, 1, 0.0F);
		
		cube_r25 = new ModelRenderer(this);
		cube_r25.setRotationPoint(0.0F, 64.0F, -10.0F);
		bb_main.addChild(cube_r25);
		setRotation(cube_r25, 0.0F, -1.5708F, 0.0F);
		this.cube_r25.setTextureOffset(0, 88).addBox(3.0F, -77.0F, 4.0F, 1, 5, 1, 0.0F);
		this.cube_r25.setTextureOffset(52, 67).addBox(3.0F, -97.0F, 4.0F, 1, 15, 1, 0.0F);
		this.cube_r25.setTextureOffset(76, 87).addBox(3.0F, -107.0F, 4.0F, 1, 5, 1, 0.0F);
		
		cube_r26 = new ModelRenderer(this);
		cube_r26.setRotationPoint(1.0F, 55.0F, -10.0F);
		bb_main.addChild(cube_r26);
		setRotation(cube_r26, 0.0F, -1.5708F, 0.0F);
		this.cube_r26.setTextureOffset(82, 66).addBox(3.0F, -74.0F, 4.0F, 1, 7, 1, 0.0F);
		this.cube_r26.setTextureOffset(38, 81).addBox(3.0F, -94.0F, 4.0F, 1, 7, 1, 0.0F);
		
		cube_r27 = new ModelRenderer(this);
		cube_r27.setRotationPoint(-3.0F, 64.0F, 0.0F);
		bb_main.addChild(cube_r27);
		setRotation(cube_r27, -3.1416F, 0.0F, 3.1416F);
		this.cube_r27.setTextureOffset(86, 83).addBox(3.0F, -77.0F, 4.0F, 1, 5, 1, 0.0F);
		
		cube_r28 = new ModelRenderer(this);
		cube_r28.setRotationPoint(-3.0F, 55.0F, 1.0F);
		bb_main.addChild(cube_r28);
		setRotation(cube_r28, -3.1416F, 0.0F, 3.1416F);
		this.cube_r28.setTextureOffset(34, 81).addBox(3.0F, -74.0F, 4.0F, 1, 7, 1, 0.0F);
		
		cube_r29 = new ModelRenderer(this);
		cube_r29.setRotationPoint(-3.0F, 50.0F, 0.0F);
		bb_main.addChild(cube_r29);
		setRotation(cube_r29, -3.1416F, 0.0F, 3.1416F);
		this.cube_r29.setTextureOffset(48, 67).addBox(3.0F, -83.0F, 4.0F, 1, 15, 1, 0.0F);
		
		cube_r30 = new ModelRenderer(this);
		cube_r30.setRotationPoint(-3.0F, 34.0F, 0.0F);
		bb_main.addChild(cube_r30);
		setRotation(cube_r30, -3.1416F, 0.0F, 3.1416F);
		this.cube_r30.setTextureOffset(16, 86).addBox(3.0F, -77.0F, 4.0F, 1, 5, 1, 0.0F);
		
		cube_r31 = new ModelRenderer(this);
		cube_r31.setRotationPoint(-3.0F, 34.0F, 1.0F);
		bb_main.addChild(cube_r31);
		setRotation(cube_r31, -3.1416F, 0.0F, 3.1416F);
		this.cube_r31.setTextureOffset(78, 71).addBox(3.0F, -73.0F, 4.0F, 1, 7, 1, 0.0F);
	}
	
	
	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
		bb_main.render(f5);
	}
	
	private void setRotation(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}
}