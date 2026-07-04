/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import javax.annotation.Nullable;

public interface dyr {
    public static final Codec<dyr> b = dys.b;
    public static final Codec<jm<dyr>> c = akn.a(lu.aJ, b);
    public static final Codec<dyr> d = c.xmap(dys.j::new, $$0 -> {
        if ($$0 instanceof dys.j) {
            dys.j $$1 = (dys.j)$$0;
            return $$1.j();
        }
        return new jm.a<dyr>((dyr)$$0);
    });

    public double a(b var1);

    public void a(double[] var1, a var2);

    public dyr a(f var1);

    public double a();

    public double b();

    public ayh<? extends dyr> c();

    default public dyr a(double $$0, double $$1) {
        return new dys.g(this, $$0, $$1);
    }

    default public dyr d() {
        return dys.a(this, dys.k.a.a);
    }

    default public dyr e() {
        return dys.a(this, dys.k.a.b);
    }

    default public dyr f() {
        return dys.a(this, dys.k.a.c);
    }

    default public dyr g() {
        return dys.a(this, dys.k.a.d);
    }

    default public dyr h() {
        return dys.a(this, dys.k.a.e);
    }

    default public dyr i() {
        return dys.a(this, dys.k.a.f);
    }

    public record e(int a, int b, int c) implements b
    {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{e.class, "blockX;blockY;blockZ", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{e.class, "blockX;blockY;blockZ", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{e.class, "blockX;blockY;blockZ", "a", "b", "c"}, this, $$0);
        }
    }

    public static interface b {
        public int a();

        public int b();

        public int c();

        default public eaa d() {
            return eaa.a();
        }
    }

    public static interface d
    extends dyr {
        @Override
        default public void a(double[] $$0, a $$1) {
            $$1.a($$0, this);
        }

        @Override
        default public dyr a(f $$0) {
            return $$0.apply(this);
        }
    }

    public static interface f {
        public dyr apply(dyr var1);

        default public c a(c $$0) {
            return $$0;
        }
    }

    public record c(jm<eoh.a> b, @Nullable eoh c) {
        public static final Codec<c> a = eoh.a.b.xmap($$0 -> new c((jm<eoh.a>)$$0, null), c::b);

        public c(jm<eoh.a> $$0) {
            this($$0, null);
        }

        public double a(double $$0, double $$1, double $$2) {
            return this.c == null ? 0.0 : this.c.a($$0, $$1, $$2);
        }

        public double a() {
            return this.c == null ? 2.0 : this.c.a();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "noiseData;noise", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "noiseData;noise", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "noiseData;noise", "b", "c"}, this, $$0);
        }
    }

    public static interface a {
        public b a(int var1);

        public void a(double[] var1, dyr var2);
    }
}

