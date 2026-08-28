package com.shioh.sengoku.client.model;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.HumanoidArm;

/**
 * Shared two-handed weapon-block pose applied to rightArm/leftArm ModelParts
 * across every mob model (IllagerModel-based and the custom Warlord/Ronin/
 * Goryo models). This is the ONLY place these numbers should live — tune here.
 */
public final class SengokuTwoHandBlockPose {
    private static final float ARM_X_ROT = -1.6F;
    private static final float INWARD_Y_ROT = 0.28F;

    private SengokuTwoHandBlockPose() {}

    public static void apply(ModelPart rightArm, ModelPart leftArm, HumanoidArm mainArm) {
        rightArm.xRot = ARM_X_ROT;
        leftArm.xRot = ARM_X_ROT;
        rightArm.zRot = 0.0F;
        leftArm.zRot = 0.0F;
        if (mainArm == HumanoidArm.RIGHT) {
            rightArm.yRot = -INWARD_Y_ROT;
            leftArm.yRot = INWARD_Y_ROT;
        } else {
            rightArm.yRot = INWARD_Y_ROT;
            leftArm.yRot = -INWARD_Y_ROT;
        }
    }
}