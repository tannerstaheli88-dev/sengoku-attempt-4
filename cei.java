/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class cei {
    @Nullable
    public static exc a(btw $$0, int $$1, int $$2, int $$3, exc $$4, double $$5) {
        exc $$6 = $$4.a($$0.dt(), $$0.dv(), $$0.dz());
        boolean $$7 = cek.a($$0, $$1);
        return cen.a($$0, () -> {
            jd $$7 = ceh.a($$0, $$1, $$2, $$3, $$4.c, $$4.e, $$5, $$7);
            if ($$7 == null || cek.a($$0, $$7)) {
                return null;
            }
            return $$7;
        });
    }
}

