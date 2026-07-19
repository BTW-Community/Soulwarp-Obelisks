package net.dravigen.soulwarp.interfaces;

public interface ITeleportingEntity {
	void sw_$teleport(int xOb, int yOb, int zOb, double xDest, double yDest, double zDest, int expCost);
	
	boolean sw_$getIsTeleporting();
	
	int sw_$getExpCost();
	
	int sw_$getTotalCost();
}
