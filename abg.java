/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public record abg(List<atl> b) implements zg<abc>
{
    public static final yx<ByteBuf, abg> a = yx.a(atl.a.a(yv.a()), abg::b, abg::new);

    @Override
    public zi<abg> a() {
        return abi.d;
    }

    @Override
    public void a(abc $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{abg.class, "knownPacks", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{abg.class, "knownPacks", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{abg.class, "knownPacks", "b"}, this, $$0);
    }
}

