/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;

public final class gsf
extends Record {
    private final Map<String, grs> d;
    public static final Codec<String> a = Codec.string((int)1, (int)16);
    public static final Codec<gsf> b = Codec.unboundedMap(a, grs.a).xmap(gsf::new, gsf::a);
    public static final ate<gsf> c = ate.a("language", b);

    public gsf(Map<String, grs> $$0) {
        this.d = $$0;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{gsf.class, "languages", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{gsf.class, "languages", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{gsf.class, "languages", "d"}, this, $$0);
    }

    public Map<String, grs> a() {
        return this.d;
    }
}

