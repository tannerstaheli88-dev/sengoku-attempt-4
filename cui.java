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

public final class cui
extends Record {
    private final jm<avo> e;
    private final int f;
    private final float g;
    public static final Codec<cui> a = RecordCodecBuilder.create($$0 -> $$0.group((App)avo.b.fieldOf("sound_event").forGetter(cui::a), (App)axw.l.fieldOf("use_duration").forGetter(cui::b), (App)axw.m.fieldOf("range").forGetter(cui::c)).apply((Applicative)$$0, cui::new));
    public static final yx<wk, cui> b = yx.a(avo.d, cui::a, yv.g, cui::b, yv.i, cui::c, cui::new);
    public static final Codec<jm<cui>> c = akn.a(lu.I, a);
    public static final yx<wk, jm<cui>> d = yv.a(lu.I, b);

    public cui(jm<avo> $$0, int $$1, float $$2) {
        this.e = $$0;
        this.f = $$1;
        this.g = $$2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cui.class, "soundEvent;useDuration;range", "e", "f", "g"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cui.class, "soundEvent;useDuration;range", "e", "f", "g"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cui.class, "soundEvent;useDuration;range", "e", "f", "g"}, this, $$0);
    }

    public jm<avo> a() {
        return this.e;
    }

    public int b() {
        return this.f;
    }

    public float c() {
        return this.g;
    }
}

