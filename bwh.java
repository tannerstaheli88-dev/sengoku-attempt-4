/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class bwh {
    public static bws<btn> a(int $$0, float $$1, int $$2) {
        return byu.a((byu.b<E> $$3) -> $$3.group($$3.c(ccs.m), $$3.a(ccs.b), $$3.a(ccs.C), $$3.a(ccs.t), $$3.a(ccs.n), $$3.a(ccs.r), $$3.a(ccs.q)).apply((Applicative)$$3, ($$4, $$5, $$6, $$7, $$8, $$9, $$10) -> ($$11, $$12, $$13) -> {
            $$11.y().d($$0 -> $$0.a(cew.n), $$0 -> true, $$12.do(), $$2 + 1, ces.b.c).filter($$2 -> $$2.a($$12.dm(), (double)$$2)).or(() -> $$11.y().a($$0 -> $$0.a(cew.n), $$0 -> true, ces.b.c, $$12.do(), $$0, $$12.dR())).or(() -> $$3.a($$5).map(jl::b)).ifPresent($$10 -> {
                $$7.b();
                $$8.b();
                $$9.b();
                $$10.b();
                $$6.a(jl.a($$11.af(), $$10));
                if (!$$10.a($$12.dm(), (double)$$2)) {
                    $$4.a(new ccv((jd)$$10, $$1, $$2));
                }
            });
            return true;
        }));
    }
}

