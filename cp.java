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

public final class cp
extends Record
implements dw<cxm> {
    private final Optional<bd<cxl, co.a>> c;
    private final dh.d d;
    public static final Codec<cp> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bd.a(co.a.a).optionalFieldOf("explosions").forGetter(cp::b), (App)dh.d.d.optionalFieldOf("flight_duration", (Object)dh.d.c).forGetter(cp::c)).apply((Applicative)$$0, cp::new));

    public cp(Optional<bd<cxl, co.a>> $$0, dh.d $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    @Override
    public kp<cxm> a() {
        return kq.V;
    }

    @Override
    public boolean a(cuq $$0, cxm $$1) {
        if (this.c.isPresent() && !this.c.get().a($$1.b())) {
            return false;
        }
        return this.d.d($$1.a());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cp.class, "explosions;flightDuration", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cp.class, "explosions;flightDuration", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cp.class, "explosions;flightDuration", "c", "d"}, this, $$0);
    }

    public Optional<bd<cxl, co.a>> b() {
        return this.c;
    }

    public dh.d c() {
        return this.d;
    }
}

