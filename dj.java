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

public final class dj
extends Record {
    private final dh.c b;
    private final dh.c c;
    private final dh.c d;
    private final dh.c e;
    private final dh.c f;
    private final dh.c g;
    private final dh.c h;
    public static final Codec<dj> a = RecordCodecBuilder.create($$0 -> $$0.group((App)dh.c.d.optionalFieldOf("x", (Object)dh.c.c).forGetter(dj::a), (App)dh.c.d.optionalFieldOf("y", (Object)dh.c.c).forGetter(dj::b), (App)dh.c.d.optionalFieldOf("z", (Object)dh.c.c).forGetter(dj::c), (App)dh.c.d.optionalFieldOf("speed", (Object)dh.c.c).forGetter(dj::d), (App)dh.c.d.optionalFieldOf("horizontal_speed", (Object)dh.c.c).forGetter(dj::e), (App)dh.c.d.optionalFieldOf("vertical_speed", (Object)dh.c.c).forGetter(dj::f), (App)dh.c.d.optionalFieldOf("fall_distance", (Object)dh.c.c).forGetter(dj::g)).apply((Applicative)$$0, dj::new));

    public dj(dh.c $$0, dh.c $$1, dh.c $$2, dh.c $$3, dh.c $$4, dh.c $$5, dh.c $$6) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
        this.g = $$5;
        this.h = $$6;
    }

    public static dj a(dh.c $$0) {
        return new dj(dh.c.c, dh.c.c, dh.c.c, $$0, dh.c.c, dh.c.c, dh.c.c);
    }

    public static dj b(dh.c $$0) {
        return new dj(dh.c.c, dh.c.c, dh.c.c, dh.c.c, $$0, dh.c.c, dh.c.c);
    }

    public static dj c(dh.c $$0) {
        return new dj(dh.c.c, dh.c.c, dh.c.c, dh.c.c, dh.c.c, $$0, dh.c.c);
    }

    public static dj d(dh.c $$0) {
        return new dj(dh.c.c, dh.c.c, dh.c.c, dh.c.c, dh.c.c, dh.c.c, $$0);
    }

    public boolean a(double $$0, double $$1, double $$2, double $$3) {
        if (!(this.b.d($$0) && this.c.d($$1) && this.d.d($$2))) {
            return false;
        }
        double $$4 = ayo.f($$0, $$1, $$2);
        if (!this.e.e($$4)) {
            return false;
        }
        double $$5 = ayo.e($$0, $$2);
        if (!this.f.e($$5)) {
            return false;
        }
        double $$6 = Math.abs($$1);
        if (!this.g.d($$6)) {
            return false;
        }
        return this.h.d($$3);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dj.class, "x;y;z;speed;horizontalSpeed;verticalSpeed;fallDistance", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dj.class, "x;y;z;speed;horizontalSpeed;verticalSpeed;fallDistance", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dj.class, "x;y;z;speed;horizontalSpeed;verticalSpeed;fallDistance", "b", "c", "d", "e", "f", "g", "h"}, this, $$0);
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

    public dh.c f() {
        return this.g;
    }

    public dh.c g() {
        return this.h;
    }
}

