/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonPrimitive
 */
import com.google.gson.JsonPrimitive;

public class ny {
    public static final nz<a> a = new nz<a>("x", $$0 -> new JsonPrimitive((Number)$$0.e));
    public static final nz<a> b = new nz<a>("y", $$0 -> new JsonPrimitive((Number)$$0.e));
    public static final nz<akr> c = new nz<akr>("model", $$0 -> new JsonPrimitive($$0.toString()));
    public static final nz<Boolean> d = new nz<Boolean>("uvlock", JsonPrimitive::new);
    public static final nz<Integer> e = new nz<Integer>("weight", JsonPrimitive::new);

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(0);
        public static final /* enum */ a b = new a(90);
        public static final /* enum */ a c = new a(180);
        public static final /* enum */ a d = new a(270);
        final int e;
        private static final /* synthetic */ a[] f;

        public static a[] values() {
            return (a[])f.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(int $$0) {
            this.e = $$0;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        static {
            f = ny$a.a();
        }
    }
}

