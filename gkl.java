/*
 * Decompiled with CFR 0.152.
 */
public class gkl
extends gki<cnh> {
    private static final akr a = akr.b("textures/entity/illager/evoker_fangs.png");
    private final fvl<cnh> g;

    public gkl(gkj.a $$0) {
        super($$0);
        this.g = new fvl($$0.a(fyj.ad));
    }

    @Override
    public void a(cnh $$0, float $$1, float $$2, fbi $$3, gez $$4, int $$5) {
        float $$6 = $$0.a($$2);
        if ($$6 == 0.0f) {
            return;
        }
        float $$7 = 2.0f;
        if ($$6 > 0.9f) {
            $$7 *= (1.0f - $$6) / 0.1f;
        }
        $$3.a();
        $$3.a(a.d.rotationDegrees(90.0f - $$0.dE()));
        $$3.b(-$$7, -$$7, $$7);
        float $$8 = 0.03125f;
        $$3.a(0.0, -0.626, 0.0);
        $$3.b(0.5f, 0.5f, 0.5f);
        this.g.a($$0, $$6, 0.0f, 0.0f, $$0.dE(), $$0.dG());
        fbm $$9 = $$4.getBuffer(this.g.a(a));
        this.g.a($$3, $$9, $$5, gqc.d);
        $$3.b();
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    public akr a(cnh $$0) {
        return a;
    }
}

