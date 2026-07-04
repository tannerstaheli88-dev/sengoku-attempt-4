/*
 * Decompiled with CFR 0.152.
 */
public class agt
implements zg<agi> {
    public static final yx<vw, agt> a = zg.a(agt::a, agt::new);
    private final a b;

    public agt(a $$0) {
        this.b = $$0;
    }

    private agt(vw $$0) {
        this.b = $$0.b(a.class);
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
    }

    @Override
    public zi<agt> a() {
        return agg.bo;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    public a b() {
        return this.b;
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
            c = agt$a.a();
        }
    }
}

