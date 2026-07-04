/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;

public class bxt {
    public static <E extends btp> bvi<E> a(Function<E, Optional<? extends btn>> $$02) {
        return bxt.a($$0 -> true, $$02);
    }

    public static <E extends btp> bvi<E> a(Predicate<E> $$0, Function<E, Optional<? extends btn>> $$1) {
        return byu.a((byu.b<E> $$22) -> $$22.group($$22.c(ccs.o), $$22.a(ccs.E)).apply((Applicative)$$22, ($$2, $$3) -> ($$4, $$5, $$6) -> {
            if (!$$0.test($$5)) {
                return false;
            }
            Optional $$7 = (Optional)$$1.apply($$5);
            if ($$7.isEmpty()) {
                return false;
            }
            btn $$8 = (btn)$$7.get();
            if (!$$5.c($$8)) {
                return false;
            }
            $$2.a($$8);
            $$3.b();
            return true;
        }));
    }
}

