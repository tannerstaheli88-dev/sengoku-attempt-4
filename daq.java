/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class daq
extends Record
implements das {
    private final daj d;
    public static final MapCodec<daq> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)daj.b.fieldOf("amount").forGetter($$0 -> $$0.d)).apply((Applicative)$$02, daq::new));

    public daq(daj $$0) {
        this.d = $$0;
    }

    @Override
    public void a(aqu $$0, int $$1, dab $$2, bsr $$3, exc $$4) {
        aqv $$5;
        btn btn2 = $$2.c();
        aqv $$6 = btn2 instanceof aqv ? ($$5 = (aqv)btn2) : null;
        $$2.a().a((int)this.d.a($$1), $$0, $$6, $$2.d());
    }

    public MapCodec<daq> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{daq.class, "amount", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{daq.class, "amount", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{daq.class, "amount", "d"}, this, $$0);
    }

    public daj b() {
        return this.d;
    }
}

