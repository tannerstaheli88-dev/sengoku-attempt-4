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

public final class cxi
extends Record {
    private final int d;
    public static final cxi a = new cxi(0);
    public static final Codec<cxi> b = Codec.INT.xmap(cxi::new, cxi::a);
    public static final yx<ByteBuf, cxi> c = yv.g.a(cxi::new, cxi::a);

    public cxi(int $$0) {
        this.d = $$0;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxi.class, "value", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxi.class, "value", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxi.class, "value", "d"}, this, $$0);
    }

    public int a() {
        return this.d;
    }
}

