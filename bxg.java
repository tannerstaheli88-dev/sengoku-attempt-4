/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;
import java.util.function.Predicate;

public class bxg {
    public static bvi<btn> a(btq $$0, float $$12) {
        return bxg.a((btn $$1) -> $$0.equals($$1.am().f()), $$12);
    }

    public static bws<btn> a(bsx<?> $$0, float $$12) {
        return bxg.a((btn $$1) -> $$0.equals($$1.am()), $$12);
    }

    public static bws<btn> a(float $$02) {
        return bxg.a((btn $$0) -> true, $$02);
    }

    public static bws<btn> a(Predicate<btn> $$0, float $$1) {
        float $$22 = $$1 * $$1;
        return byu.a((byu.b<E> $$2) -> $$2.group($$2.c(ccs.n), $$2.b(ccs.h)).apply((Applicative)$$2, ($$3, $$4) -> ($$5, $$6, $$7) -> {
            Optional<btn> $$8 = ((ccu)$$2.b($$4)).a($$0.and($$2 -> $$2.g($$6) <= (double)$$22 && !$$6.x((bsr)$$2)));
            if ($$8.isEmpty()) {
                return false;
            }
            $$3.a(new bvs($$8.get(), true));
            return true;
        }));
    }
}

