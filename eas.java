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

final class eas
extends Record
implements eaf {
    private final kh e;
    public static MapCodec<eas> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)kh.f.optionalFieldOf("offset", (Object)kh.g).forGetter(eas::g)).apply((Applicative)$$0, eas::new));

    eas(kh $$0) {
        this.e = $$0;
    }

    @Override
    public eag<?> a() {
        return eag.m;
    }

    public boolean a(dds $$0, jd $$1) {
        return $$0.a(null, exs.b().a((double)$$1.u(), (double)$$1.v(), (double)$$1.w()));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{eas.class, "offset", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{eas.class, "offset", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{eas.class, "offset", "e"}, this, $$0);
    }

    public kh g() {
        return this.e;
    }

    @Override
    public /* synthetic */ boolean test(Object object, Object object2) {
        return this.a((dds)object, (jd)object2);
    }
}

