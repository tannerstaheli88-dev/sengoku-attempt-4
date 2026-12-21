package com.shioh.sengoku.mixin;

import com.shioh.sengoku.entity.WarlordEntity;
import com.shioh.sengoku.entity.ai.WeaponBlockGoal;
import com.shioh.sengoku.registry.SoundRegistry;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.monster.Vindicator;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Voice lines for vanilla Vindicators and the clan samurai that extend them. */
@Mixin(Vindicator.class)
public abstract class VindicatorVoiceMixin extends AbstractIllager {
    @Unique private static final int SENGOKU$NOTICE_DELAY_TICKS = 10;
    @Unique private static final int SENGOKU$NOTICE_RESET_TICKS = 200;
    @Unique private static final int SENGOKU$AGGRO_MIN_TICKS = 80;
    @Unique private static final int SENGOKU$AGGRO_VARIANCE_TICKS = 80;

    @Unique private boolean sengoku$hasNoticedPlayer = false;
    @Unique private int sengoku$noPlayerTargetTicks = 0;
    @Unique private int sengoku$noticeDelay = -1;
    @Unique private int sengoku$aggroLineTimer = 80;

    protected VindicatorVoiceMixin(EntityType<? extends AbstractIllager> type, Level level) {
        super(type, level);
    }

    @Unique
    private boolean sengoku$hasVoice() {
        return !((Object) this instanceof WarlordEntity)
            && !((Object) this instanceof com.shioh.sengoku.entity.IronMongerEntity);
    }

    @Unique
    private void sengoku$playVoice(SoundEvent sound) {
        this.playSound(sound, 1.0F, 0.9F + this.random.nextFloat() * 0.2F);
    }

    @Inject(method = "customServerAiStep", at = @At("TAIL"))
    private void sengoku$tickVoice(CallbackInfo ci) {
        if (!sengoku$hasVoice()) return;

        LivingEntity target = this.getTarget();
        if (target instanceof Player && target.isAlive()) {
            this.sengoku$noPlayerTargetTicks = 0;
            if (!this.sengoku$hasNoticedPlayer) {
                this.sengoku$hasNoticedPlayer = true;
                this.sengoku$noticeDelay = SENGOKU$NOTICE_DELAY_TICKS;
            }
        } else if (this.sengoku$hasNoticedPlayer && ++this.sengoku$noPlayerTargetTicks > SENGOKU$NOTICE_RESET_TICKS) {
            this.sengoku$hasNoticedPlayer = false;
        }

        if (this.sengoku$noticeDelay >= 0 && this.sengoku$noticeDelay-- == 0 && target != null) {
            sengoku$playVoice(SoundRegistry.SAMURAI_NOTICE);
            this.sengoku$aggroLineTimer = SENGOKU$AGGRO_MIN_TICKS;
        }

        if (target != null && target.isAlive() && this.isAggressive()
                && !WeaponBlockGoal.isPoiseBroken(this)) {
            if (--this.sengoku$aggroLineTimer <= 0) {
                sengoku$playVoice(SoundRegistry.SAMURAI_AMBIENT_AGGRO);
                this.sengoku$aggroLineTimer = SENGOKU$AGGRO_MIN_TICKS + this.random.nextInt(SENGOKU$AGGRO_VARIANCE_TICKS);
            }
        }
    }

    @Inject(method = "getCelebrateSound", at = @At("HEAD"), cancellable = true)
    private void sengoku$celebrateSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (sengoku$hasVoice()) cir.setReturnValue(SoundRegistry.SAMURAI_CELEBRATE);
    }

    @Override
    public void awardKillScore(Entity killed, int score, DamageSource source) {
        super.awardKillScore(killed, score, source);
        if (sengoku$hasVoice() && !this.level().isClientSide && this.isAlive() && killed instanceof Player) {
            sengoku$playVoice(SoundRegistry.SAMURAI_CELEBRATE);
        }
    }
}