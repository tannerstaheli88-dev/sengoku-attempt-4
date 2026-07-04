/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class bvf {
    public static bws<btp> a(int $$0, float $$1) {
        return byu.a($$2 -> $$2.group($$2.c(ccs.m), $$2.a(ccs.n), $$2.b(ccs.o), $$2.b(ccs.h)).apply((Applicative)$$2, ($$3, $$4, $$5, $$62) -> ($$6, $$7, $$8) -> {
            btn $$9 = (btn)$$2.b($$5);
            if ($$9.a((bsr)$$7, (double)$$0) && ((ccu)$$2.b($$62)).a($$9)) {
                $$4.a(new bvs($$9, true));
                $$7.J().a(-$$1, 0.0f);
                $$7.t(ayo.c($$7.dE(), $$7.ba, 0.0f));
                return true;
            }
            return false;
        }));
    }
}

