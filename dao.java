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

public final class dao
extends Record
implements das {
    private final daj d;
    private final daj e;
    private final jm<brm> f;
    public static final MapCodec<dao> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)daj.b.fieldOf("min_damage").forGetter(dao::b), (App)daj.b.fieldOf("max_damage").forGetter(dao::c), (App)brm.b.fieldOf("damage_type").forGetter(dao::d)).apply((Applicative)$$0, dao::new));

    public dao(daj $$0, daj $$1, jm<brm> $$2) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
    }

    @Override
    public void a(aqu $$0, int $$1, dab $$2, bsr $$3, exc $$4) {
        float $$5 = ayo.b($$3.dR(), this.d.a($$1), this.e.a($$1));
        $$3.a(new brk(this.f, $$2.c()), $$5);
    }

    public MapCodec<dao> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dao.class, "minDamage;maxDamage;damageType", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dao.class, "minDamage;maxDamage;damageType", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dao.class, "minDamage;maxDamage;damageType", "d", "e", "f"}, this, $$0);
    }

    public daj b() {
        return this.d;
    }

    public daj c() {
        return this.e;
    }

    public jm<brm> d() {
        return this.f;
    }
}

