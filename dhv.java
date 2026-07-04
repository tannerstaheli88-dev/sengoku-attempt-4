/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dhv
extends dfy {
    public static final MapCodec<dhv> a = dhv.b(dhv::new);

    public MapCodec<dhv> a() {
        return a;
    }

    public dhv(dtb.d $$0) {
        super($$0);
    }

    @Override
    public void a(dtc $$0, dcw $$1, jd $$2, ayw $$3) {
        if ($$3.a(5) != 0) {
            return;
        }
        ji $$4 = ji.b($$3);
        if ($$4 == ji.b) {
            return;
        }
        jd $$5 = $$2.a($$4);
        dtc $$6 = $$1.a_($$5);
        if ($$0.p() && $$6.d($$1, $$5, $$4.g())) {
            return;
        }
        double $$7 = $$4.j() == 0 ? $$3.j() : 0.5 + (double)$$4.j() * 0.6;
        double $$8 = $$4.k() == 0 ? $$3.j() : 0.5 + (double)$$4.k() * 0.6;
        double $$9 = $$4.l() == 0 ? $$3.j() : 0.5 + (double)$$4.l() * 0.6;
        $$1.a(lm.aE, (double)$$2.u() + $$7, (double)$$2.v() + $$8, (double)$$2.w() + $$9, 0.0, 0.0, 0.0);
    }
}

