/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;

public class bxj {
    public static bvi<btn> a(bsx<?> $$0, int $$1) {
        int $$22 = $$1 * $$1;
        return byu.a($$2 -> $$2.group($$2.a(ccs.n), $$2.c(ccs.q), $$2.b(ccs.h)).apply((Applicative)$$2, ($$3, $$4, $$5) -> ($$6, $$7, $$8) -> {
            Optional<btn> $$9 = ((ccu)$$2.b($$5)).a($$3 -> $$3.g($$7) <= (double)$$22 && $$0.equals($$3.am()));
            if ($$9.isEmpty()) {
                return false;
            }
            btn $$10 = $$9.get();
            $$4.a($$10);
            $$3.a(new bvs($$10, true));
            return true;
        }));
    }
}

