/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dhf
extends dju
implements dgb {
    public static final MapCodec<dhf> a = dhf.b(dhf::new);
    public static final int b = 2;
    public static final duc c = dts.ar;
    protected static final int d = 4;
    protected static final int e = 5;
    protected static final int f = 2;
    protected static final int g = 6;
    protected static final int h = 7;
    protected static final int i = 3;
    protected static final int j = 8;
    protected static final int k = 9;
    protected static final int l = 4;
    protected static final exv[] m = new exv[]{dfy.a(11.0, 7.0, 6.0, 15.0, 12.0, 10.0), dfy.a(9.0, 5.0, 5.0, 15.0, 12.0, 11.0), dfy.a(7.0, 3.0, 4.0, 15.0, 12.0, 12.0)};
    protected static final exv[] n = new exv[]{dfy.a(1.0, 7.0, 6.0, 5.0, 12.0, 10.0), dfy.a(1.0, 5.0, 5.0, 7.0, 12.0, 11.0), dfy.a(1.0, 3.0, 4.0, 9.0, 12.0, 12.0)};
    protected static final exv[] o = new exv[]{dfy.a(6.0, 7.0, 1.0, 10.0, 12.0, 5.0), dfy.a(5.0, 5.0, 1.0, 11.0, 12.0, 7.0), dfy.a(4.0, 3.0, 1.0, 12.0, 12.0, 9.0)};
    protected static final exv[] F = new exv[]{dfy.a(6.0, 7.0, 11.0, 10.0, 12.0, 15.0), dfy.a(5.0, 5.0, 9.0, 11.0, 12.0, 15.0), dfy.a(4.0, 3.0, 7.0, 12.0, 12.0, 15.0)};

    public MapCodec<dhf> a() {
        return a;
    }

    public dhf(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)this.E.b()).a(aE, ji.c)).a(c, 0));
    }

    @Override
    protected boolean d_(dtc $$0) {
        return $$0.c(c) < 2;
    }

    @Override
    protected void b(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        int $$4;
        if ($$1.z.a(5) == 0 && ($$4 = $$0.c(c).intValue()) < 2) {
            $$1.a($$2, (dtc)$$0.a(c, $$4 + 1), 2);
        }
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        dtc $$3 = $$1.a_($$2.a($$0.c(aE)));
        return $$3.a(awe.A);
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        int $$4 = $$0.c(c);
        switch ($$0.c(aE)) {
            case d: {
                return F[$$4];
            }
            default: {
                return o[$$4];
            }
            case e: {
                return n[$$4];
            }
            case f: 
        }
        return m[$$4];
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        dtc $$1 = this.o();
        dcw $$2 = $$0.q();
        jd $$3 = $$0.a();
        for (ji $$4 : $$0.f()) {
            if (!$$4.o().d() || !($$1 = (dtc)$$1.a(aE, $$4)).a((dcz)$$2, $$3)) continue;
            return $$1;
        }
        return null;
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1 == $$0.c(aE) && !$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    public boolean b(dcz $$0, jd $$1, dtc $$2) {
        return $$2.c(c) < 2;
    }

    @Override
    public boolean a(dcw $$0, ayw $$1, jd $$2, dtc $$3) {
        return true;
    }

    @Override
    public void a(aqu $$0, ayw $$1, jd $$2, dtc $$3) {
        $$0.a($$2, (dtc)$$3.a(c, $$3.c(c) + 1), 2);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(aE, c);
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }
}

