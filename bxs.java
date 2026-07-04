/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class bxs {
    private static final float a = 0.3f;

    public static bws<btn> a() {
        return byu.a((byu.b<E> $$0) -> $$0.group($$0.a(ccs.m), $$0.a(ccs.n), $$0.b(ccs.e), $$0.b(ccs.h), $$0.c(ccs.q)).apply((Applicative)$$0, ($$1, $$2, $$3, $$4, $$5) -> ($$6, $$7, $$8) -> {
            jl $$9 = (jl)$$0.b($$3);
            ccu $$10 = (ccu)$$0.b($$4);
            if ($$6.E_().a(100) == 0 && $$6.af() == $$9.a() && $$9.b().a($$7.dm(), 4.0) && $$10.d($$0 -> bsx.bj.equals($$0.am()))) {
                $$10.a($$1 -> bsx.bj.equals($$1.am()) && $$1.g($$7) <= 32.0).ifPresent($$3 -> {
                    $$5.a($$3);
                    $$2.a(new bvs((bsr)$$3, true));
                    $$1.a(new ccv(new bvs((bsr)$$3, false), 0.3f, 1));
                });
                return true;
            }
            return false;
        }));
    }
}

