/*
 * Decompiled with CFR 0.152.
 */
public class gpa<T extends btn>
extends gov<T, fxi<T>> {
    private final fvk<T> a;

    public gpa(gmf<T, fxi<T>> $$0, fyg $$1) {
        super($$0);
        this.a = new fxi($$1.a(fyj.bu));
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, T $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        fbm $$13;
        boolean $$11;
        fgo $$10 = fgo.Q();
        boolean bl2 = $$11 = $$10.b((bsr)$$3) && ((bsr)$$3).ci();
        if (((bsr)$$3).ci() && !$$11) {
            return;
        }
        if ($$11) {
            fbm $$12 = $$1.getBuffer(gfh.r(this.a($$3)));
        } else {
            $$13 = $$1.getBuffer(gfh.i(this.a($$3)));
        }
        ((fxi)this.c()).a(this.a);
        this.a.a($$3, $$4, $$5, $$6);
        this.a.a($$3, $$4, $$5, $$7, $$8, $$9);
        this.a.a($$0, $$13, $$2, glk.c($$3, 0.0f));
    }
}

