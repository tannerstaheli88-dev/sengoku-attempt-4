package com.shioh.sengoku.bounty;

/** A mob that can be a minor bounty target. */
public interface BountyMob {
    void sengoku$applyBounty(BountyTarget bounty);
    BountyTarget sengoku$getBounty();
}