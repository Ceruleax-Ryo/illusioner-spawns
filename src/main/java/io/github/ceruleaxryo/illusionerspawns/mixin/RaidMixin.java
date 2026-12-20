package io.github.ceruleaxryo.illusionerspawns.mixin;

import io.github.ceruleaxryo.illusionerspawns.EntityTypesCompat;
import io.github.ceruleaxryo.illusionerspawns.IllusionerSpawnsConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Raid.class)
public abstract class RaidMixin {
    @Shadow
    private int groupsSpawned;

    // At TAIL, groupsSpawned has already been incremented, so it is the number of the wave just spawned.
    @Inject(method = "spawnGroup", at = @At("TAIL"))
    private void illusionerSpawns$addIllusioners(ServerLevel level, BlockPos pos, CallbackInfo ci) {
        IllusionerSpawnsConfig config = IllusionerSpawnsConfig.get();
        if (!config.enabled || !config.raid.enabled) {
            return;
        }
        int wave = this.groupsSpawned;
        if (wave < config.raid.minWave) {
            return;
        }
        for (int i = 0; i < config.raid.count; i++) {
            // The illusioner is an illager, which extends Raider, so the wave accepts it.
            Raider illusioner = (Raider) EntityTypesCompat.illusioner().create(level, EntitySpawnReason.EVENT);
            if (illusioner != null) {
                ((Raid) (Object) this).joinRaid(level, wave, illusioner, pos, false);
            }
        }
    }
}
