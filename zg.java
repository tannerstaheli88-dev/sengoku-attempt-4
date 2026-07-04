/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
import io.netty.buffer.ByteBuf;

public interface zg<T extends wf> {
    public zi<? extends zg<T>> a();

    public void a(T var1);

    default public boolean c() {
        return false;
    }

    default public boolean d() {
        return false;
    }

    public static <B extends ByteBuf, T extends zg<?>> yx<B, T> a(za<B, T> $$0, yy<B, T> $$1) {
        return yx.a($$0, $$1);
    }
}

