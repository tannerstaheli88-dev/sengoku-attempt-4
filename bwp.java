/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class bwp {
    private static final int a = 1;

    public static bvi<btn> a(float $$0) {
        return byu.a($$1 -> $$1.group($$1.a(ccs.n), $$1.c(ccs.m), $$1.b(ccs.s)).apply((Applicative)$$1, ($$2, $$3, $$4) -> ($$5, $$6, $$7) -> {
            if ($$6.bS()) {
                return false;
            }
            bsr $$8 = (bsr)$$1.b($$4);
            if ($$8.a((bsr)$$6, 1.0)) {
                $$6.n($$8);
            } else {
                $$2.a(new bvs($$8, true));
                $$3.a(new ccv(new bvs($$8, false), $$0, 1));
            }
            return true;
        }));
    }
}

