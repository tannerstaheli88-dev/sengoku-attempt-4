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
import javax.annotation.Nullable;

public class eps {
    private final List<epq> a;
    @Nullable
    private a b;
    private int c;
    private final jd d;
    private final float e;
    private final boolean f;

    public eps(List<epq> $$0, jd $$1, boolean $$2) {
        this.a = $$0;
        this.d = $$1;
        this.e = $$0.isEmpty() ? Float.MAX_VALUE : this.a.get(this.a.size() - 1).c(this.d);
        this.f = $$2;
    }

    public void a() {
        ++this.c;
    }

    public boolean b() {
        return this.c <= 0;
    }

    public boolean c() {
        return this.c >= this.a.size();
    }

    @Nullable
    public epq d() {
        if (!this.a.isEmpty()) {
            return this.a.get(this.a.size() - 1);
        }
        return null;
    }

    public epq a(int $$0) {
        return this.a.get($$0);
    }

    public void b(int $$0) {
        if (this.a.size() > $$0) {
            this.a.subList($$0, this.a.size()).clear();
        }
    }

    public void a(int $$0, epq $$1) {
        this.a.set($$0, $$1);
    }

    public int e() {
        return this.a.size();
    }

    public int f() {
        return this.c;
    }

    public void c(int $$0) {
        this.c = $$0;
    }

    public exc a(bsr $$0, int $$1) {
        epq $$2 = this.a.get($$1);
        double $$3 = (double)$$2.a + (double)((int)($$0.dj() + 1.0f)) * 0.5;
        double $$4 = $$2.b;
        double $$5 = (double)$$2.c + (double)((int)($$0.dj() + 1.0f)) * 0.5;
        return new exc($$3, $$4, $$5);
    }

    public jd d(int $$0) {
        return this.a.get($$0).a();
    }

    public exc a(bsr $$0) {
        return this.a($$0, this.c);
    }

    public jd g() {
        return this.a.get(this.c).a();
    }

    public epq h() {
        return this.a.get(this.c);
    }

    @Nullable
    public epq i() {
        return this.c > 0 ? this.a.get(this.c - 1) : null;
    }

    public boolean a(@Nullable eps $$0) {
        if ($$0 == null) {
            return false;
        }
        if ($$0.a.size() != this.a.size()) {
            return false;
        }
        for (int $$1 = 0; $$1 < this.a.size(); ++$$1) {
            epq $$2 = this.a.get($$1);
            epq $$3 = $$0.a.get($$1);
            if ($$2.a == $$3.a && $$2.b == $$3.b && $$2.c == $$3.c) continue;
            return false;
        }
        return true;
    }

    public boolean j() {
        return this.f;
    }

    @azt
    void a(epq[] $$0, epq[] $$1, Set<epz> $$2) {
        this.b = new a($$0, $$1, $$2);
    }

    @Nullable
    public a k() {
        return this.b;
    }

    public void a(vw $$02) {
        if (this.b == null || this.b.c.isEmpty()) {
            return;
        }
        $$02.a(this.f);
        $$02.p(this.c);
        $$02.a(this.d);
        $$02.a(this.a, (? super vw $$0, T $$1) -> $$1.a((vw)((Object)$$0)));
        this.b.a($$02);
    }

    public static eps b(vw $$0) {
        boolean $$1 = $$0.readBoolean();
        int $$2 = $$0.readInt();
        jd $$3 = $$0.e();
        List<epq> $$4 = $$0.a(epq::b);
        a $$5 = eps$a.b($$0);
        eps $$6 = new eps($$4, $$3, $$1);
        $$6.b = $$5;
        $$6.c = $$2;
        return $$6;
    }

    public String toString() {
        return "Path(length=" + this.a.size() + ")";
    }

    public jd l() {
        return this.d;
    }

    public float m() {
        return this.e;
    }

    static epq[] c(vw $$0) {
        epq[] $$1 = new epq[$$0.l()];
        for (int $$2 = 0; $$2 < $$1.length; ++$$2) {
            $$1[$$2] = epq.b($$0);
        }
        return $$1;
    }

    static void a(vw $$0, epq[] $$1) {
        $$0.c($$1.length);
        for (epq $$2 : $$1) {
            $$2.a($$0);
        }
    }

    public eps n() {
        eps $$0 = new eps(this.a, this.d, this.f);
        $$0.b = this.b;
        $$0.c = this.c;
        return $$0;
    }

    public static final class a
    extends Record {
        private final epq[] a;
        private final epq[] b;
        final Set<epz> c;

        public a(epq[] $$0, epq[] $$1, Set<epz> $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        public void a(vw $$02) {
            $$02.a(this.c, ($$0, $$1) -> $$1.a((vw)((Object)$$0)));
            eps.a($$02, this.a);
            eps.a($$02, this.b);
        }

        public static a b(vw $$0) {
            HashSet $$1 = (HashSet)((Object)$$0.a(HashSet::new, epz::c));
            epq[] $$2 = eps.c($$0);
            epq[] $$3 = eps.c($$0);
            return new a($$2, $$3, $$1);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "openSet;closedSet;targetNodes", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "openSet;closedSet;targetNodes", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "openSet;closedSet;targetNodes", "a", "b", "c"}, this, $$0);
        }

        public epq[] a() {
            return this.a;
        }

        public epq[] b() {
            return this.b;
        }

        public Set<epz> c() {
            return this.c;
        }
    }
}

