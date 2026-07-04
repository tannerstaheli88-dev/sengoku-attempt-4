/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;

public class bwr
extends bvh<btp> {
    private static final int c = 40;
    private int d;
    @Nullable
    private eps e;
    @Nullable
    private jd f;
    private float g;

    public bwr() {
        this(150, 250);
    }

    public bwr(int $$0, int $$1) {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.E, (Object)((Object)cct.c), ccs.t, (Object)((Object)cct.b), ccs.m, (Object)((Object)cct.a)), $$0, $$1);
    }

    @Override
    protected boolean a(aqu $$0, btp $$1) {
        if (this.d > 0) {
            --this.d;
            return false;
        }
        buq<?> $$2 = $$1.dT();
        ccv $$3 = $$2.c(ccs.m).get();
        boolean $$4 = this.a($$1, $$3);
        if (!$$4 && this.a($$1, $$3, $$0.Z())) {
            this.f = $$3.a().b();
            return true;
        }
        $$2.b(ccs.m);
        if ($$4) {
            $$2.b(ccs.E);
        }
        return false;
    }

    @Override
    protected boolean a(aqu $$0, btp $$1, long $$2) {
        if (this.e == null || this.f == null) {
            return false;
        }
        Optional<ccv> $$3 = $$1.dT().c(ccs.m);
        boolean $$4 = $$3.map(bwr::a).orElse(false);
        cda $$5 = $$1.N();
        return !$$5.l() && $$3.isPresent() && !this.a($$1, $$3.get()) && !$$4;
    }

    @Override
    protected void b(aqu $$0, btp $$1, long $$2) {
        if ($$1.dT().a(ccs.m) && !this.a($$1, $$1.dT().c(ccs.m).get()) && $$1.N().r()) {
            this.d = $$0.E_().a(40);
        }
        $$1.N().n();
        $$1.dT().b(ccs.m);
        $$1.dT().b(ccs.t);
        this.e = null;
    }

    @Override
    protected void c(aqu $$0, btp $$1, long $$2) {
        $$1.dT().a(ccs.t, this.e);
        $$1.N().a(this.e, (double)this.g);
    }

    @Override
    protected void d(aqu $$0, btp $$1, long $$2) {
        eps $$3 = $$1.N().j();
        buq<?> $$4 = $$1.dT();
        if (this.e != $$3) {
            this.e = $$3;
            $$4.a(ccs.t, $$3);
        }
        if ($$3 == null || this.f == null) {
            return;
        }
        ccv $$5 = $$4.c(ccs.m).get();
        if ($$5.a().b().j(this.f) > 4.0 && this.a($$1, $$5, $$0.Z())) {
            this.f = $$5.a().b();
            this.c($$0, $$1, $$2);
        }
    }

    private boolean a(btp $$0, ccv $$1, long $$2) {
        jd $$3 = $$1.a().b();
        this.e = $$0.N().a($$3, 0);
        this.g = $$1.b();
        buq<Long> $$4 = $$0.dT();
        if (this.a($$0, $$1)) {
            $$4.b(ccs.E);
        } else {
            boolean $$5;
            boolean bl2 = $$5 = this.e != null && this.e.j();
            if ($$5) {
                $$4.b(ccs.E);
            } else if (!$$4.a(ccs.E)) {
                $$4.a(ccs.E, Long.valueOf($$2));
            }
            if (this.e != null) {
                return true;
            }
            exc $$6 = cej.a((btw)$$0, 10, 7, exc.c($$3), 1.5707963705062866);
            if ($$6 != null) {
                this.e = $$0.N().a($$6.c, $$6.d, $$6.e, 0);
                return this.e != null;
            }
        }
        return false;
    }

    private boolean a(btp $$0, ccv $$1) {
        return $$1.a().b().k($$0.do()) <= $$1.c();
    }

    private static boolean a(ccv $$0) {
        bwv $$1 = $$0.a();
        if ($$1 instanceof bvs) {
            bvs $$2 = (bvs)$$1;
            return $$2.c().R_();
        }
        return false;
    }

    @Override
    protected /* synthetic */ void c(aqu aqu2, btn btn2, long l2) {
        this.d(aqu2, (btp)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.c(aqu2, (btp)btn2, l2);
    }
}

