/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.function.Function;

public class bve {
    public static bws<bsl> a(bqc $$0, float $$12) {
        return bve.a($$0, (btn $$1) -> Float.valueOf($$12));
    }

    public static bws<bsl> a(bqc $$0, Function<btn, Float> $$1) {
        return byu.a($$2 -> $$2.group($$2.b(ccs.K), $$2.a(ccs.n), $$2.c(ccs.m)).apply((Applicative)$$2, ($$3, $$4, $$5) -> ($$6, $$7, $$8) -> {
            if (!$$7.o_()) {
                return false;
            }
            bsl $$9 = (bsl)$$2.b($$3);
            if ($$7.a((bsr)$$9, (double)($$0.b() + 1)) && !$$7.a((bsr)$$9, (double)$$0.a())) {
                ccv $$10 = new ccv(new bvs($$9, false), ((Float)$$1.apply($$7)).floatValue(), $$0.a() - 1);
                $$4.a(new bvs($$9, true));
                $$5.a($$10);
                return true;
            }
            return false;
        }));
    }
}

