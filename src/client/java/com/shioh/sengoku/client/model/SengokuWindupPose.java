package com.shioh.sengoku.client.model;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.HumanoidArm;

/**
 * Shared "arm raised overhead, about to strike" pose. Single source of truth
 * — tune here and every model picks it up.
 */
public final class SengokuWindupPose {
    private static final float MAIN_ARM_X_ROT = -2.4F;   // raised well above horizontal
    private static final float OFF_ARM_X_ROT = -0.6F;    // slight raise for balance
    private static final float MAIN_ARM_Z_ROT = 1.55F;   // slight outward cock of the weapon

    private SengokuWindupPose() {}

    public static void apply(ModelPart rightArm, ModelPart leftArm, HumanoidArm mainArm) {
        ModelPart main = mainArm == HumanoidArm.RIGHT ? rightArm : leftArm;
        ModelPart off = mainArm == HumanoidArm.RIGHT ? leftArm : rightArm;

        main.xRot = MAIN_ARM_X_ROT;
        main.yRot = 0.0F;
        main.zRot = mainArm == HumanoidArm.RIGHT ? -MAIN_ARM_Z_ROT : MAIN_ARM_Z_ROT;

        off.xRot = OFF_ARM_X_ROT;
        off.yRot = 0.0F;
        off.zRot = 0.0F;
    }
}