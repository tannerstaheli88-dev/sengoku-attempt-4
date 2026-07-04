/*
 * Decompiled with CFR 0.152.
 */
public class kz
extends kw {
    private final cvm c;
    private final cvm.a d;

    /*
     * WARNING - void declaration
     */
    public kz(cul $$0) {
        void $$2;
        if (!($$0 instanceof cvm)) {
            throw new IllegalArgumentException(String.valueOf($$0) + " not instance of " + cvm.class.getSimpleName());
        }
        cvm $$1 = (cvm)((Object)$$0);
        this.c = $$2;
        this.d = $$2.c();
    }

    @Override
    public cuq a(ku $$0, cuq $$1) {
        aqu $$2 = $$0.b();
        ji $$3 = $$0.d().c(did.b);
        jw $$4 = this.d.b().getDispensePosition($$0, $$3);
        cnp $$5 = this.c.a($$2, $$4, $$1, $$3);
        this.c.a($$5, $$3.j(), $$3.k(), $$3.l(), this.d.d(), this.d.c());
        $$2.b($$5);
        $$1.h(1);
        return $$1;
    }

    @Override
    protected void a(ku $$0) {
        $$0.b().c(this.d.e().orElse(1002), $$0.c(), 0);
    }
}

