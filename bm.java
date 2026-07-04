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

public final class bm
extends Record {
    private final dh.c b;
    private final dh.c c;
    private final dh.c d;
    private final dh.c e;
    private final dh.c f;
    public static final Codec<bm> a = RecordCodecBuilder.create($$0 -> $$0.group((App)dh.c.d.optionalFieldOf("x", (Object)dh.c.c).forGetter(bm::a), (App)dh.c.d.optionalFieldOf("y", (Object)dh.c.c).forGetter(bm::b), (App)dh.c.d.optionalFieldOf("z", (Object)dh.c.c).forGetter(bm::c), (App)dh.c.d.optionalFieldOf("horizontal", (Object)dh.c.c).forGetter(bm::d), (App)dh.c.d.optionalFieldOf("absolute", (Object)dh.c.c).forGetter(bm::e)).apply((Applicative)$$0, bm::new));

    public bm(dh.c $$0, dh.c $$1, dh.c $$2, dh.c $$3, dh.c $$4) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
    }

    public static bm a(dh.c $$0) {
        return new bm(dh.c.c, dh.c.c, dh.c.c, $$0, dh.c.c);
    }

    public static bm b(dh.c $$0) {
        return new bm(dh.c.c, $$0, dh.c.c, dh.c.c, dh.c.c);
    }

    public static bm c(dh.c $$0) {
        return new bm(dh.c.c, dh.c.c, dh.c.c, dh.c.c, $$0);
    }

    public boolean a(double $$0, double $$1, double $$2, double $$3, double $$4, double $$5) {
        float $$6 = (float)($$0 - $$3);
        float $$7 = (float)($$1 - $$4);
        float $$8 = (float)($$2 - $$5);
        if (!(this.b.d(ayo.e($$6)) && this.c.d(ayo.e($$7)) && this.d.d(ayo.e($$8)))) {
            return false;
        }
        if (!this.e.e($$6 * $$6 + $$8 * $$8)) {
            return false;
        }
        return this.f.e($$6 * $$6 + $$7 * $$7 + $$8 * $$8);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bm.class, "x;y;z;horizontal;absolute", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bm.class, "x;y;z;horizontal;absolute", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bm.class, "x;y;z;horizontal;absolute", "b", "c", "d", "e", "f"}, this, $$0);
    }

    public dh.c a() {
        return this.b;
    }

    public dh.c b() {
        return this.c;
    }

    public dh.c c() {
        return this.d;
    }

    public dh.c d() {
        return this.e;
    }

    public dh.c e() {
        return this.f;
    }
}

