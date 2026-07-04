/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  io.netty.buffer.ByteBuf
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import javax.annotation.Nullable;

public final class cxd
extends Record {
    private final Map<String, String> d;
    public static final cxd a = new cxd(Map.of());
    public static final Codec<cxd> b = Codec.unboundedMap((Codec)Codec.STRING, (Codec)Codec.STRING).xmap(cxd::new, cxd::b);
    private static final yx<ByteBuf, Map<String, String>> e = yv.a(Object2ObjectOpenHashMap::new, yv.l, yv.l);
    public static final yx<ByteBuf, cxd> c = e.a(cxd::new, cxd::b);

    public cxd(Map<String, String> $$0) {
        this.d = $$0;
    }

    public <T extends Comparable<T>> cxd a(duf<T> $$0, T $$1) {
        return new cxd(ad.a(this.d, $$0.f(), $$0.a($$1)));
    }

    public <T extends Comparable<T>> cxd a(duf<T> $$0, dtc $$1) {
        return this.a($$0, $$1.c($$0));
    }

    @Nullable
    public <T extends Comparable<T>> T a(duf<T> $$0) {
        String $$1 = this.d.get($$0.f());
        if ($$1 == null) {
            return null;
        }
        return (T)((Comparable)$$0.b($$1).orElse(null));
    }

    public dtc a(dtc $$0) {
        dtd<dfy, dtc> $$1 = $$0.b().l();
        for (Map.Entry<String, String> $$2 : this.d.entrySet()) {
            duf<?> $$3 = $$1.a($$2.getKey());
            if ($$3 == null) continue;
            $$0 = cxd.a($$0, $$3, $$2.getValue());
        }
        return $$0;
    }

    private static <T extends Comparable<T>> dtc a(dtc $$0, duf<T> $$1, String $$22) {
        return $$1.b($$22).map($$2 -> (dtc)$$0.a($$1, $$2)).orElse($$0);
    }

    public boolean a() {
        return this.d.isEmpty();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxd.class, "properties", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxd.class, "properties", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxd.class, "properties", "d"}, this, $$0);
    }

    public Map<String, String> b() {
        return this.d;
    }
}

