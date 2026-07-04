/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Iterables
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;

public class fxs<T extends cgf>
extends fwu<T> {
    private static final String j = "egg_belly";
    private final fyk k;

    public fxs(fyk $$0) {
        super($$0, true, 120.0f, 0.0f, 9.0f, 6.0f, 120);
        this.k = $$0.b(j);
    }

    public static fyq c() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a("head", fyp.c().a(3, 0).a(-3.0f, -1.0f, -3.0f, 6.0f, 5.0f, 6.0f), fym.a(0.0f, 19.0f, -10.0f));
        $$1.a("body", fyp.c().a(7, 37).a("shell", -9.5f, 3.0f, -10.0f, 19.0f, 20.0f, 6.0f).a(31, 1).a("belly", -5.5f, 3.0f, -13.0f, 11.0f, 18.0f, 3.0f), fym.a(0.0f, 11.0f, -10.0f, 1.5707964f, 0.0f, 0.0f));
        $$1.a(j, fyp.c().a(70, 33).a(-4.5f, 3.0f, -14.0f, 9.0f, 18.0f, 1.0f), fym.a(0.0f, 11.0f, -10.0f, 1.5707964f, 0.0f, 0.0f));
        boolean $$2 = true;
        $$1.a("right_hind_leg", fyp.c().a(1, 23).a(-2.0f, 0.0f, 0.0f, 4.0f, 1.0f, 10.0f), fym.a(-3.5f, 22.0f, 11.0f));
        $$1.a("left_hind_leg", fyp.c().a(1, 12).a(-2.0f, 0.0f, 0.0f, 4.0f, 1.0f, 10.0f), fym.a(3.5f, 22.0f, 11.0f));
        $$1.a("right_front_leg", fyp.c().a(27, 30).a(-13.0f, 0.0f, -2.0f, 13.0f, 1.0f, 5.0f), fym.a(-5.0f, 21.0f, -4.0f));
        $$1.a("left_front_leg", fyp.c().a(27, 24).a(0.0f, 0.0f, -2.0f, 13.0f, 1.0f, 5.0f), fym.a(5.0f, 21.0f, -4.0f));
        return fyq.a($$0, 128, 64);
    }

    @Override
    protected Iterable<fyk> b() {
        return Iterables.concat(super.b(), (Iterable)ImmutableList.of((Object)this.k));
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        this.f.e = ayo.b($$1 * 0.6662f * 0.6f) * 0.5f * $$2;
        this.g.e = ayo.b($$1 * 0.6662f * 0.6f + (float)Math.PI) * 0.5f * $$2;
        this.h.g = ayo.b($$1 * 0.6662f * 0.6f + (float)Math.PI) * 0.5f * $$2;
        this.i.g = ayo.b($$1 * 0.6662f * 0.6f) * 0.5f * $$2;
        this.h.e = 0.0f;
        this.i.e = 0.0f;
        this.h.f = 0.0f;
        this.i.f = 0.0f;
        this.f.f = 0.0f;
        this.g.f = 0.0f;
        if (!((bsr)$$0).bf() && ((bsr)$$0).aF()) {
            float $$6 = ((cgf)$$0).t() ? 4.0f : 1.0f;
            float $$7 = ((cgf)$$0).t() ? 2.0f : 1.0f;
            float $$8 = 5.0f;
            this.h.f = ayo.b($$6 * $$1 * 5.0f + (float)Math.PI) * 8.0f * $$2 * $$7;
            this.h.g = 0.0f;
            this.i.f = ayo.b($$6 * $$1 * 5.0f) * 8.0f * $$2 * $$7;
            this.i.g = 0.0f;
            this.f.f = ayo.b($$1 * 5.0f + (float)Math.PI) * 3.0f * $$2;
            this.f.e = 0.0f;
            this.g.f = ayo.b($$1 * 5.0f) * 3.0f * $$2;
            this.g.e = 0.0f;
        }
        this.k.k = !this.e && ((cgf)$$0).s();
    }

    @Override
    public void a(fbi $$0, fbm $$1, int $$2, int $$3, int $$4) {
        boolean $$5 = this.k.k;
        if ($$5) {
            $$0.a();
            $$0.a(0.0f, -0.08f, 0.0f);
        }
        super.a($$0, $$1, $$2, $$3, $$4);
        if ($$5) {
            $$0.b();
        }
    }
}

