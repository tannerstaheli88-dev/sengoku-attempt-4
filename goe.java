/*
 * Decompiled with CFR 0.152.
 */
public class goe<T extends btn, M extends fvk<T>>
extends gov<T, M> {
    private static final akr a = akr.b("textures/entity/elytra.png");
    private final fvh<T> b;

    public goe(gmf<T, M> $$0, fyg $$1) {
        super($$0);
        this.b = new fvh($$1.a(fyj.X));
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, T $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        akr $$16;
        cuq $$10 = ((btn)$$3).a(bsy.e);
        if (!$$10.a(cut.nT)) {
            return;
        }
        if ($$3 instanceof gdy) {
            gdy $$11 = (gdy)$$3;
            grl $$12 = $$11.b();
            if ($$12.d() != null) {
                akr $$13 = $$12.d();
            } else if ($$12.c() != null && $$11.a(cmy.a)) {
                akr $$14 = $$12.c();
            } else {
                akr $$15 = a;
            }
        } else {
            $$16 = a;
        }
        $$0.a();
        $$0.a(0.0f, 0.0f, 0.125f);
        ((fvk)this.c()).a(this.b);
        this.b.a($$3, $$4, $$5, $$7, $$8, $$9);
        fbm $$17 = glh.a($$1, gfh.a($$16), $$10.x());
        this.b.a($$0, $$17, $$2, gqc.d);
        $$0.b();
    }
}

