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

public final class cxs
extends Record {
    private final int d;
    public static final Codec<cxs> a = Codec.INT.xmap(cxs::new, cxs::a);
    public static final yx<ByteBuf, cxs> b = yv.f.a(cxs::new, cxs::a);
    public static final cxs c = new cxs(4603950);

    public cxs(int $$0) {
        this.d = $$0;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxs.class, "rgb", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxs.class, "rgb", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxs.class, "rgb", "d"}, this, $$0);
    }

    public int a() {
        return this.d;
    }
}

