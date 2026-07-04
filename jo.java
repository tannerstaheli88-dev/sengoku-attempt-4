/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.Lifecycle
 */
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Lifecycle;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public interface jo<T>
extends jn<T> {
    public Stream<jm.c<T>> b();

    default public Stream<akq<T>> c() {
        return this.b().map(jm.c::h);
    }

    public Stream<jq.c<T>> d();

    default public Stream<awu<T>> e() {
        return this.d().map(jq.c::g);
    }

    public static interface a {
        public Stream<akq<? extends jz<?>>> a();

        public <T> Optional<b<T>> a(akq<? extends jz<? extends T>> var1);

        default public <T> b<T> b(akq<? extends jz<? extends T>> $$0) {
            return this.a($$0).orElseThrow(() -> new IllegalStateException("Registry " + String.valueOf($$0.a()) + " not found"));
        }

        default public <V> akp<V> a(DynamicOps<V> $$0) {
            return akp.a($$0, this);
        }

        default public jn.a b() {
            return new jn.a(){

                @Override
                public <T> Optional<jn<T>> a(akq<? extends jz<? extends T>> $$02) {
                    return this.a($$02).map($$0 -> $$0);
                }
            };
        }

        public static a a(Stream<b<?>> $$02) {
            final Map<akq, b> $$1 = $$02.collect(Collectors.toUnmodifiableMap(b::f, $$0 -> $$0));
            return new a(){

                @Override
                public Stream<akq<? extends jz<?>>> a() {
                    return $$1.keySet().stream();
                }

                @Override
                public <T> Optional<b<T>> a(akq<? extends jz<? extends T>> $$0) {
                    return Optional.ofNullable((b)$$1.get($$0));
                }
            };
        }
    }

    public static interface b<T>
    extends jo<T>,
    jp<T> {
        public akq<? extends jz<? extends T>> f();

        public Lifecycle g();

        default public b<T> a(cpl $$0) {
            if (cpi.bA.contains(this.f())) {
                return this.a((T $$1) -> ((cpi)$$1).a($$0));
            }
            return this;
        }

        default public b<T> a(final Predicate<T> $$0) {
            return new a<T>(){

                @Override
                public b<T> a() {
                    return this;
                }

                @Override
                public Optional<jm.c<T>> a(akq<T> $$02) {
                    return this.a().a($$02).filter($$1 -> $$0.test($$1.a()));
                }

                @Override
                public Stream<jm.c<T>> b() {
                    return this.a().b().filter($$1 -> $$0.test($$1.a()));
                }
            };
        }

        public static interface a<T>
        extends b<T> {
            public b<T> a();

            @Override
            default public akq<? extends jz<? extends T>> f() {
                return this.a().f();
            }

            @Override
            default public Lifecycle g() {
                return this.a().g();
            }

            @Override
            default public Optional<jm.c<T>> a(akq<T> $$0) {
                return this.a().a($$0);
            }

            @Override
            default public Stream<jm.c<T>> b() {
                return this.a().b();
            }

            @Override
            default public Optional<jq.c<T>> a(awu<T> $$0) {
                return this.a().a($$0);
            }

            @Override
            default public Stream<jq.c<T>> d() {
                return this.a().d();
            }
        }
    }
}

