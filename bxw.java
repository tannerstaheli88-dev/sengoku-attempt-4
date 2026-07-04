/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Predicate;

public class bxw {
    private static final int a = 200;

    public static <E extends btp> bvi<E> a(BiConsumer<E, btn> $$02) {
        return bxw.a($$0 -> false, $$02, true);
    }

    public static <E extends btp> bvi<E> a(Predicate<btn> $$02) {
        return bxw.a($$02, ($$0, $$1) -> {}, true);
    }

    public static <E extends btp> bvi<E> a() {
        return bxw.a($$0 -> false, ($$0, $$1) -> {}, true);
    }

    public static <E extends btp> bvi<E> a(Predicate<btn> $$0, BiConsumer<E, btn> $$1, boolean $$2) {
        return byu.a((byu.b<E> $$3) -> $$3.group($$3.b(ccs.o), $$3.a(ccs.E)).apply((Applicative)$$3, ($$4, $$5) -> ($$6, $$7, $$8) -> {
            btn $$9 = (btn)$$3.b($$4);
            if (!$$7.c($$9) || $$2 && bxw.a($$7, $$3.a($$5)) || !$$9.bE() || $$9.dO() != $$7.dO() || $$0.test($$9)) {
                $$1.accept($$7, $$9);
                $$4.b();
                return true;
            }
            return true;
        }));
    }

    private static boolean a(btn $$0, Optional<Long> $$1) {
        return $$1.isPresent() && $$0.dO().Z() - $$1.get() > 200L;
    }
}

