/*
 * Decompiled with CFR 0.152.
 */
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public interface cqg {
    public static final cqg a = new cqg(){

        @Override
        public <T> Optional<T> a(BiFunction<dcw, jd, T> $$0) {
            return Optional.empty();
        }
    };

    public static cqg a(final dcw $$0, final jd $$1) {
        return new cqg(){

            @Override
            public <T> Optional<T> a(BiFunction<dcw, jd, T> $$02) {
                return Optional.of($$02.apply($$0, $$1));
            }
        };
    }

    public <T> Optional<T> a(BiFunction<dcw, jd, T> var1);

    default public <T> T a(BiFunction<dcw, jd, T> $$0, T $$1) {
        return this.a($$0).orElse($$1);
    }

    default public void a(BiConsumer<dcw, jd> $$0) {
        this.a((dcw $$1, jd $$2) -> {
            $$0.accept((dcw)$$1, (jd)$$2);
            return Optional.empty();
        });
    }
}

