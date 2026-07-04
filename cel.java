/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class cel {
    @Nullable
    public static exc a(btw $$0, int $$1, int $$2, double $$3, double $$4, float $$5, int $$6, int $$7) {
        boolean $$8 = cek.a($$0, $$1);
        return cen.a($$0, () -> {
            jd $$9 = cen.a($$0.dR(), $$1, $$2, 0, $$3, $$4, $$5);
            if ($$9 == null) {
                return null;
            }
            jd $$10 = cem.a($$0, $$1, $$8, $$9);
            if ($$10 == null) {
                return null;
            }
            if (cek.a($$0, $$10 = cen.a($$10, $$0.dR().a($$6 - $$7 + 1) + $$7, $$0.dO().am(), $$1 -> cek.c($$0, $$1))) || cek.b($$0, $$10)) {
                return null;
            }
            return $$10;
        });
    }
}

