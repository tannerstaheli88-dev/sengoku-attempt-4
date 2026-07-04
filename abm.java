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

public record abm(List<atl> b) implements zg<abk>
{
    public static final yx<ByteBuf, abm> a = yx.a(atl.a.a(yv.c(64)), abm::b, abm::new);

    @Override
    public zi<abm> a() {
        return abi.g;
    }

    @Override
    public void a(abk $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{abm.class, "knownPacks", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{abm.class, "knownPacks", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{abm.class, "knownPacks", "b"}, this, $$0);
    }
}

