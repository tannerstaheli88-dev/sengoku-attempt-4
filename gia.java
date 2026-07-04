/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Queues
 *  com.google.common.collect.Sets
 *  com.google.common.primitives.Doubles
 *  it.unimi.dsi.fastutil.objects.ObjectArraySet
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.google.common.primitives.Doubles;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

public class gia {
    private static final int a = 2;
    private final PriorityBlockingQueue<b.a> b = Queues.newPriorityBlockingQueue();
    private final Queue<b.a> c = Queues.newLinkedBlockingDeque();
    private int d = 2;
    private final Queue<Runnable> e = Queues.newConcurrentLinkedQueue();
    final gfk f;
    private final gfl g;
    private volatile int h;
    private volatile boolean i;
    private final bpk<Runnable> j;
    private final Executor k;
    fzf l;
    final gex m;
    private exc n = exc.b;
    final ghz o;

    public gia(fzf $$0, gex $$1, Executor $$2, gff $$3, gft $$4, ggy $$5) {
        this.l = $$0;
        this.m = $$1;
        this.f = $$3.a();
        this.g = $$3.b();
        this.k = $$2;
        this.j = bpk.a($$2, "Section Renderer");
        this.j.a(this::j);
        this.o = new ghz($$4, $$5);
    }

    public void a(fzf $$0) {
        this.l = $$0;
    }

    private void j() {
        if (this.i || this.g.b()) {
            return;
        }
        b.a $$02 = this.k();
        if ($$02 == null) {
            return;
        }
        gfk $$12 = Objects.requireNonNull(this.g.a());
        this.h = this.b.size() + this.c.size();
        ((CompletableFuture)CompletableFuture.supplyAsync(ad.a($$02.b(), () -> $$02.a($$12)), this.k).thenCompose($$0 -> $$0)).whenComplete(($$1, $$2) -> {
            if ($$2 != null) {
                fgo.Q().a(o.a($$2, "Batching sections"));
                return;
            }
            this.j.a(() -> {
                if ($$1 == gia$c.a) {
                    $$12.a();
                } else {
                    $$12.b();
                }
                this.g.a($$12);
                this.j();
            });
        });
    }

    @Nullable
    private b.a k() {
        b.a $$0;
        if (this.d <= 0 && ($$0 = this.c.poll()) != null) {
            this.d = 2;
            return $$0;
        }
        b.a $$1 = this.b.poll();
        if ($$1 != null) {
            --this.d;
            return $$1;
        }
        this.d = 2;
        return this.c.poll();
    }

    public String a() {
        return String.format(Locale.ROOT, "pC: %03d, pU: %02d, aB: %02d", this.h, this.e.size(), this.g.c());
    }

    public int b() {
        return this.h;
    }

    public int c() {
        return this.e.size();
    }

    public int d() {
        return this.g.c();
    }

    public void a(exc $$0) {
        this.n = $$0;
    }

    public exc e() {
        return this.n;
    }

    public void f() {
        Runnable $$0;
        while (($$0 = this.e.poll()) != null) {
            $$0.run();
        }
    }

    public void a(b $$0, ghy $$1) {
        $$0.b($$1);
    }

    public void g() {
        this.l();
    }

    public void a(b.a $$0) {
        if (this.i) {
            return;
        }
        this.j.a(() -> {
            if (this.i) {
                return;
            }
            if ($$0.c) {
                this.b.offer($$0);
            } else {
                this.c.offer($$0);
            }
            this.h = this.b.size() + this.c.size();
            this.j();
        });
    }

    public CompletableFuture<Void> a(fbh $$0, fbl $$1) {
        if (this.i) {
            return CompletableFuture.completedFuture(null);
        }
        return CompletableFuture.runAsync(() -> {
            if ($$1.e()) {
                $$0.close();
                return;
            }
            $$1.a();
            $$1.a($$0);
            fbl.b();
        }, this.e::add);
    }

