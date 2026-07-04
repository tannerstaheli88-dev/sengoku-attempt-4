/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dio
extends dmi {
    public static final MapCodec<dio> b = dio.b(dio::new);

    public MapCodec<dio> a() {
        return b;
    }

    protected dio(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.E.b()).a(a, ji.b));
    }

    @Override
    public dtc a(cyd $$0) {
        ji $$1 = $$0.k();
        dtc $$2 = $$0.q().a_($$0.a().a($$1.g()));
        if ($$2.a(this) && $$2.c(a) == $$1) {
            return (dtc)this.o().a(a, $$1.g());
        }
        return (dtc)this.o().a(a, $$1);
    }

    @Override
    public void a(dtc $$0, dcw $$1, jd $$2, ayw $$3) {
        ji $$4 = $$0.c(a);
        double $$5 = (double)$$2.u() + 0.55 - (double)($$3.i() * 0.1f);
        double $$6 = (double)$$2.v() + 0.55 - (double)($$3.i() * 0.1f);
        double $$7 = (double)$$2.w() + 0.55 - (double)($$3.i() * 0.1f);
        double $$8 = 0.4f - ($$3.i() + $$3.i()) * 0.4f;
        if ($$3.a(5) == 0) {
            $$1.a(lm.t, $$5 + (double)$$4.j() * $$8, $$6 + (double)$$4.k() * $$8, $$7 + (double)$$4.l() * $$8, $$3.k() * 0.005, $$3.k() * 0.005, $$3.k() * 0.005);
        }
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{a});
    }
}

