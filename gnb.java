/*
 * Decompiled with CFR 0.152.
 */
public class gnb
extends glp<cgf, fxs<cgf>> {
    private static final akr a = akr.b("textures/entity/turtle/big_sea_turtle.png");

    public gnb(gkj.a $$0) {
        super($$0, new fxs($$0.a(fyj.bO)), 0.7f);
    }

    protected float a(cgf $$0) {
        float $$1 = super.b($$0);
        if ($$0.o_()) {
            return $$1 * 0.83f;
        }
        return $$1;
    }

    public akr b(cgf $$0) {
        return a;
    }

    @Override
    protected /* synthetic */ float b(btp btp2) {
        return this.a((cgf)btp2);
    }

    @Override
    protected /* synthetic */ float f(btn btn2) {
        return this.a((cgf)btn2);
    }

    @Override
    public /* synthetic */ akr a(bsr bsr2) {
        return this.b((cgf)bsr2);
    }

    @Override
    protected /* synthetic */ float c(bsr bsr2) {
        return this.a((cgf)bsr2);
    }
}

