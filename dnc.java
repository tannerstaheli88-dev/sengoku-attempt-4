/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dnc
extends dfy
implements dna {
    public static final MapCodec<dnc> a = dnc.b(dnc::new);
    public static final dua<duk> b = dts.bh;
    public static final dtt c = dts.C;
    protected static final exv d = dfy.a(0.0, 0.0, 0.0, 16.0, 8.0, 16.0);
    protected static final exv e = dfy.a(0.0, 8.0, 0.0, 16.0, 16.0, 16.0);

    public MapCodec<? extends dnc> a() {
        return a;
    }

    public dnc(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.o().a(b, duk.b)).a(c, false));
    }

    @Override
    protected boolean f_(dtc $$0) {
        return $$0.c(b) != duk.c;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(b, c);
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        duk $$4 = $$0.c(b);
        switch ($$4) {
            case c: {
                return exs.b();
            }
            case a: {
                return e;
            }
        }
        return d;
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        jd $$1 = $$0.a();
        dtc $$2 = $$0.q().a_($$1);
        if ($$2.a(this)) {
            return (dtc)((dtc)$$2.a(b, duk.c)).a(c, false);
        }
        epe $$3 = $$0.q().b_($$1);
        dtc $$4 = (dtc)((dtc)this.o().a(b, duk.b)).a(c, $$3.a() == epf.c);
        ji $$5 = $$0.k();
        if ($$5 == ji.a || $$5 != ji.b && $$0.l().d - (double)$$1.v() > 0.5) {
            return (dtc)$$4.a(b, duk.a);
        }
        return $$4;
    }

    @Override
    protected boolean a(dtc $$0, cyd $$1) {
        cuq $$2 = $$1.n();
        duk $$3 = $$0.c(b);
        if ($$3 == duk.c || !$$2.a(this.r())) {
            return false;
        }
        if ($$1.c()) {
            boolean $$4 = $$1.l().d - (double)$$1.a().v() > 0.5;
            ji $$5 = $$1.k();
            if ($$3 == duk.b) {
                return $$5 == ji.b || $$4 && $$5.o().d();
            }
            return $$5 == ji.a || !$$4 && $$5.o().d();
        }
        return true;
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(c).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    public boolean a(dcx $$0, jd $$1, dtc $$2, epe $$3) {
        if ($$2.c(b) != duk.c) {
            return dna.super.a($$0, $$1, $$2, $$3);
        }
        return false;
    }

    @Override
    public boolean a(@Nullable cmx $$0, dcc $$1, jd $$2, dtc $$3, epd $$4) {
        if ($$3.c(b) != duk.c) {
            return dna.super.a($$0, $$1, $$2, $$3, $$4);
        }
        return false;
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(c).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        switch ($$1) {
            case a: {
                return false;
            }
            case b: {
                return $$0.u().a(awk.a);
            }
            case c: {
                return false;
            }
        }
        return false;
    }
}

