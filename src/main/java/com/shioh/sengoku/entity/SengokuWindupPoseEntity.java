package com.shioh.sengoku.entity;

/**
 * Implemented by mobs that expose a client-synced "raising weapon overhead,
 * about to strike" flag, driven by AdvancedMeleeAttackGoal's WINDUP phase.
 * Client-side rendering code (custom model setupAnim, etc.) should read this
 * directly rather than inferring windup from isAggressive(), since that flag
 * is also used for targeting/general combat state and isn't specific to the
 * telegraphed strike itself.
 */
public interface SengokuWindupPoseEntity {
    void sengoku$setWindupPose(boolean windingUp);
    boolean sengoku$isWindupPose();
}