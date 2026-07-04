/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public interface xo {
    public wz a();

    public void a(aqv var1, boolean var2, wv.a var3);

    public static xo a(xp $$0) {
        if ($$0.h()) {
            return new a($$0.d());
        }
        return new b($$0);
    }

    public record a(wz a) implements xo
    {
        @Override
        public void a(aqv $$0, boolean $$1, wv.a $$2) {
            $$0.c.a(this.a, $$2);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "content", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "content", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "content", "a"}, this, $$0);
        }
    }

    public record b(xp a) implements xo
    {
        private final xp a;

        @Override
        public wz a() {
            return this.a.d();
        }

        @Override
        public void a(aqv $$0, boolean $$1, wv.a $$2) {
            xp $$3 = this.a.a($$1);
            if (!$$3.j()) {
                $$0.c.a($$3, $$2);
            }
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "message", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "message", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "message", "a"}, this, $$0);
        }

        public xp b() {
            return this.a;
        }
    }
}

