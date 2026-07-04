/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;

public class byl {
    private static final int a = 10;
    private static final int b = 7;

    public static bws<btw> a(float $$0) {
        return byl.a($$0, 10, 7);
    }

    public static bws<btw> a(float $$0, int $$1, int $$2) {
        return byu.a($$32 -> $$32.group($$32.c(ccs.m)).apply((Applicative)$$32, $$3 -> ($$4, $$5, $$6) -> {
            exc $$122;
            jd $$7 = $$5.do();
            if ($$4.c($$7)) {
                exc $$8 = cem.a($$5, $$1, $$2);
            } else {
                kf $$9 = kf.a($$7);
                kf $$10 = bvj.a($$4, $$9, 2);
                if ($$10 != $$9) {
                    exc $$11 = cej.a($$5, $$1, $$2, exc.c($$10.k()), 1.5707963705062866);
                } else {
                    $$122 = cem.a($$5, $$1, $$2);
                }
            }
            $$3.a(Optional.ofNullable($$122).map($$1 -> new ccv((exc)$$1, $$0, 0)));
            return true;
        }));
    }
}

