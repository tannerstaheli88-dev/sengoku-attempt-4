/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import java.util.Optional;
import javax.annotation.Nullable;

public class dhr
extends dfk {
    public static final MapCodec<dhr> a = dhr.b(dhr::new);
    public static final dtt b = dts.bx;
    public static final dtt c = dts.A;
    private static final dua<jk> d = dts.T;
    private static final int e = 6;
    private static final int f = 4;
    private static final cza g = new cza(10);
    private static final int h = 17;

    public dhr(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)((dtc)this.E.b()).a(d, jk.k)).a(c, false)).a(b, false));
    }

    protected MapCodec<dhr> a() {
        return a;
    }

    @Override
    protected boolean c_(dtc $$0) {
        return true;
    }

    @Override
    protected int a(dtc $$0, dcw $$1, jd $$2) {
        dqh $$3 = $$1.c_($$2);
        if ($$3 instanceof dqv) {
            dqv $$4 = (dqv)$$3;
            return $$4.u();
        }
        return 0;
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dfy $$3, jd $$4, boolean $$5) {
        boolean $$6 = $$1.C($$2);
        boolean $$7 = $$0.c(c);
        dqh $$8 = $$1.c_($$2);
        if ($$6 && !$$7) {
            $$1.a($$2, (dfy)this, 4);
            $$1.a($$2, (dtc)$$0.a(c, true), 2);
            this.a($$8, true);
        } else if (!$$6 && $$7) {
            $$1.a($$2, (dtc)((dtc)$$0.a(c, false)).a(b, false), 2);
            this.a($$8, false);
        }
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        this.a($$0, $$1, $$2);
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$0, dtc $$1, dqj<T> $$2) {
        return $$0.B ? null : dhr.a($$2, dqj.P, dqv::a);
    }

    private void a(@Nullable dqh $$0, boolean $$1) {
        if ($$0 instanceof dqv) {
            dqv $$2 = (dqv)$$0;
            $$2.a($$1);
        }
    }

    @Override
    public dqh a(jd $$0, dtc $$1) {
        dqv $$2 = new dqv($$0, $$1);
        $$2.a($$1.b(c) && $$1.c(c) != false);
        return $$2;
    }

    @Override
    public dtc a(cyd $$0) {
        ji $$1 = $$0.d().g();
        ji $$2 = switch ($$1) {
            default -> throw new MatchException(null, null);
            case ji.a -> $$0.g().g();
            case ji.b -> $$0.g();
            case ji.c, ji.d, ji.e, ji.f -> ji.b;
        };
        return (dtc)((dtc)this.o().a(d, jk.a($$1, $$2))).a(c, $$0.q().C($$0.a()));
    }

    @Override
    public void a(dcw $$0, jd $$1, dtc $$2, btn $$3, cuq $$4) {
        if ($$2.c(c).booleanValue()) {
            $$0.a($$1, (dfy)this, 4);
        }
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        bqn.a($$0, $$3, $$1, $$2);
        super.a($$0, $$1, $$2, $$3, $$4);
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        if ($$1.B) {
            return bqr.a;
        }
        dqh $$5 = $$1.c_($$2);
        if ($$5 instanceof dqv) {
            $$3.a((dqv)$$5);
        }
        return bqr.c;
    }

    /*
     * WARNING - void declaration
     */
    protected void a(dtc $$02, aqu $$1, jd $$2) {
        void $$4;
        dqh dqh2 = $$1.c_($$2);
        if (!(dqh2 instanceof dqv)) {
            return;
        }
        dqv $$3 = (dqv)dqh2;
        cyp $$5 = $$4.aE_();
        Optional<czb<cyq>> $$6 = dhr.a($$1, $$5);
        if ($$6.isEmpty()) {
            $$1.c(1050, $$2, 0);
            return;
        }
        czb<cyq> $$7 = $$6.get();
        cuq $$8 = $$7.b().a($$5, $$1.H_());
        if ($$8.e()) {
            $$1.c(1050, $$2, 0);
            return;
        }
        $$4.d(6);
        $$1.a($$2, (dtc)$$02.a(b, true), 2);
        $$8.a($$1);
        this.a($$1, $$2, (dqv)$$4, $$8, $$02, $$7);
        for (cuq $$9 : $$7.b().a($$5)) {
            if ($$9.e()) continue;
            this.a($$1, $$2, (dqv)$$4, $$9, $$02, $$7);
        }
        $$4.j().forEach($$0 -> {
            if ($$0.e()) {
                return;
            }
            $$0.h(1);
        });
        $$4.e();
    }

    public static Optional<czb<cyq>> a(dcw $$0, cyp $$1) {
        return g.a($$0, $$1);
    }

    private void a(aqu $$0, jd $$1, dqv $$2, cuq $$3, dtc $$4, czb<cyq> $$5) {
        ji $$6 = $$4.c(d).a();
        bqk $$7 = drh.a((dcw)$$0, $$1.a($$6));
        cuq $$8 = $$3.s();
        if ($$7 != null && ($$7 instanceof dqv || $$3.H() > $$7.e_($$3))) {
            cuq $$9;
            cuq $$10;
            while (!$$8.e() && ($$10 = drh.a((bqk)$$2, $$7, $$9 = $$8.c(1), $$6.g())).e()) {
                $$8.h(1);
            }
        } else if ($$7 != null) {
            int $$11;
            while (!$$8.e() && ($$11 = $$8.H()) != ($$8 = drh.a((bqk)$$2, $$7, $$8, $$6.g())).H()) {
            }
        }
        if (!$$8.e()) {
            exc $$12 = exc.b($$1);
            exc $$13 = $$12.a($$6, 0.7);
            kw.a($$0, $$8, 6, $$6, $$13);
            for (aqv $$14 : $$0.a(aqv.class, ewx.a($$12, 17.0, 17.0, 17.0))) {
                an.ad.a($$14, $$5.a(), $$2.j());
            }
            $$0.c(1049, $$1, 0);
            $$0.c(2010, $$1, $$6.d());
        }
    }

    @Override
    protected dmf a_(dtc $$0) {
        return dmf.c;
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(d, $$1.a().a($$0.c(d)));
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        return (dtc)$$0.a(d, $$1.a().a($$0.c(d)));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(d, c, b);
    }
}

