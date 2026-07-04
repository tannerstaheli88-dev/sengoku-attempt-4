/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class bvy {
    public static bvi<cmk> a(float $$0, int $$1) {
        return byu.a($$22 -> $$22.group($$22.c(ccs.m)).apply((Applicative)$$22, $$2 -> ($$3, $$4, $$5) -> {
            if ($$3.c($$4.do())) {
                return false;
            }
            ces $$6 = $$3.y();
            int $$7 = $$6.a(kf.a($$4.do()));
            exc $$8 = null;
            for (int $$9 = 0; $$9 < 5; ++$$9) {
                exc $$10 = cem.a((btw)$$4, 15, 7, $$1 -> -$$6.a(kf.a($$1)));
                if ($$10 == null) continue;
                int $$11 = $$6.a(kf.a(jd.a($$10)));
                if ($$11 < $$7) {
                    $$8 = $$10;
                    break;
                }
                if ($$11 != $$7) continue;
                $$8 = $$10;
            }
            if ($$8 != null) {
                $$2.a(new ccv($$8, $$0, $$1));
            }
            return true;
        }));
    }
}

