/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class dbf
extends Record
implements das {
    private final lk d;
    private final a e;
    private final a f;
    private final c g;
    private final c h;
    private final bpu i;
    public static final MapCodec<dbf> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)lm.bf.fieldOf("particle").forGetter(dbf::c), (App)dbf$a.a.fieldOf("horizontal_position").forGetter(dbf::d), (App)dbf$a.a.fieldOf("vertical_position").forGetter(dbf::e), (App)c.a.fieldOf("horizontal_velocity").forGetter(dbf::f), (App)c.a.fieldOf("vertical_velocity").forGetter(dbf::g), (App)bpu.c.optionalFieldOf("speed", (Object)bps.a).forGetter(dbf::h)).apply((Applicative)$$0, dbf::new));

    public dbf(lk $$0, a $$1, a $$2, c $$3, c $$4, bpu $$5) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
        this.h = $$4;
        this.i = $$5;
    }

    public static a a(float $$0) {
        return new a(b.a, $$0, 1.0f);
    }

    public static a b() {
        return new a(b.b, 0.0f, 1.0f);
    }

    public static c b(float $$0) {
        return new c($$0, bps.a);
    }

    public static c a(bpu $$0) {
        return new c(0.0f, $$0);
    }

    @Override
    public void a(aqu $$0, int $$1, dab $$2, bsr $$3, exc $$4) {
        ayw $$5 = $$3.dR();
        exc $$6 = $$3.ag();
        float $$7 = $$3.dj();
        float $$8 = $$3.dk();
        $$0.a(this.d, this.e.a($$4.a(), $$4.a(), $$7, $$5), this.f.a($$4.b(), $$4.b() + (double)($$8 / 2.0f), $$8, $$5), this.e.a($$4.c(), $$4.c(), $$7, $$5), 0, this.g.a($$6.a(), $$5), this.h.a($$6.b(), $$5), this.g.a($$6.c(), $$5), this.i.a($$5));
    }

    public MapCodec<dbf> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dbf.class, "particle;horizontalPosition;verticalPosition;horizontalVelocity;verticalVelocity;speed", "d", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dbf.class, "particle;horizontalPosition;verticalPosition;horizontalVelocity;verticalVelocity;speed", "d", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dbf.class, "particle;horizontalPosition;verticalPosition;horizontalVelocity;verticalVelocity;speed", "d", "e", "f", "g", "h", "i"}, this, $$0);
    }

    public lk c() {
        return this.d;
    }

    public a d() {
        return this.e;
    }

    public a e() {
        return this.f;
    }

    public c f() {
        return this.g;
    }

    public c g() {
        return this.h;
    }

    public bpu h() {
        return this.i;
    }

    public static final class a
    extends Record {
        private final b b;
        private final float c;
        private final float d;
        public static final MapCodec<a> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dbf$b.c.fieldOf("type").forGetter(a::a), (App)Codec.FLOAT.optionalFieldOf("offset", (Object)Float.valueOf(0.0f)).forGetter(a::b), (App)axw.m.optionalFieldOf("scale", (Object)Float.valueOf(1.0f)).forGetter(a::c)).apply((Applicative)$$0, a::new)).validate($$0 -> {
            if ($$0.a() == dbf$b.a && $$0.c() != 1.0f) {
                return DataResult.error(() -> "Cannot scale an entity position coordinate source");
            }
            return DataResult.success((Object)$$0);
        });

        public a(b $$0, float $$1, float $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public double a(double $$0, double $$1, float $$2, ayw $$3) {
            return this.b.a($$0, $$1, $$2 * this.d, $$3) + (double)this.c;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "type;offset;scale", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "type;offset;scale", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "type;offset;scale", "b", "c", "d"}, this, $$0);
        }

        public b a() {
            return this.b;
        }

        public float b() {
            return this.c;
        }

        public float c() {
            return this.d;
        }
    }

    public static final class c
    extends Record {
        private final float b;
        private final bpu c;
        public static final MapCodec<c> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.FLOAT.optionalFieldOf("movement_scale", (Object)Float.valueOf(0.0f)).forGetter(c::a), (App)bpu.c.optionalFieldOf("base", (Object)bps.a).forGetter(c::b)).apply((Applicative)$$0, c::new));

        public c(float $$0, bpu $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        public double a(double $$0, ayw $$1) {
            return $$0 * (double)this.b + (double)this.c.a($$1);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "movementScale;base", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "movementScale;base", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "movementScale;base", "b", "c"}, this, $$0);
        }

        public float a() {
            return this.b;
        }

        public bpu b() {
            return this.c;
        }
    }

    public static final class b
    extends Enum<b>
    implements azk {
        public static final /* enum */ b a = new b("entity_position", ($$0, $$1, $$2, $$3) -> $$0);
        public static final /* enum */ b b = new b("in_bounding_box", ($$0, $$1, $$2, $$3) -> $$1 + ($$3.j() - 0.5) * (double)$$2);
        public static final Codec<b> c;
        private final String d;
        private final a e;
        private static final /* synthetic */ b[] f;

        public static b[] values() {
            return (b[])f.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(String $$0, a $$1) {
            this.d = $$0;
            this.e = $$1;
        }

        public double a(double $$0, double $$1, float $$2, ayw $$3) {
            return this.e.getCoordinate($$0, $$1, $$2, $$3);
        }

        @Override
        public String c() {
            return this.d;
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b};
        }

        static {
            f = dbf$b.a();
            c = azk.a(b::values);
        }

        @FunctionalInterface
        static interface a {
            public double getCoordinate(double var1, double var3, float var5, ayw var6);
        }
    }
}

