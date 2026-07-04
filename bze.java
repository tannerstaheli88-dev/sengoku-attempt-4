/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;
import java.util.function.Function;

public class bze {
    public static <E extends cmb> bvi<E> a(Function<E, Optional<? extends btn>> $$0) {
        return byu.a((byu.b<E> $$12) -> $$12.group($$12.c(ccs.ay), $$12.c(ccs.o), $$12.a(ccs.E)).apply((Applicative)$$12, ($$1, $$2, $$32) -> ($$3, $$4, $$5) -> {
            Optional $$6 = (Optional)$$0.apply($$4);
            if ($$6.filter($$4::c).isEmpty()) {
                return false;
            }
            $$1.a((btn)$$6.get());
            $$32.b();
            return true;
        }));
    }
}

