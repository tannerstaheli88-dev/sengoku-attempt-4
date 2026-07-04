/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.common.collect.Sets$SetView
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Lifecycle
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  it.unimi.dsi.fastutil.objects.ObjectList
 *  it.unimi.dsi.fastutil.objects.Reference2IntMap
 *  it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Lifecycle;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.Reference2IntMap;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class ju<T>
implements ki<T> {
    private static final Logger b = LogUtils.getLogger();
    final akq<? extends jz<T>> c;
    private final ObjectList<jm.c<T>> d = new ObjectArrayList(256);
    private final Reference2IntMap<T> e = (Reference2IntMap)ad.a(new Reference2IntOpenHashMap(), (? super T $$0) -> $$0.defaultReturnValue(-1));
    private final Map<akr, jm.c<T>> f = new HashMap<akr, jm.c<T>>();
    private final Map<akq<T>, jm.c<T>> g = new HashMap<akq<T>, jm.c<T>>();
    private final Map<T, jm.c<T>> h = new IdentityHashMap<T, jm.c<T>>();
    private final Map<akq<T>, jy> i = new IdentityHashMap<akq<T>, jy>();
    private Lifecycle j;
    private volatile Map<awu<T>, jq.c<T>> k = new IdentityHashMap<awu<T>, jq.c<T>>();
    private boolean l;
    @Nullable
    private Map<T, jm.c<T>> m;
    private final jo.b<T> n = new jo.b<T>(){

        @Override
        public akq<? extends jz<? extends T>> f() {
            return ju.this.c;
        }

        @Override
        public Lifecycle g() {
            return ju.this.e();
        }

        @Override
        public Optional<jm.c<T>> a(akq<T> $$0) {
            return ju.this.b($$0);
        }

        @Override
        public Stream<jm.c<T>> b() {
            return ju.this.i();
        }

        @Override
        public Optional<jq.c<T>> a(awu<T> $$0) {
            return ju.this.b($$0);
        }

        @Override
        public Stream<jq.c<T>> d() {
            return ju.this.j().map(Pair::getSecond);
        }
    };
    private final Object o = new Object();

    public ju(akq<? extends jz<T>> $$0, Lifecycle $$1) {
        this($$0, $$1, false);
    }

    public ju(akq<? extends jz<T>> $$02, Lifecycle $$1, boolean $$2) {
        this.c = $$02;
        this.j = $$1;
        if ($$2) {
            this.m = new IdentityHashMap<T, jm.c<T>>();
        }
    }

    @Override
    public akq<? extends jz<T>> d() {
        return this.c;
    }

    public String toString() {
        return "Registry[" + String.valueOf(this.c) + " (" + String.valueOf(this.j) + ")]";
    }

    private void b() {
        if (this.l) {
            throw new IllegalStateException("Registry is already frozen");
        }
    }

    private void h(akq<T> $$0) {
        if (this.l) {
            throw new IllegalStateException("Registry is already frozen (trying to add key " + String.valueOf($$0) + ")");
        }
    }

    @Override
    public jm.c<T> a(akq<T> $$02, T $$1, jy $$2) {
        jm.c $$4;
        this.h($$02);
        Objects.requireNonNull($$02);
        Objects.requireNonNull($$1);
        if (this.f.containsKey($$02.a())) {
            ad.b(new IllegalStateException("Adding duplicate key '" + String.valueOf($$02) + "' to registry"));
        }
        if (this.h.containsKey($$1)) {
            ad.b(new IllegalStateException("Adding duplicate value '" + String.valueOf($$1) + "' to registry"));
        }
        if (this.m != null) {
            jm.c<akq<T>> $$3 = this.m.remove($$1);
            if ($$3 == null) {
                throw new AssertionError((Object)("Missing intrusive holder for " + String.valueOf($$02) + ":" + String.valueOf($$1)));
            }
            $$3.b($$02);
        } else {
            $$4 = this.g.computeIfAbsent($$02, $$0 -> jm.c.a(this.p(), $$0));
        }
        this.g.put($$02, $$4);
        this.f.put($$02.a(), $$4);
        this.h.put($$1, $$4);
        int $$5 = this.d.size();
        this.d.add((Object)$$4);
        this.e.put($$1, $$5);
        this.i.put($$02, $$2);
        this.j = this.j.add($$2.b());
        return $$4;
    }

    @Override
    @Nullable
    public akr b(T $$0) {
        jm.c<T> $$1 = this.h.get($$0);
        return $$1 != null ? $$1.h().a() : null;
    }

    @Override
    public Optional<akq<T>> d(T $$0) {
        return Optional.ofNullable(this.h.get($$0)).map(jm.c::h);
    }

    @Override
    public int a(@Nullable T $$0) {
        return this.e.getInt($$0);
    }

    @Override
    @Nullable
    public T a(@Nullable akq<T> $$0) {
        return ju.a(this.g.get($$0));
    }

    @Override
    @Nullable
    public T a(int $$0) {
        if ($$0 < 0 || $$0 >= this.d.size()) {
            return null;
        }
        return ((jm.c)this.d.get($$0)).a();
    }

    @Override
    public Optional<jm.c<T>> c(int $$0) {
        if ($$0 < 0 || $$0 >= this.d.size()) {
            return Optional.empty();
        }
        return Optional.ofNullable((jm.c)this.d.get($$0));
    }

    @Override
    public Optional<jm.c<T>> c(akr $$0) {
        return Optional.ofNullable(this.f.get($$0));
    }

    @Override
    public Optional<jm.c<T>> b(akq<T> $$0) {
        return Optional.ofNullable(this.g.get($$0));
    }

    @Override
    public Optional<jm.c<T>> a() {
        return this.d.isEmpty() ? Optional.empty() : Optional.of((jm.c)this.d.getFirst());
    }

    @Override
    public jm<T> e(T $$0) {
        jm.c<T> $$1 = this.h.get($$0);
        return $$1 != null ? $$1 : jm.a($$0);
    }

    jm.c<T> i(akq<T> $$02) {
        return this.g.computeIfAbsent($$02, $$0 -> {
            if (this.m != null) {
                throw new IllegalStateException("This registry can't create new holders without value");
            }
            this.h((akq<T>)$$0);
            return jm.c.a(this.p(), $$0);
        });
    }

    @Override
    public int c() {
        return this.g.size();
    }

    @Override
    public Optional<jy> c(akq<T> $$0) {
        return Optional.ofNullable(this.i.get($$0));
    }

    @Override
    public Lifecycle e() {
        return this.j;
    }

    @Override
    public Iterator<T> iterator() {
        return Iterators.transform((Iterator)this.d.iterator(), jm::a);
    }

    @Override
    @Nullable
    public T a(@Nullable akr $$0) {
        jm.c<T> $$1 = this.f.get($$0);
        return ju.a($$1);
    }

    @Nullable
    private static <T> T a(@Nullable jm.c<T> $$0) {
        return $$0 != null ? (T)$$0.a() : null;
    }

    @Override
    public Set<akr> f() {
        return Collections.unmodifiableSet(this.f.keySet());
    }

    @Override
    public Set<akq<T>> g() {
        return Collections.unmodifiableSet(this.g.keySet());
    }

    @Override
    public Set<Map.Entry<akq<T>, T>> h() {
        return Collections.unmodifiableSet(Maps.transformValues(this.g, jm::a).entrySet());
    }

    @Override
    public Stream<jm.c<T>> i() {
        return this.d.stream();
    }

    @Override
    public Stream<Pair<awu<T>, jq.c<T>>> j() {
        return this.k.entrySet().stream().map($$0 -> Pair.of((Object)((awu)$$0.getKey()), (Object)((jq.c)$$0.getValue())));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public jq.c<T> a(awu<T> $$0) {
        jq.c<T> $$1 = this.k.get($$0);
        if ($$1 != null) {
            return $$1;
        }
        Object object = this.o;
        synchronized (object) {
            $$1 = this.k.get($$0);
            if ($$1 != null) {
                return $$1;
            }
            $$1 = this.d($$0);
            IdentityHashMap<awu<T>, jq.c<T>> $$2 = new IdentityHashMap<awu<T>, jq.c<T>>(this.k);
            $$2.put($$0, $$1);
            this.k = $$2;
        }
        return $$1;
    }

    private jq.c<T> d(awu<T> $$0) {
        return new jq.c<T>(this.p(), $$0);
    }

    @Override
    public Stream<awu<T>> k() {
        return this.k.keySet().stream();
    }

    @Override
    public boolean l() {
        return this.g.isEmpty();
    }

    @Override
    public Optional<jm.c<T>> a(ayw $$0) {
        return ad.b(this.d, $$0);
    }

    @Override
    public boolean d(akr $$0) {
        return this.f.containsKey($$0);
    }

    @Override
    public boolean d(akq<T> $$0) {
        return this.g.containsKey($$0);
    }

    @Override
    public jz<T> m() {
        if (this.l) {
            return this;
        }
        this.l = true;
        this.h.forEach((? super K $$0, ? super V $$1) -> $$1.b($$0));
        List<akr> $$02 = this.g.entrySet().stream().filter($$0 -> !((jm.c)$$0.getValue()).b()).map($$0 -> ((akq)$$0.getKey()).a()).sorted().toList();
        if (!$$02.isEmpty()) {
            throw new IllegalStateException("Unbound values in registry " + String.valueOf(this.d()) + ": " + String.valueOf($$02));
        }
        if (this.m != null) {
            if (!this.m.isEmpty()) {
                throw new IllegalStateException("Some intrusive holders were not registered: " + String.valueOf(this.m.values()));
            }
            this.m = null;
        }
        return this;
    }

    @Override
    public jm.c<T> f(T $$02) {
        if (this.m == null) {
            throw new IllegalStateException("This registry can't create intrusive holders");
        }
        this.b();
        return this.m.computeIfAbsent($$02, $$0 -> jm.c.a(this.q(), $$0));
    }

    @Override
    public Optional<jq.c<T>> b(awu<T> $$0) {
        return Optional.ofNullable(this.k.get($$0));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void a(Map<awu<T>, List<jm<T>>> $$02) {
        IdentityHashMap<jm.c, List> $$12 = new IdentityHashMap<jm.c, List>();
        this.g.values().forEach($$1 -> $$12.put((jm.c)$$1, new ArrayList()));
        $$02.forEach((? super K $$1, ? super V $$2) -> {
            for (jm $$3 : $$2) {
                if (!$$3.a(this.q())) {
                    throw new IllegalStateException("Can't create named set " + String.valueOf($$1) + " containing value " + String.valueOf($$3) + " from outside registry " + String.valueOf(this));
                }
                if ($$3 instanceof jm.c) {
                    jm.c $$4 = (jm.c)$$3;
                    ((List)$$12.get($$4)).add($$1);
                    continue;
                }
                throw new IllegalStateException("Found direct holder " + String.valueOf($$3) + " value in tag " + String.valueOf($$1));
            }
        });
        Sets.SetView $$22 = Sets.difference(this.k.keySet(), $$02.keySet());
        if (!$$22.isEmpty()) {
            b.warn("Not all defined tags for registry {} are present in data pack: {}", this.d(), (Object)$$22.stream().map($$0 -> $$0.b().toString()).sorted().collect(Collectors.joining(", ")));
        }
        Object object = this.o;
        synchronized (object) {
            IdentityHashMap<awu<T>, jq.c<T>> $$3 = new IdentityHashMap<awu<T>, jq.c<T>>(this.k);
            $$02.forEach((? super K $$1, ? super V $$2) -> $$3.computeIfAbsent((awu<T>)$$1, this::d).b($$2));
            $$12.forEach(jm.c::a);
            this.k = $$3;
        }
    }

    @Override
    public void n() {
        this.k.values().forEach($$0 -> $$0.b(List.of()));
        this.g.values().forEach($$0 -> $$0.a(Set.of()));
    }

    @Override
    public jn<T> o() {
        this.b();
        return new jn<T>(){

            @Override
            public Optional<jm.c<T>> a(akq<T> $$0) {
                return Optional.of(this.b($$0));
            }

            @Override
            public jm.c<T> b(akq<T> $$0) {
                return ju.this.i($$0);
            }

            @Override
            public Optional<jq.c<T>> a(awu<T> $$0) {
                return Optional.of(this.b($$0));
            }

            @Override
            public jq.c<T> b(awu<T> $$0) {
                return ju.this.a($$0);
            }
        };
    }

    @Override
    public jp<T> p() {
        return this.n;
    }

    @Override
    public jo.b<T> q() {
        return this.n;
    }
}

