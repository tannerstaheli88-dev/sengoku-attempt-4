/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;

public abstract class bmk<S> {
    private final Map<b<?>, a<?>> a = new HashMap();
    private final bmh<S> b;
    private final bmi<S> c;

    protected bmk(bmh<S> $$0, bmi<S> $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public bmi<S> a() {
        return this.c;
    }

    public <T> Optional<T> a(bmf<T> $$0) {
        Optional<T> $$1 = this.b($$0);
        if ($$1.isPresent()) {
            this.c.a(this.c());
        }
        return $$1;
    }

    public <T> Optional<T> b(bmf<T> $$0) {
        b<T> $$1 = new b<T>($$0, this.c());
        a<T> $$2 = this.a($$1);
        if ($$2 != null) {
            this.a($$2.b());
            return $$2.a;
        }
        bml<S, T> $$3 = this.b.a($$0);
        if ($$3 == null) {
            throw new IllegalStateException("No symbol " + String.valueOf($$0));
        }
        Optional<T> $$4 = $$3.a(this);
        this.a($$1, $$4);
        return $$4;
    }

    @Nullable
    private <T> a<T> a(b<T> $$0) {
        return this.a.get($$0);
    }

    private <T> void a(b<T> $$0, Optional<T> $$1) {
        this.a.put($$0, new a<T>($$1, this.c()));
    }

    public abstract S b();

    public abstract int c();

    public abstract void a(int var1);

    record b<T>(bmf<T> a, int b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "name;mark", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "name;mark", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "name;mark", "a", "b"}, this, $$0);
        }
    }

    static final class a<T>
    extends Record {
        final Optional<T> a;
        private final int b;

        a(Optional<T> $$0, int $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "value;mark", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "value;mark", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "value;mark", "a", "b"}, this, $$0);
        }

        public Optional<T> a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }
    }
}

