/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;

public class bzf {
    public static bvi<btn> a() {
        return byu.a((byu.b<E> $$0) -> $$0.group($$0.a(ccs.n), $$0.a(ccs.az), $$0.a(ccs.ay), $$0.c(ccs.o)).apply((Applicative)$$0, ($$1, $$2, $$3, $$42) -> ($$4, $$5, $$6) -> {
            Optional<jd> $$7 = $$0.a($$3).map(bsr::do).or(() -> $$0.a($$2));
            if ($$7.isEmpty()) {
                return false;
            }
            $$1.a(new bvk($$7.get()));
            return true;
        }));
    }
}

