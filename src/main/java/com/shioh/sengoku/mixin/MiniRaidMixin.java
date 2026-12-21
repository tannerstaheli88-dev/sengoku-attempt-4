package com.shioh.sengoku.mixin;

import com.shioh.sengoku.registry.ModEntities;
import com.shioh.sengoku.util.MiniRaidAccess;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Marks a Raid as a "mini raid" (started by /miniraid): capped at 3 waves, and only
 * Bandit/Ronin are allowed to join. Priority 500 so this runs before
 * RaidRavagerReplacementMixin and drops ravagers/witches instead of mounting them.
 */
@Mixin(value = Raid.class, priority = 500)
public abstract class MiniRaidMixin implements MiniRaidAccess {

    @Shadow @Final @Mutable
    private int numGroups;

    @Unique
    private boolean sengoku$mini = false;

    @Unique
    private int sengoku$tier = 0;

    @Unique
    private String sengoku$army = "bandit";

    @Override
    public String sengoku$getArmy() {
        return this.sengoku$army;
    }

    @Override
    public void sengoku$setArmy(String army) {
        this.sengoku$army = army;
    }

    // Waves per progression tier (index = tier)
    @Unique
    private static final int[] SENGOKU$WAVES_BY_TIER = {2, 3, 3, 4, 5, 6};

    @Override
    public int sengoku$getTier() {
        return this.sengoku$tier;
    }

    @Override
    public void sengoku$setTier(int tier) {
        this.sengoku$tier = Math.max(0, Math.min(tier, SENGOKU$WAVES_BY_TIER.length - 1));
        if (this.sengoku$mini) {
            this.numGroups = SENGOKU$WAVES_BY_TIER[this.sengoku$tier];
        }
    }

    /** Mini raids never grant Hero of the Village (effect or the raid-win advancement). */
    @Inject(method = "addHeroOfTheVillage", at = @At("HEAD"), cancellable = true)
    private void sengoku$noHeroForMiniRaid(net.minecraft.world.entity.Entity entity, CallbackInfo ci) {
        if (this.sengoku$mini) {
            ci.cancel();
        }
    }

    @Override
    public boolean sengoku$isMini() {
        return this.sengoku$mini;
    }

    @Override
    public void sengoku$setMini(boolean mini) {
        this.sengoku$mini = mini;
        if (mini) {
            this.numGroups = Math.min(this.numGroups, 3);
        }
    }

    /**
     * Vanilla stops/loses a raid whenever its center isn't a "village" (needs a villager-claimed
     * POI). Mini raids happen at a player's own bed, so always report true for them.
     */
    @WrapOperation(
        method = "tick",
        at = @At(value = "INVOKE",
                 target = "Lnet/minecraft/server/level/ServerLevel;isVillage(Lnet/minecraft/core/BlockPos;)Z"),
        require = 0
    )
    private boolean sengoku$miniRaidIgnoresVillageCheck(ServerLevel level, BlockPos pos, Operation<Boolean> original) {
        return this.sengoku$mini || original.call(level, pos);
    }

    @Inject(method = "joinRaid", at = @At("HEAD"), cancellable = true)
    private void sengoku$miniRaidersOnly(int wave, Raider raider, BlockPos pos, boolean placeRaider, CallbackInfo ci) {
        if (!this.sengoku$mini || raider == null) return;

        EntityType<?> type = raider.getType();
        if (!placeRaider) { // only vanilla's own wave spawns; mini raids spawn their own raiders
            ci.cancel(); // drop vanilla pillagers/vindicators/evokers/ravagers/witches
        }
    }
}