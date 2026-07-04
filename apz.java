/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.shorts.ShortOpenHashSet
 *  it.unimi.dsi.fastutil.shorts.ShortSet
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.shorts.ShortOpenHashSet;
import it.unimi.dsi.fastutil.shorts.ShortSet;
import java.util.BitSet;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import javax.annotation.Nullable;

public class apz
extends aqn {
    public static final aqc<dvi> a = aqc.a("Unloaded level chunk");
    private static final CompletableFuture<aqc<dvi>> e = CompletableFuture.completedFuture(a);
    private final dcy f;
    private volatile CompletableFuture<aqc<dvi>> g = e;
    private volatile CompletableFuture<aqc<dvi>> h = e;
    private volatile CompletableFuture<aqc<dvi>> i = e;
    private int j;
    private int k;
    private int l;
    private boolean m;
    private final ShortSet[] n;
    private final BitSet o = new BitSet();
    private final BitSet p = new BitSet();
    private final eot q;
    private final a r;
    private final b s;
    private boolean t;
    private CompletableFuture<?> u = CompletableFuture.completedFuture(null);
    private CompletableFuture<?> v = CompletableFuture.completedFuture(null);
    private CompletableFuture<?> w = CompletableFuture.completedFuture(null);

    public apz(dcd $$0, int $$1, dcy $$2, eot $$3, a $$4, b $$5) {
        super($$0);
        this.f = $$2;
        this.q = $$3;
        this.r = $$4;
        this.s = $$5;
        this.k = this.j = aqa.b + 1;
        this.l = this.j;
        this.a($$1);
        this.n = new ShortSet[$$2.an()];
    }

    public CompletableFuture<aqc<dvi>> a() {
        return this.h;
    }

    public CompletableFuture<aqc<dvi>> b() {
        return this.i;
    }

    public CompletableFuture<aqc<dvi>> c() {
        return this.g;
    }

    @Nullable
    public dvi d() {
        return this.a().getNow(a).b((dvi)null);
    }

    @Nullable
    public dvi e() {
        if (!this.v.isDone()) {
            return null;
        }
        return this.d();
    }

    public CompletableFuture<?> f() {
        return this.v;
    }

    public void a(CompletableFuture<?> $$02) {
        this.v = this.v.isDone() ? $$02 : this.v.thenCombine($$02, ($$0, $$1) -> null);
    }

    public CompletableFuture<?> g() {
        return this.w;
    }

    public boolean h() {
        return this.o() == 0 && this.w.isDone();
    }

    private void b(CompletableFuture<?> $$02) {
        this.w = this.w.isDone() ? $$02 : this.w.thenCombine($$02, ($$0, $$1) -> null);
    }

    public void a(jd $$0) {
        dvi $$1 = this.d();
        if ($$1 == null) {
            return;
        }
        int $$2 = this.f.e($$0.v());
        if (this.n[$$2] == null) {
            this.m = true;
            this.n[$$2] = new ShortOpenHashSet();
        }
        this.n[$$2].add(kf.b($$0));
    }

    public void a(ddf $$0, int $$1) {
        duy $$2 = this.b(dvz.k);
        if ($$2 == null) {
            return;
        }
        $$2.a(true);
        dvi $$3 = this.d();
        if ($$3 == null) {
            return;
        }
        int $$4 = this.q.d();
        int $$5 = this.q.e();
        if ($$1 < $$4 || $$1 > $$5) {
            return;
        }
        int $$6 = $$1 - $$4;
        if ($$0 == ddf.a) {
            this.p.set($$6);
        } else {
            this.o.set($$6);
        }
    }

    public void a(dvi $$0) {
        if (!this.m && this.p.isEmpty() && this.o.isEmpty()) {
            return;
        }
        dcw $$1 = $$0.F();
        if (!this.p.isEmpty() || !this.o.isEmpty()) {
            List<aqv> $$22 = this.s.a(this.d, true);
            if (!$$22.isEmpty()) {
                adj $$32 = new adj($$0.f(), this.q, this.p, this.o);
                this.a($$22, $$32);
            }
            this.p.clear();
            this.o.clear();
        }
        if (!this.m) {
            return;
        }
        List<aqv> $$4 = this.s.a(this.d, false);
        for (int $$5 = 0; $$5 < this.n.length; ++$$5) {
            ShortSet $$6 = this.n[$$5];
            if ($$6 == null) continue;
            this.n[$$5] = null;
            if ($$4.isEmpty()) continue;
            int $$7 = this.f.g($$5);
            kf $$8 = kf.a($$0.f(), $$7);
            if ($$6.size() == 1) {
                jd $$9 = $$8.g($$6.iterator().nextShort());
                dtc $$10 = $$1.a_($$9);
                this.a($$4, new acd($$9, $$10));
                this.a($$4, $$1, $$9, $$10);
                continue;
            }
            dvj $$11 = $$0.b($$5);
            aek $$12 = new aek($$8, $$6, $$11);
            this.a($$4, $$12);
            $$12.a((jd $$2, dtc $$3) -> this.a($$4, $$1, (jd)$$2, (dtc)$$3));
        }
        this.m = false;
    }

    private void a(List<aqv> $$0, dcw $$1, jd $$2, dtc $$3) {
        if ($$3.t()) {
            this.a($$0, $$1, $$2);
        }
    }

    private void a(List<aqv> $$0, dcw $$1, jd $$2) {
        zg<abu> $$4;
        dqh $$3 = $$1.c_($$2);
        if ($$3 != null && ($$4 = $$3.az_()) != null) {
            this.a($$0, $$4);
        }
    }

    private void a(List<aqv> $$0, zg<?> $$12) {
        $$0.forEach($$1 -> $$1.c.b($$12));
    }

    @Override
    public int i() {
        return this.k;
    }

    @Override
    public int j() {
        return this.l;
    }

    private void b(int $$0) {
        this.l = $$0;
    }

    public void a(int $$0) {
        this.k = $$0;
    }

    private void a(aqb $$0, CompletableFuture<aqc<dvi>> $$1, Executor $$2, aql $$3) {
        this.u.cancel(false);
        CompletableFuture $$4 = new CompletableFuture();
        $$4.thenRunAsync(() -> $$0.a(this.d, $$3), $$2);
        this.u = $$4;
        $$1.thenAccept($$12 -> $$12.a((T $$1) -> $$4.complete(null)));
    }

    private void a(aqb $$0, aql $$1) {
        this.u.cancel(false);
        $$0.a(this.d, $$1);
    }

    protected void a(aqb $$0, Executor $$1) {
        aql $$2 = aqa.c(this.j);
        aql $$3 = aqa.c(this.k);
        boolean $$4 = $$2.a(aql.b);
        boolean $$5 = $$3.a(aql.b);
        this.t |= $$5;
        if (!$$4 && $$5) {
            this.g = $$0.c(this);
            this.a($$0, this.g, $$1, aql.b);
            this.b(this.g);
        }
        if ($$4 && !$$5) {
            this.g.complete(a);
            this.g = e;
        }
        boolean $$6 = $$2.a(aql.c);
        boolean $$7 = $$3.a(aql.c);
        if (!$$6 && $$7) {
            this.h = $$0.b(this);
            this.a($$0, this.h, $$1, aql.c);
            this.b(this.h);
        }
        if ($$6 && !$$7) {
            this.h.complete(a);
            this.h = e;
        }
        boolean $$8 = $$2.a(aql.d);
        boolean $$9 = $$3.a(aql.d);
        if (!$$8 && $$9) {
            if (this.i != e) {
                throw ad.b(new IllegalStateException());
            }
            this.i = $$0.a(this);
            this.a($$0, this.i, $$1, aql.d);
            this.b(this.i);
        }
        if ($$8 && !$$9) {
            this.i.complete(a);
            this.i = e;
        }
        if (!$$3.a($$2)) {
            this.a($$0, $$3);
        }
        this.r.onLevelChange(this.d, this::j, this.k, this::b);
        this.j = this.k;
    }

    public boolean k() {
        return this.t;
    }

    public void l() {
        this.t = aqa.c(this.k).a(aql.b);
    }

    @FunctionalInterface
    public static interface a {
        public void onLevelChange(dcd var1, IntSupplier var2, int var3, IntConsumer var4);
    }

    public static interface b {
        public List<aqv> a(dcd var1, boolean var2);
    }
}

