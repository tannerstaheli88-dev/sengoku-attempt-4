/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dmt
extends dfk
implements dna {
    public static final MapCodec<dmt> a = dmt.b(dmt::new);
    public static final dtt b = dts.F;
    public static final dtt c = dts.C;
    public static final dtt d = dts.G;
    protected static final exv e = dfy.a(0.0, 0.0, 0.0, 16.0, 8.0, 16.0);
    public static final double f = e.c(ji.a.b);

    public MapCodec<dmt> a() {
        return a;
    }

    public dmt(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)((dtc)this.E.b()).a(b, false)).a(c, false)).a(d, false));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{b});
        $$0.a(new duf[]{c});
        $$0.a(new duf[]{d});
    }

    @Override
    public void a(dcw $$0, jd $$1, dtc $$22, bsr $$3) {
        if ($$0 instanceof aqu) {
            aqu $$4 = (aqu)$$0;
            aqv $$5 = drq.a($$3);
            if ($$5 != null) {
                $$4.a($$1, dqj.L).ifPresent($$2 -> $$2.a($$4, $$5));
            }
        }
        super.a($$0, $$1, $$22, $$3);
    }

    @Override
    protected void a(dtc $$0, dcw $$12, jd $$2, dtc $$3, boolean $$4) {
        if ($$12 instanceof aqu) {
            aqu $$5 = (aqu)$$12;
            if ($$0.c(b).booleanValue() && !$$0.a($$3.b())) {
                $$5.a($$2, dqj.L).ifPresent($$1 -> $$1.a($$5));
            }
        }
        super.a($$0, $$12, $$2, $$3, $$4);
    }

    @Override
    protected void a(dtc $$0, aqu $$12, jd $$2, ayw $$3) {
        if ($$0.c(b).booleanValue()) {
            $$12.a($$2, (dtc)$$0.a(b, false), 3);
            $$12.a($$2, dqj.L).ifPresent($$1 -> $$1.a($$12));
        }
    }

    @Override
    protected dmf a_(dtc $$0) {
        return dmf.c;
    }

    @Override
    protected exv b(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return e;
    }

    @Override
    protected exv f(dtc $$0, dcc $$1, jd $$2) {
        return e;
    }

    @Override
    protected boolean f_(dtc $$0) {
        return true;
    }

    @Override
    @Nullable
    public dqh a(jd $$0, dtc $$1) {
        return new drq($$0, $$1);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(c).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        return (dtc)this.o().a(c, $$0.q().b_($$0.a()).a() == epf.c);
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(c).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, cuq $$3, boolean $$4) {
        super.a($$0, $$1, $$2, $$3, $$4);
        if ($$4) {
            this.a($$1, $$2, $$3, bpt.a(5));
        }
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$02, dtc $$12, dqj<T> $$22) {
        if (!$$02.B) {
            return dfk.a($$22, dqj.L, (dcw $$0, jd $$1, dtc $$2, ? super E $$3) -> dyi.c.a($$0, $$3.gm(), $$3.gn()));
        }
        return null;
    }
}

