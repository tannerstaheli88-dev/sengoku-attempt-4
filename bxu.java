/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.function.BiPredicate;

public class bxu {
    public static bvi<btn> a(int $$0, BiPredicate<btn, btn> $$1) {
        return byu.a($$2 -> $$2.group($$2.b(ccs.o), $$2.a(ccs.ab), $$2.c(ccs.ai), $$2.a(ccs.aj)).apply((Applicative)$$2, ($$3, $$4, $$5, $$6) -> ($$7, $$8, $$9) -> {
            btn $$10 = (btn)$$2.b($$3);
            if (!$$10.ex()) {
                return false;
            }
            if ($$1.test($$8, $$10)) {
                $$6.a(true, $$0);
            }
            $$5.a($$10.do(), $$0);
            if ($$10.am() != bsx.by || $$7.ab().b(dcs.N)) {
                $$3.b();
                $$4.b();
            }
            return true;
        }));
    }
}

