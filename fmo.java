/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public interface fmo {
    public fmq a();

    public record a(fmq a) implements fmo
    {
        private final fmq a;

        @Override
        public fmq a() {
            return this.a.a() == fmp.b ? this.a : fmq.b;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "direction", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "direction", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "direction", "a"}, this, $$0);
        }

        public fmq b() {
            return this.a;
        }
    }

    public static class b
    implements fmo {
        @Override
        public fmq a() {
            return fmq.b;
        }
    }

    public record c(boolean a) implements fmo
    {
        private final boolean a;

        @Override
        public fmq a() {
            return this.a ? fmq.b : fmq.a;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "forward", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "forward", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "forward", "a"}, this, $$0);
        }

        public boolean b() {
            return this.a;
        }
    }
}

