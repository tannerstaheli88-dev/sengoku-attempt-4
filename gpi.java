/*
 * Decompiled with CFR 0.152.
 */
public class gpi<T extends btn>
extends gnz<T, fxz<T>> {
    public gpi(gmf<T, fxz<T>> $$0, gev $$1) {
        super($$0, $$1);
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, T $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        cuq $$10 = ((btn)$$3).eT();
        $$0.a();
        if ($$10.a(cut.sk)) {
            ((fxz)this.c()).d().a($$0);
            ((fxz)this.c()).e().a($$0);
            $$0.a(0.0625f, 0.25f, 0.0f);
            $$0.a(a.f.rotationDegrees(180.0f));
            $$0.a(a.b.rotationDegrees(140.0f));
            $$0.a(a.f.rotationDegrees(10.0f));
            $$0.a(0.0f, -0.4f, 0.4f);
        }
        super.a($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8, $$9);
        $$0.b();
    }
}

