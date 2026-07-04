/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
import com.google.common.collect.ImmutableList;

public class fwd<T extends chh>
extends fvk<T> {
    private final fyk a;
    private final fyk b;
    private final fyk f;
    private final fyk g;
    private final fyk h;
    private final fyk i;
    private final fyk j;
    private final fyk k;

    public fwd(fyk $$0) {
        this.a = $$0.b("head");
        this.b = $$0.b("body");
        this.j = $$0.b("right_chest");
        this.k = $$0.b("left_chest");
        this.f = $$0.b("right_hind_leg");
        this.g = $$0.b("left_hind_leg");
        this.h = $$0.b("right_front_leg");
        this.i = $$0.b("left_front_leg");
    }

    public static fyq a(fyo $$0) {
        fys $$1 = new fys();
        fyt $$2 = $$1.a();
        $$2.a("head", fyp.c().a(0, 0).a(-2.0f, -14.0f, -10.0f, 4.0f, 4.0f, 9.0f, $$0).a(0, 14).a("neck", -4.0f, -16.0f, -6.0f, 8.0f, 18.0f, 6.0f, $$0).a(17, 0).a("ear", -4.0f, -19.0f, -4.0f, 3.0f, 3.0f, 2.0f, $$0).a(17, 0).a("ear", 1.0f, -19.0f, -4.0f, 3.0f, 3.0f, 2.0f, $$0), fym.a(0.0f, 7.0f, -6.0f));
        $$2.a("body", fyp.c().a(29, 0).a(-6.0f, -10.0f, -7.0f, 12.0f, 18.0f, 10.0f, $$0), fym.a(0.0f, 5.0f, 2.0f, 1.5707964f, 0.0f, 0.0f));
        $$2.a("right_chest", fyp.c().a(45, 28).a(-3.0f, 0.0f, 0.0f, 8.0f, 8.0f, 3.0f, $$0), fym.a(-8.5f, 3.0f, 3.0f, 0.0f, 1.5707964f, 0.0f));
        $$2.a("left_chest", fyp.c().a(45, 41).a(-3.0f, 0.0f, 0.0f, 8.0f, 8.0f, 3.0f, $$0), fym.a(5.5f, 3.0f, 3.0f, 0.0f, 1.5707964f, 0.0f));
        int $$3 = 4;
        int $$4 = 14;
        fyp $$5 = fyp.c().a(29, 29).a(-2.0f, 0.0f, -2.0f, 4.0f, 14.0f, 4.0f, $$0);
        $$2.a("right_hind_leg", $$5, fym.a(-3.5f, 10.0f, 6.0f));
        $$2.a("left_hind_leg", $$5, fym.a(3.5f, 10.0f, 6.0f));
        $$2.a("right_front_leg", $$5, fym.a(-3.5f, 10.0f, -5.0f));
        $$2.a("left_front_leg", $$5, fym.a(3.5f, 10.0f, -5.0f));
        return fyq.a($$1, 128, 64);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        boolean $$6;
        this.a.e = $$5 * ((float)Math.PI / 180);
        this.a.f = $$4 * ((float)Math.PI / 180);
        this.f.e = ayo.b($$1 * 0.6662f) * 1.4f * $$2;
        this.g.e = ayo.b($$1 * 0.6662f + (float)Math.PI) * 1.4f * $$2;
        this.h.e = ayo.b($$1 * 0.6662f + (float)Math.PI) * 1.4f * $$2;
        this.i.e = ayo.b($$1 * 0.6662f) * 1.4f * $$2;
        this.j.k = $$6 = !((bsl)$$0).o_() && ((chh)$$0).t();
        this.k.k = $$6;
    }

    @Override
    public void a(fbi $$0, fbm $$1, int $$2, int $$3, int $$4) {
        if (this.e) {
            float $$52 = 2.0f;
            $$0.a();
            float $$6 = 0.7f;
            $$0.b(0.71428573f, 0.64935064f, 0.7936508f);
            $$0.a(0.0f, 1.3125f, 0.22f);
            this.a.a($$0, $$1, $$2, $$3, $$4);
            $$0.b();
            $$0.a();
            float $$7 = 1.1f;
            $$0.b(0.625f, 0.45454544f, 0.45454544f);
            $$0.a(0.0f, 2.0625f, 0.0f);
            this.b.a($$0, $$1, $$2, $$3, $$4);
            $$0.b();
            $$0.a();
            $$0.b(0.45454544f, 0.41322312f, 0.45454544f);
            $$0.a(0.0f, 2.0625f, 0.0f);
            ImmutableList.of((Object)this.f, (Object)this.g, (Object)this.h, (Object)this.i, (Object)this.j, (Object)this.k).forEach($$5 -> $$5.a($$0, $$1, $$2, $$3, $$4));
            $$0.b();
        } else {
            ImmutableList.of((Object)this.a, (Object)this.b, (Object)this.f, (Object)this.g, (Object)this.h, (Object)this.i, (Object)this.j, (Object)this.k).forEach($$5 -> $$5.a($$0, $$1, $$2, $$3, $$4));
        }
    }
}

