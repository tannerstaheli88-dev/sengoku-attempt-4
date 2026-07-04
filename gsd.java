/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.OptionalInt;

public interface gsd {
    public static final Codec<gsd> a = d.d.dispatch(gsd::a, d::a);
    public static final gsd b = new b();

    public d a();

    public static final class d
    extends Enum<d>
    implements azk {
        public static final /* enum */ d a = new d("stretch", gsd$b.c);
        public static final /* enum */ d b = new d("tile", gsd$c.c);
        public static final /* enum */ d c = new d("nine_slice", gsd$a.c);
        public static final Codec<d> d;
        private final String e;
        private final MapCodec<? extends gsd> f;
        private static final /* synthetic */ d[] g;

        public static d[] values() {
            return (d[])g.clone();
        }

        public static d valueOf(String $$0) {
            return Enum.valueOf(d.class, $$0);
        }

        private d(String $$0, MapCodec<? extends gsd> $$1) {
            this.e = $$0;
            this.f = $$1;
        }

        @Override
        public String c() {
            return this.e;
        }

        public MapCodec<? extends gsd> a() {
            return this.f;
        }

        private static /* synthetic */ d[] b() {
            return new d[]{a, b, c};
        }

        static {
            g = gsd$d.b();
            d = azk.a(d::values);
        }
    }

    public record b() implements gsd
    {
        public static final MapCodec<b> c = MapCodec.unit(b::new);

        @Override
        public d a() {
            return d.a;
        }
    }

    public static final class gsd$a
    extends Record
    implements gsd {
        private final int d;
        private final int e;
        private final a f;
        public static final MapCodec<gsd$a> c = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)axw.l.fieldOf("width").forGetter(gsd$a::b), (App)axw.l.fieldOf("height").forGetter(gsd$a::c), (App)a.g.fieldOf("border").forGetter(gsd$a::d)).apply((Applicative)$$0, gsd$a::new)).validate(gsd$a::a);

        public gsd$a(int $$0, int $$1, a $$2) {
            this.d = $$0;
            this.e = $$1;
            this.f = $$2;
        }

        private static DataResult<gsd$a> a(gsd$a $$0) {
            a $$1 = $$0.d();
            if ($$1.a() + $$1.c() >= $$0.b()) {
                return DataResult.error(() -> "Nine-sliced texture has no horizontal center slice: " + $$1.a() + " + " + $$1.c() + " >= " + $$0.b());
            }
            if ($$1.b() + $$1.d() >= $$0.c()) {
                return DataResult.error(() -> "Nine-sliced texture has no vertical center slice: " + $$1.b() + " + " + $$1.d() + " >= " + $$0.c());
            }
            return DataResult.success((Object)$$0);
        }

        @Override
        public d a() {
            return gsd$d.c;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{gsd$a.class, "width;height;border", "d", "e", "f"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{gsd$a.class, "width;height;border", "d", "e", "f"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{gsd$a.class, "width;height;border", "d", "e", "f"}, this, $$0);
        }

        public int b() {
            return this.d;
        }

        public int c() {
            return this.e;
        }

        public a d() {
            return this.f;
        }

        public record a(int a, int b, int c, int d) {
            private static final Codec<a> e = axw.l.flatComapMap($$0 -> new a((int)$$0, (int)$$0, (int)$$0, (int)$$0), $$0 -> {
                OptionalInt $$1 = $$0.e();
                if ($$1.isPresent()) {
                    return DataResult.success((Object)$$1.getAsInt());
                }
                return DataResult.error(() -> "Border has different side sizes");
            });
            private static final Codec<a> f = RecordCodecBuilder.create($$0 -> $$0.group((App)axw.k.fieldOf("left").forGetter(a::a), (App)axw.k.fieldOf("top").forGetter(a::b), (App)axw.k.fieldOf("right").forGetter(a::c), (App)axw.k.fieldOf("bottom").forGetter(a::d)).apply((Applicative)$$0, a::new));
            static final Codec<a> g = Codec.either(e, f).xmap(Either::unwrap, $$0 -> {
                if ($$0.e().isPresent()) {
                    return Either.left((Object)$$0);
                }
                return Either.right((Object)$$0);
            });

            private OptionalInt e() {
                if (this.a() == this.b() && this.b() == this.c() && this.c() == this.d()) {
                    return OptionalInt.of(this.a());
                }
                return OptionalInt.empty();
            }

            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "left;top;right;bottom", "a", "b", "c", "d"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "left;top;right;bottom", "a", "b", "c", "d"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "left;top;right;bottom", "a", "b", "c", "d"}, this, $$0);
            }
        }
    }

    public static final class c
    extends Record
    implements gsd {
        private final int d;
        private final int e;
        public static final MapCodec<c> c = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)axw.l.fieldOf("width").forGetter(c::b), (App)axw.l.fieldOf("height").forGetter(c::c)).apply((Applicative)$$0, c::new));

        public c(int $$0, int $$1) {
            this.d = $$0;
            this.e = $$1;
        }

        @Override
        public d a() {
            return gsd$d.b;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "width;height", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "width;height", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "width;height", "d", "e"}, this, $$0);
        }

        public int b() {
            return this.d;
        }

        public int c() {
            return this.e;
        }
    }
}

