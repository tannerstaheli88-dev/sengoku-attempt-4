/*
 * Decompiled with CFR 0.152.
 */
public class ahm
implements zg<agi> {
    public static final yx<vw, ahm> a = zg.a(ahm::a, ahm::new);
    private final jd b;
    private final ji c;
    private final a d;
    private final int e;

    public ahm(a $$0, jd $$1, ji $$2, int $$3) {
        this.d = $$0;
        this.b = $$1.j();
        this.c = $$2;
        this.e = $$3;
    }

    public ahm(a $$0, jd $$1, ji $$2) {
        this($$0, $$1, $$2, 0);
    }

    private ahm(vw $$0) {
        this.d = $$0.b(a.class);
        this.b = $$0.e();
        this.c = ji.a($$0.readUnsignedByte());
        this.e = $$0.l();
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.d);
        $$0.a(this.b);
        $$0.k(this.c.d());
        $$0.c(this.e);
    }

    @Override
    public zi<ahm> a() {
        return agg.bK;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    public jd b() {
        return this.b;
    }

    public ji e() {
        return this.c;
    }

    public a f() {
        return this.d;
    }

    public int g() {
        return this.e;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        public static final /* enum */ a d = new a();
        public static final /* enum */ a e = new a();
        public static final /* enum */ a f = new a();
        public static final /* enum */ a g = new a();
        private static final /* synthetic */ a[] h;

        public static a[] values() {
            return (a[])h.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d, e, f, g};
        }

        static {
            h = ahm$a.a();
        }
    }
}

