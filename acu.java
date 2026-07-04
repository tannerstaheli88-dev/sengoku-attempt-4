/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public final class acu
extends Record
implements zg<abu> {
    private final int b;
    private final jm<brm> c;
    private final int d;
    private final int e;
    private final Optional<exc> f;
    public static final yx<wk, acu> a = zg.a(acu::a, acu::new);

    public acu(bsr $$0, brk $$1) {
        this($$0.an(), $$1.l(), $$1.d() != null ? $$1.d().an() : -1, $$1.c() != null ? $$1.c().an() : -1, Optional.ofNullable($$1.j()));
    }

    private acu(wk $$02) {
        this($$02.l(), (jm)brm.c.decode($$02), acu.a($$02), acu.a($$02), $$02.b($$0 -> new exc($$0.readDouble(), $$0.readDouble(), $$0.readDouble())));
    }

    public acu(int $$0, jm<brm> $$1, int $$2, int $$3, Optional<exc> $$4) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
    }

    private static void a(vw $$0, int $$1) {
        $$0.c($$1 + 1);
    }

    private static int a(vw $$0) {
        return $$0.l() - 1;
    }

    @Override
    private void a(wk $$02) {
        $$02.c(this.b);
        brm.c.encode($$02, this.c);
        acu.a((vw)$$02, this.d);
        acu.a((vw)$$02, this.e);
        $$02.a(this.f, ($$0, $$1) -> {
            $$0.a($$1.a());
            $$0.a($$1.b());
            $$0.a($$1.c());
        });
    }

    @Override
    public zi<acu> a() {
        return agg.z;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    public brk a(dcw $$0) {
        if (this.f.isPresent()) {
            return new brk(this.c, this.f.get());
        }
        bsr $$1 = $$0.a(this.d);
        bsr $$2 = $$0.a(this.e);
        return new brk(this.c, $$2, $$1);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{acu.class, "entityId;sourceType;sourceCauseId;sourceDirectId;sourcePosition", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{acu.class, "entityId;sourceType;sourceCauseId;sourceDirectId;sourcePosition", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{acu.class, "entityId;sourceType;sourceCauseId;sourceDirectId;sourcePosition", "b", "c", "d", "e", "f"}, this, $$0);
    }

    public int b() {
        return this.b;
    }

    public jm<brm> e() {
        return this.c;
    }

    public int f() {
        return this.d;
    }

    public int g() {
        return this.e;
    }

    public Optional<exc> h() {
        return this.f;
    }
}

