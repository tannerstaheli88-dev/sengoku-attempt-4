/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.Predicate;

public class dcf {
    private final exc a;
    private final exc b;
    private final a c;
    private final b d;
    private final exh e;

    public dcf(exc $$0, exc $$1, a $$2, b $$3, bsr $$4) {
        this($$0, $$1, $$2, $$3, exh.a($$4));
    }

    public dcf(exc $$0, exc $$1, a $$2, b $$3, exh $$4) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
        this.d = $$3;
        this.e = $$4;
    }

    public exc a() {
        return this.b;
    }

    public exc b() {
        return this.a;
    }

    public exv a(dtc $$0, dcc $$1, jd $$2) {
        return this.c.get($$0, $$1, $$2, this.e);
    }

    public exv a(epe $$0, dcc $$1, jd $$2) {
        return this.d.a($$0) ? $$0.d($$1, $$2) : exs.a();
    }

    public static final class a
    extends Enum<a>
    implements c {
        public static final /* enum */ a a = new a(dtb.a::b);
        public static final /* enum */ a b = new a(dtb.a::a);
        public static final /* enum */ a c = new a(dtb.a::c);
        public static final /* enum */ a d = new a(($$0, $$1, $$2, $$3) -> {
            if ($$0.a(awe.aR)) {
                return exs.b();
            }
            return exs.a();
        });
        private final c e;
        private static final /* synthetic */ a[] f;

        public static a[] values() {
            return (a[])f.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(c $$0) {
            this.e = $$0;
        }

        @Override
        public exv get(dtc $$0, dcc $$1, jd $$2, exh $$3) {
            return this.e.get($$0, $$1, $$2, $$3);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        static {
            f = dcf$a.a();
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b($$0 -> false);
        public static final /* enum */ b b = new b(epe::b);
        public static final /* enum */ b c = new b($$0 -> !$$0.c());
        public static final /* enum */ b d = new b($$0 -> $$0.a(awk.a));
        private final Predicate<epe> e;
        private static final /* synthetic */ b[] f;

        public static b[] values() {
            return (b[])f.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(Predicate<epe> $$0) {
            this.e = $$0;
        }

        public boolean a(epe $$0) {
            return this.e.test($$0);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c, d};
        }

        static {
            f = dcf$b.a();
        }
    }

    public static interface c {
        public exv get(dtc var1, dcc var2, jd var3, exh var4);
    }
}

