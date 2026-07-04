/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class clx {
    public static bvi<cln> a() {
        return byu.a((byu.b<E> $$0) -> $$0.group($$0.c(ccs.ad)).apply((Applicative)$$0, $$02 -> ($$0, $$1, $$2) -> {
            if ($$1.eU().e() || $$1.eU().a(cut.vs)) {
                return false;
            }
            clo.a($$1, true);
            return true;
        }));
    }
}

