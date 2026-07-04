/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Objects;
import javax.annotation.Nullable;

public record arm(String b, xd c) {
    private final String b;
    private final xd c;
    public static final arm a = arm.a("");

    public static arm a(String $$0) {
        return new arm($$0, xd.c);
    }

    public static arm b(String $$0) {
        return new arm($$0, xd.b);
    }

    @Nullable
    public String a() {
        return this.c.a(this.b);
    }

    public String b() {
        return Objects.requireNonNullElse(this.a(), "");
    }

    public boolean c() {
        return !this.c.a();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{arm.class, "raw;mask", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{arm.class, "raw;mask", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{arm.class, "raw;mask", "b", "c"}, this, $$0);
    }

    public String d() {
        return this.b;
    }

    public xd e() {
        return this.c;
    }
}

