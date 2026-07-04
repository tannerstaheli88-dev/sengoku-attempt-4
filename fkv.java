/*
 * Decompiled with CFR 0.152.
 */
public interface fkv {
    public static final Object b = new Object();
    public static final int c = 32;

    public a a(fhz var1, fkw var2, long var3);

    default public Object e() {
        return b;
    }

    default public int a() {
        return 160;
    }

    default public int b() {
        return 32;
    }

    default public int f() {
        return ayo.e(this.b(), 32);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(avp.Ay);
        public static final /* enum */ a b = new a(avp.Az);
        private final avo c;
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(avo $$0) {
            this.c = $$0;
        }

        public void a(gvf $$0) {
            $$0.a(gtv.a(this.c, 1.0f, 1.0f));
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        static {
            d = fkv$a.a();
        }
    }
}

