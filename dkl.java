/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import java.util.function.BiConsumer;
import javax.annotation.Nullable;

public class dkl
extends dis {
    public static final MapCodec<dkl> a = dkl.b(dkl::new);
    public static final dtt b = dts.w;
    protected static final int c = 6;
    protected static final int d = 6;
    protected static final int e = 8;
    protected static final exv f = dfy.a(5.0, 4.0, 10.0, 11.0, 12.0, 16.0);
    protected static final exv g = dfy.a(5.0, 4.0, 0.0, 11.0, 12.0, 6.0);
    protected static final exv h = dfy.a(10.0, 4.0, 5.0, 16.0, 12.0, 11.0);
    protected static final exv i = dfy.a(0.0, 4.0, 5.0, 6.0, 12.0, 11.0);
    protected static final exv j = dfy.a(5.0, 0.0, 4.0, 11.0, 6.0, 12.0);
    protected static final exv k = dfy.a(4.0, 0.0, 5.0, 12.0, 6.0, 11.0);
    protected static final exv l = dfy.a(5.0, 10.0, 4.0, 11.0, 16.0, 12.0);
    protected static final exv m = dfy.a(4.0, 10.0, 5.0, 12.0, 16.0, 11.0);

    public MapCodec<dkl> a() {
        return a;
    }

    protected dkl(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)((dtc)this.E.b()).a(aE, ji.c)).a(b, false)).a(K, dtn.b));
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        switch ((dtn)$$0.c(K)) {
            case a: {
                switch ($$0.c(aE).o()) {
                    case a: {
                        return k;
                    }
                }
                return j;
            }
            case b: {
                switch ($$0.c(aE)) {
                    case f: {
                        return i;
                    }
                    case e: {
                        return h;
                    }
                    case d: {
                        return g;
                    }
                }
                return f;
            }
        }
        switch ($$0.c(aE).o()) {
            case a: {
                return m;
            }
        }
        return l;
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        if ($$1.B) {
            dtc $$5 = (dtc)$$0.a(b);
            if ($$5.c(b).booleanValue()) {
                dkl.a($$5, (dcx)$$1, $$2, 1.0f);
            }
            return bqr.a;
        }
        this.b($$0, $$1, $$2, null);
        return bqr.c;
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dco $$3, BiConsumer<cuq, jd> $$4) {
        if ($$3.n()) {
            this.b($$0, $$1, $$2, null);
        }
        super.a($$0, $$1, $$2, $$3, $$4);
    }

    public void b(dtc $$0, dcw $$1, jd $$2, @Nullable cmx $$3) {
        $$0 = (dtc)$$0.a(b);
        $$1.a($$2, $$0, 3);
        this.d($$0, $$1, $$2);
        dkl.a($$3, (dcx)$$1, $$2, $$0);
        $$1.a((bsr)$$3, $$0.c(b) != false ? dxz.a : dxz.e, $$2);
    }

    protected static void a(@Nullable cmx $$0, dcx $$1, jd $$2, dtc $$3) {
        float $$4 = $$3.c(b) != false ? 0.6f : 0.5f;
        $$1.a($$0, $$2, avp.nU, avq.e, 0.3f, $$4);
    }

    private static void a(dtc $$0, dcx $$1, jd $$2, float $$3) {
        ji $$4 = $$0.c(aE).g();
        ji $$5 = dkl.m($$0).g();
        double $$6 = (double)$$2.u() + 0.5 + 0.1 * (double)$$4.j() + 0.2 * (double)$$5.j();
        double $$7 = (double)$$2.v() + 0.5 + 0.1 * (double)$$4.k() + 0.2 * (double)$$5.k();
        double $$8 = (double)$$2.w() + 0.5 + 0.1 * (double)$$4.l() + 0.2 * (double)$$5.l();
        $$1.a(new lh(lh.a, $$3), $$6, $$7, $$8, 0.0, 0.0, 0.0);
    }

    @Override
    public void a(dtc $$0, dcw $$1, jd $$2, ayw $$3) {
        if ($$0.c(b).booleanValue() && $$3.i() < 0.25f) {
            dkl.a($$0, (dcx)$$1, $$2, 0.5f);
        }
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$4 || $$0.a($$3.b())) {
            return;
        }
        if ($$0.c(b).booleanValue()) {
            this.d($$0, $$1, $$2);
        }
        super.a($$0, $$1, $$2, $$3, $$4);
    }

    @Override
    protected int a(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        return $$0.c(b) != false ? 15 : 0;
    }

    @Override
    protected int b(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        if ($$0.c(b).booleanValue() && dkl.m($$0) == $$3) {
            return 15;
        }
        return 0;
    }

    @Override
    protected boolean e_(dtc $$0) {
        return true;
    }

    private void d(dtc $$0, dcw $$1, jd $$2) {
        $$1.a($$2, this);
        $$1.a($$2.a(dkl.m($$0).g()), this);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(K, aE, b);
    }
}

