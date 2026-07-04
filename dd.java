/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import javax.annotation.Nullable;

public final class dd
extends Record
implements bw {
    private final dh.d c;
    private final Optional<bv> d;
    public static final MapCodec<dd> b = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dh.d.d.optionalFieldOf("blocks_set_on_fire", (Object)dh.d.c).forGetter(dd::b), (App)bv.a.optionalFieldOf("entity_struck").forGetter(dd::c)).apply((Applicative)$$0, dd::new));

    public dd(dh.d $$0, Optional<bv> $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    public static dd a(dh.d $$0) {
        return new dd($$0, Optional.empty());
    }

    public MapCodec<dd> a() {
        return bx.a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean a(bsr $$0, aqu $$1, @Nullable exc $$22) {
        void $$4;
        if (!($$0 instanceof btm)) {
            return false;
        }
        btm $$3 = (btm)$$0;
        return this.c.d($$4.s()) && (this.d.isEmpty() || $$4.t().anyMatch($$2 -> this.d.get().a($$1, $$22, (bsr)$$2)));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dd.class, "blocksSetOnFire;entityStruck", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dd.class, "blocksSetOnFire;entityStruck", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dd.class, "blocksSetOnFire;entityStruck", "c", "d"}, this, $$0);
    }

    public dh.d b() {
        return this.c;
    }

    public Optional<bv> c() {
        return this.d;
    }
}

