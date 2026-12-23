package net.dravigen.soulwarp.misc;

import btw.block.BTWBlocks;
import net.dravigen.soulwarp.SoulwarpAddon;
import net.dravigen.soulwarp.api.SWAdditions;
import net.dravigen.soulwarp.tileEntity.WarpingDeviceTile;
import net.minecraft.src.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ComponentVillageObelisk extends ComponentVillage {
	
	public ComponentVillageObelisk(ComponentVillageStartPiece par1ComponentVillageStartPiece, int par2,
			Random par3Random, StructureBoundingBox par4StructureBoundingBox, int par5) {
		super(par1ComponentVillageStartPiece, par2);
		this.coordBaseMode = par5;
		this.boundingBox = par4StructureBoundingBox;
	}
	
	
	public static ComponentVillageObelisk func_74900_a(ComponentVillageStartPiece par0ComponentVillageStartPiece,
			List par1List, Random par2Random, int par3, int par4, int par5, int par6, int par7) {
		StructureBoundingBox var8 = StructureBoundingBox.getComponentToAddBoundingBox(par3,
																					  par4,
																					  par5,
																					  0,
																					  0,
																					  0,
																					  4,
																					  3,
																					  4,
																					  par6);
		return ComponentVillageObelisk.canVillageGoDeeper(var8) &&
					   StructureComponent.findIntersecting(par1List, var8) == null ? new ComponentVillageObelisk(
				par0ComponentVillageStartPiece,
				par7,
				par2Random,
				var8,
				par6) : null;
	}
	
	@Override
	public boolean addComponentParts(World world, Random par2Random, StructureBoundingBox par3StructureBoundingBox) {
		if (this.field_143015_k < 0) {
			this.field_143015_k = this.getAverageGroundLevel(world, par3StructureBoundingBox);
			
			if (this.field_143015_k < 0) {
				return true;
			}
			
			this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.maxY + 4 - 1, 0);
		}
		
		fillBlocks(world, BTWBlocks.cobblestoneSlab.blockID, 0, 0, -1, 0, 4, -1, 4, par3StructureBoundingBox);
		fillBlocks(world, Block.stoneDoubleSlab.blockID, 0, 1, -1, 1, 3, -1, 3, par3StructureBoundingBox);
		
		setBlock(world, 0, 0, 0, -1, 0, par3StructureBoundingBox);
		setBlock(world, 0, 0, 4, -1, 0, par3StructureBoundingBox);
		setBlock(world, 0, 0, 0, -1, 4, par3StructureBoundingBox);
		setBlock(world, 0, 0, 4, -1, 4, par3StructureBoundingBox);
		
		setBlock(world,
				 Block.stairsCobblestone.blockID,
				 this.getMetadataWithOffset(Block.stairsCobblestone.blockID, 3),
				 2,
				 -1,
				 0,
				 par3StructureBoundingBox);
		setBlock(world,
				 Block.stairsCobblestone.blockID,
				 this.getMetadataWithOffset(Block.stairsCobblestone.blockID, 0),
				 0,
				 -1,
				 2,
				 par3StructureBoundingBox);
		setBlock(world,
				 Block.stairsCobblestone.blockID,
				 this.getMetadataWithOffset(Block.stairsCobblestone.blockID, 2),
				 2,
				 -1,
				 4,
				 par3StructureBoundingBox);
		setBlock(world,
				 Block.stairsCobblestone.blockID,
				 this.getMetadataWithOffset(Block.stairsCobblestone.blockID, 1),
				 4,
				 -1,
				 2,
				 par3StructureBoundingBox);
		
		fillBlocks(world, Block.stoneSingleSlab.blockID, 0, 1, 3, 1, 3, 3, 3, par3StructureBoundingBox);
		setBlock(world,
				 Block.stairsCobblestone.blockID,
				 this.getMetadataWithOffset(Block.stairsCobblestone.blockID, 3),
				 2,
				 3,
				 1,
				 par3StructureBoundingBox);
		setBlock(world,
				 Block.stairsCobblestone.blockID,
				 this.getMetadataWithOffset(Block.stairsCobblestone.blockID, 0),
				 1,
				 3,
				 2,
				 par3StructureBoundingBox);
		setBlock(world,
				 Block.stairsCobblestone.blockID,
				 this.getMetadataWithOffset(Block.stairsCobblestone.blockID, 2),
				 2,
				 3,
				 3,
				 par3StructureBoundingBox);
		setBlock(world,
				 Block.stairsCobblestone.blockID,
				 this.getMetadataWithOffset(Block.stairsCobblestone.blockID, 1),
				 3,
				 3,
				 2,
				 par3StructureBoundingBox);
		setBlock(world, BTWBlocks.cobblestoneSlab.blockID, 8, 2, 3, 2, par3StructureBoundingBox);
		
		fillBlocks(world, Block.cobblestoneWall.blockID, 0, 1, 0, 1, 1, 2, 1, par3StructureBoundingBox);
		fillBlocks(world, Block.cobblestoneWall.blockID, 0, 1, 0, 3, 1, 2, 3, par3StructureBoundingBox);
		fillBlocks(world, Block.cobblestoneWall.blockID, 0, 3, 0, 1, 3, 2, 1, par3StructureBoundingBox);
		fillBlocks(world, Block.cobblestoneWall.blockID, 0, 3, 0, 3, 3, 2, 3, par3StructureBoundingBox);
		
		setBlock(world, Block.stone.blockID, 0, 3, -1, 2, par3StructureBoundingBox);
		setBlock(world, Block.stone.blockID, 0, 2, -1, 3, par3StructureBoundingBox);
		setBlock(world, Block.stone.blockID, 0, 2, -1, 1, par3StructureBoundingBox);
		setBlock(world, Block.stone.blockID, 0, 1, -1, 2, par3StructureBoundingBox);
		
		setBlock(world, SWAdditions.obelisk.blockID, 0, 2, 0, 2, par3StructureBoundingBox);
		setBlock(world, SWAdditions.invObelisk.blockID, 0, 2, 1, 2, par3StructureBoundingBox);
		setBlock(world, SWAdditions.invObelisk.blockID, 1, 2, 2, 2, par3StructureBoundingBox);
		
		int var8 = this.getXWithOffset(2, 2);
		int var9 = this.getYWithOffset(0);
		int var10 = this.getZWithOffset(2, 2);
		TileEntity tile = world.getBlockTileEntity(var8, var9, var10);
		
		if (tile instanceof WarpingDeviceTile device) {
			List<Integer> possibleCode = new ArrayList<>();
			
			for (int i = 0; i < SoulwarpAddon.letterCodes.size(); i++) {
				possibleCode.add(i);
			}
			
			device.isDormant = true;
			
			for (int i = 0; i < 4; i++) {
				int index = par2Random.nextInt(possibleCode.size() - 1);
				int code = possibleCode.get(index);
				possibleCode.remove(index);
				
				device.dormantCode[i] = code;
			}
		}
		
		return true;
	}
	
	private void fillBlocks(World par1World, int id, int meta, int minX, int minY, int minZ, int maxX, int maxY,
			int maxZ, StructureBoundingBox par3StructureBoundingBox) {
		this.fillWithBlocks(par1World, par3StructureBoundingBox, minX, minY, minZ, maxX, maxY, maxZ, id, meta, false);
	}
	
	private void setBlock(World par1World, int id, int meta, int x, int y, int z,
			StructureBoundingBox par3StructureBoundingBox) {
		this.placeBlockAtCurrentPosition(par1World, id, meta, x, y, z, par3StructureBoundingBox);
	}
}
