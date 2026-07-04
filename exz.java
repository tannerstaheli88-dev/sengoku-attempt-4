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

public record exz(String a, int b, @Nullable wz c, @Nullable yp d) {
    private final String a;
    private final int b;
    @Nullable
    private final wz c;
    @Nullable
    private final yp d;

    public boolean a() {
        return this.a.startsWith("#");
    }

    public wz b() {
        if (this.c != null) {
            return this.c;
        }
        return wz.b(this.c());
    }

    public xn a(yp $$0) {
        return Objects.requireNonNullElse(this.d, $$0).a(this.b);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{exz.class, "owner;value;display;numberFormatOverride", "a", "b", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{exz.class, "owner;value;display;numberFormatOverride", "a", "b", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{exz.class, "owner;value;display;numberFormatOverride", "a", "b", "c", "d"}, this, $$0);
    }

    public String c() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    @Nullable
    public wz e() {
        return this.c;
    }

    @Nullable
    public yp f() {
        return this.d;
    }
}

