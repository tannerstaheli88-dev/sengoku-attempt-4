/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class ck
extends Record
implements ct {
    private final dk c;
    public static final Codec<ck> a = dk.a.xmap(ck::new, ck::a);

    public ck(dk $$0) {
        this.c = $$0;
    }

    @Override
    public boolean a(cuq $$0) {
        return this.c.a($$0);
    }

    public static ck a(dk $$0) {
        return new ck($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ck.class, "value", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ck.class, "value", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ck.class, "value", "c"}, this, $$0);
    }

    public dk a() {
        return this.c;
    }
}

