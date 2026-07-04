/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Optional;

public class bvb
extends bvh<cfe> {
    private static final int c = 3;
    private static final int d = 60;
    private static final int e = 110;
    private final bsx<? extends cfe> f;
    private final float g;
    private final int h;
    private static final int i = 2;
    private long j;

    public bvb(bsx<? extends cfe> $$0) {
        this($$0, 1.0f, 2);
    }

    public bvb(bsx<? extends cfe> $$0, float $$1, int $$2) {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.h, (Object)((Object)cct.a), ccs.r, (Object)((Object)cct.b), ccs.m, (Object)((Object)cct.c), ccs.n, (Object)((Object)cct.c), ccs.Z, (Object)((Object)cct.b)), 110);
        this.f = $$0;
        this.g = $$1;
        this.h = $$2;
    }

    @Override
    protected boolean a(aqu $$0, cfe $$1) {
        return $$1.gs() && this.c($$1).isPresent();
    }

    protected void a(aqu $$0, cfe $$1, long $$2) {
        cfe $$3 = this.c($$1).get();
        $$1.dT().a(ccs.r, $$3);
        $$3.dT().a(ccs.r, $$1);
        bvj.a((btn)$$1, $$3, this.g, this.h);
        int $$4 = 60 + $$1.dR().a(50);
        this.j = $$2 + (long)$$4;
    }

    protected boolean b(aqu $$0, cfe $$1, long $$2) {
        if (!this.b($$1)) {
            return false;
        }
        cfe $$3 = this.a($$1);
        return $$3.bE() && $$1.a($$3) && bvj.a($$1.dT(), (btn)$$3) && $$2 <= this.j && !$$1.gh() && !$$3.gh();
    }

    @Override
    protected void c(aqu $$0, cfe $$1, long $$2) {
        cfe $$3 = this.a($$1);
        bvj.a((btn)$$1, $$3, this.g, this.h);
        if (!$$1.a((bsr)$$3, 3.0)) {
            return;
        }
        if ($$2 >= this.j) {
            $$1.a($$0, $$3);
            $$1.dT().b(ccs.r);
            $$3.dT().b(ccs.r);
        }
    }

    @Override
    protected void d(aqu $$0, cfe $$1, long $$2) {
        $$1.dT().b(ccs.r);
        $$1.dT().b(ccs.m);
        $$1.dT().b(ccs.n);
        this.j = 0L;
    }

    private cfe a(cfe $$0) {
        return (cfe)$$0.dT().c(ccs.r).get();
    }

    private boolean b(cfe $$0) {
        buq<bsl> $$1 = $$0.dT();
        return $$1.a(ccs.r) && $$1.c(ccs.r).get().am() == this.f;
    }

    private Optional<? extends cfe> c(cfe $$0) {
        return $$0.dT().c(ccs.h).get().a((btn $$1) -> {
            cfe $$2;
            return $$1.am() == this.f && $$1 instanceof cfe && $$0.a($$2 = (cfe)$$1) && !$$2.gh();
        }).map(cfe.class::cast);
    }

    @Override
    protected /* synthetic */ boolean a(aqu aqu2, btn btn2, long l2) {
        return this.b(aqu2, (cfe)btn2, l2);
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.d(aqu2, (cfe)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.a(aqu2, (cfe)btn2, l2);
    }
}

