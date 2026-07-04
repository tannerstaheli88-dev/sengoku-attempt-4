/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.Lifecycle
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.mutable.MutableObject
 */
import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Lifecycle;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import org.apache.commons.lang3.mutable.MutableObject;

public class kc {
    private final List<k<?>> a = new ArrayList();

    static <T> jn<T> a(final jo.b<T> $$0) {
        return new c<T>($$0){

            @Override
            public Optional<jm.c<T>> a(akq<T> $$02) {
                return $$0.a($$02);
            }
        };
    }

    static <T> jo.b<T> a(final akq<? extends jz<? extends T>> $$0, final Lifecycle $$1, jp<T> $$2, final Map<akq<T>, jm.c<T>> $$3) {
        return new e<T>($$2){

            @Override
            public akq<? extends jz<? extends T>> f() {
                return $$0;
            }

            @Override
            public Lifecycle g() {
                return $$1;
            }

            @Override
            public Optional<jm.c<T>> a(akq<T> $$02) {
                return Optional.ofNullable((jm.c)$$3.get($$02));
            }

            @Override
            public Stream<jm.c<T>> b() {
                return $$3.values().stream();
            }
        };
    }

    public <T> kc a(akq<? extends jz<T>> $$0, Lifecycle $$1, i<T> $$2) {
        this.a.add(new k<T>($$0, $$1, $$2));
        return this;
    }

    public <T> kc a(akq<? extends jz<T>> $$0, i<T> $$1) {
        return this.a($$0, Lifecycle.stable(), $$1);
    }

    private b b(ka $$0) {
        b $$12 = b.a($$0, this.a.stream().map(k::a));
        this.a.forEach($$1 -> $$1.b($$12));
        return $$12;
    }

    private static jo.a a(m $$0, ka $$12, Stream<jo.b<?>> $$22) {
        record A<T>(jo.b<T> a, akp.b<T> b) {
            public static <T> A<T> a(jo.b<T> $$0) {
                return new A<T>(new d<T>($$0, $$0), akp.b.a($$0));
            }

            public static <T> A<T> a(m $$0, jo.b<T> $$1) {
                return new A(new d($$0.a(), $$1), new akp.b($$0.a(), $$1, $$1.g()));
            }

            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{A.class, "lookup;opsInfo", "a", "b"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{A.class, "lookup;opsInfo", "a", "b"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{A.class, "lookup;opsInfo", "a", "b"}, this, $$0);
            }
        }
        final HashMap $$3 = new HashMap();
        $$12.c().forEach($$1 -> $$3.put($$1.a(), A.a($$1.b().q())));
        $$22.forEach($$2 -> $$3.put($$2.f(), A.a($$0, $$2)));
        return new jo.a(){

            @Override
            public Stream<akq<? extends jz<?>>> a() {
                return $$3.keySet().stream();
            }

            <T> Optional<A<T>> c(akq<? extends jz<? extends T>> $$0) {
                return Optional.ofNullable((A)$$3.get($$0));
            }

            @Override
            public <T> Optional<jo.b<T>> a(akq<? extends jz<? extends T>> $$0) {
                return this.c($$0).map(A::a);
            }

            @Override
            public <V> akp<V> a(DynamicOps<V> $$0) {
                return akp.a($$0, new akp.c(){

                    @Override
                    public <T> Optional<akp.b<T>> a(akq<? extends jz<? extends T>> $$0) {
                        return this.c($$0).map(A::b);
                    }
                });
            }
        };
    }

    public jo.a a(ka $$0) {
        b $$12 = this.b($$0);
        Stream<jo.b<?>> $$2 = this.a.stream().map($$1 -> $$1.a($$12).a($$0.a));
        jo.a $$3 = kc.a($$12.a, $$0, $$2);
        $$12.c();
        $$12.b();
        $$12.d();
        return $$3;
    }

    private jo.a a(ka $$0, jo.a $$1, je.a $$2, Map<akq<? extends jz<?>>, j<?>> $$3, jo.a $$4) {
        m $$52 = new m();
        MutableObject $$6 = new MutableObject();
        List $$7 = $$3.keySet().stream().map($$5 -> this.a((jp)$$52, $$2, (akq)$$5, $$4, $$1, (MutableObject<jo.a>)$$6)).collect(Collectors.toUnmodifiableList());
        jo.a $$8 = kc.a($$52, $$0, $$7.stream());
        $$6.setValue((Object)$$8);
        return $$8;
    }

