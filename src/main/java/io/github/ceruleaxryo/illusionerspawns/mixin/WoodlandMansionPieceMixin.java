package io.github.ceruleaxryo.illusionerspawns.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import io.github.ceruleaxryo.illusionerspawns.IllusionerSpawnsConfig;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.world.level.levelgen.structure.structures.WoodlandMansionPieces$WoodlandMansionPiece")
public abstract class WoodlandMansionPieceMixin {
    // The only EntityTypes.VINDICATOR read in handleDataMarker is the "Warrior" marker.
    @ModifyExpressionValue(
        method = "handleDataMarker",
        at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/EntityTypes;VINDICATOR:Lnet/minecraft/world/entity/EntityType;")
    )
    private EntityType<? extends Mob> illusionerSpawns$replaceVindicator(
        EntityType<? extends Mob> original, @Local(argsOnly = true) RandomSource random
    ) {
        IllusionerSpawnsConfig config = IllusionerSpawnsConfig.get();
        if (!config.enabled || !config.mansion.enabled || config.mansion.chance <= 0F) {
            return original;
        }
        if (random.nextFloat() < config.mansion.chance) {
            return EntityTypes.ILLUSIONER;
        }
        return original;
    }
}
