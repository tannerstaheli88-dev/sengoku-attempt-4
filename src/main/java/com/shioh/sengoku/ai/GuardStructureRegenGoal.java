package com.shioh.sengoku.ai;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.EnumSet;

/**
 * Heals a clan mob gradually while it is out of combat and standing inside
 * a samurai_will_guard structure — represents guards recovering while
 * defending their post rather than only healing via natural regen.
 */
public class GuardStructureRegenGoal extends Goal {
    private final Mob mob;
    private final float healAmountPerTick;
    private final int tickInterval;
    private int cooldown = 0;

    public GuardStructureRegenGoal(Mob mob) {
        this(mob, 1.0F, 40); // 1 HP every 2 seconds by default
    }

    public GuardStructureRegenGoal(Mob mob, float healAmountPerTick, int tickInterval) {
        this.mob = mob;
        this.healAmountPerTick = healAmountPerTick;
        this.tickInterval = tickInterval;
        // No MOVE/LOOK flags — this goal never touches navigation or look control,
        // so it can safely run alongside combat/patrol goals without conflicting.
        this.setFlags(EnumSet.noneOf(Goal.Flag.class));
    }

    @Override
    public boolean canUse() {
        return shouldRegen();
    }

    @Override
    public boolean canContinueToUse() {
        return shouldRegen();
    }

    private boolean shouldRegen() {
        if (mob.getTarget() != null) {
            return false;
        }
        if (mob.getHealth() >= mob.getMaxHealth()) {
            return false;
        }
        return StructureGuardUtil.isInsideGuardStructure(mob);
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (cooldown > 0) {
            cooldown--;
            return;
        }
        if (mob.getHealth() < mob.getMaxHealth()) {
            mob.heal(healAmountPerTick);
        }
        cooldown = tickInterval;
    }

    @Override
    public void stop() {
        cooldown = 0;
    }
}