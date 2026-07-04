/*
 * Decompiled with CFR 0.152.
 */
public interface dyb {
    public dyd a();

    public int b();

    public boolean a(aqu var1, jm<dxz> var2, dxz.a var3, exc var4);

    default public a c() {
        return a.a;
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
            c = dyb$a.a();
        }
    }

    public static interface b<T extends dyb> {
        public T c();
    }
}

