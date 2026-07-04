/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class ceh {
    @Nullable
    public static exc a(btw $$0, int $$1, int $$2, int $$3, double $$4, double $$5, double $$6) {
        boolean $$7 = cek.a($$0, $$1);
        return cen.a($$0, () -> ceh.a($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7));
    }

    @Nullable
    public static jd a(btw $$0, int $$12, int $$2, int $$3, double $$4, double $$5, double $$6, boolean $$7) {
        jd $$8 = cen.a($$0.dR(), $$12, $$2, $$3, $$4, $$5, $$6);
        if ($$8 == null) {
            return null;
        }
        jd $$9 = cen.a($$0, $$12, $$0.dR(), $$8);
        if (cek.a($$9, $$0) || cek.a($$7, $$0, $$9)) {
            return null;
        }
        if (cek.b($$0, $$9 = cen.a($$9, $$0.dO().am(), $$1 -> cek.c($$0, $$1)))) {
            return null;
        }
        return $$9;
    }
}

