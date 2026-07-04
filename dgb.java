/*
 * Decompiled with CFR 0.152.
 */
public interface dgb {
    public boolean b(dcz var1, jd var2, dtc var3);

    public boolean a(dcw var1, ayw var2, jd var3, dtc var4);

    public void a(aqu var1, ayw var2, jd var3, dtc var4);

    default public jd a(jd $$0) {
        return switch (this.au_().ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> $$0.d();
            case 1 -> $$0;
        };
    }

    default public a au_() {
        return a.b;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        private static final /* synthetic */ a[] c;

        public static a[] values() {
            return (a[])c.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        static {
            c = dgb$a.a();
        }
    }
}

