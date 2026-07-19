package net.dravigen.soulwarp.mixin;

import btw.entity.mob.villager.LibrarianVillagerEntity;
import net.dravigen.soulwarp.SoulwarpAddon;
import net.dravigen.soulwarp.interfaces.IManuscriptCode;
import net.minecraft.src.EntityVillager;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LibrarianVillagerEntity.class)
public abstract class LibrarianVillagerEntityMx extends EntityVillager implements IManuscriptCode {
	@Unique
	int manuscriptCode;
	
	public LibrarianVillagerEntityMx(World par1World) {
		super(par1World);
	}
	
	@Override
	public void writeEntityToNBT(NBTTagCompound tag) {
		super.writeEntityToNBT(tag);
		tag.setInteger("Code", this.manuscriptCode);
	}
	
	@Override
	public void readEntityFromNBT(NBTTagCompound tag) {
		super.readEntityFromNBT(tag);
		this.manuscriptCode = tag.getInteger("Code");
	}
	
	@Override
	public void setProfession(int par1) {
		super.setProfession(par1);
		this.manuscriptCode = this.rand.nextInt(SoulwarpAddon.wordList.length);
	}
	
	@Override
	public int getCode() {
		return this.manuscriptCode;
	}
}
