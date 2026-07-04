/*
 * Decompiled with CFR 0.152.
 */
import java.util.Optional;

public interface jn<T> {
    public Optional<jm.c<T>> a(akq<T> var1);

    default public jm.c<T> b(akq<T> $$0) {
        return this.a($$0).orElseThrow(() -> new IllegalStateException("Missing element " + String.valueOf($$0)));
    }

    public Optional<jq.c<T>> a(awu<T> var1);

    default public jq.c<T> b(awu<T> $$0) {
        return this.a($$0).orElseThrow(() -> new IllegalStateException("Missing tag " + String.valueOf($$0)));
    }

    public static interface a {
        public <T> Optional<jn<T>> a(akq<? extends jz<? extends T>> var1);

        default public <T> jn<T> b(akq<? extends jz<? extends T>> $$0) {
            return this.a($$0).orElseThrow(() -> new IllegalStateException("Registry " + String.valueOf($$0.a()) + " not found"));
        }

        default public <T> Optional<jm.c<T>> a(akq<? extends jz<? extends T>> $$0, akq<T> $$12) {
            return this.a($$0).flatMap($$1 -> $$1.a($$12));
        }
    }
}

