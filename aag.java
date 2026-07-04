/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;

public final class aag
extends Record
implements aaj {
    private final a c;
    public static final yx<vw, aag> a = aaj.a(aag::a, aag::new);
    public static final aaj.b<aag> b = aaj.a("debug/brain");

    private aag(vw $$0) {
        this(new a($$0));
    }

    public aag(a $$0) {
        this.c = $$0;
    }

    private void a(vw $$0) {
        this.c.a($$0);
    }

    public aaj.b<aag> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aag.class, "brainDump", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aag.class, "brainDump", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aag.class, "brainDump", "c"}, this, $$0);
    }

    public a b() {
        return this.c;
    }

    public record a(UUID a, int b, String c, String d, int e, float f, float g, exc h, String i, @Nullable eps j, boolean k, int l, List<String> m, List<String> n, List<String> o, List<String> p, Set<jd> q, Set<jd> r) {
        public a(vw $$0) {
            this($$0.n(), $$0.readInt(), $$0.p(), $$0.p(), $$0.readInt(), $$0.readFloat(), $$0.readFloat(), $$0.k(), $$0.p(), $$0.c(eps::b), $$0.readBoolean(), $$0.readInt(), $$0.a(vw::p), $$0.a(vw::p), $$0.a(vw::p), $$0.a(vw::p), (Set)((Object)$$0.a(HashSet::new, jd.b)), (Set)((Object)$$0.a(HashSet::new, jd.b)));
        }

        public void a(vw $$02) {
            $$02.a(this.a);
            $$02.p(this.b);
            $$02.a(this.c);
            $$02.a(this.d);
            $$02.p(this.e);
            $$02.a(this.f);
            $$02.a(this.g);
            $$02.a(this.h);
            $$02.a(this.i);
            $$02.a(this.j, ($$0, $$1) -> $$1.a((vw)((Object)$$0)));
            $$02.a(this.k);
            $$02.p(this.l);
            $$02.a(this.m, vw::a);
            $$02.a(this.n, vw::a);
            $$02.a(this.o, vw::a);
            $$02.a(this.p, vw::a);
            $$02.a(this.q, jd.b);
            $$02.a(this.r, jd.b);
        }

        public boolean a(jd $$0) {
            return this.q.contains($$0);
        }

        public boolean b(jd $$0) {
            return this.r.contains($$0);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "uuid;id;name;profession;xp;health;maxHealth;pos;inventory;path;wantsGolem;angerLevel;activities;behaviors;memories;gossips;pois;potentialPois", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "uuid;id;name;profession;xp;health;maxHealth;pos;inventory;path;wantsGolem;angerLevel;activities;behaviors;memories;gossips;pois;potentialPois", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "uuid;id;name;profession;xp;health;maxHealth;pos;inventory;path;wantsGolem;angerLevel;activities;behaviors;memories;gossips;pois;potentialPois", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r"}, this, $$0);
        }
    }
}

