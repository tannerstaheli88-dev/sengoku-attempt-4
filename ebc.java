/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Function;

public final class ebc<WC extends eax>
extends Record {
    private final ebe<WC> d;
    private final WC e;
    public static final Codec<ebc<?>> a = lt.N.r().dispatch($$0 -> $$0.d, ebe::c);
    public static final Codec<jm<ebc<?>>> b = akn.a(lu.aH, a);
    public static final Codec<jq<ebc<?>>> c = kb.a(lu.aH, a);

    public ebc(ebe<WC> $$0, WC $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    public boolean a(ayw $$0) {
        return this.d.a(this.e, $$0);
    }

    public boolean a(eaz $$0, duy $$1, Function<jd, jm<ddw>> $$2, ayw $$3, dyk $$4, dcd $$5, dux $$6) {
        if (ab.a($$1.f())) {
            return false;
        }
        return this.d.a($$0, this.e, $$1, $$2, $$3, $$4, $$5, $$6);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ebc.class, "worldCarver;config", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ebc.class, "worldCarver;config", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ebc.class, "worldCarver;config", "d", "e"}, this, $$0);
    }

    public ebe<WC> a() {
        return this.d;
    }

    public WC b() {
        return this.e;
    }
}

