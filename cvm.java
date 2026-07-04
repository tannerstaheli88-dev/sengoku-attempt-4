/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.OptionalInt;

public interface cvm {
    public cnp a(dcw var1, jw var2, cuq var3, ji var4);

    default public a c() {
        return a.a;
    }

    default public void a(cnp $$0, double $$1, double $$2, double $$3, float $$4, float $$5) {
        $$0.c($$1, $$2, $$3, $$4, $$5);
    }

    public record cvm$a(b b, float c, float d, OptionalInt e) {
        public static final cvm$a a = cvm$a.a().a();

        public static a a() {
            return new a();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{cvm$a.class, "positionFunction;uncertainty;power;overrideDispenseEvent", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cvm$a.class, "positionFunction;uncertainty;power;overrideDispenseEvent", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cvm$a.class, "positionFunction;uncertainty;power;overrideDispenseEvent", "b", "c", "d", "e"}, this, $$0);
        }

        public static class a {
            private b a = ($$0, $$1) -> did.a($$0, 0.7, new exc(0.0, 0.1, 0.0));
            private float b = 6.0f;
            private float c = 1.1f;
            private OptionalInt d = OptionalInt.empty();

            public a a(b $$0) {
                this.a = $$0;
                return this;
            }

            public a a(float $$0) {
                this.b = $$0;
                return this;
            }

            public a b(float $$0) {
                this.c = $$0;
                return this;
            }

            public a a(int $$0) {
                this.d = OptionalInt.of($$0);
                return this;
            }

            public cvm$a a() {
                return new cvm$a(this.a, this.b, this.c, this.d);
            }
        }
    }

    @FunctionalInterface
    public static interface b {
        public jw getDispensePosition(ku var1, ji var2);
    }
}

