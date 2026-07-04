/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 */
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record aby(Object2IntMap<avw<?>> b) implements zg<abu>
{
    private static final yx<wk, Object2IntMap<avw<?>>> c = yv.a(Object2IntOpenHashMap::new, avw.a, yv.g);
    public static final yx<wk, aby> a = c.a(aby::new, aby::b);

    @Override
    public zi<aby> a() {
        return agg.f;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aby.class, "stats", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aby.class, "stats", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aby.class, "stats", "b"}, this, $$0);
    }
}

