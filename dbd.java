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
import java.util.Optional;

public final class dbd
extends Record
implements das {
    private final cxd d;
    private final kh e;
    private final Optional<jm<dxz>> f;
    public static final MapCodec<dbd> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)cxd.b.fieldOf("properties").forGetter(dbd::b), (App)kh.f.optionalFieldOf("offset", (Object)kh.g).forGetter(dbd::c), (App)dxz.aj.optionalFieldOf("trigger_game_event").forGetter(dbd::d)).apply((Applicative)$$0, dbd::new));

    public dbd(cxd $$0) {
        this($$0, kh.g, Optional.of(dxz.c));
    }

    public dbd(cxd $$0, kh $$1, Optional<jm<dxz>> $$2) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
    }

    @Override
    public void a(aqu $$0, int $$1, dab $$2, bsr $$32, exc $$4) {
        dtc $$7;
        jd $$5 = jd.a($$4).a(this.e);
        dtc $$6 = $$32.dO().a_($$5);
        if (!$$6.equals($$7 = this.d.a($$6)) && $$32.dO().a($$5, $$7, 3)) {
            this.f.ifPresent($$3 -> $$0.a($$32, (jm<dxz>)$$3, $$5));
        }
    }

    public MapCodec<dbd> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dbd.class, "properties;offset;triggerGameEvent", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dbd.class, "properties;offset;triggerGameEvent", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dbd.class, "properties;offset;triggerGameEvent", "d", "e", "f"}, this, $$0);
    }

    public cxd b() {
        return this.d;
    }

    public kh c() {
        return this.e;
    }

    public Optional<jm<dxz>> d() {
        return this.f;
    }
}

