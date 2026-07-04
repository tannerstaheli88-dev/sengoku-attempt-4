/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import java.util.Optional;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class dlc
extends dfy
implements dlr {
    public static final MapCodec<dlc> a = dlc.b(dlc::new);
    public static final dua<ji.a> b = dts.H;
    private static final Logger f = LogUtils.getLogger();
    protected static final int c = 2;
    protected static final exv d = dfy.a(0.0, 0.0, 6.0, 16.0, 16.0, 10.0);
    protected static final exv e = dfy.a(6.0, 0.0, 0.0, 10.0, 16.0, 16.0);

    public MapCodec<dlc> a() {
        return a;
    }

    public dlc(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.E.b()).a(b, ji.a.a));
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        switch ($$0.c(b)) {
            case c: {
                return e;
            }
        }
        return d;
    }

    @Override
    protected void b(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if ($$1.D_().j() && $$1.ab().b(dcs.e) && $$3.a(2000) < $$1.al().a()) {
            cky $$4;
            while ($$1.a_($$2).a(this)) {
                $$2 = $$2.e();
            }
            if ($$1.a_($$2).a((dcc)$$1, $$2, bsx.bx) && ($$4 = bsx.bx.a($$1, $$2.d(), btr.d)) != null) {
                $$4.ay();
            }
        }
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        boolean $$8;
        ji.a $$6 = $$1.o();
        ji.a $$7 = $$0.c(b);
        boolean bl2 = $$8 = $$7 != $$6 && $$6.d();
        if ($$8 || $$2.a(this) || new eqe($$3, $$4, $$7).c()) {
            return super.a($$0, $$1, $$2, $$3, $$4, $$5);
        }
        return dga.a.o();
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, bsr $$3) {
        if ($$3.o(false)) {
            $$3.a(this, $$2);
        }
    }

    @Override
    public int a(aqu $$0, bsr $$1) {
        if ($$1 instanceof cmx) {
            cmx $$2 = (cmx)$$1;
            return Math.max(1, $$0.ab().c($$2.fZ().a ? dcs.F : dcs.E));
        }
        return 0;
    }

    @Override
    @Nullable
    public eqc a(aqu $$0, bsr $$1, jd $$2) {
        akq<dcw> $$3 = $$0.af() == dcw.i ? dcw.h : dcw.i;
        aqu $$4 = $$0.o().a($$3);
        if ($$4 == null) {
            return null;
        }
        boolean $$5 = $$4.af() == dcw.i;
        dut $$6 = $$4.C_();
        double $$7 = dwy.a($$0.D_(), $$4.D_());
        jd $$8 = $$6.b($$1.dt() * $$7, $$1.dv(), $$1.dz() * $$7);
        return this.a($$4, $$1, $$2, $$8, $$5, $$6);
    }

    @Nullable
    private eqc a(aqu $$0, bsr $$12, jd $$22, jd $$3, boolean $$4, dut $$5) {
        eqc.a $$14;
        l.a $$13;
        Optional<jd> $$6 = $$0.p().a($$3, $$4, $$5);
        if ($$6.isPresent()) {
            jd $$7 = $$6.get();
            dtc $$8 = $$0.a_($$7);
            l.a $$9 = l.a($$7, $$8.c(dts.H), 21, ji.a.b, 21, (jd $$2) -> $$0.a_((jd)$$2) == $$8);
            eqc.a $$10 = eqc.b.then($$1 -> $$1.f($$7));
        } else {
            ji.a $$11 = $$12.dO().a_($$22).d(b).orElse(ji.a.a);
            Optional<l.a> $$122 = $$0.p().a($$3, $$11);
            if ($$122.isEmpty()) {
                f.error("Unable to create a portal, likely target out of worldborder");
                return null;
            }
            $$13 = $$122.get();
            $$14 = eqc.b.then(eqc.c);
        }
        return dlc.a($$12, $$22, $$13, $$0, $$14);
    }

    private static eqc a(bsr $$0, jd $$1, l.a $$22, aqu $$3, eqc.a $$4) {
        exc $$10;
        ji.a $$9;
        dtc $$5 = $$0.dO().a_($$1);
        if ($$5.b(dts.H)) {
            ji.a $$6 = $$5.c(dts.H);
            l.a $$7 = l.a($$1, $$6, 21, ji.a.b, 21, (jd $$2) -> $$0.dO().a_((jd)$$2) == $$5);
            exc $$8 = $$0.a($$6, $$7);
        } else {
            $$9 = ji.a.a;
            $$10 = new exc(0.5, 0.0, 0.0);
        }
        return dlc.a($$3, $$22, $$9, $$10, $$0, $$0.dr(), $$0.dE(), $$0.dG(), $$4);
    }

    private static eqc a(aqu $$0, l.a $$1, ji.a $$2, exc $$3, bsr $$4, exc $$5, float $$6, float $$7, eqc.a $$8) {
        jd $$9 = $$1.a;
        dtc $$10 = $$0.a_($$9);
        ji.a $$11 = $$10.d(dts.H).orElse(ji.a.a);
        double $$12 = $$1.b;
        double $$13 = $$1.c;
        bsu $$14 = $$4.a($$4.at());
        int $$15 = $$2 == $$11 ? 0 : 90;
        exc $$16 = $$2 == $$11 ? $$5 : new exc($$5.e, $$5.d, -$$5.c);
        double $$17 = (double)$$14.a() / 2.0 + ($$12 - (double)$$14.a()) * $$3.a();
        double $$18 = ($$13 - (double)$$14.b()) * $$3.b();
        double $$19 = 0.5 + $$3.c();
        boolean $$20 = $$11 == ji.a.a;
        exc $$21 = new exc((double)$$9.u() + ($$20 ? $$17 : $$19), (double)$$9.v() + $$18, (double)$$9.w() + ($$20 ? $$19 : $$17));
        exc $$22 = eqe.a($$21, $$0, $$4, $$14);
        return new eqc($$0, $$22, $$16, $$6 + (float)$$15, $$7, $$8);
    }

    @Override
    public dlr.a b() {
        return dlr.a.a;
    }

    @Override
    public void a(dtc $$0, dcw $$1, jd $$2, ayw $$3) {
        if ($$3.a(100) == 0) {
            $$1.a((double)$$2.u() + 0.5, (double)$$2.v() + 0.5, (double)$$2.w() + 0.5, avp.uH, avq.e, 0.5f, $$3.i() * 0.4f + 0.8f, false);
        }
        for (int $$4 = 0; $$4 < 4; ++$$4) {
            double $$5 = (double)$$2.u() + $$3.j();
            double $$6 = (double)$$2.v() + $$3.j();
            double $$7 = (double)$$2.w() + $$3.j();
            double $$8 = ((double)$$3.i() - 0.5) * 0.5;
            double $$9 = ((double)$$3.i() - 0.5) * 0.5;
            double $$10 = ((double)$$3.i() - 0.5) * 0.5;
            int $$11 = $$3.a(2) * 2 - 1;
            if ($$1.a_($$2.h()).a(this) || $$1.a_($$2.i()).a(this)) {
                $$7 = (double)$$2.w() + 0.5 + 0.25 * (double)$$11;
                $$10 = $$3.i() * 2.0f * (float)$$11;
            } else {
                $$5 = (double)$$2.u() + 0.5 + 0.25 * (double)$$11;
                $$8 = $$3.i() * 2.0f * (float)$$11;
            }
            $$1.a(lm.ac, $$5, $$6, $$7, $$8, $$9, $$10);
        }
    }

    @Override
    public cuq a(dcz $$0, jd $$1, dtc $$2) {
        return cuq.l;
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        switch ($$1) {
            case d: 
            case b: {
                switch ($$0.c(b)) {
                    case a: {
                        return (dtc)$$0.a(b, ji.a.c);
                    }
                    case c: {
                        return (dtc)$$0.a(b, ji.a.a);
                    }
                }
                return $$0;
            }
        }
        return $$0;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{b});
    }
}

