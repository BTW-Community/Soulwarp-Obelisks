package net.dravigen.soulwarp;

import api.AddonHandler;
import api.BTWAddon;
import net.dravigen.soulwarp.api.SWAdditions;
import net.dravigen.soulwarp.api.SWWorldData;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SoulwarpAddon extends BTWAddon {
	
	public static final String[] wordList = "A,B,C,D,E,F,N,O".split(",");
	public static String specialKey = "€€£$";
	public static List<String> letterCodes = new ArrayList<>(Arrays.stream(wordList).toList());
	
	public SoulwarpAddon() {
		super();
	}
	
	@Override
	public void initialize() {
		AddonHandler.logMessage(this.getName() + " Version " + this.getVersionString() + " Initializing...");
		
		SWWorldData.registerWorldData();
		SWAdditions.registerBlocksAndItems();
		SWAdditions.registerRecipes();
		SWAdditions.registerMappings();
	}
}