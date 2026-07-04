/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Locale;

public record gsu(akr b, String c) {
    public static final String a = "inventory";

    public gsu {
        $$1 = gsu.a($$1);
    }

    public static gsu a(String $$0, String $$1) {
        return new gsu(akr.b($$0), $$1);
    }

    public static gsu a(akr $$0) {
        return new gsu($$0, a);
    }

    private static String a(String $$0) {
        return $$0.toLowerCase(Locale.ROOT);
    }

    public String a() {
        return this.c;
    }

    @Override
    public String toString() {
        return String.valueOf(this.b) + "#" + this.c;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{gsu.class, "id;variant", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{gsu.class, "id;variant", "b", "c"}, this, $$0);
    }
}