    public CompletableFuture<Void> a(fbf.a $$0, fbl $$1) {
        if (this.i) {
            return CompletableFuture.completedFuture(null);
        }
        return CompletableFuture.runAsync(() -> {
            if ($$1.e()) {
                $$0.close();
                return;
            }
            $$1.a();
            $$1.a($$0);
            fbl.b();
        }, this.e::add);
    }

    private void l() {
        while (!this.b.isEmpty()) {
            b.a $$0 = this.b.poll();
            if ($$0 == null) continue;
            $$0.a();
        }
        while (!this.c.isEmpty()) {
            b.a $$1 = this.c.poll();
            if ($$1 == null) continue;
            $$1.a();
        }
        this.h = 0;
    }

    public boolean h() {
        return this.h == 0 && this.e.isEmpty();
    }

    public void i() {
        this.i = true;
        this.l();
        this.f();
    }

    public class gia$b {
        public static final int a = 16;
        public final int b;
        public final AtomicReference<gia$a> c = new AtomicReference<gia$a>(gia$a.a);
        private final AtomicInteger e = new AtomicInteger(0);
        @Nullable
        private b f;
        @Nullable
        private c g;
        private final Set<dqh> h = Sets.newHashSet();
        private final Map<gfh, fbl> i = gfh.I().stream().collect(Collectors.toMap($$0 -> $$0, $$0 -> new fbl(fbl.a.a)));
        private ewx j;
        private boolean k = true;
        final jd.a l = new jd.a(-1, -1, -1);
        private final jd.a[] m = ad.a(new jd.a[6], $$0 -> {
            for (int $$1 = 0; $$1 < ((jd.a[])$$0).length; ++$$1) {
                $$0[$$1] = new jd.a();
            }
        });
        private boolean n;

        public gia$b(int $$1, int $$2, int $$3, int $$4) {
            this.b = $$1;
            this.a($$2, $$3, $$4);
        }

        private boolean a(jd $$0) {
            return gia.this.l.a(kf.a($$0.u()), kf.a($$0.w()), dvz.n, false) != null;
        }

        public boolean a() {
            int $$0 = 24;
            if (this.c() > 576.0) {
                return this.a(this.m[ji.e.ordinal()]) && this.a(this.m[ji.c.ordinal()]) && this.a(this.m[ji.f.ordinal()]) && this.a(this.m[ji.d.ordinal()]);
            }
            return true;
        }

        public ewx b() {
            return this.j;
        }

        public fbl a(gfh $$0) {
            return this.i.get($$0);
        }

        public void a(int $$0, int $$1, int $$2) {
            this.k();
            this.l.d($$0, $$1, $$2);
            this.j = new ewx($$0, $$1, $$2, $$0 + 16, $$1 + 16, $$2 + 16);
            for (ji $$3 : ji.values()) {
                this.m[$$3.ordinal()].g(this.l).c($$3, 16);
            }
        }

        protected double c() {
            ffy $$0 = fgo.Q().j.l();
            double $$1 = this.j.a + 8.0 - $$0.b().c;
            double $$2 = this.j.b + 8.0 - $$0.b().d;
            double $$3 = this.j.c + 8.0 - $$0.b().e;
            return $$1 * $$1 + $$2 * $$2 + $$3 * $$3;
        }

        public gia$a d() {
            return this.c.get();
        }

        private void k() {
            this.j();
            this.c.set(gia$a.a);
            this.k = true;
        }

        public void e() {
            this.k();
            this.i.values().forEach(fbl::close);
        }

        public jd f() {
            return this.l;
        }

        public void a(boolean $$0) {
            boolean $$1 = this.k;
            this.k = true;
            this.n = $$0 | ($$1 && this.n);
        }

        public void g() {
            this.k = false;
            this.n = false;
        }

        public boolean h() {
            return this.k;
        }

        public boolean i() {
            return this.k && this.n;
        }

        public jd a(ji $$0) {
            return this.m[$$0.ordinal()];
        }

