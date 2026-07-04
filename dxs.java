/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.longs.Long2ObjectFunction
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  it.unimi.dsi.fastutil.longs.LongSet
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.Long2ObjectFunction;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import org.slf4j.Logger;

public class dxs<T extends dxg> {
    static final Logger a = LogUtils.getLogger();
    final dxo<T> b;
    final dxi<T> c;
    final dxl<T> d;
    private final LongSet e = new LongOpenHashSet();
    private final dxp<T> f;

    public dxs(Class<T> $$02, dxo<T> $$1) {
        this.c = new dxi();
        this.d = new dxl<T>($$02, (Long2ObjectFunction<dxt>)((Long2ObjectFunction)$$0 -> this.e.contains($$0) ? dxt.c : dxt.b));
        this.b = $$1;
        this.f = new dxq<T>(this.c, this.d);
    }

    public void a(dcd $$0) {
        long $$1 = $$0.a();
        this.e.add($$1);
        this.d.b($$1).forEach($$02 -> {
            dxt $$1 = $$02.a(dxt.c);
            if (!$$1.a()) {
                $$02.b().filter($$0 -> !$$0.dN()).forEach(this.b::e);
            }
        });
    }

    public void b(dcd $$0) {
        long $$1 = $$0.a();
        this.e.remove($$1);
        this.d.b($$1).forEach($$02 -> {
            dxt $$1 = $$02.a(dxt.b);
            if ($$1.a()) {
                $$02.b().filter($$0 -> !$$0.dN()).forEach(this.b::d);
            }
        });
    }

    public dxp<T> a() {
        return this.f;
    }

    public void a(T $$0) {
        this.c.a($$0);
        long $$1 = kf.c($$0.do());
        dxk<T> $$2 = this.d.c($$1);
        $$2.a($$0);
        $$0.a(new a(this, $$0, $$1, $$2));
        this.b.g($$0);
        this.b.c($$0);
        if ($$0.dN() || $$2.c().a()) {
            this.b.e($$0);
        }
    }

    @azt
    public int b() {
        return this.c.b();
    }

    void a(long $$0, dxk<T> $$1) {
        if ($$1.a()) {
            this.d.e($$0);
        }
    }

    @azt
    public String c() {
        return this.c.b() + "," + this.d.b() + "," + this.e.size();
    }

    class a
    implements dxh {
        private final T c;
        private long d;
        private dxk<T> e;
        final /* synthetic */ dxs b;

        /*
         * WARNING - Possible parameter corruption
         * WARNING - void declaration
         */
        a(T t2, long $$2, dxk<T> dxk2) {
            void var3_3;
            void $$0;
            this.b = (dxs)l2;
            this.c = $$0;
            this.d = var3_3;
            this.e = (dxk)$$2;
        }

        @Override
        public void a() {
            jd $$0 = this.c.do();
            long $$1 = kf.c($$0);
            if ($$1 != this.d) {
                dxt $$2 = this.e.c();
                if (!this.e.b(this.c)) {
                    a.warn("Entity {} wasn't found in section {} (moving to {})", new Object[]{this.c, kf.a(this.d), $$1});
                }
                this.b.a(this.d, this.e);
                dxk $$3 = this.b.d.c($$1);
                $$3.a(this.c);
                this.e = $$3;
                this.d = $$1;
                this.b.b.a(this.c);
                if (!this.c.dN()) {
                    boolean $$4 = $$2.a();
                    boolean $$5 = $$3.c().a();
                    if ($$4 && !$$5) {
                        this.b.b.d(this.c);
                    } else if (!$$4 && $$5) {
                        this.b.b.e(this.c);
                    }
                }
            }
        }

        @Override
        public void a(bsr.c $$0) {
            dxt $$1;
            if (!this.e.b(this.c)) {
                a.warn("Entity {} wasn't found in section {} (destroying due to {})", new Object[]{this.c, kf.a(this.d), $$0});
            }
            if (($$1 = this.e.c()).a() || this.c.dN()) {
                this.b.b.d(this.c);
            }
            this.b.b.b(this.c);
            this.b.b.f(this.c);
            this.b.c.b(this.c);
            this.c.a(a);
            this.b.a(this.d, this.e);
        }
    }
}

