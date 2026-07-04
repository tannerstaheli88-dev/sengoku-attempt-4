/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class bwo {
    public static bws<btp> a(int $$0) {
        return byu.a((byu.b<E> $$1) -> $$1.group($$1.a(ccs.n), $$1.b(ccs.o), $$1.c(ccs.p), $$1.b(ccs.h)).apply((Applicative)$$1, ($$2, $$3, $$4, $$5) -> ($$6, $$7, $$8) -> {
            btn $$9 = (btn)$$1.b($$3);
            if (!bwo.a($$7) && $$7.i($$9) && ((ccu)$$1.b($$5)).a($$9)) {
                $$2.a(new bvs($$9, true));
                $$7.a(bqq.a);
                $$7.D($$9);
                $$4.a(true, $$0);
                return true;
            }
            return false;
        }));
    }

    private static boolean a(btp $$0) {
        return $$0.b($$1 -> {
            cul $$2 = $$1.g();
            return $$2 instanceof cvn && $$0.a((cvn)$$2);
        });
    }
}

