/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import javax.annotation.Nullable;

public record agd(jm<dwy> a, akq<dcw> b, long c, dct d, @Nullable dct e, boolean f, boolean g, Optional<jl> h, int i) {
    public agd(wk $$0) {
        this((jm)dwy.i.decode($$0), $$0.a(lu.ba), $$0.readLong(), dct.a($$0.readByte()), dct.b($$0.readByte()), $$0.readBoolean(), $$0.readBoolean(), $$0.b(vw::h), $$0.l());
    }

    public void a(wk $$0) {
        dwy.i.encode($$0, this.a);
        $$0.b(this.b);
        $$0.b(this.c);
        $$0.k(this.d.a());
        $$0.k(dct.a(this.e));
        $$0.a(this.f);
        $$0.a(this.g);
        $$0.a(this.h, vw::a);
        $$0.c(this.i);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{agd.class, "dimensionType;dimension;seed;gameType;previousGameType;isDebug;isFlat;lastDeathLocation;portalCooldown", "a", "b", "c", "d", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{agd.class, "dimensionType;dimension;seed;gameType;previousGameType;isDebug;isFlat;lastDeathLocation;portalCooldown", "a", "b", "c", "d", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{agd.class, "dimensionType;dimension;seed;gameType;previousGameType;isDebug;isFlat;lastDeathLocation;portalCooldown", "a", "b", "c", "d", "e", "f", "g", "h", "i"}, this, $$0);
    }
}

