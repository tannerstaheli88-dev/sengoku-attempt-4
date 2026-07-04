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

public final class dsg
extends Record {
    private final int c;
    private final float d;
    private final float e;
    private final float f;
    private final float g;
    private final int h;
    private final bpb<ddo> i;
    private final bpb<akq<erw>> j;
    private final akq<erw> k;
    public static final dsg a = new dsg(4, 6.0f, 2.0f, 2.0f, 1.0f, 40, bpb.b(), bpb.a().a(ern.aY).a(ern.aX).a(), ern.bb);
    public static final Codec<dsg> b = RecordCodecBuilder.create($$0 -> $$0.group((App)Codec.intRange((int)1, (int)128).lenientOptionalFieldOf("spawn_range", (Object)dsg.a.c).forGetter(dsg::b), (App)Codec.floatRange((float)0.0f, (float)Float.MAX_VALUE).lenientOptionalFieldOf("total_mobs", (Object)Float.valueOf(dsg.a.d)).forGetter(dsg::c), (App)Codec.floatRange((float)0.0f, (float)Float.MAX_VALUE).lenientOptionalFieldOf("simultaneous_mobs", (Object)Float.valueOf(dsg.a.e)).forGetter(dsg::d), (App)Codec.floatRange((float)0.0f, (float)Float.MAX_VALUE).lenientOptionalFieldOf("total_mobs_added_per_player", (Object)Float.valueOf(dsg.a.f)).forGetter(dsg::e), (App)Codec.floatRange((float)0.0f, (float)Float.MAX_VALUE).lenientOptionalFieldOf("simultaneous_mobs_added_per_player", (Object)Float.valueOf(dsg.a.g)).forGetter(dsg::f), (App)Codec.intRange((int)0, (int)Integer.MAX_VALUE).lenientOptionalFieldOf("ticks_between_spawn", (Object)dsg.a.h).forGetter(dsg::g), (App)ddo.c.lenientOptionalFieldOf("spawn_potentials", bpb.b()).forGetter(dsg::h), (App)bpb.a(akq.a(lu.bc)).lenientOptionalFieldOf("loot_tables_to_eject", dsg.a.j).forGetter(dsg::i), (App)akq.a(lu.bc).lenientOptionalFieldOf("items_to_drop_when_ominous", dsg.a.k).forGetter(dsg::j)).apply((Applicative)$$0, dsg::new));

    public dsg(int $$0, float $$1, float $$2, float $$3, float $$4, int $$5, bpb<ddo> $$6, bpb<akq<erw>> $$7, akq<erw> $$8) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
        this.g = $$4;
        this.h = $$5;
        this.i = $$6;
        this.j = $$7;
        this.k = $$8;
    }

    public int a(int $$0) {
        return (int)Math.floor(this.d + this.f * (float)$$0);
    }

    public int b(int $$0) {
        return (int)Math.floor(this.e + this.g * (float)$$0);
    }

    public long a() {
        return 160L;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dsg.class, "spawnRange;totalMobs;simultaneousMobs;totalMobsAddedPerPlayer;simultaneousMobsAddedPerPlayer;ticksBetweenSpawn;spawnPotentialsDefinition;lootTablesToEject;itemsToDropWhenOminous", "c", "d", "e", "f", "g", "h", "i", "j", "k"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dsg.class, "spawnRange;totalMobs;simultaneousMobs;totalMobsAddedPerPlayer;simultaneousMobsAddedPerPlayer;ticksBetweenSpawn;spawnPotentialsDefinition;lootTablesToEject;itemsToDropWhenOminous", "c", "d", "e", "f", "g", "h", "i", "j", "k"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dsg.class, "spawnRange;totalMobs;simultaneousMobs;totalMobsAddedPerPlayer;simultaneousMobsAddedPerPlayer;ticksBetweenSpawn;spawnPotentialsDefinition;lootTablesToEject;itemsToDropWhenOminous", "c", "d", "e", "f", "g", "h", "i", "j", "k"}, this, $$0);
    }

    public int b() {
        return this.c;
    }

    public float c() {
        return this.d;
    }

    public float d() {
        return this.e;
    }

    public float e() {
        return this.f;
    }

    public float f() {
        return this.g;
    }

    public int g() {
        return this.h;
    }

    public bpb<ddo> h() {
        return this.i;
    }

    public bpb<akq<erw>> i() {
        return this.j;
    }

    public akq<erw> j() {
        return this.k;
    }
}

