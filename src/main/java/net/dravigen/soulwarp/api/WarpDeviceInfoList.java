package net.dravigen.soulwarp.api;

import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.NBTTagList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class WarpDeviceInfoList {
	public List<WarpDeviceInfo> warpDeviceInfos = new ArrayList<>();
	
	public WarpDeviceInfoList() {
	}
	
	public WarpDeviceInfoList(NBTTagList tagList) {
		this();
		this.loadFromNBT(tagList);
	}
	
	public void removeDeviceAt(int x, int y, int z, int dimID) {
		Iterator<WarpDeviceInfo> tempIterator = this.warpDeviceInfos.iterator();
		
		while (tempIterator.hasNext()) {
			WarpDeviceInfo device = tempIterator.next();
			
			if (device.posX != x || device.posZ != z || device.posY != y || device.dimensionID != dimID) continue;
			
			tempIterator.remove();
			return;
		}
	}
	
	public void addDevice(int x, int y, int z, boolean bReceiver, int[] code, int dimensionID) {
		WarpDeviceInfo device = new WarpDeviceInfo(x, y, z, bReceiver, code, dimensionID);
		this.warpDeviceInfos.add(device);
	}
	
	public WarpDeviceInfo getDevice(int x, int y, int z, int dimensionID) {
		for (WarpDeviceInfo device : this.warpDeviceInfos) {
			if (device.posX != x || device.posZ != z || device.posY != y || device.dimensionID != dimensionID) continue;
			
			return device;
		}
		
		return null;
	}
	
	public void updateDevice(int x, int y, int z, int[] codes, int dimensionID) {
		for (WarpDeviceInfo device : this.warpDeviceInfos) {
			if (device.posX != x || device.posZ != z || device.posY != y || device.dimensionID != dimensionID) continue;
			
			device.code = codes;
			return;
		}
	}
	
	public void loadFromNBT(NBTTagList tagList) {
		this.warpDeviceInfos.clear();
		
		for (int iTempCount = 0; iTempCount < tagList.tagCount(); ++iTempCount) {
			NBTTagCompound tempCompound = (NBTTagCompound) tagList.tagAt(iTempCount);
			WarpDeviceInfo device = new WarpDeviceInfo(tempCompound);
			this.warpDeviceInfos.add(device);
		}
	}
	
	public NBTTagList saveToNBT() {
		NBTTagList tagList = new NBTTagList("Devices");
		
		for (WarpDeviceInfo device : this.warpDeviceInfos) {
			NBTTagCompound tempTagCompound = new NBTTagCompound();
			device.writeToNBT(tempTagCompound);
			tagList.appendTag(tempTagCompound);
		}
		
		return tagList;
	}
	
	public WarpDeviceInfo findDestination(int[] code, int dimensionID, boolean bInterDimension) {
		for (WarpDeviceInfo receiver : this.warpDeviceInfos) {
			if (receiver.bReceiver &&
					(receiver.dimensionID == dimensionID && !bInterDimension ||
							receiver.bInterDimension && bInterDimension) &&
					Arrays.toString(receiver.code).equals(Arrays.toString(code))) {
				return receiver;
			}
		}
		
		return null;
	}
	
	public WarpDeviceInfo findDestination(WarpDeviceInfo sender) {
		return this.findDestination(sender.code, sender.dimensionID, sender.bInterDimension);
	}
}
