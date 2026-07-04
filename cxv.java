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

public final class cxv
extends Record {
    private final akq<erw> b;
    private final long c;
    public static final Codec<cxv> a = RecordCodecBuilder.create($$0 -> $$0.group((App)akq.a(lu.bc).fieldOf("loot_table").forGetter(cxv::a), (App)Codec.LONG.optionalFieldOf("seed", (Object)0L).forGetter(cxv::b)).apply((Applicative)$$0, cxv::new));

    public cxv(akq<erw> $$0, long $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxv.class, "lootTable;seed", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxv.class, "lootTable;seed", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxv.class, "lootTable;seed", "b", "c"}, this, $$0);
    }

    public akq<erw> a() {
        return this.b;
    }

    public long b() {
        return this.c;
    }
}

