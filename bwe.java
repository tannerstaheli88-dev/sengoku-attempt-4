/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;
import java.util.function.Predicate;

public class bwe {
    public static <T extends btn> bvi<btn> a(bsx<? extends T> $$02, int $$1, ccs<T> $$2, float $$3, int $$4) {
        return bwe.a($$02, $$1, (E $$0) -> true, $$0 -> true, $$2, $$3, $$4);
    }

    public static <E extends btn, T extends btn> bvi<E> a(bsx<? extends T> $$0, int $$1, Predicate<E> $$22, Predicate<T> $$3, ccs<T> $$4, float $$5, int $$6) {
        int $$7 = $$1 * $$1;
        Predicate<btn> $$8 = $$2 -> $$0.equals($$2.am()) && $$3.test($$2);
        return byu.a((byu.b<E> $$62) -> $$62.group($$62.a($$4), $$62.a(ccs.n), $$62.c(ccs.m), $$62.b(ccs.h)).apply((Applicative)$$62, ($$6, $$7, $$8, $$9) -> ($$10, $$11, $$12) -> {
            ccu $$13 = (ccu)$$62.b($$9);
            if ($$22.test($$11) && $$13.d($$8)) {
                Optional<btn> $$14 = $$13.a($$3 -> $$3.g($$11) <= (double)$$7 && $$8.test((btn)$$3));
                $$14.ifPresent($$5 -> {
                    $$6.a($$5);
                    $$7.a(new bvs((bsr)$$5, true));
                    $$8.a(new ccv(new bvs((bsr)$$5, false), $$5, $$6));
                });
                return true;
            }
            return false;
        }));
    }
}

