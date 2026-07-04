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
import java.util.UUID;

public final class zt
extends Record
implements zg<zm> {
    private final UUID c;
    private final String d;
    private final String e;
    private final boolean f;
    private final Optional<wz> g;
    public static final int a = 40;
    public static final yx<ByteBuf, zt> b = yx.a(kg.g, zt::b, yv.l, zt::e, yv.b(40), zt::f, yv.b, zt::g, xb.f.a(yv::a), zt::h, zt::new);

    public zt(UUID $$0, String $$1, String $$2, boolean $$3, Optional<wz> $$4) {
        if ($$2.length() > 40) {
            throw new IllegalArgumentException("Hash is too long (max 40, was " + $$2.length() + ")");
        }
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
        this.g = $$4;
    }

    @Override
    public zi<zt> a() {
        return zy.g;
    }

    @Override
    public void a(zm $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{zt.class, "id;url;hash;required;prompt", "c", "d", "e", "f", "g"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{zt.class, "id;url;hash;required;prompt", "c", "d", "e", "f", "g"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{zt.class, "id;url;hash;required;prompt", "c", "d", "e", "f", "g"}, this, $$0);
    }

    public UUID b() {
        return this.c;
    }

    public String e() {
        return this.d;
    }

    public String f() {
        return this.e;
    }

    public boolean g() {
        return this.f;
    }

    public Optional<wz> h() {
        return this.g;
    }
}

