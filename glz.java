/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class glz
extends gla<btp, fwo<btp>> {
    private static final Map<bsx<?>, akr> a = ImmutableMap.of(bsx.aA, (Object)akr.b("textures/entity/piglin/piglin.png"), bsx.bx, (Object)akr.b("textures/entity/piglin/zombified_piglin.png"), bsx.aB, (Object)akr.b("textures/entity/piglin/piglin_brute.png"));
    private static final float i = 1.0019531f;

    public glz(gkj.a $$0, fyi $$1, fyi $$2, fyi $$3, boolean $$4) {
        super($$0, glz.a($$0.f(), $$1, $$4), 0.5f, 1.0019531f, 1.0f, 1.0019531f);
        this.a(new gol(this, new fvw($$0.a($$2)), new fvw($$0.a($$3)), $$0.g()));
    }

    private static fwo<btp> a(fyg $$0, fyi $$1, boolean $$2) {
        fwo<btp> $$3 = new fwo<btp>($$0.a($$1));
        if ($$2) {
            $$3.a.k = false;
        }
        return $$3;
    }

    public akr c(btp $$0) {
        akr $$1 = a.get($$0.am());
        if ($$1 == null) {
            throw new IllegalArgumentException("I don't know what texture to use for " + String.valueOf($$0.am()));
        }
        return $$1;
    }

    @Override
    protected boolean d(btp $$0) {
        return super.a($$0) || $$0 instanceof clm && ((clm)$$0).gk();
    }

    @Override
    protected /* synthetic */ boolean a(btn btn2) {
        return this.d((btp)btn2);
    }

    @Override
    public /* synthetic */ akr a(bsr bsr2) {
        return this.c((btp)bsr2);
    }
}

