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

public final class dba
extends Record
implements das {
    private final kh d;
    private final Optional<eaf> e;
    private final egj f;
    private final Optional<jm<dxz>> g;
    public static final MapCodec<dba> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)kh.f.optionalFieldOf("offset", (Object)kh.g).forGetter(dba::b), (App)eaf.b.optionalFieldOf("predicate").forGetter(dba::c), (App)egj.a.fieldOf("block_state").forGetter(dba::d), (App)dxz.aj.optionalFieldOf("trigger_game_event").forGetter(dba::e)).apply((Applicative)$$0, dba::new));

    public dba(kh $$0, Optional<eaf> $$1, egj $$2, Optional<jm<dxz>> $$3) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
    }

    @Override
    public void a(aqu $$0, int $$1, dab $$22, bsr $$32, exc $$4) {
        jd $$5 = jd.a($$4).a(this.d);
        if (this.e.map($$2 -> $$2.test($$0, $$5)).orElse(true).booleanValue() && $$0.b($$5, this.f.a($$32.dR(), $$5))) {
            this.g.ifPresent($$3 -> $$0.a($$32, (jm<dxz>)$$3, $$5));
        }
    }

    public MapCodec<dba> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dba.class, "offset;predicate;blockState;triggerGameEvent", "d", "e", "f", "g"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dba.class, "offset;predicate;blockState;triggerGameEvent", "d", "e", "f", "g"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dba.class, "offset;predicate;blockState;triggerGameEvent", "d", "e", "f", "g"}, this, $$0);
    }

    public kh b() {
        return this.d;
    }

    public Optional<eaf> c() {
        return this.e;
    }

    public egj d() {
        return this.f;
    }

    public Optional<jm<dxz>> e() {
        return this.g;
    }
}

