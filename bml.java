/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public interface bml<S, T> {
    public Optional<T> a(bmk<S> var1);

    public static <S, T> bml<S, T> a(bmo<S> $$0, a<S, T> $$1) {
        return new c<S, T>($$1, $$0);
    }

    public static <S, T> bml<S, T> a(bmo<S> $$0, b<T> $$12) {
        return new c(($$1, $$2) -> Optional.of($$12.run($$2)), $$0);
    }

    public record c<S, T>(a<S, T> a, bmo<S> b) implements bml<S, T>
    {
        @Override
        public Optional<T> a(bmk<S> $$0) {
            bmm $$1 = new bmm();
            if (this.b.a($$0, $$1, bmg.a)) {
                return this.a.run($$0, $$1);
            }
            return Optional.empty();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "action;child", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "action;child", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "action;child", "a", "b"}, this, $$0);
        }
    }

    @FunctionalInterface
    public static interface a<S, T> {
        public Optional<T> run(bmk<S> var1, bmm var2);
    }

    @FunctionalInterface
    public static interface b<T> {
        public T run(bmm var1);
    }
}

