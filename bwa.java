/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class bwa {
    private static jd a(btp $$0, jd $$1) {
        ayw $$2 = $$0.dO().z;
        return $$1.b(bwa.a($$2), 0, bwa.a($$2));
    }

    private static int a(ayw $$0) {
        return $$0.a(3) - 1;
    }

    public static <E extends btp> bws<E> a(ccs<jd> $$0, int $$1, float $$2) {
        return byu.a((byu.b<E> $$32) -> $$32.group($$32.b($$0), $$32.c(ccs.o), $$32.c(ccs.m), $$32.a(ccs.n)).apply((Applicative)$$32, ($$3, $$42, $$52, $$62) -> ($$4, $$5, $$6) -> {
            jd $$7 = (jd)$$32.b($$3);
            boolean $$8 = $$7.a($$5.do(), (double)$$1);
            if (!$$8) {
                bvj.a($$5, bwa.a($$5, $$7), $$2, $$1);
            }
            return true;
        }));
    }
}

