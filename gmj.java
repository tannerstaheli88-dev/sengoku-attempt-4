/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class gmj
extends glp<ckj, fxd<ckj>> {
    private static final akr a = gfo.i.b().a($$0 -> "textures/" + $$0 + ".png");
    private static final akr[] i = (akr[])gfo.j.stream().map($$02 -> $$02.b().a($$0 -> "textures/" + $$0 + ".png")).toArray(akr[]::new);

    public gmj(gkj.a $$0) {
        super($$0, new fxd($$0.a(fyj.bl)), 0.0f);
        this.a(new goy(this));
    }

    @Override
    public exc a(ckj $$0, float $$1) {
        return $$0.I($$1).orElse(super.a($$0, $$1)).a((double)$$0.eb());
    }

    @Override
    public boolean a(ckj $$0, gie $$1, double $$22, double $$3, double $$4) {
        if (super.a($$0, $$1, $$22, $$3, $$4)) {
            return true;
        }
        return $$0.I(0.0f).filter($$2 -> {
            bsx<?> $$3 = $$0.am();
            float $$4 = $$3.m() / 2.0f;
            float $$5 = $$3.l() / 2.0f;
            exc $$6 = exc.c($$0.do());
            return $$1.a(new ewx($$2.c, $$2.d + (double)$$4, $$2.e, $$6.c, $$6.d + (double)$$4, $$6.e).c($$5, $$4, $$5));
        }).isPresent();
    }

    @Override
    public akr a(ckj $$0) {
        return gmj.a($$0.gl());
    }

    public static akr a(@Nullable cti $$0) {
        if ($$0 == null) {
            return a;
        }
        return i[$$0.a()];
    }

    @Override
    protected void a(ckj $$0, fbi $$1, float $$2, float $$3, float $$4, float $$5) {
        super.a($$0, $$1, $$2, $$3 + 180.0f, $$4, $$5);
        $$1.a($$0.x().g().b(), 0.0f, 0.5f, 0.0f);
    }
}

