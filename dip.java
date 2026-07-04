/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dip
extends des<drd>
implements dna {
    public static final MapCodec<dip> b = dip.b(dip::new);
    public static final dtw c = dju.aE;
    public static final dtt d = dts.C;
    protected static final exv e = dfy.a(1.0, 0.0, 1.0, 15.0, 14.0, 15.0);
    private static final wz f = wz.c("container.enderchest");

    @Override
    public MapCodec<dip> a() {
        return b;
    }

    protected dip(dtb.d $$0) {
        super($$0, () -> dqj.d);
        this.k((dtc)((dtc)((dtc)this.E.b()).a(c, ji.c)).a(d, false));
    }

    @Override
    public dif.c<? extends dqo> a(dtc $$0, dcw $$1, jd $$2, boolean $$3) {
        return dif.b::b;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return e;
    }

    @Override
    protected dmf a_(dtc $$0) {
        return dmf.b;
    }

    @Override
    public dtc a(cyd $$0) {
        epe $$1 = $$0.q().b_($$0.a());
        return (dtc)((dtc)this.o().a(c, $$0.g().g())).a(d, $$1.a() == epf.c);
    }

    @Override
    protected bqr a(dtc $$0, dcw $$12, jd $$22, cmx $$32, ewy $$4) {
        crh $$5 = $$32.gl();
        dqh $$6 = $$12.c_($$22);
        if ($$5 == null || !($$6 instanceof drd)) {
            return bqr.a($$12.B);
        }
        jd $$7 = $$22.d();
        if ($$12.a_($$7).g($$12, $$7)) {
            return bqr.a($$12.B);
        }
        if ($$12.B) {
            return bqr.a;
        }
        drd $$8 = (drd)$$6;
        $$5.a($$8);
        $$32.a(new brb(($$1, $$2, $$3) -> cqc.a($$1, $$2, $$5), f));
        $$32.a(avz.aj);
        clo.a($$32, true);
        return bqr.c;
    }

    @Override
    public dqh a(jd $$0, dtc $$1) {
        return new drd($$0, $$1);
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$0, dtc $$1, dqj<T> $$2) {
        return $$0.B ? dip.a($$2, dqj.d, drd::a) : null;
    }

    @Override
    public void a(dtc $$0, dcw $$1, jd $$2, ayw $$3) {
        for (int $$4 = 0; $$4 < 3; ++$$4) {
            int $$5 = $$3.a(2) * 2 - 1;
            int $$6 = $$3.a(2) * 2 - 1;
            double $$7 = (double)$$2.u() + 0.5 + 0.25 * (double)$$5;
            double $$8 = (float)$$2.v() + $$3.i();
            double $$9 = (double)$$2.w() + 0.5 + 0.25 * (double)$$6;
            double $$10 = $$3.i() * (float)$$5;
            double $$11 = ((double)$$3.i() - 0.5) * 0.125;
            double $$12 = $$3.i() * (float)$$6;
            $$1.a(lm.ac, $$7, $$8, $$9, $$10, $$11, $$12);
        }
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(c, $$1.a($$0.c(c)));
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        return $$0.a($$1.a($$0.c(c)));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(c, d);
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(d).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(d).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        dqh $$4 = $$1.c_($$2);
        if ($$4 instanceof drd) {
            ((drd)$$4).b();
        }
    }
}

