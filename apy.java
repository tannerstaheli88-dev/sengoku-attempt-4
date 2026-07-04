/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;

public class apy {
    private final aqm b;
    private final dcd c;
    @Nullable
    private dvz d = null;
    public final dvz a;
    private volatile boolean e;
    private final List<CompletableFuture<aqc<duy>>> f = new ArrayList<CompletableFuture<aqc<duy>>>();
    private final azi<aqn> g;
    private boolean h;

    private apy(aqm $$0, dvz $$1, dcd $$2, azi<aqn> $$3) {
        this.b = $$0;
        this.a = $$1;
        this.c = $$2;
        this.g = $$3;
    }

    public static apy a(aqm $$0, dvz $$12, dcd $$22) {
        int $$3 = dvy.a.a($$12).a(dvz.c);
        azi<aqn> $$4 = azi.a($$22.e, $$22.f, $$3, ($$1, $$2) -> $$0.d(dcd.c($$1, $$2)));
        return new apy($$0, $$12, $$22, $$4);
    }

    @Nullable
    public CompletableFuture<?> a() {
        CompletableFuture<?> $$0;
        while (($$0 = this.g()) == null) {
            if (this.e || this.d == this.a) {
                this.e();
                return null;
            }
            this.d();
        }
        return $$0;
    }

    private void d() {
        dvz $$2;
        if (this.d == null) {
            dvz $$0 = dvz.c;
        } else if (!this.h && this.d == dvz.c && !this.f()) {
            this.h = true;
            dvz $$1 = dvz.c;
        } else {
            $$2 = dvz.a().get(this.d.b() + 1);
        }
        this.a($$2, this.h);
        this.d = $$2;
    }

    public void b() {
        this.e = true;
    }

    private void e() {
        aqn $$0 = this.g.a(this.c.e, this.c.f);
        $$0.a(this);
        this.g.a(this.b::a);
    }

    private boolean f() {
        if (this.a == dvz.c) {
            return true;
        }
        dvz $$0 = this.g.a(this.c.e, this.c.f).q();
        if ($$0 == null || $$0.d(this.a)) {
            return false;
        }
        dvx $$1 = dvy.b.a(this.a).c();
        int $$2 = $$1.c();
        for (int $$3 = this.c.e - $$2; $$3 <= this.c.e + $$2; ++$$3) {
            for (int $$4 = this.c.f - $$2; $$4 <= this.c.f + $$2; ++$$4) {
                int $$5 = this.c.e($$3, $$4);
                dvz $$6 = $$1.a($$5);
                dvz $$7 = this.g.a($$3, $$4).q();
                if ($$7 != null && !$$7.d($$6)) continue;
                return false;
            }
        }
        return true;
    }

    public aqn c() {
        return this.g.a(this.c.e, this.c.f);
    }

    private void a(dvz $$0, boolean $$1) {
        int $$2 = this.b($$0, $$1);
        for (int $$3 = this.c.e - $$2; $$3 <= this.c.e + $$2; ++$$3) {
            for (int $$4 = this.c.f - $$2; $$4 <= this.c.f + $$2; ++$$4) {
                aqn $$5 = this.g.a($$3, $$4);
                if (!this.e && this.a($$0, $$1, $$5)) continue;
                return;
            }
        }
    }

    private int b(dvz $$0, boolean $$1) {
        dvy $$2 = $$1 ? dvy.a : dvy.b;
        return $$2.a(this.a).a($$0);
    }

    private boolean a(dvz $$0, boolean $$1, aqn $$2) {
        dvy $$5;
        dvz $$3 = $$2.q();
        boolean $$4 = $$3 != null && $$0.b($$3);
        dvy dvy2 = $$5 = $$4 ? dvy.a : dvy.b;
        if ($$4 && !$$1) {
            throw new IllegalStateException("Can't load chunk, but didn't expect to need to generate");
        }
        CompletableFuture<aqc<duy>> $$6 = $$2.a($$5.a($$0), this.b, this.g);
        aqc $$7 = $$6.getNow(null);
        if ($$7 == null) {
            this.f.add($$6);
            return true;
        }
        if ($$7.a()) {
            return true;
        }
        this.b();
        return false;
    }

    @Nullable
    private CompletableFuture<?> g() {
        while (!this.f.isEmpty()) {
            CompletableFuture<aqc<duy>> $$0 = this.f.getLast();
            aqc $$1 = $$0.getNow(null);
            if ($$1 == null) {
                return $$0;
            }
            this.f.removeLast();
            if ($$1.a()) continue;
            this.b();
        }
        return null;
    }
}

