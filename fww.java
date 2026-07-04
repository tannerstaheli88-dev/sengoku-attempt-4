/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 */
import com.google.common.collect.ImmutableList;

public class fww
extends fwc<cov> {
    private static final String a = "left_paddle";
    private static final String b = "right_paddle";
    private static final String f = "bottom";
    private final fyk g;
    private final fyk h;
    private final ImmutableList<fyk> i;

    public fww(fyk $$0) {
        this.g = $$0.b(a);
        this.h = $$0.b(b);
        this.i = this.a($$0).build();
    }

    protected ImmutableList.Builder<fyk> a(fyk $$0) {
        ImmutableList.Builder $$1 = new ImmutableList.Builder();
        $$1.add((Object[])new fyk[]{$$0.b(f), this.g, this.h});
        return $$1;
    }

    public static void a(fyt $$0) {
        $$0.a(f, fyp.c().a(0, 0).a(-14.0f, -11.0f, -4.0f, 28.0f, 20.0f, 4.0f).a(0, 0).a(-14.0f, -9.0f, -8.0f, 28.0f, 16.0f, 4.0f), fym.a(0.0f, -2.1f, 1.0f, 1.5708f, 0.0f, 0.0f));
        int $$1 = 20;
        int $$2 = 7;
        int $$3 = 6;
        float $$4 = -5.0f;
        $$0.a(a, fyp.c().a(0, 24).a(-1.0f, 0.0f, -5.0f, 2.0f, 2.0f, 18.0f).a(-1.001f, -3.0f, 8.0f, 1.0f, 6.0f, 7.0f), fym.a(3.0f, -4.0f, 9.0f, 0.0f, 0.0f, 0.19634955f));
        $$0.a(b, fyp.c().a(40, 24).a(-1.0f, 0.0f, -5.0f, 2.0f, 2.0f, 18.0f).a(0.001f, -3.0f, 8.0f, 1.0f, 6.0f, 7.0f), fym.a(3.0f, -4.0f, -9.0f, 0.0f, (float)Math.PI, 0.19634955f));
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fww.a($$1);
        return fyq.a($$0, 128, 64);
    }

    @Override
    public void a(cov $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        fww.a($$0, 0, this.g, $$1);
        fww.a($$0, 1, this.h, $$1);
    }

    public ImmutableList<fyk> c() {
        return this.i;
    }

    private static void a(cov $$0, int $$1, fyk $$2, float $$3) {
        float $$4 = $$0.a($$1, $$3);
        $$2.e = ayo.b(-1.0471976f, -0.2617994f, (ayo.a(-$$4) + 1.0f) / 2.0f);
        $$2.f = ayo.b(-0.7853982f, 0.7853982f, (ayo.a(-$$4 + 1.0f) + 1.0f) / 2.0f);
        if ($$1 == 1) {
            $$2.f = (float)Math.PI - $$2.f;
        }
    }

    @Override
    public /* synthetic */ Iterable d() {
        return this.c();
    }
}

