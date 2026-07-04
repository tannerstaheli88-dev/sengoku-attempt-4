/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DataFixUtils
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.Keyable
 *  com.mojang.serialization.Lifecycle
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Keyable;
import com.mojang.serialization.Lifecycle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import javax.annotation.Nullable;

public interface jz<T>
extends Keyable,
jr<T> {
    public akq<? extends jz<T>> d();

    default public Codec<T> r() {
        return this.b().flatComapMap(jm.c::a, $$0 -> this.a(this.e($$0)));
    }

    default public Codec<jm<T>> s() {
        return this.b().flatComapMap($$0 -> $$0, this::a);
    }

    private Codec<jm.c<T>> b() {
        Codec $$02 = akr.a.comapFlatMap($$0 -> this.c((akr)$$0).map(DataResult::success).orElseGet(() -> DataResult.error(() -> "Unknown registry key in " + String.valueOf(this.d()) + ": " + String.valueOf($$0))), $$0 -> $$0.h().a());
        return axw.a($$02, (E $$0) -> this.c($$0.h()).map(jy::b).orElse(Lifecycle.experimental()));
    }

    private DataResult<jm.c<T>> a(jm<T> $$0) {
        DataResult dataResult;
        if ($$0 instanceof jm.c) {
            jm.c $$1 = (jm.c)$$0;
            dataResult = DataResult.success((Object)$$1);
        } else {
            dataResult = DataResult.error(() -> "Unregistered holder in " + String.valueOf(this.d()) + ": " + String.valueOf($$0));
        }
        return dataResult;
    }

    default public <U> Stream<U> keys(DynamicOps<U> $$0) {
        return this.f().stream().map($$1 -> $$0.createString($$1.toString()));
    }

    @Nullable
    public akr b(T var1);

    public Optional<akq<T>> d(T var1);

    @Override
    public int a(@Nullable T var1);

    @Nullable
    public T a(@Nullable akq<T> var1);

    @Nullable
    public T a(@Nullable akr var1);

    public Optional<jy> c(akq<T> var1);

    public Lifecycle e();

    default public Optional<T> b(@Nullable akr $$0) {
        return Optional.ofNullable(this.a($$0));
    }

    default public Optional<T> e(@Nullable akq<T> $$0) {
        return Optional.ofNullable(this.a($$0));
    }

    public Optional<jm.c<T>> a();

    default public T f(akq<T> $$0) {
        T $$1 = this.a($$0);
        if ($$1 == null) {
            throw new IllegalStateException("Missing key in " + String.valueOf(this.d()) + ": " + String.valueOf($$0));
        }
        return $$1;
    }

    public Set<akr> f();

    public Set<Map.Entry<akq<T>, T>> h();

    public Set<akq<T>> g();

    public Optional<jm.c<T>> a(ayw var1);

    default public Stream<T> t() {
        return StreamSupport.stream(this.spliterator(), false);
    }

    public boolean d(akr var1);

    public boolean d(akq<T> var1);

    public static <T> T a(jz<? super T> $$0, String $$1, T $$2) {
        return jz.a($$0, akr.a($$1), $$2);
    }

    public static <V, T extends V> T a(jz<V> $$0, akr $$1, T $$2) {
        return jz.a($$0, akq.a($$0.d(), $$1), $$2);
    }

    public static <V, T extends V> T a(jz<V> $$0, akq<V> $$1, T $$2) {
        ((ki)$$0).a($$1, $$2, jy.a);
        return $$2;
    }

    public static <T> jm.c<T> b(jz<T> $$0, akq<T> $$1, T $$2) {
        return ((ki)$$0).a($$1, $$2, jy.a);
    }

    public static <T> jm.c<T> b(jz<T> $$0, akr $$1, T $$2) {
        return jz.b($$0, akq.a($$0.d(), $$1), $$2);
    }

    public jz<T> m();

    public jm.c<T> f(T var1);

    public Optional<jm.c<T>> c(int var1);

    public Optional<jm.c<T>> c(akr var1);

    public Optional<jm.c<T>> b(akq<T> var1);

    public jm<T> e(T var1);

    default public jm.c<T> g(akq<T> $$0) {
        return this.b($$0).orElseThrow(() -> new IllegalStateException("Missing key in " + String.valueOf(this.d()) + ": " + String.valueOf($$0)));
    }

    public Stream<jm.c<T>> i();

    public Optional<jq.c<T>> b(awu<T> var1);

    default public Iterable<jm<T>> c(awu<T> $$0) {
        return (Iterable)DataFixUtils.orElse(this.b($$0), List.of());
    }

    default public Optional<jm<T>> a(awu<T> $$0, ayw $$12) {
        return this.b($$0).flatMap($$1 -> $$1.a($$12));
    }

    public jq.c<T> a(awu<T> var1);

    public Stream<Pair<awu<T>, jq.c<T>>> j();

    public Stream<awu<T>> k();

    public void n();

    public void a(Map<awu<T>, List<jm<T>>> var1);

    default public jr<jm<T>> u() {
        return new jr<jm<T>>(){

            @Override
            public int a(jm<T> $$0) {
                return jz.this.a($$0.a());
            }

            @Nullable
            public jm<T> c(int $$0) {
                return jz.this.c($$0).orElse(null);
            }

            @Override
            public int c() {
                return jz.this.c();
            }

            @Override
            public Iterator<jm<T>> iterator() {
                return jz.this.i().map($$0 -> $$0).iterator();
            }

            @Override
            @Nullable
            public /* synthetic */ Object a(int n2) {
                return this.c(n2);
            }
        };
    }

    public jp<T> p();

    public jo.b<T> q();

    default public jo.b<T> v() {
        return new jo.b.a<T>(){

            @Override
            public jo.b<T> a() {
                return jz.this.q();
            }

            @Override
            public Optional<jq.c<T>> a(awu<T> $$0) {
                return Optional.of(this.b($$0));
            }

            @Override
            public jq.c<T> b(awu<T> $$0) {
                return jz.this.a($$0);
            }
        };
    }
}

