/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class djz
extends dhu {
    public static final MapCodec<djz> i = djz.b(djz::new);

    public MapCodec<? extends djz> a() {
        return i;
    }

    protected djz(dtb.d $$0) {
        super(1.0f, 1.0f, 16.0f, 16.0f, 16.0f, $$0);
        this.k((dtc)((dtc)((dtc)((dtc)((dtc)((dtc)this.E.b()).a(a, false)).a(b, false)).a(c, false)).a(d, false)).a(e, false));
    }

    @Override
    public dtc a(cyd $$0) {
        dcw $$1 = $$0.q();
        jd $$2 = $$0.a();
        epe $$3 = $$0.q().b_($$0.a());
        jd $$4 = $$2.f();
        jd $$5 = $$2.g();
        jd $$6 = $$2.h();
        jd $$7 = $$2.i();
        dtc $$8 = $$1.a_($$4);
        dtc $$9 = $$1.a_($$5);
        dtc $$10 = $$1.a_($$6);
        dtc $$11 = $$1.a_($$7);
        return (dtc)((dtc)((dtc)((dtc)((dtc)this.o().a(a, this.a($$8, $$8.d($$1, $$4, ji.d)))).a(c, this.a($$9, $$9.d($$1, $$5, ji.c)))).a(d, this.a($$10, $$10.d($$1, $$6, ji.f)))).a(b, this.a($$11, $$11.d($$1, $$7, ji.e)))).a(e, $$3.a() == epf.c);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(e).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        if ($$1.o().d()) {
            return (dtc)$$0.a((duf)f.get($$1), this.a($$2, $$2.d($$3, $$5, $$1.g())));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected exv c(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return exs.a();
    }

    @Override
    protected boolean a(dtc $$0, dtc $$1, ji $$2) {
        if ($$1.a(this)) {
            if (!$$2.o().d()) {
                return true;
            }
            if (((Boolean)$$0.c((duf)f.get($$2))).booleanValue() && ((Boolean)$$1.c((duf)f.get($$2.g()))).booleanValue()) {
                return true;
            }
        }
        return super.a($$0, $$1, $$2);
    }

    public final boolean a(dtc $$0, boolean $$1) {
        return !djz.j($$0) && $$1 || $$0.b() instanceof djz || $$0.a(awe.M);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(a, b, d, c, e);
    }
}

