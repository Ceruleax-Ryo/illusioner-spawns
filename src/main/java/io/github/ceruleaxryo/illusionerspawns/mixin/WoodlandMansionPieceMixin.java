package io.github.ceruleaxryo.illusionerspawns.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import io.github.ceruleaxryo.illusionerspawns.EntityTypesCompat;
import io.github.ceruleaxryo.illusionerspawns.IllusionerSpawnsConfig;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.world.level.levelgen.structure.structures.WoodlandMansionPieces$WoodlandMansionPiece")
public abstract class WoodlandMansionPieceMixin {
    // The only VINDICATOR read in handleDataMarker is the "Warrior" marker. The class holding the
    // constant was renamed from EntityType to EntityTypes in 26.2, so the target names only the
    // constant and its type and matches either holder.
    @ModifyExpressionValue(
        method = "handleDataMarker",
        at = @At(value = "FIELD", target = "VINDICATOR:Lnet/minecraft/world/entity/EntityType;")
    )
    private EntityType<? extends Mob> illusionerSpawns$replaceVindicator(
        EntityType<? extends Mob> original, @Local(argsOnly = true) RandomSource random
    ) {
        IllusionerSpawnsConfig config = IllusionerSpawnsConfig.get();
        if (!config.enabled || !config.mansion.enabled || config.mansion.chance <= 0F) {
            return original;
        }
        if (random.nextFloat() < config.mansion.chance) {
            return EntityTypesCompat.illusioner();
        }
        return original;
    }
}
