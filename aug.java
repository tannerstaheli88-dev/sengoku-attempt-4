/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.google.gson.JsonObject
 */
import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Optional;

public interface aug {
    public static final aug a = new aug(){

        @Override
        public <T> Optional<T> a(atd<T> $$0) {
            return Optional.empty();
        }
    };
    public static final atw<aug> b = () -> a;

    public static aug a(InputStream $$0) throws IOException {
        try (BufferedReader $$1 = new BufferedReader(new InputStreamReader($$0, StandardCharsets.UTF_8));){
            final JsonObject $$2 = aye.a($$1);
            aug aug2 = new aug(){

                @Override
                public <T> Optional<T> a(atd<T> $$0) {
                    String $$1 = $$0.a();
                    return $$2.has($$1) ? Optional.of($$0.a(aye.u($$2, $$1))) : Optional.empty();
                }
            };
            return aug2;
        }
    }

    public <T> Optional<T> a(atd<T> var1);

    default public aug a(Collection<atd<?>> $$0) {
        a $$1 = new a();
        for (atd<?> $$2 : $$0) {
            this.a($$1, $$2);
        }
        return $$1.a();
    }

    private <T> void a(a $$0, atd<T> $$1) {
        this.a($$1).ifPresent($$2 -> $$0.a($$1, $$2));
    }

    public static class a {
        private final ImmutableMap.Builder<atd<?>, Object> a = ImmutableMap.builder();

        public <T> a a(atd<T> $$0, T $$1) {
            this.a.put($$0, $$1);
            return this;
        }

        public aug a() {
            final ImmutableMap $$0 = this.a.build();
            if ($$0.isEmpty()) {
                return a;
            }
            return new aug(){

                @Override
                public <T> Optional<T> a(atd<T> $$02) {
                    return Optional.ofNullable($$0.get($$02));
                }
            };
        }
    }
}