        public boolean a(gfh $$0, gia $$1) {
            gia$a $$2 = this.d();
            if (this.g != null) {
                this.g.a();
            }
            if (!$$2.c.contains($$0)) {
                return false;
            }
            this.g = new c(this.c(), $$2);
            $$1.a(this.g);
            return true;
        }

        protected boolean j() {
            boolean $$0 = false;
            if (this.f != null) {
                this.f.a();
                this.f = null;
                $$0 = true;
            }
            if (this.g != null) {
                this.g.a();
                this.g = null;
            }
            return $$0;
        }

        public a a(ghy $$0) {
            boolean $$3;
            boolean $$1 = this.j();
            ghx $$2 = $$0.a(gia.this.l, kf.a(this.l));
            boolean bl2 = $$3 = this.c.get() == gia$a.a;
            if ($$3 && $$1) {
                this.e.incrementAndGet();
            }
            this.f = new b(this.c(), $$2, !$$3 || this.e.get() > 2);
            return this.f;
        }

        public void a(gia $$0, ghy $$1) {
            a $$2 = this.a($$1);
            $$0.a($$2);
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         * WARNING - void declaration
         */
        void a(Collection<dqh> $$0) {
            void $$3;
            HashSet $$1 = Sets.newHashSet($$0);
            Set<dqh> set = this.h;
            synchronized (set) {
                HashSet $$2 = Sets.newHashSet(this.h);
                $$1.removeAll(this.h);
                $$2.removeAll($$0);
                this.h.clear();
                this.h.addAll($$0);
            }
            gia.this.m.a((Collection<dqh>)$$3, $$1);
        }

        public void b(ghy $$0) {
            a $$1 = this.a($$0);
            $$1.a(gia.this.f);
        }

        public boolean b(int $$0, int $$1, int $$2) {
            jd $$3 = this.f();
            return $$0 == kf.a($$3.u()) || $$2 == kf.a($$3.w()) || $$1 == kf.a($$3.v());
        }

        void a(gia$a $$0) {
            this.c.set($$0);
            this.e.set(0);
            gia.this.m.a(this);
        }

        fbq l() {
            exc $$0 = gia.this.e();
            return fbq.a((float)($$0.c - (double)this.l.u()), (float)($$0.d - (double)this.l.v()), (float)($$0.e - (double)this.l.w()));
        }

        class c
        extends a {
            private final gia$a e;

            public c(double $$0, gia$a $$1) {
                super(b.this, $$0, true);
                this.e = $$1;
            }

            @Override
            protected String b() {
                return "rend_chk_sort";
            }

            @Override
            public CompletableFuture<gia$c> a(gfk $$02) {
                if (this.b.get()) {
                    return CompletableFuture.completedFuture(gia$c.b);
                }
                if (!b.this.a()) {
                    this.b.set(true);
                    return CompletableFuture.completedFuture(gia$c.b);
                }
                if (this.b.get()) {
                    return CompletableFuture.completedFuture(gia$c.b);
                }
                fbh.b $$12 = this.e.f;
                if ($$12 == null || this.e.a(gfh.f())) {
                    return CompletableFuture.completedFuture(gia$c.b);
                }
                fbq $$2 = b.this.l();
                fbf.a $$3 = $$12.a($$02.a(gfh.f()), $$2);
                if ($$3 == null) {
                    return CompletableFuture.completedFuture(gia$c.b);
                }
                if (this.b.get()) {
                    $$3.close();
                    return CompletableFuture.completedFuture(gia$c.b);
                }
                CompletionStage $$4 = gia.this.a($$3, b.this.a(gfh.f())).thenApply($$0 -> gia$c.b);
                return ((CompletableFuture)$$4).handle(($$0, $$1) -> {
                    if ($$1 != null && !($$1 instanceof CancellationException) && !($$1 instanceof InterruptedException)) {
                        fgo.Q().a(o.a($$1, "Rendering section"));
                    }
                    return this.b.get() ? gia$c.b : gia$c.a;
                });
            }

            @Override
            public void a() {
                this.b.set(true);
            }
        }

        abstract class a
        implements Comparable<a> {
            protected final double a;
            protected final AtomicBoolean b = new AtomicBoolean(false);
            protected final boolean c;

            public a(gia$b b2, double $$0, boolean $$1) {
                this.a = $$0;
                this.c = $$1;
            }

            public abstract CompletableFuture<gia$c> a(gfk var1);

            public abstract void a();

            protected abstract String b();

            public int a(a $$0) {
                return Doubles.compare((double)this.a, (double)$$0.a);
            }

            @Override
            public /* synthetic */ int compareTo(Object object) {
                return this.a((a)object);
            }
        }

        class b
        extends a {
            @Nullable
            protected ghx d;

            public b(@Nullable double $$0, ghx $$1, boolean $$2) {
                super(b.this, $$0, $$2);
                this.d = $$1;
            }

            @Override
            protected String b() {
                return "rend_chk_rebuild";
            }

            @Override
            public CompletableFuture<gia$c> a(gfk $$0) {
                if (this.b.get()) {
                    return CompletableFuture.completedFuture(gia$c.b);
                }
                if (!b.this.a()) {
                    this.a();
                    return CompletableFuture.completedFuture(gia$c.b);
                }
                if (this.b.get()) {
                    return CompletableFuture.completedFuture(gia$c.b);
                }
                ghx $$12 = this.d;
                this.d = null;
                if ($$12 == null) {
                    b.this.a(gia$a.b);
                    return CompletableFuture.completedFuture(gia$c.a);
                }
                kf $$22 = kf.a(b.this.l);
                ghz.a $$32 = gia.this.o.a($$22, $$12, b.this.l(), $$0);
                b.this.a($$32.a);
                if (this.b.get()) {
                    $$32.a();
                    return CompletableFuture.completedFuture(gia$c.b);
                }
                gia$a $$4 = new gia$a();
                $$4.e = $$32.d;
                $$4.d.addAll($$32.b);
                $$4.f = $$32.e;
                ArrayList $$5 = new ArrayList($$32.c.size());
                $$32.c.forEach(($$2, $$3) -> {
                    $$5.add(gia.this.a((fbh)$$3, b.this.a((gfh)$$2)));
                    $$1.c.add((gfh)$$2);
                });
                return ad.e($$5).handle(($$1, $$2) -> {
                    if ($$2 != null && !($$2 instanceof CancellationException) && !($$2 instanceof InterruptedException)) {
                        fgo.Q().a(o.a($$2, "Rendering section"));
                    }
                    if (this.b.get()) {
                        return gia$c.b;
                    }
                    b.this.a($$4);
                    return gia$c.a;
                });
            }

            @Override
            public void a() {
                this.d = null;
                if (this.b.compareAndSet(false, true)) {
                    b.this.a(false);
                }
            }
        }
    }

    static final class c
    extends Enum<c> {
        public static final /* enum */ c a = new c();
        public static final /* enum */ c b = new c();
        private static final /* synthetic */ c[] c;

        public static c[] values() {
            return (c[])c.clone();
        }

        public static c valueOf(String $$0) {
            return Enum.valueOf(c.class, $$0);
        }

        private static /* synthetic */ c[] a() {
            return new c[]{a, b};
        }

        static {
            c = gia$c.a();
        }
    }

    public static class a {
        public static final a a = new a(){

            @Override
            public boolean a(ji $$0, ji $$1) {
                return false;
            }
        };
        public static final a b = new a(){

            @Override
            public boolean a(ji $$0, ji $$1) {
                return true;
            }
        };
        final Set<gfh> c = new ObjectArraySet(gfh.I().size());
        final List<dqh> d = Lists.newArrayList();
        gic e = new gic();
        @Nullable
        fbh.b f;

        public boolean a() {
            return this.c.isEmpty();
        }

        public boolean a(gfh $$0) {
            return !this.c.contains($$0);
        }

        public List<dqh> b() {
            return this.d;
        }

        public boolean a(ji $$0, ji $$1) {
            return this.e.a($$0, $$1);
        }
    }
}

