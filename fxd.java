/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
import com.google.common.collect.ImmutableList;

public class fxd<T extends ckj>
extends fwc<T> {
    private static final String a = "lid";
    private static final String b = "base";
    private final fyk f;
    private final fyk g;
    private final fyk h;

    public fxd(fyk $$0) {
        super(gfh::f);
        this.g = $$0.b(a);
        this.f = $$0.b(b);
        this.h = $$0.b("head");
    }

    public static fyq a() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a(a, fyp.c().a(0, 0).a(-8.0f, -16.0f, -8.0f, 16.0f, 12.0f, 16.0f), fym.a(0.0f, 24.0f, 0.0f));
        $$1.a(b, fyp.c().a(0, 28).a(-8.0f, -8.0f, -8.0f, 16.0f, 8.0f, 16.0f), fym.a(0.0f, 24.0f, 0.0f));
        $$1.a("head", fyp.c().a(0, 52).a(-3.0f, 0.0f, -3.0f, 6.0f, 6.0f, 6.0f), fym.a(0.0f, 12.0f, 0.0f));
        return fyq.a($$0, 64, 64);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        float $$6 = $$3 - (float)((ckj)$$0).ai;
        float $$7 = (0.5f + ((ckj)$$0).H($$6)) * (float)Math.PI;
        float $$8 = -1.0f + ayo.a($$7);
        float $$9 = 0.0f;
        if ($$7 > (float)Math.PI) {
            $$9 = ayo.a($$3 * 0.1f) * 0.7f;
        }
        this.g.a(0.0f, 16.0f + ayo.a($$7) * 8.0f + $$9, 0.0f);
        this.g.f = ((ckj)$$0).H($$6) > 0.3f ? $$8 * $$8 * $$8 * $$8 * (float)Math.PI * 0.125f : 0.0f;
        this.h.e = $$5 * ((float)Math.PI / 180);
        this.h.f = (((ckj)$$0).ba - 180.0f - ((ckj)$$0).aY) * ((float)Math.PI / 180);
    }

    @Override
    public Iterable<fyk> d() {
        return ImmutableList.of((Object)this.f, (Object)this.g);
    }

    public fyk b() {
        return this.g;
    }

    public fyk c() {
        return this.h;
    }
}

