/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.List;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

public class cao
extends cbj {
    private static final int i = 2;
    private static final int j = 32;
    private static final int k = 10;
    private static final int l = 7;

    public cao(btw $$0, double $$1) {
        super($$0, $$1, 240, false);
    }

    @Override
    @Nullable
    protected exc h() {
        exc $$2;
        float $$0 = this.b.dO().z.i();
        if (this.b.dO().z.i() < 0.3f) {
            return this.k();
        }
        if ($$0 < 0.7f) {
            exc $$1 = this.l();
            if ($$1 == null) {
                $$1 = this.m();
            }
        } else {
            $$2 = this.m();
            if ($$2 == null) {
                $$2 = this.l();
            }
        }
        return $$2 == null ? this.k() : $$2;
    }

    @Nullable
    private exc k() {
        return cem.a(this.b, 10, 7);
    }

    @Nullable
    private exc l() {
        aqu $$0 = (aqu)this.b.dO();
        List<cmk> $$1 = $$0.a(bsx.bj, this.b.cK().g(32.0), this::a);
        if ($$1.isEmpty()) {
            return null;
        }
        cmk $$2 = $$1.get(this.b.dO().z.a($$1.size()));
        exc $$3 = $$2.dm();
        return cem.a(this.b, 10, 7, $$3);
    }

    @Nullable
    private exc m() {
        kf $$0 = this.n();
        if ($$0 == null) {
            return null;
        }
        jd $$1 = this.a($$0);
        if ($$1 == null) {
            return null;
        }
        return cem.a(this.b, 10, 7, exc.c($$1));
    }

    @Nullable
    private kf n() {
        aqu $$0 = (aqu)this.b.dO();
        List $$12 = kf.a(kf.a(this.b), 2).filter($$1 -> $$0.b((kf)$$1) == 0).collect(Collectors.toList());
        if ($$12.isEmpty()) {
            return null;
        }
        return (kf)$$12.get($$0.z.a($$12.size()));
    }

    @Nullable
    private jd a(kf $$02) {
        aqu $$1 = (aqu)this.b.dO();
        ces $$2 = $$1.y();
        List $$3 = $$2.c($$0 -> true, $$02.k(), 8, ces.b.b).map(cet::f).collect(Collectors.toList());
        if ($$3.isEmpty()) {
            return null;
        }
        return (jd)$$3.get($$1.z.a($$3.size()));
    }

    private boolean a(cmk $$0) {
        return $$0.a(this.b.dO().Z());
    }
}

