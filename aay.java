/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashSet;
import java.util.Set;

public final class aay
extends Record
implements aaj {
    private final Set<kf> c;
    private final Set<kf> d;
    public static final yx<vw, aay> a = aaj.a(aay::a, aay::new);
    public static final aaj.b<aay> b = aaj.a("debug/village_sections");

    private aay(vw $$0) {
        this((Set)((Object)$$0.a(HashSet::new, vw::g)), (Set)((Object)$$0.a(HashSet::new, vw::g)));
    }

    public aay(Set<kf> $$0, Set<kf> $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    private void a(vw $$0) {
        $$0.a(this.c, vw::a);
        $$0.a(this.d, vw::a);
    }

    public aaj.b<aay> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aay.class, "villageChunks;notVillageChunks", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aay.class, "villageChunks;notVillageChunks", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aay.class, "villageChunks;notVillageChunks", "c", "d"}, this, $$0);
    }

    public Set<kf> b() {
        return this.c;
    }

    public Set<kf> c() {
        return this.d;
    }
}

