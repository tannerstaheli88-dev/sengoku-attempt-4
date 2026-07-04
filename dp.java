/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Suppliers
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.objects.Object2BooleanMap
 *  it.unimi.dsi.fastutil.objects.Object2BooleanMap$Entry
 *  it.unimi.dsi.fastutil.objects.Object2BooleanMaps
 *  it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap
 *  javax.annotation.Nullable
 */
import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanMaps;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.Supplier;
import javax.annotation.Nullable;

public final class dp
extends Record
implements bw {
    private final dh.d d;
    private final ce e;
    private final List<e<?>> f;
    private final Object2BooleanMap<akr> g;
    private final Map<akr, c> h;
    private final Optional<bv> i;
    public static final int b = 100;
    public static final MapCodec<dp> c = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dh.d.d.optionalFieldOf("level", (Object)dh.d.c).forGetter(dp::b), (App)ce.c.optionalFieldOf("gamemode", (Object)ce.a).forGetter(dp::c), (App)dp$e.a.listOf().optionalFieldOf("stats", List.of()).forGetter(dp::d), (App)axw.d(akr.a).optionalFieldOf("recipes", (Object)Object2BooleanMaps.emptyMap()).forGetter(dp::e), (App)Codec.unboundedMap(akr.a, dp$c.b).optionalFieldOf("advancements", Map.of()).forGetter(dp::f), (App)bv.a.optionalFieldOf("looking_at").forGetter(dp::g)).apply((Applicative)$$0, dp::new));

    public dp(dh.d $$0, ce $$1, List<e<?>> $$2, Object2BooleanMap<akr> $$3, Map<akr, c> $$4, Optional<bv> $$5) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
        this.h = $$4;
        this.i = $$5;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean a(bsr $$02, aqu $$1, @Nullable exc $$2) {
        void $$4;
        if (!($$02 instanceof aqv)) {
            return false;
        }
        aqv $$3 = (aqv)$$02;
        if (!this.d.d($$4.cq)) {
            return false;
        }
        if (!this.e.a($$4.e.b())) {
            return false;
        }
        avv $$5 = $$4.I();
        for (e<?> e2 : this.f) {
            if (e2.a($$5)) continue;
            return false;
        }
        avu $$7 = $$4.J();
        for (Object2BooleanMap.Entry $$8 : this.g.object2BooleanEntrySet()) {
            if ($$7.b((akr)$$8.getKey()) == $$8.getBooleanValue()) continue;
            return false;
        }
        if (!this.h.isEmpty()) {
            akz akz2 = $$4.R();
            ale $$10 = $$4.cO().aE();
            for (Map.Entry<akr, c> $$11 : this.h.entrySet()) {
                ag $$12 = $$10.a($$11.getKey());
                if ($$12 != null && $$11.getValue().test(akz2.b($$12))) continue;
                return false;
            }
        }
        if (this.i.isPresent()) {
            exc exc2 = $$4.by();
            exc $$14 = $$4.g(1.0f);
            exc $$15 = exc2.b($$14.c * 100.0, $$14.d * 100.0, $$14.e * 100.0);
            ewz $$16 = cnr.a($$4.dO(), (bsr)$$4, exc2, $$15, new ewx(exc2, $$15).g(1.0), $$0 -> !$$0.R_(), 0.0f);
            if ($$16 == null || $$16.c() != exa.a.c) {
                return false;
            }
            bsr $$17 = $$16.a();
            if (!this.i.get().a((aqv)$$4, $$17) || !$$4.F($$17)) {
                return false;
            }
        }
        return true;
    }

    public MapCodec<dp> a() {
        return bx.c;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dp.class, "level;gameType;stats;recipes;advancements;lookingAt", "d", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dp.class, "level;gameType;stats;recipes;advancements;lookingAt", "d", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dp.class, "level;gameType;stats;recipes;advancements;lookingAt", "d", "e", "f", "g", "h", "i"}, this, $$0);
    }

    public dh.d b() {
        return this.d;
    }

    public ce c() {
        return this.e;
    }

    public List<e<?>> d() {
        return this.f;
    }

    public Object2BooleanMap<akr> e() {
        return this.g;
    }

    public Map<akr, c> f() {
        return this.h;
    }

    public Optional<bv> g() {
        return this.i;
    }

    static final class e<T>
    extends Record {
        private final avy<T> b;
        private final jm<T> c;
        private final dh.d d;
        private final Supplier<avw<T>> e;
        public static final Codec<e<?>> a = lt.v.r().dispatch(e::a, e::a);

        public e(avy<T> $$0, jm<T> $$1, dh.d $$2) {
            this($$0, $$1, $$2, (Supplier<avw<T>>)Suppliers.memoize(() -> $$0.b($$1.a())));
        }

        private e(avy<T> $$0, jm<T> $$1, dh.d $$2, Supplier<avw<T>> $$3) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
            this.e = $$3;
        }

        private static <T> MapCodec<e<T>> a(avy<T> $$0) {
            return RecordCodecBuilder.mapCodec($$12 -> $$12.group((App)$$0.b().s().fieldOf("stat").forGetter(e::b), (App)dh.d.d.optionalFieldOf("value", (Object)dh.d.c).forGetter(e::c)).apply((Applicative)$$12, ($$1, $$2) -> new e($$0, $$1, (dh.d)$$2)));
        }

        public boolean a(awa $$0) {
            return this.d.d($$0.a(this.e.get()));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{e.class, "type;value;range;stat", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{e.class, "type;value;range;stat", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{e.class, "type;value;range;stat", "b", "c", "d", "e"}, this, $$0);
        }

        public avy<T> a() {
            return this.b;
        }

        public jm<T> b() {
            return this.c;
        }

        public dh.d c() {
            return this.d;
        }

        public Supplier<avw<T>> d() {
            return this.e;
        }
    }

    static interface c
    extends Predicate<ai> {
        public static final Codec<c> b = Codec.either(dp$b.a, a.a).xmap(Either::unwrap, $$0 -> {
            if ($$0 instanceof b) {
                b $$1 = (b)$$0;
                return Either.left((Object)$$1);
            }
            if ($$0 instanceof a) {
                a $$2 = (a)$$0;
                return Either.right((Object)$$2);
            }
            throw new UnsupportedOperationException();
        });
    }

    public static class d {
        private dh.d a = dh.d.c;
        private ce b = ce.a;
        private final ImmutableList.Builder<e<?>> c = ImmutableList.builder();
        private final Object2BooleanMap<akr> d = new Object2BooleanOpenHashMap();
        private final Map<akr, c> e = Maps.newHashMap();
        private Optional<bv> f = Optional.empty();

        public static d a() {
            return new d();
        }

        public d a(dh.d $$0) {
            this.a = $$0;
            return this;
        }

        public <T> d a(avy<T> $$0, jm.c<T> $$1, dh.d $$2) {
            this.c.add(new e<T>($$0, $$1, $$2));
            return this;
        }

        public d a(akr $$0, boolean $$1) {
            this.d.put((Object)$$0, $$1);
            return this;
        }

        public d a(ce $$0) {
            this.b = $$0;
            return this;
        }

        public d a(bv.a $$0) {
            this.f = Optional.of($$0.b());
            return this;
        }

        public d b(akr $$0, boolean $$1) {
            this.e.put($$0, new b($$1));
            return this;
        }

        public d a(akr $$0, Map<String, Boolean> $$1) {
            this.e.put($$0, new a((Object2BooleanMap<String>)new Object2BooleanOpenHashMap($$1)));
            return this;
        }

        public dp b() {
            return new dp(this.a, this.b, (List<e<?>>)this.c.build(), this.d, this.e, this.f);
        }
    }

    static final class a
    extends Record
    implements c {
        private final Object2BooleanMap<String> c;
        public static final Codec<a> a = axw.d(Codec.STRING).xmap(a::new, a::a);

        a(Object2BooleanMap<String> $$0) {
            this.c = $$0;
        }

        public boolean a(ai $$0) {
            for (Object2BooleanMap.Entry $$1 : this.c.object2BooleanEntrySet()) {
                ap $$2 = $$0.c((String)$$1.getKey());
                if ($$2 != null && $$2.a() == $$1.getBooleanValue()) continue;
                return false;
            }
            return true;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "criterions", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "criterions", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "criterions", "c"}, this, $$0);
        }

        public Object2BooleanMap<String> a() {
            return this.c;
        }

        @Override
        public /* synthetic */ boolean test(Object object) {
            return this.a((ai)object);
        }
    }

    static final class b
    extends Record
    implements c {
        private final boolean c;
        public static final Codec<b> a = Codec.BOOL.xmap(b::new, b::a);

        b(boolean $$0) {
            this.c = $$0;
        }

        public boolean a(ai $$0) {
            return $$0.a() == this.c;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "state", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "state", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "state", "c"}, this, $$0);
        }

        public boolean a() {
            return this.c;
        }

        @Override
        public /* synthetic */ boolean test(Object object) {
            return this.a((ai)object);
        }
    }
}

