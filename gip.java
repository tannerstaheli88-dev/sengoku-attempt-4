/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 */
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public class gip
implements gim.a {
    private static final int a = 160;
    private final fgo b;
    private final Int2ObjectMap<a> c = new Int2ObjectOpenHashMap();

    @Override
    public void a() {
        this.c.clear();
    }

    public void a(int $$0, jd $$1, List<aap.a> $$2) {
        this.c.put($$0, (Object)new a($$1, $$2));
    }

    public void a(int $$0) {
        this.c.remove($$0);
    }

    public gip(fgo $$0) {
        this.b = $$0;
    }

    @Override
    public void a(fbi $$0, gez $$1, double $$2, double $$3, double $$4) {
        ffy $$5 = this.b.j.l();
        jd $$6 = jd.a($$5.b().c, 0.0, $$5.b().e);
        for (a $$7 : this.c.values()) {
            jd $$8 = $$7.a;
            if (!$$6.a($$8, 160.0)) continue;
            for (int $$9 = 0; $$9 < $$7.b.size(); ++$$9) {
                aap.a $$10 = $$7.b.get($$9);
                double $$11 = (double)$$8.u() + 0.5;
                double $$12 = (double)$$8.v() + 2.0 + (double)$$9 * 0.25;
                double $$13 = (double)$$8.w() + 0.5;
                int $$14 = $$10.b() ? -16711936 : -3355444;
                gim.a($$0, $$1, $$10.c(), $$11, $$12, $$13, $$14);
            }
        }
    }

    static final class a
    extends Record {
        final jd a;
        final List<aap.a> b;

        a(jd $$0, List<aap.a> $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "entityPos;goals", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "entityPos;goals", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "entityPos;goals", "a", "b"}, this, $$0);
        }

        public jd a() {
            return this.a;
        }

        public List<aap.a> b() {
            return this.b;
        }
    }
}

