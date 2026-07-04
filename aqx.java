/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  it.unimi.dsi.fastutil.objects.ObjectList
 *  it.unimi.dsi.fastutil.objects.ObjectListIterator
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntSupplier;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class aqx
extends eot
implements AutoCloseable {
    public static final int a = 1000;
    private static final Logger d = LogUtils.getLogger();
    private final bpk<Runnable> e;
    private final ObjectList<Pair<a, Runnable>> f = new ObjectArrayList();
    private final aqb g;
    private final bpj<aqe.a<Runnable>> h;
    private final int i = 1000;
    private final AtomicBoolean j = new AtomicBoolean();

    public aqx(dvl $$0, aqb $$1, boolean $$2, bpk<Runnable> $$3, bpj<aqe.a<Runnable>> $$4) {
        super($$0, true, $$2);
        this.g = $$1;
        this.h = $$4;
        this.e = $$3;
    }

    @Override
    public void close() {
    }

    @Override
    public int a() {
        throw ad.b(new UnsupportedOperationException("Ran automatically on a different thread!"));
    }

    @Override
    public void a(jd $$0) {
        jd $$1 = $$0.j();
        this.a(kf.a($$0.u()), kf.a($$0.w()), aqx$a.a, ad.a(() -> super.a($$1), () -> "checkBlock " + String.valueOf($$1)));
    }

    protected void a(dcd $$0) {
        this.a($$0.e, $$0.f, () -> 0, aqx$a.a, ad.a(() -> {
            super.b($$0, false);
            super.a($$0, false);
            for (int $$1 = this.d(); $$1 < this.e(); ++$$1) {
                super.a(ddf.b, kf.a($$0, $$1), null);
                super.a(ddf.a, kf.a($$0, $$1), null);
            }
            for (int $$2 = this.c.ao(); $$2 < this.c.ap(); ++$$2) {
                super.a(kf.a($$0, $$2), true);
            }
        }, () -> "updateChunkStatus " + String.valueOf($$0) + " true"));
    }

    @Override
    public void a(kf $$0, boolean $$1) {
        this.a($$0.a(), $$0.c(), () -> 0, aqx$a.a, ad.a(() -> super.a($$0, $$1), () -> "updateSectionStatus " + String.valueOf($$0) + " " + $$1));
    }

    @Override
    public void b(dcd $$0) {
        this.a($$0.e, $$0.f, aqx$a.a, ad.a(() -> super.b($$0), () -> "propagateLight " + String.valueOf($$0)));
    }

    @Override
    public void a(dcd $$0, boolean $$1) {
        this.a($$0.e, $$0.f, aqx$a.a, ad.a(() -> super.a($$0, $$1), () -> "enableLight " + String.valueOf($$0) + " " + $$1));
    }

    @Override
    public void a(ddf $$0, kf $$1, @Nullable dvd $$2) {
        this.a($$1.a(), $$1.c(), () -> 0, aqx$a.a, ad.a(() -> super.a($$0, $$1, $$2), () -> "queueData " + String.valueOf($$1)));
    }

    private void a(int $$0, int $$1, a $$2, Runnable $$3) {
        this.a($$0, $$1, this.g.c(dcd.c($$0, $$1)), $$2, $$3);
    }

    private void a(int $$0, int $$1, IntSupplier $$2, a $$3, Runnable $$4) {
        this.h.a(aqe.a(() -> {
            this.f.add((Object)Pair.of((Object)((Object)$$3), (Object)$$4));
            if (this.f.size() >= 1000) {
                this.f();
            }
        }, dcd.c($$0, $$1), $$2));
    }

    @Override
    public void b(dcd $$0, boolean $$1) {
        this.a($$0.e, $$0.f, () -> 0, aqx$a.a, ad.a(() -> super.b($$0, $$1), () -> "retainData " + String.valueOf($$0)));
    }

    public CompletableFuture<duy> a(duy $$0, boolean $$12) {
        dcd $$2 = $$0.f();
        this.a($$2.e, $$2.f, aqx$a.a, ad.a(() -> {
            dvj[] $$2 = $$0.d();
            for (int $$3 = 0; $$3 < $$0.an(); ++$$3) {
                dvj $$4 = $$2[$$3];
                if ($$4.c()) continue;
                int $$5 = this.c.g($$3);
                super.a(kf.a($$2, $$5), false);
            }
        }, () -> "initializeLight: " + String.valueOf($$2)));
        return CompletableFuture.supplyAsync(() -> {
            super.a($$2, $$12);
            super.b($$2, false);
            return $$0;
        }, $$1 -> this.a($$0.e, $$0.f, aqx$a.b, $$1));
    }

    public CompletableFuture<duy> b(duy $$0, boolean $$12) {
        dcd $$2 = $$0.f();
        $$0.b(false);
        this.a($$2.e, $$2.f, aqx$a.a, ad.a(() -> {
            if (!$$12) {
                super.b($$2);
            }
        }, () -> "lightChunk " + String.valueOf($$2) + " " + $$12));
        return CompletableFuture.supplyAsync(() -> {
            $$0.b(true);
            return $$0;
        }, $$1 -> this.a($$0.e, $$0.f, aqx$a.b, $$1));
    }

    public void b() {
        if ((!this.f.isEmpty() || super.K_()) && this.j.compareAndSet(false, true)) {
            this.e.a(() -> {
                this.f();
                this.j.set(false);
            });
        }
    }

    private void f() {
        int $$2;
        int $$0 = Math.min(this.f.size(), 1000);
        ObjectListIterator $$1 = this.f.iterator();
        for ($$2 = 0; $$1.hasNext() && $$2 < $$0; ++$$2) {
            Pair $$3 = (Pair)$$1.next();
            if ($$3.getFirst() != aqx$a.a) continue;
            ((Runnable)$$3.getSecond()).run();
        }
        $$1.back($$2);
        super.a();
        for ($$2 = 0; $$1.hasNext() && $$2 < $$0; ++$$2) {
            Pair $$4 = (Pair)$$1.next();
            if ($$4.getFirst() == aqx$a.b) {
                ((Runnable)$$4.getSecond()).run();
            }
            $$1.remove();
        }
    }

    public CompletableFuture<?> a(int $$0, int $$1) {
        return CompletableFuture.runAsync(() -> {}, $$2 -> this.a($$0, $$1, aqx$a.b, $$2));
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        private static final /* synthetic */ a[] c;

        public static a[] values() {
            return (a[])c.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        static {
            c = aqx$a.a();
        }
    }
}

