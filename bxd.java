/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class bxd {
    private static final float b = 0.95f;
    public static final int a = 3;

    public static bvi<btn> a() {
        return byu.a((byu.b<E> $$0) -> $$0.group($$0.b(ccs.e)).apply((Applicative)$$0, $$1 -> ($$2, $$3, $$4) -> {
            dtc $$6;
            if ($$2.z.i() <= 0.95f) {
                return false;
            }
            jd $$5 = ((jl)$$0.b($$1)).b();
            if ($$5.a($$3.do(), 3.0) && ($$6 = $$2.a_($$5)).a(dga.od)) {
                dfu $$7 = (dfu)$$6.b();
                $$7.a($$3, (dcw)$$2, $$5, null);
            }
            return true;
        }));
    }
}

