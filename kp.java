/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;

public interface kp<T> {
    public static final Codec<kp<?>> a = Codec.lazyInitialized(() -> lt.aq.r());
    public static final yx<wk, kp<?>> b = yx.a($$0 -> yv.a(lu.aA));
    public static final Codec<kp<?>> c = a.validate($$0 -> $$0.d() ? DataResult.error(() -> "Encountered transient component " + String.valueOf(lt.aq.b((kp<?>)$$0))) : DataResult.success((Object)$$0));
    public static final Codec<Map<kp<?>, Object>> d = Codec.dispatchedMap(c, kp::c);

    public static <T> a<T> a() {
        return new a();
    }

    @Nullable
    public Codec<T> b();

    default public Codec<T> c() {
        Codec<T> $$0 = this.b();
        if ($$0 == null) {
            throw new IllegalStateException(String.valueOf(this) + " is not a persistent component");
        }
        return $$0;
    }

    default public boolean d() {
        return this.b() == null;
    }

    public yx<? super wk, T> e();

    public static class kp$a<T> {
        @Nullable
        private Codec<T> a;
        @Nullable
        private yx<? super wk, T> b;
        private boolean c;

        public kp$a<T> a(Codec<T> $$0) {
            this.a = $$0;
            return this;
        }

        public kp$a<T> a(yx<? super wk, T> $$0) {
            this.b = $$0;
            return this;
        }

        public kp$a<T> a() {
            this.c = true;
            return this;
        }

        public kp<T> b() {
            yx $$0 = Objects.requireNonNullElseGet(this.b, () -> yv.d(Objects.requireNonNull(this.a, "Missing Codec for component")));
            Codec<T> $$1 = this.c && this.a != null ? kq.a.a(this.a) : this.a;
            return new a<T>($$1, $$0);
        }

        static class a<T>
        implements kp<T> {
            @Nullable
            private final Codec<T> e;
            private final yx<? super wk, T> f;

            a(@Nullable Codec<T> $$0, yx<? super wk, T> $$1) {
                this.e = $$0;
                this.f = $$1;
            }

            @Override
            @Nullable
            public Codec<T> b() {
                return this.e;
            }

            @Override
            public yx<? super wk, T> e() {
                return this.f;
            }

            public String toString() {
                return ad.a(lt.aq, this);
            }
        }
    }
}

