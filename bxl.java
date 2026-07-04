/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;
import java.util.function.Function;

public class bxl {
    public static bvi<btw> a(ccs<jd> $$0, float $$1, int $$2, boolean $$3) {
        return bxl.a($$0, $$1, $$2, $$3, exc::c);
    }

    public static bws<btw> b(ccs<? extends bsr> $$0, float $$1, int $$2, boolean $$3) {
        return bxl.a($$0, $$1, $$2, $$3, bsr::dm);
    }

    private static <T> bws<btw> a(ccs<T> $$0, float $$1, int $$2, boolean $$3, Function<T, exc> $$4) {
        return byu.a($$52 -> $$52.group($$52.a(ccs.m), $$52.b($$0)).apply((Applicative)$$52, ($$5, $$6) -> ($$7, $$8, $$9) -> {
            exc $$14;
            exc $$13;
            exc $$12;
            Optional $$10 = $$52.a($$5);
            if ($$10.isPresent() && !$$3) {
                return false;
            }
            exc $$11 = $$8.dm();
            if (!$$11.a((jw)($$12 = (exc)$$4.apply($$52.b($$6))), (double)$$2)) {
                return false;
            }
            if ($$10.isPresent() && ((ccv)$$10.get()).b() == $$1 && ($$13 = ((ccv)$$10.get()).a().a().d($$11)).b($$14 = $$12.d($$11)) < 0.0) {
                return false;
            }
            for (int $$15 = 0; $$15 < 10; ++$$15) {
                exc $$16 = cem.b($$8, 16, 7, $$12);
                if ($$16 == null) continue;
                $$5.a(new ccv($$16, $$1, 0));
                break;
            }
            return true;
        }));
    }
}

