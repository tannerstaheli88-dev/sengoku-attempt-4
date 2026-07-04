/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.function.Predicate;

public class bvm {
    public static <E extends btn, T> bvi<E> a(Predicate<E> $$0, ccs<? extends T> $$1, ccs<T> $$2, bqc $$3) {
        return byu.a($$42 -> $$42.group($$42.b($$1), $$42.c($$2)).apply((Applicative)$$42, ($$3, $$4) -> ($$5, $$6, $$7) -> {
            if (!$$0.test($$6)) {
                return false;
            }
            $$4.a($$42.b($$3), $$3.a($$5.z));
            return true;
        }));
    }
}

