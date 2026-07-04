/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableList;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;

public final class dwc
extends Record {
    final dvz a;
    private final dvx b;
    final dvx c;
    private final int d;
    private final dwa e;

    public dwc(dvz $$0, dvx $$1, dvx $$2, int $$3, dwa $$4) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
        this.d = $$3;
        this.e = $$4;
    }

    public int a(dvz $$0) {
        if ($$0 == this.a) {
            return 0;
        }
        return this.c.a($$0);
    }

    public CompletableFuture<duy> a(dwe $$0, azi<aqn> $$12, duy $$2) {
        if ($$2.j().d(this.a)) {
            bno $$3 = bnl.f.a($$2.f(), $$0.a().af(), this.a.f());
            return this.e.doWork($$0, this, $$12, $$2).thenApply($$1 -> this.a((duy)$$1, $$3));
        }
        return this.e.doWork($$0, this, $$12, $$2);
    }

    private duy a(duy $$0, @Nullable bno $$1) {
        dvs $$2;
        if ($$0 instanceof dvs && ($$2 = (dvs)$$0).j().d(this.a)) {
            $$2.a(this.a);
        }
        if ($$1 != null) {
            $$1.finish();
        }
        return $$0;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dwc.class, "targetStatus;directDependencies;accumulatedDependencies;blockStateWriteRadius;task", "a", "b", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dwc.class, "targetStatus;directDependencies;accumulatedDependencies;blockStateWriteRadius;task", "a", "b", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dwc.class, "targetStatus;directDependencies;accumulatedDependencies;blockStateWriteRadius;task", "a", "b", "c", "d", "e"}, this, $$0);
    }

    public dvz a() {
        return this.a;
    }

    public dvx b() {
        return this.b;
    }

    public dvx c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public dwa e() {
        return this.e;
    }

    public static class a {
        private final dvz a;
        @Nullable
        private final dwc b;
        private dvz[] c;
        private int d = -1;
        private dwa e = dwb::a;

        protected a(dvz $$0) {
            if ($$0.c() != $$0) {
                throw new IllegalArgumentException("Not starting with the first status: " + String.valueOf($$0));
            }
            this.a = $$0;
            this.b = null;
            this.c = new dvz[0];
        }

        protected a(dvz $$0, dwc $$1) {
            if ($$1.a.b() != $$0.b() - 1) {
                throw new IllegalArgumentException("Out of order status: " + String.valueOf($$0));
            }
            this.a = $$0;
            this.b = $$1;
            this.c = new dvz[]{$$1.a};
        }

        public a a(dvz $$0, int $$1) {
            if ($$0.a(this.a)) {
                throw new IllegalArgumentException("Status " + String.valueOf($$0) + " can not be required by " + String.valueOf(this.a));
            }
            int $$3 = $$1 + 1;
            dvz[] $$2 = this.c;
            if ($$3 > $$2.length) {
                this.c = new dvz[$$3];
                Arrays.fill(this.c, $$0);
            }
            for (int $$4 = 0; $$4 < Math.min($$3, $$2.length); ++$$4) {
                this.c[$$4] = dvz.a($$2[$$4], $$0);
            }
            return this;
        }

        public a a(int $$0) {
            this.d = $$0;
            return this;
        }

        public a a(dwa $$0) {
            this.e = $$0;
            return this;
        }

        public dwc a() {
            return new dwc(this.a, new dvx((ImmutableList<dvz>)ImmutableList.copyOf((Object[])this.c)), new dvx((ImmutableList<dvz>)ImmutableList.copyOf((Object[])this.b())), this.d, this.e);
        }

        private dvz[] b() {
            if (this.b == null) {
                return this.c;
            }
            int $$0 = this.a(this.b.a);
            dvx $$1 = this.b.c;
            dvz[] $$2 = new dvz[Math.max($$0 + $$1.b(), this.c.length)];
            for (int $$3 = 0; $$3 < $$2.length; ++$$3) {
                int $$4 = $$3 - $$0;
                $$2[$$3] = $$4 < 0 || $$4 >= $$1.b() ? this.c[$$3] : ($$3 >= this.c.length ? $$1.a($$4) : dvz.a(this.c[$$3], $$1.a($$4)));
            }
            return $$2;
        }

        private int a(dvz $$0) {
            for (int $$1 = this.c.length - 1; $$1 >= 0; --$$1) {
                if (!this.c[$$1].a($$0)) continue;
                return $$1;
            }
            return 0;
        }
    }
}

