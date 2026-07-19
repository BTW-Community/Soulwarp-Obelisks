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
	
	public void removeDeviceAt(int x, int y, int z) {
		Iterator<WarpDeviceInfo> tempIterator = this.warpDeviceInfos.iterator();
		
		while (tempIterator.hasNext()) {
			WarpDeviceInfo device = tempIterator.next();
			
			if (device.posX != x || device.posZ != z || device.posY != y) continue;
			
			tempIterator.remove();
			return;
		}
	}
	
	public void addDevice(int x, int y, int z, boolean bReceiver) {
		this.addDevice(x, y, z, bReceiver, new int[3]);
	}
	
	public void addDevice(int x, int y, int z, boolean bReceiver, int[] code) {
		WarpDeviceInfo device = new WarpDeviceInfo(x, y, z, bReceiver, code);
		this.warpDeviceInfos.add(device);
	}
	
	public WarpDeviceInfo getDevice(int x, int y, int z) {
		for (WarpDeviceInfo device : this.warpDeviceInfos) {
			if (device.posX != x || device.posZ != z || device.posY != y) continue;
			
			return device;
		}
		
		return null;
	}
	
	public void updateDevice(int x, int y, int z, int[] codes) {
		for (WarpDeviceInfo device : this.warpDeviceInfos) {
			if (device.posX != x || device.posZ != z || device.posY != y) continue;
			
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
	
	public WarpDeviceInfo findDestination(int[] code) {
		for (WarpDeviceInfo device : this.warpDeviceInfos) {
			if (device.bReceiver && Arrays.toString(device.code).equals(Arrays.toString(code))) {
				return device;
			}
		}
		
		return null;
	}
}
