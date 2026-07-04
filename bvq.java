/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.function.BiPredicate;

public class bvq {
    public static <E extends btn> bvi<E> a(int $$0, BiPredicate<E, bsr> $$1) {
        return byu.a($$2 -> $$2.group($$2.a(ccs.s)).apply((Applicative)$$2, $$3 -> ($$4, $$5, $$6) -> {
            bsr $$9;
            bsr $$7 = $$5.dc();
            bsr $$8 = $$2.a($$3).orElse(null);
            if ($$7 == null && $$8 == null) {
                return false;
            }
            bsr bsr2 = $$9 = $$7 == null ? $$8 : $$7;
            if (!bvq.a($$5, $$9, $$0) || $$1.test($$5, $$9)) {
                $$5.ad();
                $$3.b();
                return true;
            }
            return false;
        }));
    }

    private static boolean a(btn $$0, bsr $$1, int $$2) {
        return $$1.bE() && $$1.a((bsr)$$0, (double)$$2) && $$1.dO() == $$0.dO();
    }
}

