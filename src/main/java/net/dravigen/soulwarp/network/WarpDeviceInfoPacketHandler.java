package net.dravigen.soulwarp.network;

import btw.client.network.packet.handler.CustomEntityPacketHandler;
import net.dravigen.soulwarp.SoulwarpAddon;
import net.dravigen.soulwarp.api.WarpDeviceInfo;
import net.minecraft.src.CompressedStreamTools;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.Packet250CustomPayload;

import java.io.ByteArrayInputStream;

public class WarpDeviceInfoPacketHandler extends CustomEntityPacketHandler {
	@Override
	public void handleCustomPacket(Packet250CustomPayload packet, EntityPlayer player) {
		NBTTagCompound tag = CompressedStreamTools.readCompressed(new ByteArrayInputStream(packet.data));
		
		if (tag.hasKey("empty")) {
			SoulwarpAddon.receiverInfo = null;
		}
		
		if (!tag.getBoolean("bReceiver")) {
			SoulwarpAddon.senderInfo = new WarpDeviceInfo(tag);
		}
		else {
			SoulwarpAddon.receiverInfo = new WarpDeviceInfo(tag);
		}
	}
}
