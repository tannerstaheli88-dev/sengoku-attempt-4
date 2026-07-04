/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

public class ace
implements zg<abu> {
    public static final yx<wk, ace> a = zg.a(ace::a, ace::new);
    private static final int b = 1;
    private static final int c = 2;
    private static final int d = 4;
    private final UUID e;
    private final c f;
    static final c g = new c(){

        @Override
        public d a() {
            return ace$d.b;
        }

        @Override
        public void a(UUID $$0, b $$1) {
            $$1.a($$0);
        }

        @Override
        public void a(wk $$0) {
        }
    };

    private ace(UUID $$0, c $$1) {
        this.e = $$0;
        this.f = $$1;
    }

    private ace(wk $$0) {
        this.e = $$0.n();
        d $$1 = $$0.b(d.class);
        this.f = $$1.g.decode($$0);
    }

    public static ace a(bqh $$0) {
        return new ace($$0.h(), new a($$0));
    }

    public static ace a(UUID $$0) {
        return new ace($$0, g);
    }

    public static ace b(bqh $$0) {
        return new ace($$0.h(), new f($$0.j()));
    }

    public static ace c(bqh $$0) {
        return new ace($$0.h(), new e($$0.i()));
    }

    public static ace d(bqh $$0) {
        return new ace($$0.h(), new h($$0.k(), $$0.l()));
    }

    public static ace e(bqh $$0) {
        return new ace($$0.h(), new g($$0.m(), $$0.n(), $$0.o()));
    }

    @Override
    private void a(wk $$0) {
        $$0.a(this.e);
        $$0.a(this.f.a());
        this.f.a($$0);
    }

    static int a(boolean $$0, boolean $$1, boolean $$2) {
        int $$3 = 0;
        if ($$0) {
            $$3 |= 1;
        }
        if ($$1) {
            $$3 |= 2;
        }
        if ($$2) {
            $$3 |= 4;
        }
        return $$3;
    }

    @Override
    public zi<ace> a() {
        return agg.l;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public void a(b $$0) {
        this.f.a(this.e, $$0);
    }

    static interface c {
        public d a();

        public void a(UUID var1, b var2);

        public void a(wk var1);
    }

    static final class d
    extends Enum<d> {
        public static final /* enum */ d a = new d(a::new);
        public static final /* enum */ d b = new d($$0 -> g);
        public static final /* enum */ d c = new d(f::new);
        public static final /* enum */ d d = new d(e::new);
        public static final /* enum */ d e = new d(h::new);
        public static final /* enum */ d f = new d(g::new);
        final yy<wk, c> g;
        private static final /* synthetic */ d[] h;

        public static d[] values() {
            return (d[])h.clone();
        }

        public static d valueOf(String $$0) {
            return Enum.valueOf(d.class, $$0);
        }

        private d(yy<wk, c> $$0) {
            this.g = $$0;
        }

        private static /* synthetic */ d[] a() {
            return new d[]{a, b, c, d, e, f};
        }

        static {
            h = ace$d.a();
        }
    }

    static class a
    implements c {
        private final wz a;
        private final float b;
        private final bqh.a c;
        private final bqh.b d;
        private final boolean e;
        private final boolean f;
        private final boolean g;

        a(bqh $$0) {
            this.a = $$0.i();
            this.b = $$0.j();
            this.c = $$0.k();
            this.d = $$0.l();
            this.e = $$0.m();
            this.f = $$0.n();
            this.g = $$0.o();
        }

        private a(wk $$0) {
            this.a = (wz)xb.d.decode($$0);
            this.b = $$0.readFloat();
            this.c = $$0.b(bqh.a.class);
            this.d = $$0.b(bqh.b.class);
            short $$1 = $$0.readUnsignedByte();
            this.e = ($$1 & 1) > 0;
            this.f = ($$1 & 2) > 0;
            this.g = ($$1 & 4) > 0;
        }

        @Override
        public d a() {
            return ace$d.a;
        }

        @Override
        public void a(UUID $$0, b $$1) {
            $$1.a($$0, this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }

        @Override
        public void a(wk $$0) {
            xb.d.encode($$0, this.a);
            $$0.a(this.b);
            $$0.a(this.c);
            $$0.a(this.d);
            $$0.k(ace.a(this.e, this.f, this.g));
        }
    }

    record f(float a) implements c
    {
        private final float a;

        private f(wk $$0) {
            this($$0.readFloat());
        }

        @Override
        public d a() {
            return ace$d.c;
        }

        @Override
        public void a(UUID $$0, b $$1) {
            $$1.a($$0, this.a);
        }

        @Override
        public void a(wk $$0) {
            $$0.a(this.a);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{f.class, "progress", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{f.class, "progress", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{f.class, "progress", "a"}, this, $$0);
        }

        public float b() {
            return this.a;
        }
    }

    record e(wz a) implements c
    {
        private final wz a;

        private e(wk $$0) {
            this((wz)xb.d.decode($$0));
        }

        @Override
        public d a() {
            return ace$d.d;
        }

        @Override
        public void a(UUID $$0, b $$1) {
            $$1.a($$0, this.a);
        }

        @Override
        public void a(wk $$0) {
            xb.d.encode($$0, this.a);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{e.class, "name", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{e.class, "name", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{e.class, "name", "a"}, this, $$0);
        }

        public wz b() {
            return this.a;
        }
    }

    static class h
    implements c {
        private final bqh.a a;
        private final bqh.b b;

        h(bqh.a $$0, bqh.b $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        private h(wk $$0) {
            this.a = $$0.b(bqh.a.class);
            this.b = $$0.b(bqh.b.class);
        }

        @Override
        public d a() {
            return ace$d.e;
        }

        @Override
        public void a(UUID $$0, b $$1) {
            $$1.a($$0, this.a, this.b);
        }

        @Override
        public void a(wk $$0) {
            $$0.a(this.a);
            $$0.a(this.b);
        }
    }

    static class g
    implements c {
        private final boolean a;
        private final boolean b;
        private final boolean c;

        g(boolean $$0, boolean $$1, boolean $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        private g(wk $$0) {
            short $$1 = $$0.readUnsignedByte();
            this.a = ($$1 & 1) > 0;
            this.b = ($$1 & 2) > 0;
            this.c = ($$1 & 4) > 0;
        }

        @Override
        public d a() {
            return ace$d.f;
        }

        @Override
        public void a(UUID $$0, b $$1) {
            $$1.a($$0, this.a, this.b, this.c);
        }

        @Override
        public void a(wk $$0) {
            $$0.k(ace.a(this.a, this.b, this.c));
        }
    }

    public static interface b {
        default public void a(UUID $$0, wz $$1, float $$2, bqh.a $$3, bqh.b $$4, boolean $$5, boolean $$6, boolean $$7) {
        }

        default public void a(UUID $$0) {
        }

        default public void a(UUID $$0, float $$1) {
        }

        default public void a(UUID $$0, wz $$1) {
        }

        default public void a(UUID $$0, bqh.a $$1, bqh.b $$2) {
        }

        default public void a(UUID $$0, boolean $$1, boolean $$2, boolean $$3) {
        }
    }
}

