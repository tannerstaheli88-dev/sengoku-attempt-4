/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class gsc
extends Record {
    private final gsd d;
    public static final gsc a = new gsc(gsd.b);
    public static final Codec<gsc> b = RecordCodecBuilder.create($$0 -> $$0.group((App)gsd.a.optionalFieldOf("scaling", (Object)gsd.b).forGetter(gsc::a)).apply((Applicative)$$0, gsc::new));
    public static final ate<gsc> c = ate.a("gui", b);

    public gsc(gsd $$0) {
        this.d = $$0;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{gsc.class, "scaling", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{gsc.class, "scaling", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{gsc.class, "scaling", "d"}, this, $$0);
    }

    public gsd a() {
        return this.d;
    }
}

