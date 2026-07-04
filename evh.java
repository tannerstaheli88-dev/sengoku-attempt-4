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

public record evh(evy b) implements evc
{
    private final evy b;
    public static final MapCodec<evh> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)evz.a.fieldOf("chance").forGetter(evh::c)).apply((Applicative)$$0, evh::new));

    @Override
    public evd b() {
        return eve.d;
    }

    public boolean a(err $$0) {
        float $$1 = this.b.b($$0);
        return $$0.b().i() < $$1;
    }

    public static evc.a a(float $$0) {
        return () -> new evh(evv.a($$0));
    }

    public static evc.a a(evy $$0) {
        return () -> new evh($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{evh.class, "chance", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{evh.class, "chance", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{evh.class, "chance", "b"}, this, $$0);
    }

    public evy c() {
        return this.b;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }
}

