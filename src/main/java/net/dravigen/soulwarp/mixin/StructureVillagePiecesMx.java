package net.dravigen.soulwarp.mixin;

import net.dravigen.soulwarp.misc.ComponentVillageObelisk;
import net.minecraft.src.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.Random;

@Mixin(StructureVillagePieces.class)
public class StructureVillagePiecesMx {
	@Inject(method = "func_143016_a", at = @At("TAIL"))
	private static void addStructureToVillage(CallbackInfo ci) {
		MapGenStructureIO.func_143031_a(ComponentVillageObelisk.class, "ViO");
	}
	
	@Redirect(method = "getStructureVillageWeightedPieceList", at = @At(value = "INVOKE", target = "Ljava/util/List;add(Ljava/lang/Object;)Z", ordinal = 0))
	private static <E>boolean addStructureToList(List arrayList, E e, Random random, int i) {
		arrayList.add(new StructureVillagePieceWeight(ComponentVillageObelisk.class, 8, 1));
		
		return arrayList.add(e);
	}
	
	@Inject(method = "func_75083_a", at = @At("RETURN"), cancellable = true)
	private static void customBound(ComponentVillageStartPiece componentVillageStartPiece,
			StructureVillagePieceWeight structureVillagePieceWeight, List list, Random random, int i, int j, int k,
			int l, int m, CallbackInfoReturnable<ComponentVillage> cir) {
		Class clazz = structureVillagePieceWeight.villagePieceClass;
		ComponentVillage componentVillage;
		if (clazz == ComponentVillageObelisk.class) {
			componentVillage = ComponentVillageObelisk.func_74900_a(componentVillageStartPiece,
																		  list,
																		  random,
																		  i,
																		  j,
																		  k,
																		  l,
																		  m);
			cir.setReturnValue(componentVillage);
		}
	}
}
