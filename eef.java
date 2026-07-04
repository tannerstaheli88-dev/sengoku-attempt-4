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

public final class eef
extends Record
implements eei {
    private final egr b;
    private final eaf c;
    private final bpw d;
    private final int e;
    public static final Codec<eef> a = RecordCodecBuilder.create($$0 -> $$0.group((App)egr.a.fieldOf("state_provider").forGetter(eef::a), (App)eaf.b.fieldOf("target").forGetter(eef::b), (App)bpw.b(0, 8).fieldOf("radius").forGetter(eef::c), (App)Codec.intRange((int)0, (int)4).fieldOf("half_height").forGetter(eef::d)).apply((Applicative)$$0, eef::new));

    public eef(egr $$0, eaf $$1, bpw $$2, int $$3) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{eef.class, "stateProvider;target;radius;halfHeight", "b", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{eef.class, "stateProvider;target;radius;halfHeight", "b", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{eef.class, "stateProvider;target;radius;halfHeight", "b", "c", "d", "e"}, this, $$0);
    }

    public egr a() {
        return this.b;
    }

    public eaf b() {
        return this.c;
    }

    public bpw c() {
        return this.d;
    }

    public int d() {
        return this.e;
    }
}

