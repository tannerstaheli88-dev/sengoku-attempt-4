/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class bwm
extends bvh<cmk> {
    private final float c;

    public bwm(float $$0) {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.m, (Object)((Object)cct.c), ccs.n, (Object)((Object)cct.c)), Integer.MAX_VALUE);
        this.c = $$0;
    }

    @Override
    protected boolean a(aqu $$0, cmk $$1) {
        cmx $$2 = $$1.gk();
        return $$1.bE() && $$2 != null && !$$1.bf() && !$$1.U && $$1.g((bsr)$$2) <= 16.0 && $$2.cd != null;
    }

    @Override
    protected boolean a(aqu $$0, cmk $$1, long $$2) {
        return this.a($$0, $$1);
    }

    @Override
    protected void b(aqu $$0, cmk $$1, long $$2) {
        this.a($$1);
    }

    @Override
    protected void c(aqu $$0, cmk $$1, long $$2) {
        buq<cmk> $$3 = $$1.dT();
        $$3.b(ccs.m);
        $$3.b(ccs.n);
    }

    @Override
    protected void d(aqu $$0, cmk $$1, long $$2) {
        this.a($$1);
    }

    @Override
    protected boolean a(long $$0) {
        return false;
    }

    private void a(cmk $$0) {
        buq<cmk> $$1 = $$0.dT();
        $$1.a(ccs.m, new ccv(new bvs($$0.gk(), false), this.c, 2));
        $$1.a(ccs.n, new bvs($$0.gk(), true));
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.c(aqu2, (cmk)btn2, l2);
    }

    @Override
    protected /* synthetic */ void c(aqu aqu2, btn btn2, long l2) {
        this.d(aqu2, (cmk)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (cmk)btn2, l2);
    }
}

