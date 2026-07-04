/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
import com.google.common.collect.ImmutableList;

public class fwu<T extends bsr>
extends fuf<T> {
    protected final fyk a;
    protected final fyk b;
    protected final fyk f;
    protected final fyk g;
    protected final fyk h;
    protected final fyk i;

    protected fwu(fyk $$0, boolean $$1, float $$2, float $$3, float $$4, float $$5, int $$6) {
        super($$1, $$2, $$3, $$4, $$5, $$6);
        this.a = $$0.b("head");
        this.b = $$0.b("body");
        this.f = $$0.b("right_hind_leg");
        this.g = $$0.b("left_hind_leg");
        this.h = $$0.b("right_front_leg");
        this.i = $$0.b("left_front_leg");
    }

    public static fys a(int $$0, fyo $$1) {
        fys $$2 = new fys();
        fyt $$3 = $$2.a();
        $$3.a("head", fyp.c().a(0, 0).a(-4.0f, -4.0f, -8.0f, 8.0f, 8.0f, 8.0f, $$1), fym.a(0.0f, 18 - $$0, -6.0f));
        $$3.a("body", fyp.c().a(28, 8).a(-5.0f, -10.0f, -7.0f, 10.0f, 16.0f, 8.0f, $$1), fym.a(0.0f, 17 - $$0, 2.0f, 1.5707964f, 0.0f, 0.0f));
        fyp $$4 = fyp.c().a(0, 16).a(-2.0f, 0.0f, -2.0f, 4.0f, (float)$$0, 4.0f, $$1);
        $$3.a("right_hind_leg", $$4, fym.a(-3.0f, 24 - $$0, 7.0f));
        $$3.a("left_hind_leg", $$4, fym.a(3.0f, 24 - $$0, 7.0f));
        $$3.a("right_front_leg", $$4, fym.a(-3.0f, 24 - $$0, -5.0f));
        $$3.a("left_front_leg", $$4, fym.a(3.0f, 24 - $$0, -5.0f));
        return $$2;
    }

    @Override
    protected Iterable<fyk> a() {
        return ImmutableList.of((Object)this.a);
    }

    @Override
    protected Iterable<fyk> b() {
        return ImmutableList.of((Object)this.b, (Object)this.f, (Object)this.g, (Object)this.h, (Object)this.i);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.a.e = $$5 * ((float)Math.PI / 180);
        this.a.f = $$4 * ((float)Math.PI / 180);
        this.f.e = ayo.b($$1 * 0.6662f) * 1.4f * $$2;
        this.g.e = ayo.b($$1 * 0.6662f + (float)Math.PI) * 1.4f * $$2;
        this.h.e = ayo.b($$1 * 0.6662f + (float)Math.PI) * 1.4f * $$2;
        this.i.e = ayo.b($$1 * 0.6662f) * 1.4f * $$2;
    }
}

