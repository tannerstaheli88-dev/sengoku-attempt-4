package com.shioh.sengoku.mixin;

import net.minecraft.world.entity.ai.goal.RangedCrossbowAttackGoal;
import net.minecraft.world.entity.monster.Monster;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(RangedCrossbowAttackGoal.class)
public interface RangedCrossbowAttackGoalAccessor {
    // @Mutable tells Mixin to strip the `final` modifier from this field at transform time —
    // without it, the JVM's bytecode verifier rejects any write outside the declaring
    // constructor with IllegalAccessError, even through a generated accessor setter.
    @Mutable
    @Accessor("attackRadiusSqr")
    void sengoku$setAttackRadiusSqr(float value);

    // Field is generic type T extends Monster & RangedAttackMob & CrossbowAttackMob,
    // which erases to its first bound (Monster) in bytecode — accessor must match that,
    // not Object, or Mixin's accessor generator can't locate the field descriptor.
    @Accessor("mob")
    Monster sengoku$getMob();
}