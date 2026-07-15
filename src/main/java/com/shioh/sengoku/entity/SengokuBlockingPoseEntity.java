package com.shioh.sengoku.entity;

/**
 * Implemented by mobs that expose a client-synced "is currently blocking" flag,
 * driven by WeaponBlockGoal.start()/stop(). Client-side rendering code (getArmPose(),
 * custom model setupAnim, etc.) should read this instead of WeaponBlockGoal.isCurrentlyBlocking(),
 * since that method depends on Mob.getTarget(), which is server-only and is never
 * populated on the client-side entity instance used for rendering.
 */
public interface SengokuBlockingPoseEntity {
    void sengoku$setBlockingPose(boolean blocking);
    boolean sengoku$isBlockingPose();
}