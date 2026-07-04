/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;

public class bxn {
    public static bws<cmk> a(ccs<jl> $$0, float $$1, int $$2, int $$3, int $$4) {
        return byu.a($$5 -> $$5.group($$5.a(ccs.E), $$5.c(ccs.m), $$5.b($$0)).apply((Applicative)$$5, ($$6, $$7, $$8) -> ($$9, $$10, $$11) -> {
            jl $$12 = (jl)$$5.b($$8);
            Optional $$13 = $$5.a($$6);
            if ($$12.a() != $$9.af() || $$13.isPresent() && $$9.Z() - (Long)$$13.get() > (long)$$4) {
                $$10.a($$0);
                $$8.b();
                $$6.a($$11);
            } else if ($$12.b().k($$10.do()) > $$3) {
                exc $$14 = null;
                int $$15 = 0;
                int $$16 = 1000;
                while ($$14 == null || jd.a($$14).k($$10.do()) > $$3) {
                    $$14 = cej.a((btw)$$10, 15, 7, exc.c($$12.b()), 1.5707963705062866);
                    if (++$$15 != 1000) continue;
                    $$10.a($$0);
                    $$8.b();
                    $$6.a($$11);
                    return true;
                }
                $$7.a(new ccv($$14, $$1, $$2));
            } else if ($$12.b().k($$10.do()) > $$2) {
                $$7.a(new ccv($$12.b(), $$1, $$2));
            }
            return true;
        }));
    }
}

