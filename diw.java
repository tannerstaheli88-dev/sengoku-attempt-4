/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class diw
extends dhu {
    public static final MapCodec<diw> i = diw.b(diw::new);
    private final exv[] j;

    public MapCodec<diw> a() {
        return i;
    }

    public diw(dtb.d $$0) {
        super(2.0f, 2.0f, 16.0f, 16.0f, 24.0f, $$0);
        this.k((dtc)((dtc)((dtc)((dtc)((dtc)((dtc)this.E.b()).a(a, false)).a(b, false)).a(c, false)).a(d, false)).a(e, false));
        this.j = this.a(2.0f, 1.0f, 16.0f, 6.0f, 15.0f);
    }

    @Override
    protected exv f(dtc $$0, dcc $$1, jd $$2) {
        return this.j[this.g($$0)];
    }

    @Override
    protected exv c(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return this.a($$0, $$1, $$2, $$3);
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }

    public boolean a(dtc $$0, boolean $$1, ji $$2) {
        dfy $$3 = $$0.b();
        boolean $$4 = this.m($$0);
        boolean $$5 = $$3 instanceof dix && dix.a($$0, $$2);
        return !diw.j($$0) && $$1 || $$4 || $$5;
    }

    private boolean m(dtc $$0) {
        return $$0.a(awe.T) && $$0.a(awe.l) == this.o().a(awe.l);
    }

    @Override
    protected bqt a(cuq $$0, dtc $$1, dcw $$2, jd $$3, cmx $$4, bqq $$5, ewy $$6) {
        if ($$2.B) {
            return $$0.a(cut.uK) ? bqt.a : bqt.e;
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5, $$6);
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        return !$$1.x_() ? cuz.a($$3, $$1, $$2) : bqr.e;
    }

    @Override
    public dtc a(cyd $$0) {
        dcw $$1 = $$0.q();
        jd $$2 = $$0.a();
        epe $$3 = $$0.q().b_($$0.a());
        jd $$4 = $$2.f();
        jd $$5 = $$2.i();
        jd $$6 = $$2.g();
        jd $$7 = $$2.h();
        dtc $$8 = $$1.a_($$4);
        dtc $$9 = $$1.a_($$5);
        dtc $$10 = $$1.a_($$6);
        dtc $$11 = $$1.a_($$7);
        return (dtc)((dtc)((dtc)((dtc)((dtc)super.a($$0).a(a, this.a($$8, $$8.d($$1, $$4, ji.d), ji.d))).a(b, this.a($$9, $$9.d($$1, $$5, ji.e), ji.e))).a(c, this.a($$10, $$10.d($$1, $$6, ji.c), ji.c))).a(d, this.a($$11, $$11.d($$1, $$7, ji.f), ji.f))).a(e, $$3.a() == epf.c);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(e).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        if ($$1.o().e() == ji.c.a) {
            return (dtc)$$0.a((duf)f.get($$1), this.a($$2, $$2.d($$3, $$5, $$1.g()), $$1.g()));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(a, b, d, c, e);
    }
}

