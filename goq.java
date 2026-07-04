/*
 * Decompiled with CFR 0.152.
 */
public class goq<T extends cfr>
extends gov<T, fvd<T>> {
    private final gft a;

    public goq(gmf<T, fvd<T>> $$0, gft $$1) {
        super($$0);
        this.a = $$1;
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, T $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        boolean $$11;
        if (((bsl)$$3).o_()) {
            return;
        }
        fgo $$10 = fgo.Q();
        boolean bl2 = $$11 = $$10.b((bsr)$$3) && ((bsr)$$3).ci();
        if (((bsr)$$3).ci() && !$$11) {
            return;
        }
        dtc $$12 = ((cfr)$$3).t().a();
        int $$13 = glk.c($$3, 0.0f);
        gsm $$14 = this.a.a($$12);
        $$0.a();
        $$0.a(0.2f, -0.35f, 0.5f);
        $$0.a(a.d.rotationDegrees(-48.0f));
        $$0.b(-1.0f, -1.0f, 1.0f);
        $$0.a(-0.5f, -0.5f, -0.5f);
        this.a($$0, $$1, $$2, $$11, $$12, $$13, $$14);
        $$0.b();
        $$0.a();
        $$0.a(0.2f, -0.35f, 0.5f);
        $$0.a(a.d.rotationDegrees(42.0f));
        $$0.a(0.1f, 0.0f, -0.6f);
        $$0.a(a.d.rotationDegrees(-48.0f));
        $$0.b(-1.0f, -1.0f, 1.0f);
        $$0.a(-0.5f, -0.5f, -0.5f);
        this.a($$0, $$1, $$2, $$11, $$12, $$13, $$14);
        $$0.b();
        $$0.a();
        ((fvd)this.c()).d().a($$0);
        $$0.a(0.0f, -0.7f, -0.2f);
        $$0.a(a.d.rotationDegrees(-78.0f));
        $$0.b(-1.0f, -1.0f, 1.0f);
        $$0.a(-0.5f, -0.5f, -0.5f);
        this.a($$0, $$1, $$2, $$11, $$12, $$13, $$14);
        $$0.b();
    }

    private void a(fbi $$0, gez $$1, int $$2, boolean $$3, dtc $$4, int $$5, gsm $$6) {
        if ($$3) {
            this.a.b().a($$0.c(), $$1.getBuffer(gfh.r(gqk.e)), $$4, $$6, 0.0f, 0.0f, 0.0f, $$2, $$5);
        } else {
            this.a.a($$4, $$0, $$1, $$2, $$5);
        }
    }
}

