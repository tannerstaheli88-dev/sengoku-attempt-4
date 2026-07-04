/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public record eqn(jm<eqo> b, byte c, byte d, byte e, Optional<wz> f) {
    private final jm<eqo> b;
    private final byte c;
    private final byte d;
    private final byte e;
    private final Optional<wz> f;
    public static final yx<wk, eqn> a = yx.a(eqo.c, eqn::c, yv.c, eqn::d, yv.c, eqn::e, yv.c, eqn::f, xb.c, eqn::g, eqn::new);

    public eqn {
        $$3 = (byte)($$3 & 0xF);
    }

    public akr a() {
        return this.b.a().b();
    }

    public boolean b() {
        return this.b.a().c();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{eqn.class, "type;x;y;rot;name", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{eqn.class, "type;x;y;rot;name", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{eqn.class, "type;x;y;rot;name", "b", "c", "d", "e", "f"}, this, $$0);
    }

    public jm<eqo> c() {
        return this.b;
    }

    public byte d() {
        return this.c;
    }

    public byte e() {
        return this.d;
    }

    public byte f() {
        return this.e;
    }

    public Optional<wz> g() {
        return this.f;
    }
}

