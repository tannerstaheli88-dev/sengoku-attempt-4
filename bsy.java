/*
 * Decompiled with CFR 0.152.
 */
public final class bsy
extends Enum<bsy>
implements azk {
    public static final /* enum */ bsy a = new bsy(bsy$a.a, 0, 0, "mainhand");
    public static final /* enum */ bsy b = new bsy(bsy$a.a, 1, 5, "offhand");
    public static final /* enum */ bsy c = new bsy(bsy$a.b, 0, 1, 1, "feet");
    public static final /* enum */ bsy d = new bsy(bsy$a.b, 1, 1, 2, "legs");
    public static final /* enum */ bsy e = new bsy(bsy$a.b, 2, 1, 3, "chest");
    public static final /* enum */ bsy f = new bsy(bsy$a.b, 3, 1, 4, "head");
    public static final /* enum */ bsy g = new bsy(bsy$a.c, 0, 1, 6, "body");
    public static final int h = 0;
    public static final azk.a<bsy> i;
    private final a j;
    private final int k;
    private final int l;
    private final int m;
    private final String n;
    private static final /* synthetic */ bsy[] o;

    public static bsy[] values() {
        return (bsy[])o.clone();
    }

    public static bsy valueOf(String $$0) {
        return Enum.valueOf(bsy.class, $$0);
    }

    private bsy(a $$0, int $$1, int $$2, int $$3, String $$4) {
        this.j = $$0;
        this.k = $$1;
        this.l = $$2;
        this.m = $$3;
        this.n = $$4;
    }

    private bsy(a $$0, int $$1, int $$2, String $$3) {
        this($$0, $$1, 0, $$2, $$3);
    }

    public a a() {
        return this.j;
    }

    public int b() {
        return this.k;
    }

    public int a(int $$0) {
        return $$0 + this.k;
    }

    public cuq a(cuq $$0) {
        return this.l > 0 ? $$0.a(this.l) : $$0;
    }

    public int d() {
        return this.m;
    }

    public String e() {
        return this.n;
    }

    public boolean f() {
        return this.j == bsy$a.b || this.j == bsy$a.c;
    }

    @Override
    public String c() {
        return this.n;
    }

    public static bsy a(String $$0) {
        bsy $$1 = i.a($$0);
        if ($$1 != null) {
            return $$1;
        }
        throw new IllegalArgumentException("Invalid slot '" + $$0 + "'");
    }

    private static /* synthetic */ bsy[] g() {
        return new bsy[]{a, b, c, d, e, f, g};
    }

    static {
        o = bsy.g();
        i = azk.a(bsy::values);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        static {
            d = bsy$a.a();
        }
    }
}

