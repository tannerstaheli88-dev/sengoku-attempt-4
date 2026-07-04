/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class blq {
    public static final int a = 200;
    public static final int b = 10000;
    private final aur c;
    private final EnumMap<bls, Map<aqv, b>> d;
    private final Queue<a> e = new LinkedList<a>();

    public blq(aur $$0) {
        this.c = $$0;
        this.d = new EnumMap(bls.class);
        for (bls $$1 : bls.values()) {
            this.d.put($$1, Maps.newHashMap());
        }
    }

    public boolean a(bls $$0) {
        return !this.d.get((Object)$$0).isEmpty();
    }

    public void a(acv $$0) {
        Set<aqv> $$1 = this.d.get((Object)$$0.e()).keySet();
        for (aqv $$2 : $$1) {
            $$2.c.b($$0);
        }
    }

    public void a(aqv $$0, bls $$1) {
        if (this.c.f($$0.fX())) {
            this.e.add(new a($$0, $$1));
        }
    }

    public void a(int $$0) {
        long $$1 = ad.c();
        this.a($$1, $$0);
        this.b($$1, $$0);
    }

    private void a(long $$0, int $$1) {
        for (a $$2 : this.e) {
            this.d.get((Object)$$2.b()).put($$2.a(), new b($$0, $$1));
        }
    }

    private void b(long $$0, int $$1) {
        for (Map<aqv, b> $$22 : this.d.values()) {
            $$22.entrySet().removeIf($$2 -> {
                boolean $$3 = !this.c.f(((aqv)$$2.getKey()).fX());
                b $$4 = (b)$$2.getValue();
                return $$3 || $$1 > $$4.b() + 200 && $$0 > $$4.a() + 10000L;
            });
        }
    }

    record a(aqv a, bls b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;sampleType", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;sampleType", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;sampleType", "a", "b"}, this, $$0);
        }
    }

    record b(long a, int b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "millis;tick", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "millis;tick", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "millis;tick", "a", "b"}, this, $$0);
        }
    }
}

