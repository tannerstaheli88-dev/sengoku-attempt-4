/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import javax.annotation.Nullable;

public final class dav
extends Record
implements das {
    private final boolean d;
    private final Optional<jm<brm>> e;
    private final Optional<daj> f;
    private final Optional<jq<dfy>> g;
    private final exc h;
    private final daj i;
    private final boolean j;
    private final dcw.a k;
    private final lk l;
    private final lk m;
    private final jm<avo> n;
    public static final MapCodec<dav> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.BOOL.optionalFieldOf("attribute_to_user", (Object)false).forGetter(dav::b), (App)brm.b.optionalFieldOf("damage_type").forGetter(dav::c), (App)daj.b.optionalFieldOf("knockback_multiplier").forGetter(dav::d), (App)kb.a(lu.f).optionalFieldOf("immune_blocks").forGetter(dav::e), (App)exc.a.optionalFieldOf("offset", (Object)exc.b).forGetter(dav::f), (App)daj.b.fieldOf("radius").forGetter(dav::g), (App)Codec.BOOL.optionalFieldOf("create_fire", (Object)false).forGetter(dav::h), (App)dcw.a.f.fieldOf("block_interaction").forGetter(dav::i), (App)lm.bf.fieldOf("small_particle").forGetter(dav::j), (App)lm.bf.fieldOf("large_particle").forGetter(dav::k), (App)avo.b.fieldOf("sound").forGetter(dav::l)).apply((Applicative)$$0, dav::new));

    public dav(boolean $$0, Optional<jm<brm>> $$1, Optional<daj> $$2, Optional<jq<dfy>> $$3, exc $$4, daj $$5, boolean $$6, dcw.a $$7, lk $$8, lk $$9, jm<avo> $$10) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
        this.h = $$4;
        this.i = $$5;
        this.j = $$6;
        this.k = $$7;
        this.l = $$8;
        this.m = $$9;
        this.n = $$10;
    }

    @Override
    public void a(aqu $$0, int $$12, dab $$2, bsr $$3, exc $$4) {
        exc $$5 = $$4.e(this.h);
        $$0.a(this.d ? $$3 : null, this.a($$3, $$5), new ddn(this.k != dcw.a.a, this.e.isPresent(), this.f.map($$1 -> Float.valueOf($$1.a($$12))), this.g), $$5.a(), $$5.b(), $$5.c(), Math.max(this.i.a($$12), 0.0f), this.j, this.k, this.l, this.m, this.n);
    }

    @Nullable
    private brk a(bsr $$0, exc $$1) {
        if (this.e.isEmpty()) {
            return null;
        }
        if (this.d) {
            return new brk(this.e.get(), $$0);
        }
        return new brk(this.e.get(), $$1);
    }

    public MapCodec<dav> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dav.class, "attributeToUser;damageType;knockbackMultiplier;immuneBlocks;offset;radius;createFire;blockInteraction;smallParticle;largeParticle;sound", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dav.class, "attributeToUser;damageType;knockbackMultiplier;immuneBlocks;offset;radius;createFire;blockInteraction;smallParticle;largeParticle;sound", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dav.class, "attributeToUser;damageType;knockbackMultiplier;immuneBlocks;offset;radius;createFire;blockInteraction;smallParticle;largeParticle;sound", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n"}, this, $$0);
    }

    public boolean b() {
        return this.d;
    }

    public Optional<jm<brm>> c() {
        return this.e;
    }

    public Optional<daj> d() {
        return this.f;
    }

    public Optional<jq<dfy>> e() {
        return this.g;
    }

    public exc f() {
        return this.h;
    }

    public daj g() {
        return this.i;
    }

    public boolean h() {
        return this.j;
    }

    public dcw.a i() {
        return this.k;
    }

    public lk j() {
        return this.l;
    }

    public lk k() {
        return this.m;
    }

    public jm<avo> l() {
        return this.n;
    }
}

