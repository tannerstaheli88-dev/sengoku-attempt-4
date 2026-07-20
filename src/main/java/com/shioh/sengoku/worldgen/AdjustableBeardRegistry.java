package com.shioh.sengoku.worldgen;

import java.util.ArrayList;
import java.util.List;

public final class AdjustableBeardRegistry {
    // volatile array reference — writers publish a new snapshot, readers just read the reference.
    // no lock on the hot path.
    private static volatile AdjustableBeardBox[] ACTIVE_BEARDS = new AdjustableBeardBox[0];
    private static final Object WRITE_LOCK = new Object();

    private AdjustableBeardRegistry() {
    }

    public static void clear() {
        synchronized (WRITE_LOCK) {
            ACTIVE_BEARDS = new AdjustableBeardBox[0];
        }
    }

    public static void add(AdjustableBeardBox beardBox) {
        synchronized (WRITE_LOCK) {
            AdjustableBeardBox[] current = ACTIVE_BEARDS;
            for (AdjustableBeardBox existing : current) {
                if (same(existing, beardBox)) {
                    return;
                }
            }
            AdjustableBeardBox[] updated = new AdjustableBeardBox[current.length + 1];
            System.arraycopy(current, 0, updated, 0, current.length);
            updated[current.length] = beardBox;
            ACTIVE_BEARDS = updated;
        }
    }

    public static double computeContribution(int x, int y, int z) {
        AdjustableBeardBox[] snapshot = ACTIVE_BEARDS; // single volatile read, no lock
        double total = 0.0D;
        for (AdjustableBeardBox beardBox : snapshot) {
            total += beardBox.computeContribution(x, y, z);
        }
        return total;
    }

    private static boolean same(AdjustableBeardBox a, AdjustableBeardBox b) {
        return a.box.minX() == b.box.minX()
            && a.box.minY() == b.box.minY()
            && a.box.minZ() == b.box.minZ()
            && a.box.maxX() == b.box.maxX()
            && a.box.maxY() == b.box.maxY()
            && a.box.maxZ() == b.box.maxZ()
            && a.radius == b.radius
            && Float.compare(a.beardStrength, b.beardStrength) == 0
            && Float.compare(a.carveStrength, b.carveStrength) == 0;
    }
}