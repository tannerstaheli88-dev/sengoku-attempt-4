/*
 * Decompiled with CFR 0.152.
 */
public class bsp {
    public static final bsp a = new bsp(0.75f, 0.5f, 0.25f);
    public static final bsp b = new bsp(0.95f, 0.69f, 0.32f);
    private final float c;
    private final float d;
    private final float e;

    private bsp(float $$0, float $$1, float $$2) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
    }

    public a a(float $$0) {
        if ($$0 < this.e) {
            return bsp$a.d;
        }
        if ($$0 < this.d) {
            return bsp$a.c;
        }
        if ($$0 < this.c) {
            return bsp$a.b;
        }
        return bsp$a.a;
    }

    public a a(cuq $$0) {
        if (!$$0.l()) {
            return bsp$a.a;
        }
        return this.a($$0.n(), $$0.o());
    }

    public a a(int $$0, int $$1) {
        return this.a((float)($$1 - $$0) / (float)$$1);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        public static final /* enum */ a d = new a();
        private static final /* synthetic */ a[] e;

        public static a[] values() {
            return (a[])e.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        static {
            e = bsp$a.a();
        }
    }
}

