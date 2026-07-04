/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class eqr
extends Record {
    private final int c;
    public static final Codec<eqr> a = Codec.INT.xmap(eqr::new, eqr::b);
    public static final yx<ByteBuf, eqr> b = yv.g.a(eqr::new, eqr::b);

    public eqr(int $$0) {
        this.c = $$0;
    }

    public String a() {
        return "map_" + this.c;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{eqr.class, "id", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{eqr.class, "id", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{eqr.class, "id", "c"}, this, $$0);
    }

    public int b() {
        return this.c;
    }
}

