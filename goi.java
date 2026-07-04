/*
 * Decompiled with CFR 0.152.
 */
public class goi
extends gov<cfo, fvm<cfo>> {
    private final gev a;

    public goi(gmf<cfo, fvm<cfo>> $$0, gev $$1) {
        super($$0);
        this.a = $$1;
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, cfo $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        boolean $$10 = $$3.fH();
        boolean $$11 = $$3.o_();
        $$0.a();
        if ($$11) {
            float $$12 = 0.75f;
            $$0.b(0.75f, 0.75f, 0.75f);
            $$0.a(0.0f, 0.5f, 0.209375f);
        }
        $$0.a(((fvm)this.c()).a.b / 16.0f, ((fvm)this.c()).a.c / 16.0f, ((fvm)this.c()).a.d / 16.0f);
        float $$13 = $$3.H($$6);
        $$0.a(a.f.rotation($$13));
        $$0.a(a.d.rotationDegrees($$8));
        $$0.a(a.b.rotationDegrees($$9));
        if ($$3.o_()) {
            if ($$10) {
                $$0.a(0.4f, 0.26f, 0.15f);
            } else {
                $$0.a(0.06f, 0.26f, -0.5f);
            }
        } else if ($$10) {
            $$0.a(0.46f, 0.26f, 0.22f);
        } else {
            $$0.a(0.06f, 0.27f, -0.5f);
        }
        $$0.a(a.b.rotationDegrees(90.0f));
        if ($$10) {
            $$0.a(a.f.rotationDegrees(90.0f));
        }
        cuq $$14 = $$3.a(bsy.a);
        this.a.a($$3, $$14, cun.h, false, $$0, $$1, $$2);
        $$0.b();
    }
}

