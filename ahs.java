/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class ahs
implements zg<agi> {
    public static final yx<vw, ahs> a = zg.a(ahs::a, ahs::new);
    private final a b;
    @Nullable
    private final akr c;

    public ahs(a $$0, @Nullable akr $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public static ahs a(ag $$0) {
        return new ahs(ahs$a.a, $$0.a());
    }

    public static ahs b() {
        return new ahs(ahs$a.b, null);
    }

    private ahs(vw $$0) {
        this.b = $$0.b(a.class);
        this.c = this.b == ahs$a.a ? $$0.q() : null;
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
        if (this.b == ahs$a.a) {
            $$0.a(this.c);
        }
    }

    @Override
    public zi<ahs> a() {
        return agg.bQ;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    public a e() {
        return this.b;
    }

    @Nullable
    public akr f() {
        return this.c;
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
            c = ahs$a.a();
        }
    }
}

