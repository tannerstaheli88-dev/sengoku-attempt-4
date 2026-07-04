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

public class bxv {
    public static bvi<btn> a(Function<btn, Optional<bwv>> $$0, Predicate<btn> $$1, int $$2, int $$3, float $$4) {
        return byu.a($$52 -> $$52.group($$52.a(ccs.n), $$52.a(ccs.m)).apply((Applicative)$$52, ($$5, $$6) -> ($$7, $$8, $$9) -> {
            Optional $$10 = (Optional)$$0.apply($$8);
            if ($$10.isEmpty() || !$$1.test($$8)) {
                return false;
            }
            bwv $$11 = (bwv)$$10.get();
            if ($$8.dm().a((jw)$$11.a(), (double)$$3)) {
                return false;
            }
            bwv $$12 = (bwv)$$10.get();
            $$5.a($$12);
            $$6.a(new ccv($$12, $$4, $$2));
            return true;
        }));
    }
}