    private <T> jo.b<T> a(jp<T> $$0, je.a $$1, akq<? extends jz<? extends T>> $$2, jo.a $$3, jo.a $$4, MutableObject<jo.a> $$52) {
        je $$6 = $$1.a($$2);
        if ($$6 == null) {
            throw new NullPointerException("No cloner for " + String.valueOf($$2.a()));
        }
        HashMap $$7 = new HashMap();
        jo.b $$8 = $$3.b($$2);
        $$8.b().forEach($$5 -> {
            akq $$6 = $$5.h();
            f $$7 = new f($$0, $$6);
            $$7.a = () -> $$6.a($$5.a(), $$3, (jo.a)$$52.getValue());
            $$7.put($$6, $$7);
        });
        jo.b $$9 = $$4.b($$2);
        $$9.b().forEach($$5 -> {
            akq $$62 = $$5.h();
            $$7.computeIfAbsent($$62, $$6 -> {
                f $$7 = new f($$0, $$62);
                $$7.a = () -> $$6.a($$5.a(), $$4, (jo.a)$$52.getValue());
                return $$7;
            });
        });
        Lifecycle $$10 = $$8.g().add($$9.g());
        return kc.a($$2, $$10, $$0, $$7);
    }

    public g a(ka $$0, jo.a $$12, je.a $$2) {
        b $$3 = this.b($$0);
        HashMap $$4 = new HashMap();
        this.a.stream().map($$1 -> $$1.a($$3)).forEach($$1 -> $$4.put((akq<jz<?>>)$$1.a, (j<?>)$$1));
        Set $$5 = $$0.a().collect(Collectors.toUnmodifiableSet());
        $$12.a().filter($$1 -> !$$5.contains($$1)).forEach($$1 -> $$4.putIfAbsent((akq<jz<?>>)$$1, new j($$1, Lifecycle.stable(), Map.of())));
        Stream<jo.b<?>> $$6 = $$4.values().stream().map($$1 -> $$1.a($$0.a));
        jo.a $$7 = kc.a($$3.a, $$0, $$6);
        $$3.b();
        $$3.d();
        jo.a $$8 = this.a($$0, $$12, $$2, $$4, $$7);
        return new g($$8, $$7);
    }

    record k<T>(akq<? extends jz<T>> a, Lifecycle b, i<T> c) {
        void b(b $$0) {
            this.c.run($$0.a());
        }

        public j<T> a(b $$0) {
            HashMap $$1 = new HashMap();
            Iterator<Map.Entry<akq<?>, h<?>>> $$2 = $$0.d.entrySet().iterator();
            while ($$2.hasNext()) {
                Map.Entry<akq<?>, h<?>> $$3 = $$2.next();
                akq<?> $$4 = $$3.getKey();
                if (!$$4.c(this.a)) continue;
                akq<?> $$5 = $$4;
                h<?> $$6 = $$3.getValue();
                jm.c<Object> $$7 = $$0.b.a.remove($$4);
                $$1.put($$5, new n($$6, Optional.ofNullable($$7)));
                $$2.remove();
            }
            return new j(this.a, this.b, $$1);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{k.class, "key;lifecycle;bootstrap", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{k.class, "key;lifecycle;bootstrap", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{k.class, "key;lifecycle;bootstrap", "a", "b", "c"}, this, $$0);
        }
    }

    @FunctionalInterface
    public static interface i<T> {
        public void run(qq<T> var1);
    }

    static final class b
    extends Record {
        final m a;
        final l b;
        final Map<akr, jn<?>> c;
        final Map<akq<?>, h<?>> d;
        final List<RuntimeException> e;

        private b(m $$0, l $$1, Map<akr, jn<?>> $$2, Map<akq<?>, h<?>> $$3, List<RuntimeException> $$4) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
            this.e = $$4;
        }

        public static b a(ka $$0, Stream<akq<? extends jz<?>>> $$12) {
            m $$22 = new m();
            ArrayList<RuntimeException> $$3 = new ArrayList<RuntimeException>();
            l $$4 = new l($$22);
            ImmutableMap.Builder $$5 = ImmutableMap.builder();
            $$0.c().forEach($$1 -> $$5.put((Object)$$1.a().a(), kc.a($$1.b().q())));
            $$12.forEach($$2 -> $$5.put((Object)$$2.a(), (Object)$$4));
            return new b($$22, $$4, (Map<akr, jn<?>>)$$5.build(), new HashMap(), (List<RuntimeException>)$$3);
        }

        public <T> qq<T> a() {
            return new qq<T>(){

                @Override
                public jm.c<T> a(akq<T> $$0, T $$1, Lifecycle $$2) {
                    h $$3 = d.put($$0, new h($$1, $$2));
                    if ($$3 != null) {
                        e.add(new IllegalStateException("Duplicate registration for " + String.valueOf($$0) + ", new=" + String.valueOf($$1) + ", old=" + String.valueOf($$3.a)));
                    }
                    return b.c($$0);
                }

                @Override
                public <S> jn<S> a(akq<? extends jz<? extends S>> $$0) {
                    return c.getOrDefault($$0.a(), b);
                }
            };
        }

        public void b() {
            this.d.forEach(($$0, $$1) -> this.e.add(new IllegalStateException("Orpaned value " + String.valueOf($$1.a) + " for key " + String.valueOf($$0))));
        }

