/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dni
extends dfy {
    public static final MapCodec<dni> a = dni.b(dni::new);
    public static final int b = 8;
    public static final duc c = dts.aF;
    protected static final exv[] d = new exv[]{exs.a(), dfy.a(0.0, 0.0, 0.0, 16.0, 2.0, 16.0), dfy.a(0.0, 0.0, 0.0, 16.0, 4.0, 16.0), dfy.a(0.0, 0.0, 0.0, 16.0, 6.0, 16.0), dfy.a(0.0, 0.0, 0.0, 16.0, 8.0, 16.0), dfy.a(0.0, 0.0, 0.0, 16.0, 10.0, 16.0), dfy.a(0.0, 0.0, 0.0, 16.0, 12.0, 16.0), dfy.a(0.0, 0.0, 0.0, 16.0, 14.0, 16.0), dfy.a(0.0, 0.0, 0.0, 16.0, 16.0, 16.0)};
    public static final int e = 5;

    public MapCodec<dni> a() {
        return a;
    }

    protected dni(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.E.b()).a(c, 1));
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        switch ($$1) {
            case a: {
                return $$0.c(c) < 5;
            }
            case b: {
                return false;
            }
            case c: {
                return false;
            }
        }
        return false;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return d[$$0.c(c)];
    }

    @Override
    protected exv b(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return d[$$0.c(c) - 1];
    }

    @Override
    protected exv b_(dtc $$0, dcc $$1, jd $$2) {
        return d[$$0.c(c)];
    }

    @Override
    protected exv c(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return d[$$0.c(c)];
    }

    @Override
    protected boolean f_(dtc $$0) {
        return true;
    }

    @Override
    protected float d(dtc $$0, dcc $$1, jd $$2) {
        return $$0.c(c) == 8 ? 0.2f : 1.0f;
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        dtc $$3 = $$1.a_($$2.e());
        if ($$3.a(awe.cp)) {
            return false;
        }
        if ($$3.a(awe.cq)) {
            return true;
        }
        return dfy.a($$3.k($$1, $$2.e()), ji.b) || $$3.a(this) && $$3.c(c) == 8;
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if (!$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected void b(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if ($$1.a(ddf.b, $$2) > 11) {
            dni.c($$0, $$1, $$2);
            $$1.a($$2, false);
        }
    }

    @Override
    protected boolean a(dtc $$0, cyd $$1) {
        int $$2 = $$0.c(c);
        if ($$1.n().a(this.r()) && $$2 < 8) {
            if ($$1.c()) {
                return $$1.k() == ji.b;
            }
            return true;
        }
        return $$2 == 1;
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        dtc $$1 = $$0.q().a_($$0.a());
        if ($$1.a(this)) {
            int $$2 = $$1.c(c);
            return (dtc)$$1.a(c, Math.min(8, $$2 + 1));
        }
        return super.a($$0);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{c});
    }
}

