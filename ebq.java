/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.stream.Stream;

public final class ebq<FC extends eei, F extends ece<FC>>
extends Record {
    private final F d;
    private final FC e;
    public static final Codec<ebq<?, ?>> a = lt.O.r().dispatch($$0 -> $$0.d, ece::a);
    public static final Codec<jm<ebq<?, ?>>> b = akn.a(lu.aI, a);
    public static final Codec<jq<ebq<?, ?>>> c = kb.a(lu.aI, a);

    public ebq(F $$0, FC $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    public boolean a(dds $$0, duz $$1, ayw $$2, jd $$3) {
        return ((ece)this.d).a(this.e, $$0, $$1, $$2, $$3);
    }

    public Stream<ebq<?, ?>> a() {
        return Stream.concat(Stream.of(this), this.e.e());
    }

    @Override
    public String toString() {
        return "Configured: " + String.valueOf(this.d) + ": " + String.valueOf(this.e);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ebq.class, "feature;config", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ebq.class, "feature;config", "d", "e"}, this, $$0);
    }

    public F b() {
        return this.d;
    }

    public FC c() {
        return this.e;
    }
}

