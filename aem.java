/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public final class aem
extends Record
implements zg<abu> {
    private final wz b;
    private final Optional<byte[]> c;
    public static final yx<ByteBuf, aem> a = yx.a(xb.f, aem::b, yv.k.a(yv::a), aem::e, aem::new);

    public aem(wz $$0, Optional<byte[]> $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    public zi<aem> a() {
        return agg.ap;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aem.class, "motd;iconBytes", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aem.class, "motd;iconBytes", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aem.class, "motd;iconBytes", "b", "c"}, this, $$0);
    }

    public wz b() {
        return this.b;
    }

    public Optional<byte[]> e() {
        return this.c;
    }
}

