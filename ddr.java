/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class ddr
extends Record {
    private final dck d;
    private final cpl e;
    public static final String a = "enabled_features";
    public static final Codec<ddr> b = RecordCodecBuilder.create($$0 -> $$0.group((App)dck.b.lenientOptionalFieldOf("DataPacks", (Object)dck.a).forGetter(ddr::a), (App)cpn.e.lenientOptionalFieldOf(a, (Object)cpn.g).forGetter(ddr::b)).apply((Applicative)$$0, ddr::new));
    public static final ddr c = new ddr(dck.a, cpn.g);

    public ddr(dck $$0, cpl $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    public ddr a(cpl $$0) {
        return new ddr(this.d, this.e.c($$0));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ddr.class, "dataPacks;enabledFeatures", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ddr.class, "dataPacks;enabledFeatures", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ddr.class, "dataPacks;enabledFeatures", "d", "e"}, this, $$0);
    }

    public dck a() {
        return this.d;
    }

    public cpl b() {
        return this.e;
    }
}

