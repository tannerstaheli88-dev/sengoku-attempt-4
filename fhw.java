/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import javax.annotation.Nullable;

public interface fhw {
    public static fhw a(fki $$0) {
        return new a($$0);
    }

    @Nullable
    public static fhw a(fkh $$0, @Nullable fhw $$1) {
        if ($$1 == null) {
            return null;
        }
        return new b($$0, $$1);
    }

    public static fhw a(fki $$0, fkh ... $$1) {
        fhw $$2 = fhw.a($$0);
        for (fkh $$3 : $$1) {
            $$2 = fhw.a($$3, $$2);
        }
        return $$2;
    }

    public fki a();

    public void a(boolean var1);

    public record a(fki a) implements fhw
    {
        @Override
        public void a(boolean $$0) {
            this.a.a($$0);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "component", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "component", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "component", "a"}, this, $$0);
        }
    }

    public static final class b
    extends Record
    implements fhw {
        private final fkh a;
        private final fhw b;

        public b(fkh $$0, fhw $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public void a(boolean $$0) {
            if (!$$0) {
                this.a.a((fki)null);
            } else {
                this.a.a(this.b.a());
            }
            this.b.a($$0);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "component;childPath", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "component;childPath", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "component;childPath", "a", "b"}, this, $$0);
        }

        public fkh b() {
            return this.a;
        }

        public fhw c() {
            return this.b;
        }

        @Override
        public /* synthetic */ fki a() {
            return this.b();
        }
    }
}

