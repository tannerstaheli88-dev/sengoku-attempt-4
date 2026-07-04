/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;
import java.util.Iterator;

public class dmo
extends dfy
implements dna {
    public static final MapCodec<dmo> a = dmo.b(dmo::new);
    private static final int f = 1;
    private static final exv g;
    private static final exv h;
    private static final exv i;
    private static final exv j;
    public static final int b = 7;
    public static final duc c;
    public static final dtt d;
    public static final dtt e;

    public MapCodec<dmo> a() {
        return a;
    }

    protected dmo(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)((dtc)this.E.b()).a(c, 7)).a(d, false)).a(e, false));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(c, d, e);
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        if (!$$3.a($$0.b().r())) {
            return $$0.c(e) != false ? h : g;
        }
        return exs.b();
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2) {
        return exs.b();
    }

    @Override
    protected boolean a(dtc $$0, cyd $$1) {
        return $$1.n().a(this.r());
    }

    @Override
    public dtc a(cyd $$0) {
        jd $$1 = $$0.a();
        dcw $$2 = $$0.q();
        int $$3 = dmo.a($$2, $$1);
        return (dtc)((dtc)((dtc)this.o().a(d, $$2.b_($$1).a() == epf.c)).a(c, $$3)).a(e, this.a((dcc)$$2, $$1, $$3));
    }

    @Override
    protected void b(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if (!$$1.B) {
            $$1.a($$2, (dfy)this, 1);
        }
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(d).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        if (!$$3.x_()) {
            $$3.a($$4, this, 1);
        }
        return $$0;
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        int $$4 = dmo.a($$1, $$2);
        dtc $$5 = (dtc)((dtc)$$0.a(c, $$4)).a(e, this.a((dcc)$$1, $$2, $$4));
        if ($$5.c(c) == 7) {
            if ($$0.c(c) == 7) {
                cjg.a($$1, $$2, $$5);
            } else {
                $$1.b($$2, true);
            }
        } else if ($$0 != $$5) {
            $$1.a($$2, $$5, 3);
        }
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        return dmo.a($$1, $$2) < 7;
    }

    @Override
    protected exv b(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        if (!$$3.a(exs.b(), $$2, true) || $$3.b()) {
            if ($$0.c(c) != 0 && $$0.c(e).booleanValue() && $$3.a(j, $$2, true)) {
                return i;
            }
            return exs.a();
        }
        return g;
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(d).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    private boolean a(dcc $$0, jd $$1, int $$2) {
        return $$2 > 0 && !$$0.a_($$1.e()).a(this);
    }

    public static int a(dcc $$0, jd $$1) {
        ji $$5;
        dtc $$6;
        jd.a $$2 = $$1.k().c(ji.a);
        dtc $$3 = $$0.a_($$2);
        int $$4 = 7;
        if ($$3.a(dga.nS)) {
            $$4 = $$3.c(c);
        } else if ($$3.d($$0, $$2, ji.b)) {
            return 0;
        }
        Iterator<ji> iterator = ji.c.a.iterator();
        while (iterator.hasNext() && (!($$6 = $$0.a_($$2.a((kh)$$1, $$5 = iterator.next()))).a(dga.nS) || ($$4 = Math.min($$4, $$6.c(c) + 1)) != 1)) {
        }
        return $$4;
    }

    static {
        i = dfy.a(0.0, 0.0, 0.0, 16.0, 2.0, 16.0);
        j = exs.b().a(0.0, -1.0, 0.0);
        c = dts.aW;
        d = dts.C;
        e = dts.b;
        exv $$0 = dfy.a(0.0, 14.0, 0.0, 16.0, 16.0, 16.0);
        exv $$1 = dfy.a(0.0, 0.0, 0.0, 2.0, 16.0, 2.0);
        exv $$2 = dfy.a(14.0, 0.0, 0.0, 16.0, 16.0, 2.0);
        exv $$3 = dfy.a(0.0, 0.0, 14.0, 2.0, 16.0, 16.0);
        exv $$4 = dfy.a(14.0, 0.0, 14.0, 16.0, 16.0, 16.0);
        g = exs.a($$0, $$1, $$2, $$3, $$4);
        exv $$5 = dfy.a(0.0, 0.0, 0.0, 2.0, 2.0, 16.0);
        exv $$6 = dfy.a(14.0, 0.0, 0.0, 16.0, 2.0, 16.0);
        exv $$7 = dfy.a(0.0, 0.0, 14.0, 16.0, 2.0, 16.0);
        exv $$8 = dfy.a(0.0, 0.0, 0.0, 16.0, 2.0, 2.0);
        h = exs.a(i, g, $$6, $$5, $$8, $$7);
    }
}

