/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.Function;
import javax.annotation.Nullable;

public class ahd
implements zg<agi> {
    public static final yx<vw, ahd> a = zg.a(ahd::a, ahd::new);
    private final int b;
    private final a c;
    private final boolean d;
    static final a e = new a(){

        @Override
        public b a() {
            return ahd$b.b;
        }

        @Override
        public void a(c $$0) {
            $$0.a();
        }

        @Override
        public void a(vw $$0) {
        }
    };

    private ahd(int $$0, boolean $$1, a $$2) {
        this.b = $$0;
        this.c = $$2;
        this.d = $$1;
    }

    public static ahd a(bsr $$0, boolean $$1) {
        return new ahd($$0.an(), $$1, e);
    }

    public static ahd a(bsr $$0, boolean $$1, bqq $$2) {
        return new ahd($$0.an(), $$1, new d($$2));
    }

    public static ahd a(bsr $$0, boolean $$1, bqq $$2, exc $$3) {
        return new ahd($$0.an(), $$1, new e($$2, $$3));
    }

    private ahd(vw $$0) {
        this.b = $$0.l();
        b $$1 = $$0.b(b.class);
        this.c = $$1.d.apply($$0);
        this.d = $$0.readBoolean();
    }

    @Override
    private void a(vw $$0) {
        $$0.c(this.b);
        $$0.a(this.c.a());
        this.c.a($$0);
        $$0.a(this.d);
    }

    @Override
    public zi<ahd> a() {
        return agg.by;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    @Nullable
    public bsr a(aqu $$0) {
        return $$0.b(this.b);
    }

    public boolean b() {
        return this.d;
    }

    @Override
    public void a(c $$0) {
        this.c.a($$0);
    }

    static interface a {
        public b a();

        public void a(c var1);

        public void a(vw var1);
    }

    static class d
    implements a {
        private final bqq a;

        d(bqq $$0) {
            this.a = $$0;
        }

        private d(vw $$0) {
            this.a = $$0.b(bqq.class);
        }

        @Override
        public b a() {
            return ahd$b.a;
        }

        @Override
        public void a(c $$0) {
            $$0.a(this.a);
        }

        @Override
        public void a(vw $$0) {
            $$0.a(this.a);
        }
    }

    static class e
    implements a {
        private final bqq a;
        private final exc b;

        e(bqq $$0, exc $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        private e(vw $$0) {
            this.b = new exc($$0.readFloat(), $$0.readFloat(), $$0.readFloat());
            this.a = $$0.b(bqq.class);
        }

        @Override
        public b a() {
            return ahd$b.c;
        }

        @Override
        public void a(c $$0) {
            $$0.a(this.a, this.b);
        }

        @Override
        public void a(vw $$0) {
            $$0.a((float)this.b.c);
            $$0.a((float)this.b.d);
            $$0.a((float)this.b.e);
            $$0.a(this.a);
        }
    }

    static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b(d::new);
        public static final /* enum */ b b = new b($$0 -> e);
        public static final /* enum */ b c = new b(e::new);
        final Function<vw, a> d;
        private static final /* synthetic */ b[] e;

        public static b[] values() {
            return (b[])e.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(Function<vw, a> $$0) {
            this.d = $$0;
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c};
        }

        static {
            e = ahd$b.a();
        }
    }

    public static interface c {
        public void a(bqq var1);

        public void a(bqq var1, exc var2);

        public void a();
    }
}

