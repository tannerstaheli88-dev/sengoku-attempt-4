/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public interface bug {
    public static final bug a = new bug(){

        @Override
        public cuq a() {
            return cuq.l;
        }

        @Override
        public boolean a(cuq $$0) {
            return false;
        }
    };

    public static bug a(final Supplier<cuq> $$0, final Consumer<cuq> $$1) {
        return new bug(){

            @Override
            public cuq a() {
                return (cuq)$$0.get();
            }

            @Override
            public boolean a(cuq $$02) {
                $$1.accept($$02);
                return true;
            }
        };
    }

    public static bug a(final bqk $$0, final int $$1, final Predicate<cuq> $$2) {
        return new bug(){

            @Override
            public cuq a() {
                return $$0.a($$1);
            }

            @Override
            public boolean a(cuq $$02) {
                if (!$$2.test($$02)) {
                    return false;
                }
                $$0.a($$1, $$02);
                return true;
            }
        };
    }

    public static bug a(bqk $$02, int $$1) {
        return bug.a($$02, $$1, (cuq $$0) -> true);
    }

    public static bug a(final btn $$0, final bsy $$1, final Predicate<cuq> $$2) {
        return new bug(){

            @Override
            public cuq a() {
                return $$0.a($$1);
            }

            @Override
            public boolean a(cuq $$02) {
                if (!$$2.test($$02)) {
                    return false;
                }
                $$0.a($$1, $$02);
                return true;
            }
        };
    }

    public static bug a(btn $$02, bsy $$1) {
        return bug.a($$02, $$1, (cuq $$0) -> true);
    }

    public cuq a();

    public boolean a(cuq var1);
}

