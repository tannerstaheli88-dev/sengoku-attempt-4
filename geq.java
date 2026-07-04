/*
 * Decompiled with CFR 0.152.
 */
public final class geq
extends Enum<geq> {
    public static final /* enum */ geq a = new geq(new b(geq$a.f, geq$a.e, geq$a.a), new b(geq$a.f, geq$a.e, geq$a.d), new b(geq$a.c, geq$a.e, geq$a.d), new b(geq$a.c, geq$a.e, geq$a.a));
    public static final /* enum */ geq b = new geq(new b(geq$a.f, geq$a.b, geq$a.d), new b(geq$a.f, geq$a.b, geq$a.a), new b(geq$a.c, geq$a.b, geq$a.a), new b(geq$a.c, geq$a.b, geq$a.d));
    public static final /* enum */ geq c = new geq(new b(geq$a.c, geq$a.b, geq$a.d), new b(geq$a.c, geq$a.e, geq$a.d), new b(geq$a.f, geq$a.e, geq$a.d), new b(geq$a.f, geq$a.b, geq$a.d));
    public static final /* enum */ geq d = new geq(new b(geq$a.f, geq$a.b, geq$a.a), new b(geq$a.f, geq$a.e, geq$a.a), new b(geq$a.c, geq$a.e, geq$a.a), new b(geq$a.c, geq$a.b, geq$a.a));
    public static final /* enum */ geq e = new geq(new b(geq$a.f, geq$a.b, geq$a.d), new b(geq$a.f, geq$a.e, geq$a.d), new b(geq$a.f, geq$a.e, geq$a.a), new b(geq$a.f, geq$a.b, geq$a.a));
    public static final /* enum */ geq f = new geq(new b(geq$a.c, geq$a.b, geq$a.a), new b(geq$a.c, geq$a.e, geq$a.a), new b(geq$a.c, geq$a.e, geq$a.d), new b(geq$a.c, geq$a.b, geq$a.d));
    private static final geq[] g;
    private final b[] h;
    private static final /* synthetic */ geq[] i;

    public static geq[] values() {
        return (geq[])i.clone();
    }

    public static geq valueOf(String $$0) {
        return Enum.valueOf(geq.class, $$0);
    }

    public static geq a(ji $$0) {
        return g[$$0.d()];
    }

    private geq(b ... $$0) {
        this.h = $$0;
    }

    public b a(int $$0) {
        return this.h[$$0];
    }

    private static /* synthetic */ geq[] a() {
        return new geq[]{a, b, c, d, e, f};
    }

    static {
        i = geq.a();
        g = ad.a(new geq[6], $$0 -> {
            $$0[geq$a.e] = a;
            $$0[geq$a.b] = b;
            $$0[geq$a.d] = c;
            $$0[geq$a.a] = d;
            $$0[geq$a.f] = e;
            $$0[geq$a.c] = f;
        });
    }

    public static class b {
        public final int a;
        public final int b;
        public final int c;

        b(int $$0, int $$1, int $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }
    }

    public static final class a {
        public static final int a = ji.d.d();
        public static final int b = ji.b.d();
        public static final int c = ji.f.d();
        public static final int d = ji.c.d();
        public static final int e = ji.a.d();
        public static final int f = ji.e.d();
    }
}

