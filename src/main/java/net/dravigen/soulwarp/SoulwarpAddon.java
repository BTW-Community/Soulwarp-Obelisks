package net.dravigen.soulwarp;

import api.AddonHandler;
import api.BTWAddon;
import api.config.AddonConfig;
import api.world.data.DataEntry;
import net.dravigen.soulwarp.api.SWAdditions;
import net.dravigen.soulwarp.api.SWWorldData;
import net.dravigen.soulwarp.api.WarpDeviceInfo;
import net.dravigen.soulwarp.network.WarpDeviceInfoPacketHandler;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.server.MinecraftServer;
import net.minecraft.src.Minecraft;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SoulwarpAddon extends BTWAddon {
	
	public static final String[] wordList = "A,B,C,D,E,F,N,O".split(",");
	public static String specialKey = "€€£$";
	public static List<String> letterCodes = new ArrayList<>(Arrays.stream(wordList).toList());
	public static String warpDeviceInfoChannel = "soulwarp|wdic";
	
	public static int distancePerLvl = 200;
	public static int dimensionTravelExpCost = 15;
	public static int dimensionTravelUrnCost = 1;
	
	
	@Environment(EnvType.CLIENT)
	public static WarpDeviceInfo receiverInfo;
	@Environment(EnvType.CLIENT)
	public static WarpDeviceInfo senderInfo;
	
	public SoulwarpAddon() {
		super();
	}
	
	public static <T> T getData(DataEntry.WorldDataEntry<T> entry) {
		if (MinecraftServer.getServer() != null) {
			return MinecraftServer.getServer().worldServers[0].getData(entry);
		}
		
		return Minecraft.getMinecraft().theWorld.getData(entry);
	}
	
	@Override
	public void initialize() {
		AddonHandler.logMessage(this.getName() + " Version " + this.getVersionString() + " Initializing...");
		
		SWWorldData.registerWorldData();
		SWAdditions.registerBlocksAndItems();
		SWAdditions.registerRecipes();
		SWAdditions.registerMappings();
		
		registerPacketHandler(warpDeviceInfoChannel, new WarpDeviceInfoPacketHandler());
	}
	
	@Override
	public void registerConfigProperties(AddonConfig config) {
		config.registerInt("distancePerLvl", distancePerLvl, "How many blocks can be traveled by spending 1 level");
		config.registerInt("dimensionTravelExpCost",
						   dimensionTravelExpCost,
						   "How much exp level will be used for a dimensional travel");
		config.registerInt("dimensionTravelUrnCost",
						   dimensionTravelUrnCost,
						   "How many soul urn will be used for a dimensional travel");
	}
	
	@Override
	public void handleConfigProperties(AddonConfig config) {
		distancePerLvl = config.getInt("distancePerLvl");
		dimensionTravelExpCost = config.getInt("dimensionTravelExpCost");
		dimensionTravelUrnCost = config.getInt("dimensionTravelUrnCost");
	}
}