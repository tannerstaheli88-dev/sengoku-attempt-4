/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

public class fju
implements gve {
    private static final long a = 3000L;
    private final fgo b;
    private final List<b> c = Lists.newArrayList();
    private boolean d;
    private final List<b> e = new ArrayList<b>();

    public fju(fgo $$0) {
        this.b = $$0;
    }

    public void a(fhz $$0) {
        gvf $$1 = this.b.aj();
        if (!this.d && this.b.m.W().c().booleanValue()) {
            $$1.a(this);
            this.d = true;
        } else if (this.d && !this.b.m.W().c().booleanValue()) {
            $$1.b(this);
            this.d = false;
        }
        if (!this.d) {
            return;
        }
        ezh $$2 = $$1.b();
        exc $$3 = $$2.b();
        exc $$4 = $$2.c();
        exc $$5 = $$2.a();
        this.e.clear();
        for (b $$6 : this.c) {
            if (!$$6.c($$3)) continue;
            this.e.add($$6);
        }
        if (this.e.isEmpty()) {
            return;
        }
        int $$7 = 0;
        int $$8 = 0;
        double $$9 = this.b.m.B().c();
        Iterator<b> $$10 = this.e.iterator();
        while ($$10.hasNext()) {
            b $$11 = $$10.next();
            $$11.a(3000.0 * $$9);
            if (!$$11.b()) {
                $$10.remove();
                continue;
            }
            $$8 = Math.max($$8, this.b.h.a($$11.a()));
        }
        $$8 += this.b.h.b("<") + this.b.h.b(" ") + this.b.h.b(">") + this.b.h.b(" ");
        for (b $$12 : this.e) {
            int $$13 = 255;
            wz $$14 = $$12.a();
            a $$15 = $$12.a($$3);
            if ($$15 == null) continue;
            exc $$16 = $$15.a.d($$3).d();
            double $$17 = $$5.b($$16);
            double $$18 = $$4.b($$16);
            boolean $$19 = $$18 > 0.5;
            int $$20 = $$8 / 2;
            int $$21 = this.b.h.b;
            int $$22 = $$21 / 2;
            float $$23 = 1.0f;
            int $$24 = this.b.h.a($$14);
            int $$25 = ayo.d(ayo.b(255.0f, 75.0f, (float)(ad.c() - $$15.b) / (float)(3000.0 * $$9)));
            int $$26 = $$25 << 16 | $$25 << 8 | $$25;
            $$0.c().a();
            $$0.c().a((float)$$0.a() - (float)$$20 * 1.0f - 2.0f, (float)($$0.b() - 35) - (float)($$7 * ($$21 + 1)) * 1.0f, 0.0f);
            $$0.c().b(1.0f, 1.0f, 1.0f);
            $$0.a(-$$20 - 1, -$$22 - 1, $$20 + 1, $$22 + 1, this.b.m.b(0.8f));
            int $$27 = $$26 + -16777216;
            if (!$$19) {
                if ($$17 > 0.0) {
                    $$0.b(this.b.h, ">", $$20 - this.b.h.b(">"), -$$22, $$27);
                } else if ($$17 < 0.0) {
                    $$0.b(this.b.h, "<", -$$20, -$$22, $$27);
                }
            }
            $$0.b(this.b.h, $$14, -$$24 / 2, -$$22, $$27);
            $$0.c().b();
            ++$$7;
        }
    }

    @Override
    public void a(gua $$0, gvg $$1, float $$2) {
        if ($$1.a() == null) {
            return;
        }
        wz $$3 = $$1.a();
        if (!this.c.isEmpty()) {
            for (b $$4 : this.c) {
                if (!$$4.a().equals($$3)) continue;
                $$4.b(new exc($$0.h(), $$0.i(), $$0.j()));
                return;
            }
        }
        this.c.add(new b($$3, $$2, new exc($$0.h(), $$0.i(), $$0.j())));
    }

    static class b {
        private final wz a;
        private final float b;
        private final List<a> c = new ArrayList<a>();

        public b(wz $$0, float $$1, exc $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c.add(new a($$2, ad.c()));
        }

        public wz a() {
            return this.a;
        }

        @Nullable
        public a a(exc $$0) {
            if (this.c.isEmpty()) {
                return null;
            }
            if (this.c.size() == 1) {
                return this.c.getFirst();
            }
            return this.c.stream().min(Comparator.comparingDouble($$1 -> $$1.a().f($$0))).orElse(null);
        }

        public void b(exc $$0) {
            this.c.removeIf($$1 -> $$0.equals($$1.a()));
            this.c.add(new a($$0, ad.c()));
        }

        public boolean c(exc $$0) {
            if (Float.isInfinite(this.b)) {
                return true;
            }
            if (this.c.isEmpty()) {
                return false;
            }
            a $$1 = this.a($$0);
            if ($$1 == null) {
                return false;
            }
            return $$0.a((jw)$$1.a, (double)this.b);
        }

        public void a(double $$0) {
            long $$1 = ad.c();
            this.c.removeIf($$2 -> (double)($$1 - $$2.b()) > $$0);
        }

        public boolean b() {
            return !this.c.isEmpty();
        }
    }

    static final class a
    extends Record {
        final exc a;
        final long b;

        a(exc $$0, long $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "location;time", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "location;time", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "location;time", "a", "b"}, this, $$0);
        }

        public exc a() {
            return this.a;
        }

        public long b() {
            return this.b;
        }
    }
}

