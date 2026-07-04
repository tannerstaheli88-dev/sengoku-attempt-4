/*
 * Decompiled with CFR 0.152.
 */
public class goo<T extends btn, M extends fvk<T>>
extends gov<T, M> {
    private final gev a;

    public goo(gmf<T, M> $$0, gev $$1) {
        super($$0);
        this.a = $$1;
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, T $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        cuq $$12;
        boolean $$10 = ((btn)$$3).fq() == btg.b;
        cuq $$11 = $$10 ? ((btn)$$3).eU() : ((btn)$$3).eT();
        cuq cuq2 = $$12 = $$10 ? ((btn)$$3).eT() : ((btn)$$3).eU();
        if ($$11.e() && $$12.e()) {
            return;
        }
        $$0.a();
        if (((fvk)this.c()).e) {
            float $$13 = 0.5f;
            $$0.a(0.0f, 0.75f, 0.0f);
            $$0.b(0.5f, 0.5f, 0.5f);
        }
        this.a((btn)$$3, $$12, cun.c, btg.b, $$0, $$1, $$2);
        this.a((btn)$$3, $$11, cun.b, btg.a, $$0, $$1, $$2);
        $$0.b();
    }

    protected void a(btn $$0, cuq $$1, cun $$2, btg $$3, fbi $$4, gez $$5, int $$6) {
        if ($$1.e()) {
            return;
        }
        $$4.a();
        ((fuj)this.c()).a($$3, $$4);
        $$4.a(a.b.rotationDegrees(-90.0f));
        $$4.a(a.d.rotationDegrees(180.0f));
        boolean $$7 = $$3 == btg.a;
        $$4.a((float)($$7 ? -1 : 1) / 16.0f, 0.125f, -0.625f);
        this.a.a($$0, $$1, $$2, $$7, $$4, $$5, $$6);
        $$4.b();
    }
}

