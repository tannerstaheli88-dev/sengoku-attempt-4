/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;
import javax.annotation.Nullable;

public class bwq {
    public static bws<btn> a(float $$0) {
        return byu.a($$12 -> $$12.group($$12.c(ccs.m)).apply((Applicative)$$12, $$1 -> ($$22, $$3, $$4) -> {
            if ($$22.h($$3.do())) {
                return false;
            }
            Optional<exc> $$5 = Optional.ofNullable(bwq.a($$22, $$3));
            $$5.ifPresent($$2 -> $$1.a(new ccv((exc)$$2, $$0, 0)));
            return true;
        }));
    }

    @Nullable
    private static exc a(aqu $$0, btn $$1) {
        ayw $$2 = $$1.dR();
        jd $$3 = $$1.do();
        for (int $$4 = 0; $$4 < 10; ++$$4) {
            jd $$5 = $$3.b($$2.a(20) - 10, $$2.a(6) - 3, $$2.a(20) - 10);
            if (!bwq.a($$0, $$1, $$5)) continue;
            return exc.c($$5);
        }
        return null;
    }

    public static boolean a(aqu $$0, btn $$1, jd $$2) {
        return $$0.h($$2) && (double)$$0.a(dyy.a.e, $$2).v() <= $$1.dv();
    }
}

