/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;

public final class adm
extends Record
implements zg<abu> {
    private final eqr b;
    private final byte c;
    private final boolean d;
    private final Optional<List<eqn>> e;
    private final Optional<eqt.b> f;
    public static final yx<wk, adm> a = yx.a(eqr.b, adm::b, yv.c, adm::e, yv.b, adm::f, eqn.a.a(yv.a()).a(yv::a), adm::g, eqt.b.a, adm::h, adm::new);

    public adm(eqr $$0, byte $$1, boolean $$2, @Nullable Collection<eqn> $$3, @Nullable eqt.b $$4) {
        this($$0, $$1, $$2, $$3 != null ? Optional.of(List.copyOf($$3)) : Optional.empty(), Optional.ofNullable($$4));
    }

    public adm(eqr $$0, byte $$1, boolean $$2, Optional<List<eqn>> $$3, Optional<eqt.b> $$4) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
    }

    @Override
    public zi<adm> a() {
        return agg.P;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public void a(eqt $$0) {
        this.e.ifPresent($$0::a);
        this.f.ifPresent($$1 -> $$1.a($$0));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{adm.class, "mapId;scale;locked;decorations;colorPatch", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{adm.class, "mapId;scale;locked;decorations;colorPatch", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{adm.class, "mapId;scale;locked;decorations;colorPatch", "b", "c", "d", "e", "f"}, this, $$0);
    }

    public eqr b() {
        return this.b;
    }

    public byte e() {
        return this.c;
    }

    public boolean f() {
        return this.d;
    }

    public Optional<List<eqn>> g() {
        return this.e;
    }

    public Optional<eqt.b> h() {
        return this.f;
    }
}