        public void c() {
            for (akq<Object> $$0 : this.b.a.keySet()) {
                this.e.add(new IllegalStateException("Unreferenced key: " + String.valueOf($$0)));
            }
        }

        public void d() {
            if (!this.e.isEmpty()) {
                IllegalStateException $$0 = new IllegalStateException("Errors during registry creation");
                for (RuntimeException $$1 : this.e) {
                    $$0.addSuppressed($$1);
                }
                throw $$0;
            }
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "owner;lookup;registries;registeredValues;errors", "a", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "owner;lookup;registries;registeredValues;errors", "a", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "owner;lookup;registries;registeredValues;errors", "a", "b", "c", "d", "e"}, this, $$0);
        }

        public m e() {
            return this.a;
        }

        public l f() {
            return this.b;
        }

        public Map<akr, jn<?>> g() {
            return this.c;
        }

        public Map<akq<?>, h<?>> h() {
            return this.d;
        }

        public List<RuntimeException> i() {
            return this.e;
        }
    }

    static class m
    implements jp<Object> {
        m() {
        }

        public <T> jp<T> a() {
            return this;
        }
    }

    public record g(jo.a a, jo.a b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{g.class, "full;patches", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{g.class, "full;patches", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{g.class, "full;patches", "a", "b"}, this, $$0);
        }
    }

    static final class j<T>
    extends Record {
        final akq<? extends jz<? extends T>> a;
        private final Lifecycle b;
        private final Map<akq<T>, n<T>> c;

        j(akq<? extends jz<? extends T>> $$0, Lifecycle $$1, Map<akq<T>, n<T>> $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        public jo.b<T> a(m $$0) {
            Map $$12 = this.c.entrySet().stream().collect(Collectors.toUnmodifiableMap(Map.Entry::getKey, $$1 -> {
                n $$2 = (n)$$1.getValue();
                jm.c $$3 = $$2.b().orElseGet(() -> jm.c.a($$0.a(), (akq)$$1.getKey()));
                $$3.b($$2.a().a());
                return $$3;
            }));
            return kc.a(this.a, this.b, $$0.a(), $$12);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{j.class, "key;lifecycle;values", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{j.class, "key;lifecycle;values", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{j.class, "key;lifecycle;values", "a", "b", "c"}, this, $$0);
        }

        public akq<? extends jz<? extends T>> a() {
            return this.a;
        }

        public Lifecycle b() {
            return this.b;
        }

        public Map<akq<T>, n<T>> c() {
            return this.c;
        }
    }

    static class f<T>
    extends jm.c<T> {
        @Nullable
        Supplier<T> a;

        protected f(jp<T> $$0, @Nullable akq<T> $$1) {
            super(jm.c.a.a, $$0, $$1, null);
        }

        @Override
        protected void b(T $$0) {
            super.b($$0);
            this.a = null;
        }

        @Override
        public T a() {
            if (this.a != null) {
                this.b(this.a.get());
            }
            return super.a();
        }
    }

    record n<T>(h<T> a, Optional<jm.c<T>> b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{n.class, "value;holder", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{n.class, "value;holder", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{n.class, "value;holder", "a", "b"}, this, $$0);
        }
    }

    static final class h<T>
    extends Record {
        final T a;
        private final Lifecycle b;

        h(T $$0, Lifecycle $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{h.class, "value;lifecycle", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{h.class, "value;lifecycle", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{h.class, "value;lifecycle", "a", "b"}, this, $$0);
        }

        public T a() {
            return this.a;
        }

        public Lifecycle b() {
            return this.b;
        }
    }

    static class l
    extends c<Object> {
        final Map<akq<Object>, jm.c<Object>> a = new HashMap<akq<Object>, jm.c<Object>>();

        public l(jp<Object> $$0) {
            super($$0);
        }

        @Override
        public Optional<jm.c<Object>> a(akq<Object> $$0) {
            return Optional.of(this.c($$0));
        }

        <T> jm.c<T> c(akq<T> $$02) {
            return this.a.computeIfAbsent($$02, $$0 -> jm.c.a(this.d, $$0));
        }
    }

    static class d<T>
    extends e<T>
    implements jo.b.a<T> {
        private final jo.b<T> a;

        d(jp<T> $$0, jo.b<T> $$1) {
            super($$0);
            this.a = $$1;
        }

        @Override
        public jo.b<T> a() {
            return this.a;
        }
    }

    static abstract class e<T>
    extends c<T>
    implements jo.b<T> {
        protected e(jp<T> $$0) {
            super($$0);
        }

        @Override
        public Stream<jq.c<T>> d() {
            throw new UnsupportedOperationException("Tags are not available in datagen");
        }
    }

    static abstract class c<T>
    implements jn<T> {
        protected final jp<T> d;

        protected c(jp<T> $$0) {
            this.d = $$0;
        }

        @Override
        public Optional<jq.c<T>> a(awu<T> $$0) {
            return Optional.of(jq.a(this.d, $$0));
        }
    }
}

