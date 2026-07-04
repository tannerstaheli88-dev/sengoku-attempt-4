/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class bxb {
    public static bvi<cmk> a() {
        return byu.a((byu.b<E> $$0) -> $$0.group($$0.c(ccs.c)).apply((Applicative)$$0, $$02 -> ($$0, $$1, $$2) -> {
            cml $$3 = $$1.gv();
            if ($$3.b() != cmn.b && $$3.b() != cmn.m && $$1.t() == 0 && $$3.c() <= 1) {
                $$1.a($$1.gv().a(cmn.b));
                $$1.a($$0);
                return true;
            }
            return false;
        }));
    }
}

