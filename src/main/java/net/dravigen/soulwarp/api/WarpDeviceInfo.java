package net.dravigen.soulwarp.api;

import net.minecraft.src.NBTTagCompound;

public class WarpDeviceInfo {
	public int posX;
	public int posY;
	public int posZ;
	public int[] code = new int[3];
	/// 0=sender, 1=receiver
	public boolean bReceiver;
	public int dimensionID = 0;
	public boolean bInterDimension = false;
	
	public WarpDeviceInfo(int posX, int posY, int posZ, boolean bReceiver, int[] code, int dimensionID) {
		this.posX = posX;
		this.posY = posY;
		this.posZ = posZ;
		this.bReceiver = bReceiver;
		this.code = code;
		this.dimensionID = dimensionID;
	}
	
	public WarpDeviceInfo(NBTTagCompound tagCompound) {
		this.loadFromNBT(tagCompound);
	}
	
	public void loadFromNBT(NBTTagCompound tagCompound) {
		this.posX = tagCompound.getInteger("posX");
		this.posY = tagCompound.getShort("posY");
		this.posZ = tagCompound.getInteger("posZ");
		this.bReceiver = tagCompound.getBoolean("bReceiver");
		this.code = tagCompound.getIntArray("codes");
		this.dimensionID = tagCompound.getInteger("dimensionID");
		this.bInterDimension = tagCompound.getBoolean("bInterDimension");
	}
	
	public void writeToNBT(NBTTagCompound tagCompound) {
		tagCompound.setInteger("posX", this.posX);
		tagCompound.setShort("posY", (short) this.posY);
		tagCompound.setInteger("posZ", this.posZ);
		tagCompound.setBoolean("bReceiver", this.bReceiver);
		tagCompound.setIntArray("codes", this.code);
		tagCompound.setInteger("dimensionID", this.dimensionID);
		tagCompound.setBoolean("bInterDimension", this.bInterDimension);
	}
}
