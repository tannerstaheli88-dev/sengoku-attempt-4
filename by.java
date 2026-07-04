/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class by
extends Record {
    private final jq<bsx<?>> b;
    public static final Codec<by> a = kb.a(lu.z).xmap(by::new, by::a);

    public by(jq<bsx<?>> $$0) {
        this.b = $$0;
    }

    public static by a(bsx<?> $$0) {
        return new by(jq.a($$0.r()));
    }

    public static by a(awu<bsx<?>> $$0) {
        return new by(lt.f.a($$0));
    }

    public boolean b(bsx<?> $$0) {
        return $$0.a(this.b);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{by.class, "types", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{by.class, "types", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{by.class, "types", "b"}, this, $$0);
    }

    public jq<bsx<?>> a() {
        return this.b;
    }
}

