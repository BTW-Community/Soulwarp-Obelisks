package net.dravigen.soulwarp.block;

import btw.block.BTWBlocks;
import btw.util.BTWSounds;
import net.dravigen.soulwarp.SoulwarpAddon;
import net.dravigen.soulwarp.api.SWWorldData;
import net.dravigen.soulwarp.tileEntity.ObeliskTileEntity;
import net.dravigen.soulwarp.tileEntity.WarpAnchorTileEntity;
import net.dravigen.soulwarp.tileEntity.WarpingDeviceTile;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.src.*;

import java.util.Arrays;
import java.util.Random;

import static net.dravigen.soulwarp.block.ObeliskBlock.dropEmbeddedManuscript;

public class WarpAnchorBlock extends BlockContainer {
	long cooldown = 0;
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
				
				if (SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
						.findDestination(temp, world.provider.dimensionId, false) != null) {
					player.sendChatToPlayer(ChatMessageComponent.createFromTranslationKey(
							"soulwarp.device.duplicateAnchor"));
					
					return true;
				}
				
				dropEmbeddedManuscript(world, x, y - 1, z, iFacing, device, sideMeta);
				
				int prevCode = device.code[sideMeta];
				device.code[sideMeta] = heldStack.getItemDamage();
				
				if (device.isActive &&
						SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
								.getDevice(x, y, z, world.provider.dimensionId) != null) {
					SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
							.updateDevice(x, y, z, device.code, world.provider.dimensionId);
				}
				else if (Arrays.stream(device.code).noneMatch(value -> value == -1)) {
					SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST)
							.addDevice(x, y, z, true, device.code, world.provider.dimensionId);
					device.isActive = true;
					
					if (prevCode == -1) {
						world.playSoundEffect(x, y, z, BTWSounds.SOUL_SCREAM.sound(), 1f, 0.1f);
						world.playSoundEffect(x, y, z, BTWSounds.VILLAGER_PRIEST_INFUSE.sound(), 1f, 0.1f);
						world.playSoundEffect(x, y, z, BTWSounds.SOUL_SAND_STEP.sound(), 2f, 0.1f);
					}
				}
				
				heldStack.stackSize--;
				world.playSoundEffect(x,
									  y + 1,
									  z,
									  BTWSounds.ITEM_FRAME_ITEM_ADD.sound(),
									  0.5f,
									  0.9f + world.rand.nextFloat() * 0.1f);
			}
			else {
				world.playSoundEffect(x, y, z, BTWSounds.BLOOD_WOOD_STEP.sound(), 1.0f, 0.1f);
				world.playSoundEffect(x, y, z, BTWSounds.SQUID_DEATH.sound(), 0.5f, 0.1f);
				world.playSoundEffect(x, y, z, BTWSounds.WITCH_HURT.sound(), 0.25f, 0.1f);
			}
			
			
			Packet packet = device.getDescriptionPacket();
			((EntityPlayerMP) player).playerNetServerHandler.sendPacket(packet);
			
			return true;
		}
		
		return false;
	}
	
	@Override
	public TileEntity createNewTileEntity(World world) {
		return new WarpAnchorTileEntity();
	}
	
	@Override
	public void breakBlock(World world, int i, int j, int k, int l, int m) {
		super.breakBlock(world, i, j, k, l, m);
		
		if (world instanceof WorldServer) {
			SoulwarpAddon.getData(SWWorldData.WARP_DEVICES_LIST).removeDeviceAt(i, j, k, world.provider.dimensionId);
		}
	}
	
	@Override
	public Icon getBlockTexture(IBlockAccess world, int x, int y, int z, int iFacing) {
		WarpingDeviceTile device = (WarpingDeviceTile) world.getBlockTileEntity(x, y, z);
		
		return this.icons[device.isActive ? 1 : 0];
	}
	
	@Override
	public boolean isOpaqueCube() {
		return false;
	}
	
	@Override
	public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int iFacing, float fXClick,
			float fYClick, float fZClick) {
		TileEntity te = world.getBlockTileEntity(x, y, z);
		ItemStack heldStack = player.getHeldItem();
		
		//if (cooldown + 500 > System.currentTimeMillis()) return false;
		
		cooldown = System.currentTimeMillis();
		
		if (te instanceof WarpAnchorTileEntity device && !world.isRemote) {
			int sideMeta = iFacing - 2;
			
			if (ObeliskBlock.handleRemoveCode(world, x, y, z, player, iFacing, device, sideMeta, 1)) return true;
			
			if (handleAddCode(world, x, y, z, player, iFacing, device, sideMeta, heldStack)) return true;
			
			if (ObeliskBlock.handleAddDimensionPower(world, x, y, z, player, device, heldStack)) return true;
		}
		
		return true;
	}
	
	@Override
	public int getMobilityFlag() {
		return 2;
	}
	
	@Override
	public void onBlockHarvested(World world, int x, int y, int z, int meta, EntityPlayer player) {
		TileEntity tile = world.getBlockTileEntity(x, y, z);
		
		if (tile instanceof WarpingDeviceTile device && !world.isRemote) {
			ObeliskBlock.dropAllManuscripts(world, x, y, z, device);
		}
	}
	
	@Override
	public void registerIcons(IconRegister register) {
		this.icons = new Icon[2];
		
		this.icons[0] = register.registerIcon("soulwarp:warpAnchor");
		this.icons[1] = register.registerIcon("soulwarp:warpAnchor_active");
		
		super.registerIcons(register);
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
	public void randomDisplayTick(World world, int x, int y, int z, Random rand) {
		if (world.getBlockTileEntity(x, y, z) instanceof WarpingDeviceTile device && device.isActive) {
			if (device.bInterDimension) {
				float v = (rand.nextFloat() * 1.5f) - 0.75f;
				float v1 = (rand.nextFloat() * 0.5f) + 0.25f;
				float v2 = (rand.nextFloat() * 1.5f) - 0.75f;
				
				double destX = (float) x + 0.5 + v;
				double destY = (float) y + 0.8 + v1;
				double destZ = (float) z + 0.5 + v2;
				
				double dx = -v * 0.9;
				double dy = -v1;
				double dz = -v2 * 0.9;
				
				EntityFX particleEntity = new EntityEnchantmentTableParticleFX(world, destX, destY, destZ, dx, dy, dz);
				particleEntity.setRBGColorF(rand.nextFloat() * 0.25f + 0.5f,
											rand.nextFloat() * 0.5f,
											rand.nextFloat() * 0.25f + 0.5f);
				
				Minecraft.getMinecraft().effectRenderer.addEffect(particleEntity);
			}
		}
	}
}
