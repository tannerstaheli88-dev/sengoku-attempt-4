package com.shioh.sengoku.mixin;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Intercepts vanilla MeleeAttackGoal's attack and delays it by a fixed
 * number of ticks, playing a telegraph sound/particle at the moment the
 * attack WOULD have landed, so players get real lead time to parry.
 *
 * Does not touch AdvancedMeleeAttackGoal (a separate class) — mobs using
 * that goal already have their own windup/telegraph system.
 */
@Mixin(MeleeAttackGoal.class)
public abstract class MeleeAttackTelegraphMixin {

    @Shadow
    protected PathfinderMob mob;

    @Shadow
    protected abstract boolean canPerformAttack(LivingEntity entity);

    @Shadow
    protected abstract void resetAttackCooldown();

    @Unique
    private static final int TELEGRAPH_LEAD_TICKS = 5;

    @Unique
    private static final TagKey<EntityType<?>> BITING_MOBS = TagKey.create(
        Registries.ENTITY_TYPE,
        ResourceLocation.fromNamespaceAndPath("sengoku", "biting_mobs")
    );

    @Unique
    private static final TagKey<EntityType<?>> HEAVY_MOBS = TagKey.create(
        Registries.ENTITY_TYPE,
        ResourceLocation.fromNamespaceAndPath("sengoku", "heavy_mobs")
    );

    @Unique
    private int sengoku$pendingAttackTicks = -1;

    @Unique
    private LivingEntity sengoku$pendingTarget = null;

    @Inject(method = "start", at = @At("TAIL"), require = 0)
    private void sengoku$resetOnStart(CallbackInfo ci) {
        sengoku$pendingAttackTicks = -1;
        sengoku$pendingTarget = null;
    }

    @Inject(method = "stop", at = @At("TAIL"), require = 0)
    private void sengoku$resetOnStop(CallbackInfo ci) {
        sengoku$pendingAttackTicks = -1;
        sengoku$pendingTarget = null;
    }

    @Inject(method = "canContinueToUse", at = @At("HEAD"), cancellable = true, require = 0)
    private void sengoku$finishSwing(org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<Boolean> cir) {
        if (sengoku$pendingAttackTicks >= 0 && sengoku$pendingTarget != null
                && sengoku$pendingTarget.isAlive() && mob.getTarget() == sengoku$pendingTarget) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "checkAndPerformAttack", at = @At("HEAD"), cancellable = true, require = 0)
    private void sengoku$delayAttackWithTelegraph(LivingEntity target, CallbackInfo ci) {
        // Always cancel the original — we fully replace its behavior below.
        ci.cancel();

        if (sengoku$pendingAttackTicks >= 0) {
            // Already telegraphing a previous attack — verify it's still valid.
            if (sengoku$pendingTarget != target
                || target == null
                || !target.isAlive()) {
                // Target moved away / died / broke LOS mid-telegraph — abort, no free hit.
                sengoku$pendingAttackTicks = -1;
                sengoku$pendingTarget = null;
                return;
            }

            sengoku$pendingAttackTicks--;
            if (sengoku$pendingAttackTicks == (mob instanceof net.minecraft.world.entity.monster.Giant ? 12 : 3)) {
                mob.swing(InteractionHand.MAIN_HAND);
            }
            if (sengoku$pendingAttackTicks <= 0) {
                if (mob instanceof net.minecraft.world.entity.monster.Giant && mob.level() instanceof ServerLevel level) {
                    level.sendParticles(ParticleTypes.SWEEP_ATTACK,
                            mob.getX(), mob.getY() + mob.getBbHeight() * 0.5, mob.getZ(), 1, 0.0, 0.0, 0.0, 0.0);
                }
                // Telegraph window elapsed — deliver the real hit now.
                double reach = mob.getBbWidth() + target.getBbWidth() + 0.8D; // a little leeway
                if ((mob.isWithinMeleeAttackRange(target) || mob.distanceToSqr(target) <= reach * reach)
                        && mob.getSensing().hasLineOfSight(target)) {
                    mob.doHurtTarget(target);
                }
                sengoku$pendingAttackTicks = -1;
                sengoku$pendingTarget = null;
            }
            return;
        }

        // No attack pending — check if vanilla would attack right now, and if so,
        // start our telegraph window instead of attacking immediately.
        if (canPerformAttack(target)) {
            resetAttackCooldown();
            sengoku$pendingAttackTicks = mob instanceof net.minecraft.world.entity.monster.Giant ? 15 : TELEGRAPH_LEAD_TICKS;
            sengoku$pendingTarget = target;
            sengoku$playTelegraph(mob);
        }
    }

    @Unique
    private void sengoku$playTelegraph(PathfinderMob self) {
        if (!(self.level() instanceof ServerLevel sl)) return;

        double x = self.getX();
        double y = self.getY() + self.getBbHeight() * 0.5;
        double z = self.getZ();

        SoundEvent sound;
        float volume;
        float pitch;

        if (self.getType().is(BITING_MOBS)) {
            sound = SoundEvents.FOX_BITE;
            volume = 0.7F;
            pitch = 0.9F + self.getRandom().nextFloat() * 0.2F;
        } else if (self.getType().is(HEAVY_MOBS)) {
            sound = SoundEvents.MACE_SMASH_AIR;
            volume = 0.8F;
            pitch = 0.85F + self.getRandom().nextFloat() * 0.15F;
        } else {
            sound = SoundEvents.PLAYER_ATTACK_SWEEP;
            volume = 0.6F;
            pitch = 1.05F + self.getRandom().nextFloat() * 0.15F;
        }

        if (!(self instanceof net.minecraft.world.entity.monster.Giant)) {
            sl.sendParticles(ParticleTypes.SWEEP_ATTACK, x, y, z, 1, 0.0, 0.0, 0.0, 0.0);
        }
        sl.playSound(null, x, y, z, sound, SoundSource.HOSTILE, volume, pitch);
    }
}