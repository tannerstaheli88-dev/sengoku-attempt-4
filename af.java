/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public final class af
extends Record {
    private final Optional<akr> c;
    private final Optional<as> d;
    private final ak e;
    private final Map<String, ao<?>> f;
    private final aj g;
    private final boolean h;
    private final Optional<wz> i;
    private static final Codec<Map<String, ao<?>>> j = Codec.unboundedMap((Codec)Codec.STRING, ao.a).validate($$0 -> $$0.isEmpty() ? DataResult.error(() -> "Advancement criteria cannot be empty") : DataResult.success((Object)$$0));
    public static final Codec<af> a = RecordCodecBuilder.create($$02 -> $$02.group((App)akr.a.optionalFieldOf("parent").forGetter(af::b), (App)as.a.optionalFieldOf("display").forGetter(af::c), (App)ak.a.optionalFieldOf("rewards", (Object)ak.b).forGetter(af::d), (App)j.fieldOf("criteria").forGetter(af::e), (App)aj.a.optionalFieldOf("requirements").forGetter($$0 -> Optional.of($$0.f())), (App)Codec.BOOL.optionalFieldOf("sends_telemetry_event", (Object)false).forGetter(af::g)).apply((Applicative)$$02, ($$0, $$1, $$2, $$3, $$4, $$5) -> {
        aj $$6 = $$4.orElseGet(() -> aj.a($$3.keySet()));
        return new af((Optional<akr>)$$0, (Optional<as>)$$1, (ak)$$2, (Map<String, ao<?>>)$$3, $$6, (boolean)$$5);
    })).validate(af::a);
    public static final yx<wk, af> b = yx.a(af::a, af::b);

    public af(Optional<akr> $$0, Optional<as> $$1, ak $$2, Map<String, ao<?>> $$3, aj $$4, boolean $$5) {
        this($$0, $$1, $$2, Map.copyOf($$3), $$4, $$5, $$1.map(af::a));
    }

    public af(Optional<akr> $$0, Optional<as> $$1, ak $$2, Map<String, ao<?>> $$3, aj $$4, boolean $$5, Optional<wz> $$6) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
        this.g = $$4;
        this.h = $$5;
        this.i = $$6;
    }

    private static DataResult<af> a(af $$0) {
        return $$0.f().a($$0.e().keySet()).map($$1 -> $$0);
    }

    private static wz a(as $$0) {
        wz $$12 = $$0.a();
        n $$2 = $$0.e().a();
        xn $$3 = xc.a($$12.f(), xw.a.a($$2)).f("\n").b($$0.b());
        xn $$4 = $$12.f().a($$1 -> $$1.a(new xf(xf.a.a, $$3)));
        return xc.a($$4).a($$2);
    }

    public static wz a(ag $$0) {
        return $$0.b().h().orElseGet(() -> wz.b($$0.a().toString()));
    }

    private void a(wk $$0) {
        $$0.a(this.c, vw::a);
        as.b.a(yv::a).encode($$0, this.d);
        this.g.a($$0);
        $$0.a(this.h);
    }

    private static af b(wk $$0) {
        return new af($$0.b(vw::q), (Optional)as.b.a(yv::a).decode($$0), ak.b, Map.of(), new aj($$0), $$0.readBoolean());
    }

    public boolean a() {
        return this.c.isEmpty();
    }

    public void a(ayu $$0, jn.a $$1) {
        this.f.forEach(($$2, $$3) -> {
            bh $$4 = new bh($$0.a((String)$$2), $$1);
            $$3.b().a($$4);
        });
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{af.class, "parent;display;rewards;criteria;requirements;sendsTelemetryEvent;name", "c", "d", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{af.class, "parent;display;rewards;criteria;requirements;sendsTelemetryEvent;name", "c", "d", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{af.class, "parent;display;rewards;criteria;requirements;sendsTelemetryEvent;name", "c", "d", "e", "f", "g", "h", "i"}, this, $$0);
    }

    public Optional<akr> b() {
        return this.c;
    }

    public Optional<as> c() {
        return this.d;
    }

    public ak d() {
        return this.e;
    }

    public Map<String, ao<?>> e() {
        return this.f;
    }

    public aj f() {
        return this.g;
    }

    public boolean g() {
        return this.h;
    }

    public Optional<wz> h() {
        return this.i;
    }

    public static class a {
        private Optional<akr> a = Optional.empty();
        private Optional<as> b = Optional.empty();
        private ak c = ak.b;
        private final ImmutableMap.Builder<String, ao<?>> d = ImmutableMap.builder();
        private Optional<aj> e = Optional.empty();
        private aj.a f = aj.a.a;
        private boolean g;

        public static a a() {
            return new a().c();
        }

        public static a b() {
            return new a();
        }

        public a a(ag $$0) {
            this.a = Optional.of($$0.a());
            return this;
        }

        @Deprecated(forRemoval=true)
        public a a(akr $$0) {
            this.a = Optional.of($$0);
            return this;
        }

        public a a(cuq $$0, wz $$1, wz $$2, @Nullable akr $$3, am $$4, boolean $$5, boolean $$6, boolean $$7) {
            return this.a(new as($$0, $$1, $$2, Optional.ofNullable($$3), $$4, $$5, $$6, $$7));
        }

        public a a(dcv $$0, wz $$1, wz $$2, @Nullable akr $$3, am $$4, boolean $$5, boolean $$6, boolean $$7) {
            return this.a(new as(new cuq($$0.r()), $$1, $$2, Optional.ofNullable($$3), $$4, $$5, $$6, $$7));
        }

        public a a(as $$0) {
            this.b = Optional.of($$0);
            return this;
        }

        public a a(ak.a $$0) {
            return this.a($$0.a());
        }

        public a a(ak $$0) {
            this.c = $$0;
            return this;
        }

        public a a(String $$0, ao<?> $$1) {
            this.d.put((Object)$$0, $$1);
            return this;
        }

        public a a(aj.a $$0) {
            this.f = $$0;
            return this;
        }

        public a a(aj $$0) {
            this.e = Optional.of($$0);
            return this;
        }

        public a c() {
            this.g = true;
            return this;
        }

        public ag b(akr $$0) {
            ImmutableMap $$1 = this.d.buildOrThrow();
            aj $$2 = this.e.orElseGet(() -> this.a((Map)$$1));
            return new ag($$0, new af(this.a, this.b, this.c, (Map<String, ao<?>>)$$1, $$2, this.g));
        }

        public ag a(Consumer<ag> $$0, String $$1) {
            ag $$2 = this.b(akr.a($$1));
            $$0.accept($$2);
            return $$2;
        }

        private /* synthetic */ aj a(Map $$0) {
            return this.f.create($$0.keySet());
        }
    }
}

