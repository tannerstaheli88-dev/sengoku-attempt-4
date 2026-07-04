/*
 * Decompiled with CFR 0.152.
 */
public class gpb
extends gov<cgc, fxk<cgc>> {
    private final gft a;
    private final glh b;

    public gpb(gmf<cgc, fxk<cgc>> $$0, gft $$1, glh $$2) {
        super($$0);
        this.a = $$1;
        this.b = $$2;
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, cgc $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        boolean $$10;
        if (!$$3.t()) {
            return;
        }
        boolean bl2 = $$10 = fgo.Q().b($$3) && $$3.ci();
        if ($$3.ci() && !$$10) {
            return;
        }
        $$0.a();
        ((fxk)this.c()).c().a($$0);
        float $$11 = 0.625f;
        $$0.a(0.0f, -0.34375f, 0.0f);
        $$0.a(a.d.rotationDegrees(180.0f));
        $$0.b(0.625f, -0.625f, -0.625f);
        cuq $$12 = new cuq(dga.ee);
        if ($$10) {
            dtc $$13 = dga.ee.o();
            gsm $$14 = this.a.a($$13);
            int $$15 = glk.c($$3, 0.0f);
            $$0.a(-0.5f, -0.5f, -0.5f);
            this.a.b().a($$0.c(), $$1.getBuffer(gfh.r(gqk.e)), $$13, $$14, 0.0f, 0.0f, 0.0f, $$2, $$15);
        } else {
            this.b.a($$3, $$12, cun.f, false, $$0, $$1, $$3.dO(), $$2, glk.c($$3, 0.0f), $$3.an());
        }
        $$0.b();
    }
}

