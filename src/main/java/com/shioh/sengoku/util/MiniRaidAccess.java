package com.shioh.sengoku.util;

/** Implemented onto net.minecraft.world.entity.raid.Raid by MiniRaidMixin. */
public interface MiniRaidAccess {
    boolean sengoku$isMini();
    void sengoku$setMini(boolean mini);
    int sengoku$getTier();
    void sengoku$setTier(int tier);
    String sengoku$getArmy();
    void sengoku$setArmy(String army);
}