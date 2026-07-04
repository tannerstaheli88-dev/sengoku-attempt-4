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

public final class dbb
extends Record
implements das {
    private final daj d;
    private final daj e;
    private final kh f;
    private final Optional<eaf> g;
    private final egj h;
    private final Optional<jm<dxz>> i;
    public static final MapCodec<dbb> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)daj.b.fieldOf("radius").forGetter(dbb::b), (App)daj.b.fieldOf("height").forGetter(dbb::c), (App)kh.f.optionalFieldOf("offset", (Object)kh.g).forGetter(dbb::d), (App)eaf.b.optionalFieldOf("predicate").forGetter(dbb::e), (App)egj.a.fieldOf("block_state").forGetter(dbb::f), (App)dxz.aj.optionalFieldOf("trigger_game_event").forGetter(dbb::g)).apply((Applicative)$$0, dbb::new));

    public dbb(daj $$0, daj $$1, kh $$2, Optional<eaf> $$3, egj $$4, Optional<jm<dxz>> $$5) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
        this.h = $$4;
        this.i = $$5;
    }

    @Override
    public void a(aqu $$0, int $$1, dab $$22, bsr $$32, exc $$4) {
        jd $$5 = jd.a($$4).a(this.f);
        ayw $$6 = $$32.dR();
        int $$7 = (int)this.d.a($$1);
        int $$8 = (int)this.e.a($$1);
        for (jd $$9 : jd.c($$5.b(-$$7, 0, -$$7), $$5.b($$7, Math.min($$8 - 1, 0), $$7))) {
            if (!($$9.c($$4.a(), (double)$$9.v() + 0.5, $$4.c()) < (double)ayo.h($$7)) || !this.g.map($$2 -> $$2.test($$0, $$9)).orElse(true).booleanValue() || !$$0.b($$9, this.h.a($$6, $$9))) continue;
            this.i.ifPresent($$3 -> $$0.a($$32, (jm<dxz>)$$3, $$9));
        }
    }

    public MapCodec<dbb> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dbb.class, "radius;height;offset;predicate;blockState;triggerGameEvent", "d", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dbb.class, "radius;height;offset;predicate;blockState;triggerGameEvent", "d", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dbb.class, "radius;height;offset;predicate;blockState;triggerGameEvent", "d", "e", "f", "g", "h", "i"}, this, $$0);
    }

    public daj b() {
        return this.d;
    }

    public daj c() {
        return this.e;
    }

    public kh d() {
        return this.f;
    }

    public Optional<eaf> e() {
        return this.g;
    }

    public egj f() {
        return this.h;
    }

    public Optional<jm<dxz>> g() {
        return this.i;
    }
}

