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

public final class abe
extends Record
implements zg<abc> {
    private final akq<? extends jz<?>> b;
    private final List<kd.a> c;
    private static final yx<ByteBuf, akq<? extends jz<?>>> d = akr.b.a(akq::a, akq::a);
    public static final yx<vw, abe> a = yx.a(d, abe::b, kd.a.a.a(yv.a()), abe::e, abe::new);

    public abe(akq<? extends jz<?>> $$0, List<kd.a> $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    public zi<abe> a() {
        return abi.b;
    }

    @Override
    public void a(abc $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{abe.class, "registry;entries", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{abe.class, "registry;entries", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{abe.class, "registry;entries", "b", "c"}, this, $$0);
    }

    public akq<? extends jz<?>> b() {
        return this.b;
    }

    public List<kd.a> e() {
        return this.c;
    }
}

