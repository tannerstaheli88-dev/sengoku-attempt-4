/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;
import java.util.function.Predicate;

@Deprecated
public class bxh {
    public static bvi<btn> a(float $$02, bqc $$1) {
        return bxh.a($$02, $$1, (btn $$0) -> true);
    }

    public static bvi<btn> a(bsx<?> $$0, float $$12, bqc $$2) {
        return bxh.a($$12, $$2, (btn $$1) -> $$0.equals($$1.am()));
    }

    private static bvi<btn> a(float $$0, bqc $$1, Predicate<btn> $$2) {
        float $$32 = $$0 * $$0;
        a $$4 = new a($$1);
        return byu.a((byu.b<E> $$3) -> $$3.group($$3.c(ccs.n), $$3.b(ccs.h)).apply((Applicative)$$3, ($$4, $$5) -> ($$6, $$7, $$8) -> {
            Optional<btn> $$9 = ((ccu)$$3.b($$5)).a($$2.and($$2 -> $$2.g($$7) <= (double)$$32));
            if ($$9.isEmpty()) {
                return false;
            }
            if (!$$4.a($$6.z)) {
                return false;
            }
            $$4.a(new bvs($$9.get(), true));
            return true;
        }));
    }

    public static final class a {
        private final bqc a;
        private int b;

        public a(bqc $$0) {
            if ($$0.a() <= 1) {
                throw new IllegalArgumentException();
            }
            this.a = $$0;
        }

        public boolean a(ayw $$0) {
            if (this.b == 0) {
                this.b = this.a.a($$0) - 1;
                return false;
            }
            return --this.b == 0;
        }
    }
}

