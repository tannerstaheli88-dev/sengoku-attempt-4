/*
 * Decompiled with CFR 0.152.
 */
public class ghm
implements ggz<drr> {
    private final fxd<?> a;

    public ghm(gha.a $$0) {
        this.a = new fxd($$0.a(fyj.bl));
    }

    @Override
    public void a(drr $$0, float $$1, fbi $$2, gez $$3, int $$4, int $$5) {
        gsq $$10;
        cti $$8;
        dtc $$7;
        ji $$6 = ji.b;
        if ($$0.m() && ($$7 = $$0.i().a_($$0.aD_())).b() instanceof dmy) {
            $$6 = $$7.c(dmy.b);
        }
        if (($$8 = $$0.u()) == null) {
            gsq $$9 = gfo.i;
        } else {
            $$10 = gfo.j.get($$8.a());
        }
        $$2.a();
        $$2.a(0.5f, 0.5f, 0.5f);
        float $$11 = 0.9995f;
        $$2.b(0.9995f, 0.9995f, 0.9995f);
        $$2.a($$6.b());
        $$2.b(1.0f, -1.0f, -1.0f);
        $$2.a(0.0f, -1.0f, 0.0f);
        fyk $$12 = this.a.b();
        $$12.a(0.0f, 24.0f - $$0.a($$1) * 0.5f * 16.0f, 0.0f);
        $$12.f = 270.0f * $$0.a($$1) * ((float)Math.PI / 180);
        fbm $$13 = $$10.a($$3, gfh::e);
        this.a.a($$2, $$13, $$4, $$5);
        $$2.b();
    }
}

