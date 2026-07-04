/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import javax.annotation.Nullable;

public record fgi(int a, wz b, @Nullable xl c, @Nullable fgj d) {
    private final int a;
    private final wz b;
    @Nullable
    private final xl c;
    @Nullable
    private final fgj d;

    @Nullable
    public fgj.a a() {
        return this.d != null ? this.d.f() : null;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{fgi.class, "addedTime;content;signature;tag", "a", "b", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{fgi.class, "addedTime;content;signature;tag", "a", "b", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{fgi.class, "addedTime;content;signature;tag", "a", "b", "c", "d"}, this, $$0);
    }

    public int b() {
        return this.a;
    }

    public wz c() {
        return this.b;
    }

    @Nullable
    public xl d() {
        return this.c;
    }

    @Nullable
    public fgj e() {
        return this.d;
    }

    public record a(int a, aya b, @Nullable fgj c, boolean d) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "addedTime;content;tag;endOfEntry", "a", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "addedTime;content;tag;endOfEntry", "a", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "addedTime;content;tag;endOfEntry", "a", "b", "c", "d"}, this, $$0);
        }
    }
}

