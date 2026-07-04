/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import javax.annotation.Nullable;

public final class dy
extends Record
implements bw {
    private final dh.d c;
    public static final MapCodec<dy> b = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dh.d.d.optionalFieldOf("size", (Object)dh.d.c).forGetter(dy::b)).apply((Applicative)$$0, dy::new));

    public dy(dh.d $$0) {
        this.c = $$0;
    }

    public static dy a(dh.d $$0) {
        return new dy($$0);
    }

    @Override
    public boolean a(bsr $$0, aqu $$1, @Nullable exc $$2) {
        if ($$0 instanceof ckm) {
            ckm $$3 = (ckm)$$0;
            return this.c.d($$3.gl());
        }
        return false;
    }

    public MapCodec<dy> a() {
        return bx.d;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dy.class, "size", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dy.class, "size", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dy.class, "size", "c"}, this, $$0);
    }

    public dh.d b() {
        return this.c;
    }
}

