/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.ToDoubleFunction;
import javax.annotation.Nullable;

public class cem {
    @Nullable
    public static exc a(btw $$0, int $$1, int $$2) {
        return cem.a($$0, $$1, $$2, $$0::c);
    }

    @Nullable
    public static exc a(btw $$0, int $$1, int $$2, ToDoubleFunction<jd> $$3) {
        boolean $$4 = cek.a($$0, $$1);
        return cen.a(() -> {
            jd $$4 = cen.a($$0.dR(), $$1, $$2);
            jd $$5 = cem.a($$0, $$1, $$4, $$4);
            if ($$5 == null) {
                return null;
            }
            return cem.a($$0, $$5);
        }, $$3);
    }

    @Nullable
    public static exc a(btw $$0, int $$1, int $$2, exc $$3) {
        exc $$4 = $$3.a($$0.dt(), $$0.dv(), $$0.dz());
        boolean $$5 = cek.a($$0, $$1);
        return cem.a($$0, $$1, $$2, $$4, $$5);
    }

    @Nullable
    public static exc b(btw $$0, int $$1, int $$2, exc $$3) {
        exc $$4 = $$0.dm().d($$3);
        boolean $$5 = cek.a($$0, $$1);
        return cem.a($$0, $$1, $$2, $$4, $$5);
    }

    @Nullable
    private static exc a(btw $$0, int $$1, int $$2, exc $$3, boolean $$4) {
        return cen.a($$0, () -> {
            jd $$5 = cen.a($$0.dR(), $$1, $$2, 0, $$3.c, $$3.e, 1.5707963705062866);
            if ($$5 == null) {
                return null;
            }
            jd $$6 = cem.a($$0, $$1, $$4, $$5);
            if ($$6 == null) {
                return null;
            }
            return cem.a($$0, $$6);
        });
    }

    @Nullable
    public static jd a(btw $$0, jd $$12) {
        if (cek.a($$0, $$12 = cen.a($$12, $$0.dO().am(), $$1 -> cek.c($$0, $$1))) || cek.b($$0, $$12)) {
            return null;
        }
        return $$12;
    }

    @Nullable
    public static jd a(btw $$0, int $$1, boolean $$2, jd $$3) {
        jd $$4 = cen.a($$0, $$1, $$0.dR(), $$3);
        if (cek.a($$4, $$0) || cek.a($$2, $$0, $$4) || cek.a($$0.N(), $$4)) {
            return null;
        }
        return $$4;
    }
}

