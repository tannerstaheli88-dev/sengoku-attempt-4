/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.serialization.MapCodec
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.MapCodec;
import java.util.Set;

public class euy
implements evc {
    private static final euy b = new euy();
    public static final MapCodec<euy> a = MapCodec.unit((Object)b);

    private euy() {
    }

    @Override
    public evd b() {
        return eve.l;
    }

    @Override
    public Set<euk<?>> a() {
        return ImmutableSet.of(eun.j);
    }

    public boolean a(err $$0) {
        Float $$1 = $$0.c(eun.j);
        if ($$1 != null) {
            ayw $$2 = $$0.b();
            float $$3 = 1.0f / $$1.floatValue();
            return $$2.i() <= $$3;
        }
        return true;
    }

    public static evc.a c() {
        return () -> b;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }
}

