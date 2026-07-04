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
import java.util.Optional;

public final class cuv
extends Record {
    private final jm<avo> e;
    private final wz f;
    private final float g;
    private final int h;
    public static final Codec<cuv> a = RecordCodecBuilder.create($$0 -> $$0.group((App)avo.b.fieldOf("sound_event").forGetter(cuv::b), (App)xb.a.fieldOf("description").forGetter(cuv::c), (App)axw.m.fieldOf("length_in_seconds").forGetter(cuv::d), (App)axw.a(0, 15).fieldOf("comparator_output").forGetter(cuv::e)).apply((Applicative)$$0, cuv::new));
    public static final yx<wk, cuv> b = yx.a(avo.d, cuv::b, xb.b, cuv::c, yv.i, cuv::d, yv.g, cuv::e, cuv::new);
    public static final Codec<jm<cuv>> c = ako.a(lu.L);
    public static final yx<wk, jm<cuv>> d = yv.a(lu.L, b);
    private static final int i = 20;

    public cuv(jm<avo> $$0, wz $$1, float $$2, int $$3) {
        this.e = $$0;
        this.f = $$1;
        this.g = $$2;
        this.h = $$3;
    }

    public int a() {
        return ayo.f(this.g * 20.0f);
    }

    public boolean a(long $$0) {
        return $$0 >= (long)(this.a() + 20);
    }

    public static Optional<jm<cuv>> a(jo.a $$0, cuq $$1) {
        cuu $$2 = $$1.a(kq.R);
        if ($$2 != null) {
            return $$2.a().a($$0);
        }
        return Optional.empty();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cuv.class, "soundEvent;description;lengthInSeconds;comparatorOutput", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cuv.class, "soundEvent;description;lengthInSeconds;comparatorOutput", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cuv.class, "soundEvent;description;lengthInSeconds;comparatorOutput", "e", "f", "g", "h"}, this, $$0);
    }

    public jm<avo> b() {
        return this.e;
    }

    public wz c() {
        return this.f;
    }

    public float d() {
        return this.g;
    }

    public int e() {
        return this.h;
    }
}

