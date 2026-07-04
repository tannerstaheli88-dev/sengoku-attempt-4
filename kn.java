/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectMap
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectMaps
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMaps;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public final class kn {
    public static final kn a = new kn(Reference2ObjectMaps.emptyMap());
    public static final Codec<kn> b = Codec.dispatchedMap(kn$b.a, b::a).xmap($$0 -> {
        if ($$0.isEmpty()) {
            return a;
        }
        Reference2ObjectArrayMap $$1 = new Reference2ObjectArrayMap($$0.size());
        for (Map.Entry $$2 : $$0.entrySet()) {
            b $$3 = (b)$$2.getKey();
            if ($$3.c()) {
                $$1.put($$3.b(), Optional.empty());
                continue;
            }
            $$1.put($$3.b(), Optional.of($$2.getValue()));
        }
        return new kn((Reference2ObjectMap<kp<?>, Optional<?>>)$$1);
    }, $$0 -> {
        Reference2ObjectArrayMap $$1 = new Reference2ObjectArrayMap($$0.d.size());
        for (Map.Entry $$2 : Reference2ObjectMaps.fastIterable($$0.d)) {
            kp $$3 = (kp)$$2.getKey();
            if ($$3.d()) continue;
            Optional $$4 = (Optional)$$2.getValue();
            if ($$4.isPresent()) {
                $$1.put((Object)new b($$3, false), $$4.get());
                continue;
            }
            $$1.put((Object)new b($$3, true), (Object)azs.a);
        }
        return $$1;
    });
    public static final yx<wk, kn> c = new yx<wk, kn>(){

        public kn a(wk $$0) {
            int $$1 = $$0.l();
            int $$2 = $$0.l();
            if ($$1 == 0 && $$2 == 0) {
                return a;
            }
            int $$3 = $$1 + $$2;
            Reference2ObjectArrayMap $$4 = new Reference2ObjectArrayMap(Math.min($$3, 65536));
            for (int $$5 = 0; $$5 < $$1; ++$$5) {
                kp $$6 = (kp)kp.b.decode($$0);
                Object $$7 = $$6.e().decode($$0);
                $$4.put((Object)$$6, Optional.of($$7));
            }
            for (int $$8 = 0; $$8 < $$2; ++$$8) {
                kp $$9 = (kp)kp.b.decode($$0);
                $$4.put((Object)$$9, Optional.empty());
            }
            return new kn((Reference2ObjectMap<kp<?>, Optional<?>>)$$4);
        }

        public void a(wk $$0, kn $$1) {
            if ($$1.d()) {
                $$0.c(0);
                $$0.c(0);
                return;
            }
            int $$2 = 0;
            int $$3 = 0;
            for (Reference2ObjectMap.Entry $$4 : Reference2ObjectMaps.fastIterable($$1.d)) {
                if (((Optional)$$4.getValue()).isPresent()) {
                    ++$$2;
                    continue;
                }
                ++$$3;
            }
            $$0.c($$2);
            $$0.c($$3);
            for (Reference2ObjectMap.Entry $$5 : Reference2ObjectMaps.fastIterable($$1.d)) {
                Optional $$6 = (Optional)$$5.getValue();
                if (!$$6.isPresent()) continue;
                kp $$7 = (kp)$$5.getKey();
                kp.b.encode($$0, $$7);
                1.a($$0, $$7, $$6.get());
            }
            for (Reference2ObjectMap.Entry $$8 : Reference2ObjectMaps.fastIterable($$1.d)) {
                if (!((Optional)$$8.getValue()).isEmpty()) continue;
                kp $$9 = (kp)$$8.getKey();
                kp.b.encode($$0, $$9);
            }
        }

        private static <T> void a(wk $$0, kp<T> $$1, Object $$2) {
            $$1.e().encode($$0, $$2);
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((wk)((Object)object), (kn)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((wk)((Object)object));
        }
    };
    private static final String e = "!";
    final Reference2ObjectMap<kp<?>, Optional<?>> d;

    kn(Reference2ObjectMap<kp<?>, Optional<?>> $$0) {
        this.d = $$0;
    }

    public static a a() {
        return new a();
    }

    @Nullable
    public <T> Optional<? extends T> a(kp<? extends T> $$0) {
        return (Optional)this.d.get($$0);
    }

    public Set<Map.Entry<kp<?>, Optional<?>>> b() {
        return this.d.entrySet();
    }

    public int c() {
        return this.d.size();
    }

    public kn a(Predicate<kp<?>> $$0) {
        if (this.d()) {
            return a;
        }
        Reference2ObjectArrayMap $$1 = new Reference2ObjectArrayMap(this.d);
        $$1.keySet().removeIf($$0);
        if ($$1.isEmpty()) {
            return a;
        }
        return new kn((Reference2ObjectMap<kp<?>, Optional<?>>)$$1);
    }

    public boolean d() {
        return this.d.isEmpty();
    }

    public c e() {
        if (this.d()) {
            return kn$c.a;
        }
        km.a $$0 = km.a();
        Set $$1 = Sets.newIdentityHashSet();
        this.d.forEach(($$2, $$3) -> {
            if ($$3.isPresent()) {
                $$0.b($$2, $$3.get());
            } else {
                $$1.add($$2);
            }
        });
        return new c($$0.a(), $$1);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof kn)) return false;
        kn $$1 = (kn)$$0;
        if (!this.d.equals($$1.d)) return false;
        return true;
    }

    public int hashCode() {
        return this.d.hashCode();
    }

    public String toString() {
        return kn.a(this.d);
    }

    static String a(Reference2ObjectMap<kp<?>, Optional<?>> $$0) {
        StringBuilder $$1 = new StringBuilder();
        $$1.append('{');
        boolean $$2 = true;
        for (Map.Entry $$3 : Reference2ObjectMaps.fastIterable($$0)) {
            if ($$2) {
                $$2 = false;
            } else {
                $$1.append(", ");
            }
            Optional $$4 = (Optional)$$3.getValue();
            if ($$4.isPresent()) {
                $$1.append($$3.getKey());
                $$1.append("=>");
                $$1.append($$4.get());
                continue;
            }
            $$1.append(e);
            $$1.append($$3.getKey());
        }
        $$1.append('}');
        return $$1.toString();
    }

    public static class a {
        private final Reference2ObjectMap<kp<?>, Optional<?>> a = new Reference2ObjectArrayMap();

        a() {
        }

        public <T> a a(kp<T> $$0, T $$1) {
            this.a.put($$0, Optional.of($$1));
            return this;
        }

        public <T> a a(kp<T> $$0) {
            this.a.put($$0, Optional.empty());
            return this;
        }

        public <T> a a(ks<T> $$0) {
            return this.a($$0.a(), $$0.b());
        }

        public kn a() {
            if (this.a.isEmpty()) {
                return a;
            }
            return new kn(this.a);
        }
    }

    public static final class c
    extends Record {
        private final km b;
        private final Set<kp<?>> c;
        public static final c a = new c(km.a, Set.of());

        public c(km $$0, Set<kp<?>> $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "added;removed", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "added;removed", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "added;removed", "b", "c"}, this, $$0);
        }

        public km a() {
            return this.b;
        }

        public Set<kp<?>> b() {
            return this.c;
        }
    }

    record b(kp<?> b, boolean c) {
        public static final Codec<b> a = Codec.STRING.flatXmap($$0 -> {
            akr $$2;
            kp<?> $$3;
            boolean $$1 = $$0.startsWith(kn.e);
            if ($$1) {
                $$0 = $$0.substring(kn.e.length());
            }
            if (($$3 = lt.aq.a($$2 = akr.c($$0))) == null) {
                return DataResult.error(() -> "No component with type: '" + String.valueOf($$2) + "'");
            }
            if ($$3.d()) {
                return DataResult.error(() -> "'" + String.valueOf($$2) + "' is not a persistent component");
            }
            return DataResult.success((Object)new b($$3, $$1));
        }, $$0 -> {
            kp<?> $$1 = $$0.b();
            akr $$2 = lt.aq.b($$1);
            if ($$2 == null) {
                return DataResult.error(() -> "Unregistered component: " + String.valueOf($$1));
            }
            return DataResult.success((Object)($$0.c() ? kn.e + String.valueOf($$2) : $$2.toString()));
        });

        public Codec<?> a() {
            return this.c ? Codec.EMPTY.codec() : this.b.c();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "type;removed", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "type;removed", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "type;removed", "b", "c"}, this, $$0);
        }
    }
}

