package com.shioh.sengoku.ai;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;

public final class StructureGuardUtil {
    public static final TagKey<Structure> SAMURAI_WILL_GUARD = TagKey.create(
        Registries.STRUCTURE, ResourceLocation.fromNamespaceAndPath("minecraft", "samurai_will_guard")
    );

    private StructureGuardUtil() {}

    /**
     * True if the given entity's current block position falls inside a valid
     * structure instance tagged samurai_will_guard.
     */
    public static boolean isInsideGuardStructure(Entity entity) {
        if (!(entity.level() instanceof ServerLevel serverLevel)) {
            return false;
        }

        try {
            var structureRegistry = serverLevel.registryAccess().registryOrThrow(Registries.STRUCTURE);
            StructureManager structureManager = serverLevel.structureManager();

            for (Holder<Structure> holder : structureRegistry.getTagOrEmpty(SAMURAI_WILL_GUARD)) {
                Structure structure = holder.value();
                StructureStart start = structureManager.getStructureAt(entity.blockPosition(), structure);

                if (start != null && start.isValid() && start.getBoundingBox().isInside(entity.blockPosition())) {
                    return true;
                }
            }
        } catch (Throwable ignored) {
            return false;
        }

        return false;
    }
}