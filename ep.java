/*
 * Decompiled with CFR 0.152.
 */
import java.util.Optional;
import java.util.stream.Stream;

public interface ep
extends jo.a {
    public static ep a(final jo.a $$0, final cpl $$1) {
        return new ep(){

            @Override
            public Stream<akq<? extends jz<?>>> a() {
                return $$0.a();
            }

            @Override
            public <T> Optional<jo.b<T>> a(akq<? extends jz<? extends T>> $$02) {
                return $$0.a($$02).map($$1 -> $$1.a($$1));
            }
        };
    }
}

