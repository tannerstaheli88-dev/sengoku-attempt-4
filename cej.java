/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class cej {
    @Nullable
    public static exc a(btw $$0, int $$1, int $$2) {
        boolean $$3 = cek.a($$0, $$1);
        return cen.a($$0, () -> {
            jd $$4 = cen.a($$0.dR(), $$1, $$2);
            return cej.a($$0, $$1, $$3, $$4);
        });
    }

    @Nullable
    public static exc a(btw $$0, int $$1, int $$2, exc $$3, double $$4) {
        exc $$5 = $$3.a($$0.dt(), $$0.dv(), $$0.dz());
        boolean $$6 = cek.a($$0, $$1);
        return cen.a($$0, () -> {
            jd $$6 = cen.a($$0.dR(), $$1, $$2, 0, $$3.c, $$3.e, $$4);
            if ($$6 == null) {
                return null;
            }
            return cej.a($$0, $$1, $$6, $$6);
        });
    }

    @Nullable
    public static exc a(btw $$0, int $$1, int $$2, exc $$3) {
        exc $$4 = $$0.dm().d($$3);
        boolean $$5 = cek.a($$0, $$1);
        return cen.a($$0, () -> {
            jd $$5 = cen.a($$0.dR(), $$1, $$2, 0, $$3.c, $$3.e, 1.5707963705062866);
            if ($$5 == null) {
                return null;
            }
            return cej.a($$0, $$1, $$5, $$5);
        });
    }

    @Nullable
    private static jd a(btw $$0, int $$1, boolean $$2, jd $$3) {
        jd $$4 = cen.a($$0, $$1, $$0.dR(), $$3);
        if (cek.a($$4, $$0) || cek.a($$2, $$0, $$4) || cek.a($$0.N(), $$4) || cek.b($$0, $$4)) {
            return null;
        }
        return $$4;
    }
}

