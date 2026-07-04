/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;
import org.apache.commons.lang3.mutable.MutableBoolean;

public interface bmo<S> {
    public boolean a(bmk<S> var1, bmm var2, bmg var3);

    public static <S> bmo<S> a(bmf<?> $$0) {
        return new d($$0);
    }

    public static <S, T> bmo<S> a(bmf<T> $$0, T $$1) {
        return new b($$0, $$1);
    }

    @SafeVarargs
    public static <S> bmo<S> a(bmo<S> ... $$0) {
        return new e<S>(List.of($$0));
    }

    @SafeVarargs
    public static <S> bmo<S> b(bmo<S> ... $$0) {
        return new a<S>(List.of($$0));
    }

    public static <S> bmo<S> a(bmo<S> $$0) {
        return new c<S>($$0);
    }

    public static <S> bmo<S> a() {
        return new bmo<S>(){

            @Override
            public boolean a(bmk<S> $$0, bmm $$1, bmg $$2) {
                $$2.cut();
                return true;
            }

            public String toString() {
                return "\u2191";
            }
        };
    }

    public static <S> bmo<S> b() {
        return new bmo<S>(){

            @Override
            public boolean a(bmk<S> $$0, bmm $$1, bmg $$2) {
                return true;
            }

            public String toString() {
                return "\u03b5";
            }
        };
    }

    public static final class d<S, T>
    extends Record
    implements bmo<S> {
        private final bmf<T> a;

        public d(bmf<T> $$0) {
            this.a = $$0;
        }

        @Override
        public boolean a(bmk<S> $$0, bmm $$1, bmg $$2) {
            Optional<T> $$3 = $$0.b(this.a);
            if ($$3.isEmpty()) {
                return false;
            }
            $$1.a(this.a, $$3.get());
            return true;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{d.class, "name", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{d.class, "name", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{d.class, "name", "a"}, this, $$0);
        }

        public bmf<T> c() {
            return this.a;
        }
    }

    public static final class b<S, T>
    extends Record
    implements bmo<S> {
        private final bmf<T> a;
        private final T b;

        public b(bmf<T> $$0, T $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public boolean a(bmk<S> $$0, bmm $$1, bmg $$2) {
            $$1.a(this.a, this.b);
            return true;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "name;value", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "name;value", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "name;value", "a", "b"}, this, $$0);
        }

        public bmf<T> c() {
            return this.a;
        }

        public T d() {
            return this.b;
        }
    }

    public static final class e<S>
    extends Record
    implements bmo<S> {
        private final List<bmo<S>> a;

        public e(List<bmo<S>> $$0) {
            this.a = $$0;
        }

        @Override
        public boolean a(bmk<S> $$0, bmm $$1, bmg $$2) {
            int $$3 = $$0.c();
            for (bmo<S> $$4 : this.a) {
                if ($$4.a($$0, $$1, $$2)) continue;
                $$0.a($$3);
                return false;
            }
            return true;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{e.class, "elements", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{e.class, "elements", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{e.class, "elements", "a"}, this, $$0);
        }

        public List<bmo<S>> c() {
            return this.a;
        }
    }

    public static final class a<S>
    extends Record
    implements bmo<S> {
        private final List<bmo<S>> a;

        public a(List<bmo<S>> $$0) {
            this.a = $$0;
        }

        @Override
        public boolean a(bmk<S> $$0, bmm $$1, bmg $$2) {
            MutableBoolean $$3 = new MutableBoolean();
            bmg $$4 = () -> ((MutableBoolean)$$3).setTrue();
            int $$5 = $$0.c();
            for (bmo<S> $$6 : this.a) {
                if ($$3.isTrue()) break;
                bmm $$7 = new bmm();
                if ($$6.a($$0, $$7, $$4)) {
                    $$1.a($$7);
                    return true;
                }
                $$0.a($$5);
            }
            return false;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "elements", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "elements", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "elements", "a"}, this, $$0);
        }

        public List<bmo<S>> c() {
            return this.a;
        }
    }

    public static final class c<S>
    extends Record
    implements bmo<S> {
        private final bmo<S> a;

        public c(bmo<S> $$0) {
            this.a = $$0;
        }

        @Override
        public boolean a(bmk<S> $$0, bmm $$1, bmg $$2) {
            int $$3 = $$0.c();
            if (!this.a.a($$0, $$1, $$2)) {
                $$0.a($$3);
            }
            return true;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "term", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "term", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "term", "a"}, this, $$0);
        }

        public bmo<S> c() {
            return this.a;
        }
    }
}

