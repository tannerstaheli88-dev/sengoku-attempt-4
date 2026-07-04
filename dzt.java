/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.Lifecycle
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public record dzt(Map<akq<dwz>, dwz> b) {
    private final Map<akq<dwz>, dwz> b;
    public static final MapCodec<dzt> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.unboundedMap(akq.a(lu.bb), dwz.a).fieldOf("dimensions").forGetter(dzt::d)).apply((Applicative)$$0, $$0.stable(dzt::new)));
    private static final Set<akq<dwz>> c = ImmutableSet.of(dwz.b, dwz.c, dwz.d);
    private static final int d = c.size();

    public dzt {
        dwz $$1 = $$0.get(dwz.b);
        if ($$1 == null) {
            throw new IllegalStateException("Overworld settings missing");
        }
    }

    public dzt(jz<dwz> $$0) {
        this($$0.i().collect(Collectors.toMap(jm.c::h, jm.c::a)));
    }

    public static Stream<akq<dwz>> a(Stream<akq<dwz>> $$02) {
        return Stream.concat(c.stream(), $$02.filter($$0 -> !c.contains($$0)));
    }

    public dzt a(ka $$0, duz $$1) {
        jz<dwy> $$2 = $$0.d(lu.aK);
        Map<akq<dwz>, dwz> $$3 = dzt.a($$2, this.b, $$1);
        return new dzt($$3);
    }

    public static Map<akq<dwz>, dwz> a(jz<dwy> $$0, Map<akq<dwz>, dwz> $$1, duz $$2) {
        dwz $$3 = $$1.get(dwz.b);
        jm<dwy> $$4 = $$3 == null ? $$0.g(dww.a) : $$3.a();
        return dzt.a($$1, $$4, $$2);
    }

    public static Map<akq<dwz>, dwz> a(Map<akq<dwz>, dwz> $$0, jm<dwy> $$1, duz $$2) {
        ImmutableMap.Builder $$3 = ImmutableMap.builder();
        $$3.putAll($$0);
        $$3.put(dwz.b, (Object)new dwz($$1, $$2));
        return $$3.buildKeepingLast();
    }

    public duz a() {
        dwz $$0 = this.b.get(dwz.b);
        if ($$0 == null) {
            throw new IllegalStateException("Overworld settings missing");
        }
        return $$0.b();
    }

    public Optional<dwz> a(akq<dwz> $$0) {
        return Optional.ofNullable(this.b.get($$0));
    }

    public ImmutableSet<akq<dcw>> b() {
        return (ImmutableSet)this.d().keySet().stream().map(lu::a).collect(ImmutableSet.toImmutableSet());
    }

    public boolean c() {
        return this.a() instanceof dyp;
    }

    private static erj.a b(jz<dwz> $$02) {
        return $$02.e(dwz.b).map($$0 -> {
            duz $$1 = $$0.b();
            if ($$1 instanceof dyp) {
                return erj.a.c;
            }
            if ($$1 instanceof dyt) {
                return erj.a.b;
            }
            return erj.a.a;
        }).orElse(erj.a.a);
    }

    static Lifecycle a(akq<dwz> $$0, dwz $$1) {
        return dzt.b($$0, $$1) ? Lifecycle.stable() : Lifecycle.experimental();
    }

    private static boolean b(akq<dwz> $$0, dwz $$1) {
        if ($$0 == dwz.b) {
            return dzt.a($$1);
        }
        if ($$0 == dwz.c) {
            return dzt.b($$1);
        }
        if ($$0 == dwz.d) {
            return dzt.c($$1);
        }
        return false;
    }

    private static boolean a(dwz $$0) {
        dej $$2;
        jm<dwy> $$1 = $$0.a();
        if (!$$1.a(dww.a) && !$$1.a(dww.d)) {
            return false;
        }
        dea dea2 = $$0.b().d();
        return !(dea2 instanceof dej) || ($$2 = (dej)dea2).a(del.b);
    }

    private static boolean b(dwz $$0) {
        dej $$2;
        dzb $$1;
        Object object;
        return $$0.a().a(dww.b) && (object = $$0.b()) instanceof dzb && ($$1 = (dzb)object).a(dzd.f) && (object = $$1.d()) instanceof dej && ($$2 = (dej)object).a(del.a);
    }

    private static boolean c(dwz $$0) {
        dzb $$1;
        duz duz2;
        return $$0.a().a(dww.c) && (duz2 = $$0.b()) instanceof dzb && ($$1 = (dzb)duz2).a(dzd.g) && $$1.d() instanceof den;
    }

    public b a(jz<dwz> $$0) {
        final class A
        extends Record {
            final akq<dwz> a;
            final dwz b;

            A(akq<dwz> $$0, dwz $$1) {
                this.a = $$0;
                this.b = $$1;
            }

            jy c() {
                return new jy(Optional.empty(), dzt.a(this.a, this.b));
            }

            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{A.class, "key;value", "a", "b"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{A.class, "key;value", "a", "b"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{A.class, "key;value", "a", "b"}, this, $$0);
            }

            public akq<dwz> a() {
                return this.a;
            }

            public dwz b() {
                return this.b;
            }
        }
        Stream<akq<dwz>> $$12 = Stream.concat($$0.g().stream(), this.b.keySet().stream()).distinct();
        ArrayList $$2 = new ArrayList();
        dzt.a($$12).forEach($$22 -> $$0.e((akq<dwz>)$$22).or(() -> Optional.ofNullable(this.b.get($$22))).ifPresent($$2 -> $$2.add(new A((akq<dwz>)$$22, (dwz)$$2))));
        Lifecycle $$3 = $$2.size() == d ? Lifecycle.stable() : Lifecycle.experimental();
        ju<dwz> $$4 = new ju<dwz>(lu.bb, $$3);
        $$2.forEach($$1 -> $$4.a($$1.a, $$1.b, $$1.c()));
        jz<dwz> $$5 = $$4.m();
        erj.a $$6 = dzt.b($$5);
        return new b($$5.m(), $$6);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dzt.class, "dimensions", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dzt.class, "dimensions", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dzt.class, "dimensions", "b"}, this, $$0);
    }

    public Map<akq<dwz>, dwz> d() {
        return this.b;
    }

    public record b(jz<dwz> a, erj.a b) {
        private final jz<dwz> a;
        private final erj.a b;

        public Lifecycle a() {
            return this.a.e();
        }

        public ka.b b() {
            return new ka.c(List.of(this.a)).d();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "dimensions;specialWorldProperty", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "dimensions;specialWorldProperty", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "dimensions;specialWorldProperty", "a", "b"}, this, $$0);
        }

        public jz<dwz> c() {
            return this.a;
        }

        public erj.a d() {
            return this.b;
        }
    }
}

