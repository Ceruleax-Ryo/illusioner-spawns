package io.github.ceruleaxryo.illusionerspawns;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;

/** Resolves the ILLUSIONER constant across Minecraft versions. */
public final class EntityTypesCompat {
    private static final EntityType<? extends Mob> ILLUSIONER = resolveIllusioner();

    private EntityTypesCompat() {
    }

    // Minecraft 26.2 moved the entity type constants from EntityType into EntityTypes, but the
    // constant itself and its type are unchanged. Resolve whichever holder this version has.
    @SuppressWarnings("unchecked")
    private static EntityType<? extends Mob> resolveIllusioner() {
        for (String holder : new String[] {"net.minecraft.world.entity.EntityTypes", "net.minecraft.world.entity.EntityType"}) {
            try {
                return (EntityType<? extends Mob>) Class.forName(holder).getField("ILLUSIONER").get(null);
            } catch (ReflectiveOperationException e) {
                // Not this version's holder class; try the other name.
            }
        }
        throw new IllegalStateException("No ILLUSIONER entity type found on this Minecraft version");
    }

    public static EntityType<? extends Mob> illusioner() {
        return ILLUSIONER;
    }
}
