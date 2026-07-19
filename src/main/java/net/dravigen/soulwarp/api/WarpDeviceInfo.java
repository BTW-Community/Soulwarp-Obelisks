package net.dravigen.soulwarp.api;

import net.minecraft.src.NBTTagCompound;

public class WarpDeviceInfo {
	public int posX;
	public int posY;
	public int posZ;
	public int[] code = new int[3];
	/// 0=sender, 1=receiver
	public boolean bReceiver;
	
	public WarpDeviceInfo(int posX, int posY, int posZ, boolean bReceiver) {
		this(posX, posY, posZ, bReceiver, new int[3]);
	}
	
	public WarpDeviceInfo(int posX, int posY, int posZ, boolean bReceiver, int[] code) {
		this.posX = posX;
		this.posY = posY;
		this.posZ = posZ;
		this.bReceiver = bReceiver;
		this.code = code;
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
	}
	
	public NBTTagCompound writeToNBT(NBTTagCompound tagCompound) {
		tagCompound.setInteger("posX", this.posX);
		tagCompound.setShort("posY", (short) this.posY);
		tagCompound.setInteger("posZ", this.posZ);
		tagCompound.setBoolean("bReceiver", this.bReceiver);
		tagCompound.setIntArray("codes", this.code);
		return tagCompound;
	}
}
