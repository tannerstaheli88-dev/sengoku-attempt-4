package com.shioh.sengoku.mixin;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.EntityType;
import net.minecraft.tags.TagKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Prevent IronGolem from ever acquiring a clan/Ronin entity as a target.
 * Injects into Mob#setTarget rather than reactively clearing on tick, since
 * clearing after-the-fact caused attack/no-attack flicker as the golem's
 * target goal kept re-picking the same target every re-evaluation cycle.
 */
@Mixin(Mob.class)
public class IronGolemTargetClearMixin {

    private static final TagKey<EntityType<?>> TAKEDA = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.parse("sengoku:takeda_clan"));
    private static final TagKey<EntityType<?>> SATOMI = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.parse("sengoku:satomi_clan"));
    private static final TagKey<EntityType<?>> KOBA   = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.parse("sengoku:kobayakawa_clan"));
    private static final TagKey<EntityType<?>> RONIN  = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.parse("sengoku:ronin"));

    @Inject(method = "setTarget", at = @At("HEAD"), cancellable = true)
    private void sengoku$blockClanTarget(LivingEntity target, CallbackInfo ci) {
        if (target == null) return;
        Mob self = (Mob) (Object) this;
        if (!(self instanceof IronGolem)) return;

        EntityType<?> et = target.getType();
        if (et.is(TAKEDA) || et.is(SATOMI) || et.is(KOBA) || et.is(RONIN)) {
            ci.cancel();
        }
    }
}