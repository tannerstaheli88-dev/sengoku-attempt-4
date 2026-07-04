/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public final class cxx
extends Record {
    private final List<a> c;
    private final float d;
    private final int e;
    public static final Codec<cxx> a = RecordCodecBuilder.create($$0 -> $$0.group((App)cxx$a.a.listOf().fieldOf("rules").forGetter(cxx::a), (App)Codec.FLOAT.optionalFieldOf("default_mining_speed", (Object)Float.valueOf(1.0f)).forGetter(cxx::b), (App)axw.k.optionalFieldOf("damage_per_block", (Object)1).forGetter(cxx::c)).apply((Applicative)$$0, cxx::new));
    public static final yx<wk, cxx> b = yx.a(cxx$a.b.a(yv.a()), cxx::a, yv.i, cxx::b, yv.g, cxx::c, cxx::new);

    public cxx(List<a> $$0, float $$1, int $$2) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
    }

    public float a(dtc $$0) {
        for (a $$1 : this.c) {
            if (!$$1.d.isPresent() || !$$0.a($$1.c)) continue;
            return $$1.d.get().floatValue();
        }
        return this.d;
    }

    public boolean b(dtc $$0) {
        for (a $$1 : this.c) {
            if (!$$1.e.isPresent() || !$$0.a($$1.c)) continue;
            return $$1.e.get();
        }
        return false;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxx.class, "rules;defaultMiningSpeed;damagePerBlock", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxx.class, "rules;defaultMiningSpeed;damagePerBlock", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxx.class, "rules;defaultMiningSpeed;damagePerBlock", "c", "d", "e"}, this, $$0);
    }

    public List<a> a() {
        return this.c;
    }

    public float b() {
        return this.d;
    }

    public int c() {
        return this.e;
    }

    public static final class a
    extends Record {
        final jq<dfy> c;
        final Optional<Float> d;
        final Optional<Boolean> e;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)kb.a(lu.f).fieldOf("blocks").forGetter(a::a), (App)axw.m.optionalFieldOf("speed").forGetter(a::b), (App)Codec.BOOL.optionalFieldOf("correct_for_drops").forGetter(a::c)).apply((Applicative)$$0, a::new));
        public static final yx<wk, a> b = yx.a(yv.c(lu.f), a::a, yv.i.a(yv::a), a::b, yv.b.a(yv::a), a::c, a::new);

        public a(jq<dfy> $$0, Optional<Float> $$1, Optional<Boolean> $$2) {
            this.c = $$0;
            this.d = $$1;
            this.e = $$2;
        }

        public static a a(List<dfy> $$0, float $$1) {
            return cxx$a.a($$0, Optional.of(Float.valueOf($$1)), Optional.of(true));
        }

        public static a a(awu<dfy> $$0, float $$1) {
            return cxx$a.a($$0, Optional.of(Float.valueOf($$1)), Optional.of(true));
        }

        public static a a(awu<dfy> $$0) {
            return cxx$a.a($$0, Optional.empty(), Optional.of(false));
        }

        public static a b(awu<dfy> $$0, float $$1) {
            return cxx$a.a($$0, Optional.of(Float.valueOf($$1)), Optional.empty());
        }

        public static a b(List<dfy> $$0, float $$1) {
            return cxx$a.a($$0, Optional.of(Float.valueOf($$1)), Optional.empty());
        }

        private static a a(awu<dfy> $$0, Optional<Float> $$1, Optional<Boolean> $$2) {
            return new a(lt.e.a($$0), $$1, $$2);
        }

        private static a a(List<dfy> $$0, Optional<Float> $$1, Optional<Boolean> $$2) {
            return new a(jq.a($$0.stream().map(dfy::s).collect(Collectors.toList())), $$1, $$2);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "blocks;speed;correctForDrops", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "blocks;speed;correctForDrops", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "blocks;speed;correctForDrops", "c", "d", "e"}, this, $$0);
        }

        public jq<dfy> a() {
            return this.c;
        }

        public Optional<Float> b() {
            return this.d;
        }

        public Optional<Boolean> c() {
            return this.e;
        }
    }
}

