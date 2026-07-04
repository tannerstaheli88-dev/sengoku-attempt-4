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

public final class day
extends Record
implements das {
    private final jm<avo> d;
    private final bpu e;
    private final bpu f;
    public static final MapCodec<day> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)avo.b.fieldOf("sound").forGetter(day::b), (App)bpu.a(1.0E-5f, 10.0f).fieldOf("volume").forGetter(day::c), (App)bpu.a(1.0E-5f, 2.0f).fieldOf("pitch").forGetter(day::d)).apply((Applicative)$$0, day::new));

    public day(jm<avo> $$0, bpu $$1, bpu $$2) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
    }

    @Override
    public void a(aqu $$0, int $$1, dab $$2, bsr $$3, exc $$4) {
        ayw $$5 = $$3.dR();
        if (!$$3.aX()) {
            $$0.a(null, $$4.a(), $$4.b(), $$4.c(), this.d, $$3.de(), this.e.a($$5), this.f.a($$5));
        }
    }

    public MapCodec<day> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{day.class, "soundEvent;volume;pitch", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{day.class, "soundEvent;volume;pitch", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{day.class, "soundEvent;volume;pitch", "d", "e", "f"}, this, $$0);
    }

    public jm<avo> b() {
        return this.d;
    }

    public bpu c() {
        return this.e;
    }

    public bpu d() {
        return this.f;
    }
}

