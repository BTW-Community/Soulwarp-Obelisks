package net.dravigen.soulwarp.api;

import api.world.data.DataEntry;
import api.world.data.DataProvider;

public class SWWorldData {
	private static final String WARP_DEVICES_NAME = "WarpDevices";
	public static final DataEntry.WorldDataEntry<WarpDeviceInfoList> WARP_DEVICES_LIST = DataProvider.getBuilder(
					WarpDeviceInfoList.class)
			.name(WARP_DEVICES_NAME)
			.defaultSupplier(WarpDeviceInfoList::new)
			.readNBT(tag -> new WarpDeviceInfoList(tag.getTagList(WARP_DEVICES_NAME)))
			.writeNBT((tag, pointList) -> tag.setTag(WARP_DEVICES_NAME, pointList.saveToNBT()))
			.world()
			.filename("FCWorldData")
			.sync()
			.build();
	
	public static void registerWorldData() {
		WARP_DEVICES_LIST.register();
	}
}
