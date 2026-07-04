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

public final class dan
extends Record
implements das {
    private final jq<brx> d;
    private final daj e;
    private final daj f;
    private final daj g;
    private final daj h;
    public static final MapCodec<dan> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)kb.a(lu.W).fieldOf("to_apply").forGetter(dan::b), (App)daj.b.fieldOf("min_duration").forGetter(dan::c), (App)daj.b.fieldOf("max_duration").forGetter(dan::d), (App)daj.b.fieldOf("min_amplifier").forGetter(dan::e), (App)daj.b.fieldOf("max_amplifier").forGetter(dan::f)).apply((Applicative)$$0, dan::new));

    public dan(jq<brx> $$0, daj $$1, daj $$2, daj $$3, daj $$4) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
        this.h = $$4;
    }

    @Override
    public void a(aqu $$0, int $$1, dab $$2, bsr $$3, exc $$4) {
        btn $$5;
        ayw $$6;
        Optional<jm<brx>> $$7;
        if ($$3 instanceof btn && ($$7 = this.d.a($$6 = ($$5 = (btn)$$3).dR())).isPresent()) {
            int $$8 = Math.round(ayo.b($$6, this.e.a($$1), this.f.a($$1)) * 20.0f);
            int $$9 = Math.max(0, Math.round(ayo.b($$6, this.g.a($$1), this.h.a($$1))));
            $$5.b(new brz($$7.get(), $$8, $$9));
        }
    }

    public MapCodec<dan> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dan.class, "toApply;minDuration;maxDuration;minAmplifier;maxAmplifier", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dan.class, "toApply;minDuration;maxDuration;minAmplifier;maxAmplifier", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dan.class, "toApply;minDuration;maxDuration;minAmplifier;maxAmplifier", "d", "e", "f", "g", "h"}, this, $$0);
    }

    public jq<brx> b() {
        return this.d;
    }

    public daj c() {
        return this.e;
    }

    public daj d() {
        return this.f;
    }

    public daj e() {
        return this.g;
    }

    public daj f() {
        return this.h;
    }
}

