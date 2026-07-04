/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class zv
extends Record
implements zg<zm> {
    private final akr c;
    private final byte[] d;
    public static final yx<vw, zv> a = zg.a(zv::a, zv::new);
    private static final int e = 5120;
    public static final yx<ByteBuf, byte[]> b = yv.a(5120);

    private zv(vw $$0) {
        this($$0.q(), (byte[])b.decode($$0));
    }

    public zv(akr $$0, byte[] $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.c);
        b.encode($$0, this.d);
    }

    @Override
    public zi<zv> a() {
        return zy.i;
    }

    @Override
    public void a(zm $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{zv.class, "key;payload", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{zv.class, "key;payload", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{zv.class, "key;payload", "c", "d"}, this, $$0);
    }

    public akr b() {
        return this.c;
    }

    public byte[] e() {
        return this.d;
    }
}

