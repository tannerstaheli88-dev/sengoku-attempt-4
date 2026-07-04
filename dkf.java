/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dkf
extends dfy
implements dna {
    public static final MapCodec<dkf> a = dkf.b(dkf::new);
    public static final dtt b = dts.j;
    public static final dtt c = dts.C;
    protected static final exv d = exs.a(dfy.a(5.0, 0.0, 5.0, 11.0, 7.0, 11.0), dfy.a(6.0, 7.0, 6.0, 10.0, 9.0, 10.0));
    protected static final exv e = exs.a(dfy.a(5.0, 1.0, 5.0, 11.0, 8.0, 11.0), dfy.a(6.0, 8.0, 6.0, 10.0, 10.0, 10.0));

    public MapCodec<dkf> a() {
        return a;
    }

    public dkf(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)this.E.b()).a(b, false)).a(c, false));
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        epe $$1 = $$0.q().b_($$0.a());
        for (ji $$2 : $$0.f()) {
            dtc $$3;
            if ($$2.o() != ji.a.b || !($$3 = (dtc)this.o().a(b, $$2 == ji.b)).a((dcz)$$0.q(), $$0.a())) continue;
            return (dtc)$$3.a(c, $$1.a() == epf.c);
        }
        return null;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return $$0.c(b) != false ? e : d;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(b, c);
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        ji $$3 = dkf.m($$0).g();
        return dfy.a($$1, $$2.a($$3), $$3.g());
    }

    protected static ji m(dtc $$0) {
        return $$0.c(b) != false ? ji.a : ji.b;
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(c).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        if (dkf.m($$0).g() == $$1 && !$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(c).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }
}

