/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record zp(wz b) implements zg<zm>
{
    public static final yx<ByteBuf, zp> a = xb.f.a(zp::new, zp::b);

    @Override
    public zi<zp> a() {
        return zy.c;
    }

    @Override
    public void a(zm $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{zp.class, "reason", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{zp.class, "reason", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{zp.class, "reason", "b"}, this, $$0);
    }
}

