/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class ao<T extends ar>
extends Record {
    private final aq<T> b;
    private final T c;
    private static final MapCodec<ao<?>> d = axw.a("trigger", "conditions", an.a, ao::a, ao::a);
    public static final Codec<ao<?>> a = d.codec();

    public ao(aq<T> $$0, T $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    private static <T extends ar> Codec<ao<T>> a(aq<T> $$0) {
        return $$0.a().xmap($$1 -> new ao<ar>($$0, (ar)$$1), ao::b);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ao.class, "trigger;triggerInstance", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ao.class, "trigger;triggerInstance", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ao.class, "trigger;triggerInstance", "b", "c"}, this, $$0);
    }

    public aq<T> a() {
        return this.b;
    }

    public T b() {
        return this.c;
    }
}

