/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dkb
extends dfk {
    public static final MapCodec<dkb> a = dkb.b(dkb::new);
    public static final dtt b = dts.n;

    public MapCodec<dkb> a() {
        return a;
    }

    protected dkb(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.E.b()).a(b, false));
    }

    @Override
    public void a(dcw $$0, jd $$1, dtc $$2, @Nullable btn $$3, cuq $$4) {
        super.a($$0, $$1, $$2, $$3, $$4);
        cxh $$5 = $$4.a(kq.O, cxh.a);
        if ($$5.a("RecordItem")) {
            $$0.a($$1, (dtc)$$2.a(b, true), 2);
        }
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        dqh dqh2;
        if ($$0.c(b).booleanValue() && (dqh2 = $$1.c_($$2)) instanceof drj) {
            drj $$5 = (drj)dqh2;
            $$5.l();
            return bqr.a($$1.B);
        }
        return bqr.e;
    }

    @Override
    protected bqt a(cuq $$0, dtc $$1, dcw $$2, jd $$3, cmx $$4, bqq $$5, ewy $$6) {
        if ($$1.c(b).booleanValue()) {
            return bqt.d;
        }
        cuq $$7 = $$4.b($$5);
        bqt $$8 = cuu.a($$2, $$3, $$7, $$4);
        if (!$$8.a()) {
            return bqt.d;
        }
        return $$8;
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$0.a($$3.b())) {
            return;
        }
        dqh dqh2 = $$1.c_($$2);
        if (dqh2 instanceof drj) {
            drj $$5 = (drj)dqh2;
            $$5.l();
        }
        super.a($$0, $$1, $$2, $$3, $$4);
    }

    @Override
    public dqh a(jd $$0, dtc $$1) {
        return new drj($$0, $$1);
    }

    @Override
    public boolean e_(dtc $$0) {
        return true;
    }

    @Override
    public int a(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        drj $$4;
        dqh dqh2 = $$1.c_($$2);
        if (dqh2 instanceof drj && ($$4 = (drj)dqh2).j().a()) {
            return 15;
        }
        return 0;
    }

    @Override
    protected boolean c_(dtc $$0) {
        return true;
    }

    @Override
    protected int a(dtc $$0, dcw $$1, jd $$2) {
        dqh dqh2 = $$1.c_($$2);
        if (dqh2 instanceof drj) {
            drj $$3 = (drj)dqh2;
            return $$3.u();
        }
        return 0;
    }

    @Override
    protected dmf a_(dtc $$0) {
        return dmf.c;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{b});
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$0, dtc $$1, dqj<T> $$2) {
        if ($$1.c(b).booleanValue()) {
            return dkb.a($$2, dqj.e, drj::a);
        }
        return null;
    }
}

