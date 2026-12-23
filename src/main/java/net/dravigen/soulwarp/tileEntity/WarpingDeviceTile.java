package net.dravigen.soulwarp.tileEntity;

import api.block.TileEntityDataPacketHandler;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.Packet;
import net.minecraft.src.Packet132TileEntityData;
import net.minecraft.src.TileEntity;

import java.util.Random;

public class WarpingDeviceTile extends TileEntity implements TileEntityDataPacketHandler {
	public boolean isActive = false;
	public int[] code = new int[]{-1, -1, -1, -1};
	public boolean isDormant = false;
	public int[] dormantCode = new int[]{-1, -1, -1, -1};
	public int unique;
	public boolean bInterDimension = false;
	
	WarpingDeviceTile() {
		unique = new Random().nextInt(40);
	}
	
	@Override
	public void readFromNBT(NBTTagCompound par1NBTTagCompound) {
		super.readFromNBT(par1NBTTagCompound);
		
		this.isActive = par1NBTTagCompound.getBoolean("isActive");
		this.code = par1NBTTagCompound.getIntArray("Code");
		this.isDormant = par1NBTTagCompound.getBoolean("isDormant");
		this.dormantCode = par1NBTTagCompound.getIntArray("DormantCode");
		this.unique = par1NBTTagCompound.getInteger("Unique");
		this.bInterDimension = par1NBTTagCompound.getBoolean("isInterDimension");
	}
	
	@Override
	public void writeToNBT(NBTTagCompound par1NBTTagCompound) {
		super.writeToNBT(par1NBTTagCompound);
		
		par1NBTTagCompound.setBoolean("isActive", this.isActive);
		par1NBTTagCompound.setIntArray("Code", this.code);
		par1NBTTagCompound.setBoolean("isDormant", this.isDormant);
		par1NBTTagCompound.setIntArray("DormantCode", this.dormantCode);
		par1NBTTagCompound.setInteger("Unique", this.unique);
		par1NBTTagCompound.setBoolean("isInterDimension", this.bInterDimension);
	}
	
	@Override
	public Packet getDescriptionPacket() {
		NBTTagCompound tag = new NBTTagCompound();
		
		tag.setBoolean("isActive", this.isActive);
		tag.setIntArray("Code", this.code);
		tag.setBoolean("isDormant", this.isDormant);
		tag.setIntArray("DormantCode", this.dormantCode);
		tag.setInteger("Unique", this.unique);
		tag.setBoolean("isInterDimension", this.bInterDimension);
		
		return new Packet132TileEntityData(this.xCoord, this.yCoord, this.zCoord, 1, tag);
	}
	
	@Override
	public void readNBTFromPacket(NBTTagCompound par1NBTTagCompound) {
		this.isActive = par1NBTTagCompound.getBoolean("isActive");
		this.code = par1NBTTagCompound.getIntArray("Code");
		this.isDormant = par1NBTTagCompound.getBoolean("isDormant");
		this.dormantCode = par1NBTTagCompound.getIntArray("DormantCode");
		this.unique = par1NBTTagCompound.getInteger("Unique");
		this.bInterDimension = par1NBTTagCompound.getBoolean("isInterDimension");
	}
}
