/*
 * Decompiled with CFR 0.152.
 */
public class gor
extends gov<cft, fwj<cft>> {
    private final gev a;

    public gor(gmf<cft, fwj<cft>> $$0, gev $$1) {
        super($$0);
        this.a = $$1;
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, cft $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        cuq $$10 = $$3.a(bsy.a);
        if (!$$3.x() || $$3.gC()) {
            return;
        }
        float $$11 = -0.6f;
        float $$12 = 1.4f;
        if ($$3.gl()) {
            $$11 -= 0.2f * ayo.a($$7 * 0.6f) + 0.2f;
            $$12 -= 0.09f * ayo.a($$7 * 0.6f);
        }
        $$0.a();
        $$0.a(0.1f, $$12, $$11);
        this.a.a($$3, $$10, cun.h, false, $$0, $$1, $$2);
        $$0.b();
    }
}

