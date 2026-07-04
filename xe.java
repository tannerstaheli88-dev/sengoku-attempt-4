/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Optional;

public interface xe {
    public static final Optional<azs> a = Optional.of(azs.a);
    public static final xe b = new xe(){

        @Override
        public <T> Optional<T> a(a<T> $$0) {
            return Optional.empty();
        }

        @Override
        public <T> Optional<T> a(b<T> $$0, xw $$1) {
            return Optional.empty();
        }
    };

    public <T> Optional<T> a(a<T> var1);

    public <T> Optional<T> a(b<T> var1, xw var2);

    public static xe e(final String $$0) {
        return new xe(){

            @Override
            public <T> Optional<T> a(a<T> $$02) {
                return $$02.accept($$0);
            }

            @Override
            public <T> Optional<T> a(b<T> $$02, xw $$1) {
                return $$02.accept($$1, $$0);
            }
        };
    }

    public static xe a(final String $$0, final xw $$1) {
        return new xe(){

            @Override
            public <T> Optional<T> a(a<T> $$02) {
                return $$02.accept($$0);
            }

            @Override
            public <T> Optional<T> a(b<T> $$02, xw $$12) {
                return $$02.accept($$1.a($$12), $$0);
            }
        };
    }

    public static xe a(xe ... $$0) {
        return xe.a((List<? extends xe>)ImmutableList.copyOf((Object[])$$0));
    }

    public static xe a(final List<? extends xe> $$0) {
        return new xe(){

            @Override
            public <T> Optional<T> a(a<T> $$02) {
                for (xe $$1 : $$0) {
                    Optional<T> $$2 = $$1.a($$02);
                    if (!$$2.isPresent()) continue;
                    return $$2;
                }
                return Optional.empty();
            }

            @Override
            public <T> Optional<T> a(b<T> $$02, xw $$1) {
                for (xe $$2 : $$0) {
                    Optional<T> $$3 = $$2.a($$02, $$1);
                    if (!$$3.isPresent()) continue;
                    return $$3;
                }
                return Optional.empty();
            }
        };
    }

    default public String getString() {
        StringBuilder $$0 = new StringBuilder();
        this.a($$1 -> {
            $$0.append($$1);
            return Optional.empty();
        });
        return $$0.toString();
    }

    public static interface a<T> {
        public Optional<T> accept(String var1);
    }

    public static interface b<T> {
        public Optional<T> accept(xw var1, String var2);
    }
}

