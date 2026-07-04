/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Collections;
import java.util.List;

public class bwd {
    public static bvi<btw> a(float $$0) {
        return byu.a($$12 -> $$12.group($$12.c(ccs.m)).apply((Applicative)$$12, $$1 -> ($$22, $$3, $$4) -> {
            if ($$22.h($$3.do())) {
                return false;
            }
            jd $$5 = $$3.do();
            List $$6 = jd.d($$5.b(-1, -1, -1), $$5.b(1, 1, 1)).map(jd::j).collect(ad.b());
            Collections.shuffle($$6);
            $$6.stream().filter($$1 -> !$$22.h((jd)$$1)).filter($$2 -> $$22.a((jd)$$2, (bsr)$$3)).filter($$2 -> $$22.g($$3)).findFirst().ifPresent($$2 -> $$1.a(new ccv((jd)$$2, $$0, 0)));
            return true;
        }));
    }
}

