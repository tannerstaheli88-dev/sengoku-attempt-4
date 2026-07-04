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
import java.util.Set;

public record euz(evc b) implements evc
{
    private final evc b;
    public static final MapCodec<euz> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)evc.e.fieldOf("term").forGetter(euz::c)).apply((Applicative)$$0, euz::new));

    @Override
    public evd b() {
        return eve.a;
    }

    public boolean a(err $$0) {
        return !this.b.test($$0);
    }

    @Override
    public Set<euk<?>> a() {
        return this.b.a();
    }

    @Override
    public void a(erx $$0) {
        evc.super.a($$0);
        this.b.a($$0);
    }

    public static evc.a a(evc.a $$0) {
        euz $$1 = new euz($$0.build());
        return () -> $$1;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{euz.class, "term", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{euz.class, "term", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{euz.class, "term", "b"}, this, $$0);
    }

    public evc c() {
        return this.b;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }
}

