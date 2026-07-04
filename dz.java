/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  it.unimi.dsi.fastutil.ints.IntList
 */
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.ints.IntList;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;

public final class dz
extends Record {
    private final Map<crr, cs> b;
    public static final Codec<dz> a = Codec.unboundedMap(crs.a, cs.a).xmap(dz::new, dz::a);

    public dz(Map<crr, cs> $$0) {
        this.b = $$0;
    }

    public boolean a(bsr $$0) {
        for (Map.Entry<crr, cs> $$1 : this.b.entrySet()) {
            if (dz.a($$0, $$1.getValue(), $$1.getKey().a())) continue;
            return false;
        }
        return true;
    }

    private static boolean a(bsr $$0, cs $$1, IntList $$2) {
        for (int $$3 = 0; $$3 < $$2.size(); ++$$3) {
            int $$4 = $$2.getInt($$3);
            bug $$5 = $$0.a_($$4);
            if (!$$1.a($$5.a())) continue;
            return true;
        }
        return false;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dz.class, "slots", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dz.class, "slots", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dz.class, "slots", "b"}, this, $$0);
    }

    public Map<crr, cs> a() {
        return this.b;
    }
}

