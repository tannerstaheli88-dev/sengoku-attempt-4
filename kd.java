/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.DynamicOps
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.serialization.DynamicOps;
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class kd {
    public static final Set<akq<? extends jz<?>>> a = akm.c.stream().map(akm.c::a).collect(Collectors.toUnmodifiableSet());

    public static void a(DynamicOps<uy> $$0, ka $$1, Set<atl> $$2, BiConsumer<akq<? extends jz<?>>, List<a>> $$3) {
        akm.c.forEach($$4 -> kd.a($$0, $$4, $$1, $$2, $$3));
    }

    private static <T> void a(DynamicOps<uy> $$0, akm.c<T> $$1, ka $$2, Set<atl> $$3, BiConsumer<akq<? extends jz<?>>, List<a>> $$42) {
        $$2.c($$1.a()).ifPresent($$4 -> {
            ArrayList $$52 = new ArrayList($$4.c());
            $$4.i().forEach($$5 -> {
                Optional<uy> $$9;
                boolean $$6 = $$4.c($$5.h()).flatMap(jy::a).filter($$3::contains).isPresent();
                if ($$6) {
                    Optional $$7 = Optional.empty();
                } else {
                    uy $$8 = (uy)$$1.b().encodeStart($$0, $$5.a()).getOrThrow($$1 -> new IllegalArgumentException("Failed to serialize " + String.valueOf($$5.h()) + ": " + $$1));
                    $$9 = Optional.of($$8);
                }
                $$52.add(new a($$5.h().a(), $$9));
            });
            $$42.accept($$4.d(), $$52);
        });
    }

    private static Stream<ka.d<?>> a(ka $$02) {
        return $$02.c().filter($$0 -> a.contains($$0.a()));
    }

    public static Stream<ka.d<?>> a(jt<ala> $$0) {
        return kd.a($$0.c(ala.b));
    }

    public static Stream<ka.d<?>> b(jt<ala> $$0) {
        Stream<ka.d<?>> $$1 = $$0.a(ala.a).c();
        Stream<ka.d<?>> $$2 = kd.a($$0);
        return Stream.concat($$2, $$1);
    }

    public static final class a
    extends Record {
        private final akr b;
        private final Optional<uy> c;
        public static final yx<ByteBuf, a> a = yx.a(akr.b, a::a, yv.m.a(yv::a), a::b, a::new);

        public a(akr $$0, Optional<uy> $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "id;data", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "id;data", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "id;data", "b", "c"}, this, $$0);
        }

        public akr a() {
            return this.b;
        }

        public Optional<uy> b() {
            return this.c;
        }
    }
}

