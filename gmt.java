/*
 * Decompiled with CFR 0.152.
 */
public class gmt
extends glp<ckq, fxn<ckq>> {
    private static final akr a = akr.b("textures/entity/strider/strider.png");
    private static final akr i = akr.b("textures/entity/strider/strider_cold.png");
    private static final float j = 0.5f;

    public gmt(gkj.a $$0) {
        super($$0, new fxn($$0.a(fyj.bE)), 0.5f);
        this.a(new gow(this, new fxn($$0.a(fyj.bF)), akr.b("textures/entity/strider/strider_saddle.png")));
    }

    @Override
    public akr a(ckq $$0) {
        return $$0.s() ? i : a;
    }

    @Override
    protected float b(ckq $$0) {
        float $$1 = super.b($$0);
        if ($$0.o_()) {
            return $$1 * 0.5f;
        }
        return $$1;
    }

    @Override
    protected void a(ckq $$0, fbi $$1, float $$2) {
        float $$3 = $$0.ea();
        $$1.b($$3, $$3, $$3);
    }

    protected boolean c(ckq $$0) {
        return super.a($$0) || $$0.s();
    }

    @Override
    protected /* synthetic */ float f(btn btn2) {
        return this.b((ckq)btn2);
    }

    @Override
    protected /* synthetic */ boolean a(btn btn2) {
        return this.c((ckq)btn2);
    }

    @Override
    protected /* synthetic */ float c(bsr bsr2) {
        return this.b((ckq)bsr2);
    }
}

