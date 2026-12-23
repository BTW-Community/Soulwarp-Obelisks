package net.dravigen.soulwarp.interfaces;

import api.world.BlockPos;

public interface ITeleportingEntity {
	void sw_$teleport(int dimensionID, boolean bInterDimension, int xOb, int yOb, int zOb, double xDest, double yDest,
			double zDest, int expCost);
	
	boolean sw_$getIsTeleporting();
	
	int sw_$getTotalCost();
	
	BlockPos sw_$getCoords();
}
