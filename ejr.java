/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.Keyable
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  com.mojang.serialization.codecs.RecordCodecBuilder$Instance
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Keyable;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public abstract class ejr {
    public static final Codec<ejr> a = lt.R.r().dispatch(ejr::e, eka::codec);
    public static final Codec<jm<ejr>> b = akn.a(lu.aR, a);
    protected final c c;

    public static <S extends ejr> RecordCodecBuilder<S, c> a(RecordCodecBuilder.Instance<S> $$02) {
        return ejr$c.a.forGetter($$0 -> $$0.c);
    }

    public static <S extends ejr> MapCodec<S> a(Function<c, S> $$0) {
        return RecordCodecBuilder.mapCodec($$1 -> $$1.group(ejr.a($$1)).apply((Applicative)$$1, $$0));
    }

    protected ejr(c $$0) {
        this.c = $$0;
    }

    public jq<ddw> a() {
        return this.c.b;
    }

    public Map<btq, ejy> b() {
        return this.c.c;
    }

    public dyu.b c() {
        return this.c.d;
    }

    public ekc d() {
        return this.c.e;
    }

    public ejj a(ejj $$0) {
        if (this.d() != ekc.a) {
            return $$0.a(12);
        }
        return $$0;
    }

    public ejz a(ka $$0, duz $$1, dea $$2, dzm $$3, enu $$4, long $$5, dcd $$6, int $$7, dcy $$8, Predicate<jm<ddw>> $$9) {
        ekj $$12;
        ejz $$13;
        a $$10 = new a($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$8, $$9);
        Optional<b> $$11 = this.b($$10);
        if ($$11.isPresent() && ($$13 = new ejz(this, $$6, $$7, ($$12 = $$11.get().a()).a())).b()) {
            return $$13;
        }
        return ejz.b;
    }

    protected static Optional<b> a(a $$0, dyy.a $$1, Consumer<ekj> $$2) {
        dcd $$3 = $$0.h();
        int $$4 = $$3.b();
        int $$5 = $$3.c();
        int $$6 = $$0.b().c($$4, $$5, $$1, $$0.i(), $$0.d());
        return Optional.of(new b(new jd($$4, $$6, $$5), $$2));
    }

    private static boolean a(b $$0, a $$1) {
        jd $$2 = $$0.b();
        return $$1.j.test($$1.b.d().getNoiseBiome(jx.a($$2.u()), jx.a($$2.v()), jx.a($$2.w()), $$1.d.b()));
    }

    public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, ekg $$6) {
    }

    private static int[] c(a $$0, int $$1, int $$2, int $$3, int $$4) {
        duz $$5 = $$0.b();
        dcy $$6 = $$0.i();
        dzm $$7 = $$0.d();
        return new int[]{$$5.c($$1, $$3, dyy.a.a, $$6, $$7), $$5.c($$1, $$3 + $$4, dyy.a.a, $$6, $$7), $$5.c($$1 + $$2, $$3, dyy.a.a, $$6, $$7), $$5.c($$1 + $$2, $$3 + $$4, dyy.a.a, $$6, $$7)};
    }

    public static int a(a $$0, int $$1, int $$2, int $$3, int $$4) {
        int[] $$5 = ejr.c($$0, $$1, $$2, $$3, $$4);
        return ($$5[0] + $$5[1] + $$5[2] + $$5[3]) / 4;
    }

    protected static int a(a $$0, int $$1, int $$2) {
        dcd $$3 = $$0.h();
        int $$4 = $$3.d();
        int $$5 = $$3.e();
        return ejr.b($$0, $$4, $$5, $$1, $$2);
    }

    protected static int b(a $$0, int $$1, int $$2, int $$3, int $$4) {
        int[] $$5 = ejr.c($$0, $$1, $$3, $$2, $$4);
        return Math.min(Math.min($$5[0], $$5[1]), Math.min($$5[2], $$5[3]));
    }

    @Deprecated
    protected jd a(a $$0, dmm $$1) {
        int $$2 = 5;
        int $$3 = 5;
        if ($$1 == dmm.b) {
            $$2 = -5;
        } else if ($$1 == dmm.c) {
            $$2 = -5;
            $$3 = -5;
        } else if ($$1 == dmm.d) {
            $$3 = -5;
        }
        dcd $$4 = $$0.h();
        int $$5 = $$4.a(7);
        int $$6 = $$4.b(7);
        return new jd($$5, ejr.b($$0, $$5, $$6, $$2, $$3), $$6);
    }

    protected abstract Optional<b> a(a var1);

    public Optional<b> b(a $$0) {
        return this.a($$0).filter($$1 -> ejr.a($$1, $$0));
    }

    public abstract eka<?> e();

    public static final class c
    extends Record {
        final jq<ddw> b;
        final Map<btq, ejy> c;
        final dyu.b d;
        final ekc e;
        static final c f = new c(jq.a(new jm[0]), Map.of(), dyu.b.e, ekc.a);
        public static final MapCodec<c> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)kb.a(lu.aF).fieldOf("biomes").forGetter(c::a), (App)Codec.simpleMap(btq.i, ejy.a, (Keyable)azk.a(btq.values())).fieldOf("spawn_overrides").forGetter(c::b), (App)dyu.b.l.fieldOf("step").forGetter(c::c), (App)ekc.f.optionalFieldOf("terrain_adaptation", (Object)ejr$c.f.e).forGetter(c::d)).apply((Applicative)$$0, c::new));

        public c(jq<ddw> $$0) {
            this($$0, ejr$c.f.c, ejr$c.f.d, ejr$c.f.e);
        }

        public c(jq<ddw> $$0, Map<btq, ejy> $$1, dyu.b $$2, ekc $$3) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
            this.e = $$3;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "biomes;spawnOverrides;step;terrainAdaptation", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "biomes;spawnOverrides;step;terrainAdaptation", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "biomes;spawnOverrides;step;terrainAdaptation", "b", "c", "d", "e"}, this, $$0);
        }

        public jq<ddw> a() {
            return this.b;
        }

        public Map<btq, ejy> b() {
            return this.c;
        }

        public dyu.b c() {
            return this.d;
        }

        public ekc d() {
            return this.e;
        }

        public static class a {
            private final jq<ddw> a;
            private Map<btq, ejy> b;
            private dyu.b c;
            private ekc d;

            public a(jq<ddw> $$0) {
                this.b = ejr$c.f.c;
                this.c = ejr$c.f.d;
                this.d = ejr$c.f.e;
                this.a = $$0;
            }

            public a a(Map<btq, ejy> $$0) {
                this.b = $$0;
                return this;
            }

            public a a(dyu.b $$0) {
                this.c = $$0;
                return this;
            }

            public a a(ekc $$0) {
                this.d = $$0;
                return this;
            }

            public c a() {
                return new c(this.a, this.b, this.c, this.d);
            }
        }
    }

    public static final class a
    extends Record {
        private final ka a;
        final duz b;
        private final dea c;
        final dzm d;
        private final enu e;
        private final dzx f;
        private final long g;
        private final dcd h;
        private final dcy i;
        final Predicate<jm<ddw>> j;

        public a(ka $$0, duz $$1, dea $$2, dzm $$3, enu $$4, long $$5, dcd $$6, dcy $$7, Predicate<jm<ddw>> $$8) {
            this($$0, $$1, $$2, $$3, $$4, ejr$a.a($$5, $$6), $$5, $$6, $$7, $$8);
        }

        public a(ka $$0, duz $$1, dea $$2, dzm $$3, enu $$4, dzx $$5, long $$6, dcd $$7, dcy $$8, Predicate<jm<ddw>> $$9) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
            this.e = $$4;
            this.f = $$5;
            this.g = $$6;
            this.h = $$7;
            this.i = $$8;
            this.j = $$9;
        }

        private static dzx a(long $$0, dcd $$1) {
            dzx $$2 = new dzx(new dyz(0L));
            $$2.c($$0, $$1.e, $$1.f);
            return $$2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "registryAccess;chunkGenerator;biomeSource;randomState;structureTemplateManager;random;seed;chunkPos;heightAccessor;validBiome", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "registryAccess;chunkGenerator;biomeSource;randomState;structureTemplateManager;random;seed;chunkPos;heightAccessor;validBiome", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "registryAccess;chunkGenerator;biomeSource;randomState;structureTemplateManager;random;seed;chunkPos;heightAccessor;validBiome", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j"}, this, $$0);
        }

        public ka a() {
            return this.a;
        }

        public duz b() {
            return this.b;
        }

        public dea c() {
            return this.c;
        }

        public dzm d() {
            return this.d;
        }

        public enu e() {
            return this.e;
        }

        public dzx f() {
            return this.f;
        }

        public long g() {
            return this.g;
        }

        public dcd h() {
            return this.h;
        }

        public dcy i() {
            return this.i;
        }

        public Predicate<jm<ddw>> j() {
            return this.j;
        }
    }

    public record b(jd a, Either<Consumer<ekj>, ekj> b) {
        private final jd a;
        private final Either<Consumer<ekj>, ekj> b;

        public b(jd $$0, Consumer<ekj> $$1) {
            this($$0, (Either<Consumer<ekj>, ekj>)Either.left($$1));
        }

        public ekj a() {
            return (ekj)this.b.map($$0 -> {
                ekj $$1 = new ekj();
                $$0.accept($$1);
                return $$1;
            }, $$0 -> $$0);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "position;generator", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "position;generator", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "position;generator", "a", "b"}, this, $$0);
        }

        public jd b() {
            return this.a;
        }

        public Either<Consumer<ekj>, ekj> c() {
            return this.b;
        }
    }
}

