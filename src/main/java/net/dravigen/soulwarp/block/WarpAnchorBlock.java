package net.dravigen.soulwarp.block;

import btw.block.BTWBlocks;
import btw.util.BTWSounds;
import net.dravigen.soulwarp.api.SWWorldData;
import net.dravigen.soulwarp.tileEntity.ObeliskTileEntity;
import net.dravigen.soulwarp.tileEntity.WarpAnchorTileEntity;
import net.dravigen.soulwarp.tileEntity.WarpingDeviceTile;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.src.*;

import java.util.Arrays;

import static net.dravigen.soulwarp.block.ObeliskBlock.dropEmbeddedManuscript;

public class WarpAnchorBlock extends BlockContainer {
	@Environment(value = EnvType.CLIENT)
	private Icon[] icons;
	public WarpAnchorBlock(int par1) {
		super(par1, Material.rock);
		this.setHardness(25.0F);
		this.setPicksEffectiveOn();
		this.setStepSound(BTWBlocks.stoneBrickStepSound);
		this.setUnlocalizedName("warpAnchor");
		this.setTextureName("stone");
		this.setLightOpacity(0);
		this.initBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 13 / 16f, 1.0F);
	}
	
	private static boolean handleAddCode(World world, int x, int y, int z, EntityPlayer player, int iFacing,
			WarpingDeviceTile device, int sideMeta, ItemStack heldStack) {
		if (sideMeta >= 0 &&
				(heldStack != null && heldStack.getItem() == Item.enchantedBook) &&
				device.code[sideMeta] != heldStack.getItemDamage()) {
			if (Arrays.stream(device.code).noneMatch(value -> value == heldStack.getItemDamage())) {
				int[] temp = device.code.clone();
				temp[sideMeta] = heldStack.getItemDamage();
				
				if (world.getData(SWWorldData.WARP_DEVICES_LIST).findDestination(temp) != null) {
					if (!world.isRemote) player.sendChatToPlayer(ChatMessageComponent.createFromTranslationKey(
								"soulwarp.device.duplicateAnchor"));
					
					return true;
				}
				
				dropEmbeddedManuscript(world, x, y - 1, z, iFacing, device, sideMeta);
				
				if (!world.isRemote) {
					int prevCode = device.code[sideMeta];
					device.code[sideMeta] = heldStack.getItemDamage();
					
					if (device.isActive && world.getData(SWWorldData.WARP_DEVICES_LIST).getDevice(x, y, z) != null) {
						world.getData(SWWorldData.WARP_DEVICES_LIST).updateDevice(x, y, z, device.code);
					}
					else if (Arrays.stream(device.code).noneMatch(value -> value == -1)) {
						world.getData(SWWorldData.WARP_DEVICES_LIST).addDevice(x, y, z, true, device.code);
						device.isActive = true;
						
						if (prevCode == -1) {
							world.playSoundAtEntity(player, BTWSounds.SOUL_SCREAM.sound(), 1f, 0.1f);
							world.playSoundAtEntity(player, BTWSounds.SOUL_SPREAD.sound(), 0.25f, 0.1f);
							world.playSoundAtEntity(player, "mob.wither.spawn", 0.6f, 0.1f);
						}
					}
					
					heldStack.stackSize--;
				}
				else {
					world.playSound(x,
									y + 1,
									z,
									BTWSounds.ITEM_FRAME_ITEM_ADD.sound(),
									0.5f,
									0.9f + world.rand.nextFloat() * 0.1f);
				}
			}
			else {
				if (!world.isRemote) player.sendChatToPlayer(ChatMessageComponent.createFromTranslationKey("soulwarp.device.duplicate"));
			}
			
			if (!world.isRemote) {
				Packet packet = device.getDescriptionPacket();
				((EntityPlayerMP) player).playerNetServerHandler.sendPacket(packet);
			}
			
			return true;
		}
		return false;
	}
	
	@Override
	public void onBlockHarvested(World world, int x, int y, int z, int meta,
			EntityPlayer player) {
		TileEntity tile = world.getBlockTileEntity(x, y, z);
		
		if (tile instanceof WarpingDeviceTile device) {
			ObeliskBlock.dropAllManuscripts(world, x, y, z, player, device);
		}
	}
	
	@Override
	public TileEntity createNewTileEntity(World world) {
		return new WarpAnchorTileEntity();
	}
	
	@Override
	public void breakBlock(World world, int i, int j, int k, int l, int m) {
		super.breakBlock(world, i, j, k, l, m);
		
		world.getData(SWWorldData.WARP_DEVICES_LIST).removeDeviceAt(i, j, k);
	}
	
	
	
	long cooldown = 0;
	
	@Override
	public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int iFacing, float fXClick,
			float fYClick, float fZClick) {
		TileEntity te = world.getBlockTileEntity(x, y, z);
		ItemStack heldStack = player.getHeldItem();
		
		//if (cooldown + 500 > System.currentTimeMillis()) return false;
		
		cooldown = System.currentTimeMillis();
		
		if (te instanceof WarpAnchorTileEntity device) {
			int sideMeta = iFacing - 2;
			
			if (ObeliskBlock.handleRemoveCode(world, x, y, z, player, iFacing, device, sideMeta, 1)) return true;
			
			if (handleAddCode(world, x, y, z, player, iFacing, device, sideMeta, heldStack)) return true;
		}
		
		return true;
	}
	
	@Override
	public int getMobilityFlag() {
		return 2;
	}
	
	@Override
	public void registerIcons(IconRegister register) {
		this.icons = new Icon[2];
		
		this.icons[0] = register.registerIcon("soulwarp:warpAnchor");
		this.icons[1] = register.registerIcon("soulwarp:warpAnchor_active");
		
		super.registerIcons(register);
	}
	
	@Override
	public Icon getBlockTexture(IBlockAccess world, int x, int y, int z, int iFacing) {
		WarpingDeviceTile device = (WarpingDeviceTile) world.getBlockTileEntity(x, y, z);
		
		return this.icons[device.isActive ? 1 : 0];
	}
	
	@Override
	public int getHarvestToolLevel(IBlockAccess blockAccess, int i, int j, int k) {
		return 3;
	}
	
	@Override
	public boolean shouldSideBeRendered(IBlockAccess blockAccess, int x, int y, int z, int side) {
		return false;
	}
	
	@Override
	public boolean isOpaqueCube() {
		return false;
	}
}
