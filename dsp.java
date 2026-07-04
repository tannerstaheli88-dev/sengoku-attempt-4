/*
 * Decompiled with CFR 0.152.
 */
public sealed class dsp
extends Enum<dsp>
implements azk {
    public static final /* enum */ dsp a = new dsp("inactive", dsp$a.a){

        @Override
        protected void a(aqu $$0, jd $$1, dsm $$2, dso $$3, boolean $$4) {
            $$3.a(cuq.l);
            $$0.c(3016, $$1, $$4 ? 1 : 0);
        }
    };
    public static final /* enum */ dsp b = new dsp("active", dsp$a.b){

        @Override
        protected void a(aqu $$0, jd $$1, dsm $$2, dso $$3, boolean $$4) {
            if (!$$3.b()) {
                dsk.b.a($$0, this, $$2, $$3, $$1);
            }
            $$0.c(3015, $$1, $$4 ? 1 : 0);
        }
    };
    public static final /* enum */ dsp c = new dsp("unlocking", dsp$a.b){

        @Override
        protected void a(aqu $$0, jd $$1, dsm $$2, dso $$3, boolean $$4) {
            $$0.a(null, $$1, avp.AJ, avq.e);
        }
    };
    public static final /* enum */ dsp d = new dsp("ejecting", dsp$a.b){

        @Override
        protected void a(aqu $$0, jd $$1, dsm $$2, dso $$3, boolean $$4) {
            $$0.a(null, $$1, avp.AL, avq.e);
        }

        @Override
        protected void a(aqu $$0, jd $$1, dsm $$2, dso $$3) {
            $$0.a(null, $$1, avp.AD, avq.e);
        }
    };
    private static final int e = 20;
    private static final int f = 20;
    private static final int g = 20;
    private static final int h = 20;
    private final String i;
    private final a j;
    private static final /* synthetic */ dsp[] k;

    public static dsp[] values() {
        return (dsp[])k.clone();
    }

    public static dsp valueOf(String $$0) {
        return Enum.valueOf(dsp.class, $$0);
    }

    dsp(String $$0, a $$1) {
        this.i = $$0;
        this.j = $$1;
    }

    @Override
    public String c() {
        return this.i;
    }

    public int a() {
        return this.j.c;
    }

    public dsp a(aqu $$0, jd $$1, dsm $$2, dsn $$3, dso $$4) {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> dsp.a($$0, $$1, $$2, $$3, $$4, $$2.c());
            case 1 -> dsp.a($$0, $$1, $$2, $$3, $$4, $$2.d());
            case 2 -> {
                $$3.b($$0.Z() + 20L);
                yield d;
            }
            case 3 -> {
                if ($$3.d().isEmpty()) {
                    $$3.e();
                    yield dsp.a($$0, $$1, $$2, $$3, $$4, $$2.d());
                }
                float $$5 = $$3.h();
                this.a($$0, $$1, $$3.g(), $$5);
                $$4.a($$3.f());
                boolean $$6 = $$3.d().isEmpty();
                int $$7 = $$6 ? 20 : 20;
                $$3.b($$0.Z() + (long)$$7);
                yield d;
            }
        };
    }

    private static dsp a(aqu $$0, jd $$1, dsm $$2, dsn $$3, dso $$4, double $$5) {
        $$4.a($$0, $$1, $$3, $$2, $$5);
        $$3.b($$0.Z() + 20L);
        return $$4.c() ? b : a;
    }

    public void a(aqu $$0, jd $$1, dsp $$2, dsm $$3, dso $$4, boolean $$5) {
        this.a($$0, $$1, $$3, $$4);
        $$2.a($$0, $$1, $$3, $$4, $$5);
    }

    protected void a(aqu $$0, jd $$1, dsm $$2, dso $$3, boolean $$4) {
    }

    protected void a(aqu $$0, jd $$1, dsm $$2, dso $$3) {
    }

    private void a(aqu $$0, jd $$1, cuq $$2, float $$3) {
        kw.a($$0, $$2, 2, ji.b, exc.c($$1).a(ji.b, 1.2));
        $$0.c(3017, $$1, 0);
        $$0.a(null, $$1, avp.AF, avq.e, 1.0f, 0.8f + 0.4f * $$3);
    }

    private static /* synthetic */ dsp[] b() {
        return new dsp[]{a, b, c, d};
    }

    static {
        k = dsp.b();
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(6);
        public static final /* enum */ a b = new a(12);
        final int c;
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(int $$0) {
            this.c = $$0;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        static {
            d = dsp$a.a();
        }
    }
}

