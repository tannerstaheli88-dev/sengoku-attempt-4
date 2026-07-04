/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import java.util.List;

public final class ce
extends Record {
    private final List<dct> d;
    public static final ce a = ce.a(dct.values());
    public static final ce b = ce.a(dct.a, dct.c);
    public static final Codec<ce> c = dct.f.listOf().xmap(ce::new, ce::a);

    public ce(List<dct> $$0) {
        this.d = $$0;
    }

    public static ce a(dct ... $$0) {
        return new ce(Arrays.stream($$0).toList());
    }

    public boolean a(dct $$0) {
        return this.d.contains($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ce.class, "types", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ce.class, "types", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ce.class, "types", "d"}, this, $$0);
    }

    public List<dct> a() {
        return this.d;
    }
}

