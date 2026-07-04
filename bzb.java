/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class bzb<E extends cmb>
extends bvh<E> {
    public bzb(int $$0) {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.aC, (Object)((Object)cct.a), ccs.m, (Object)((Object)cct.b), ccs.n, (Object)((Object)cct.c)), $$0);
    }

    @Override
    protected boolean a(aqu $$0, E $$1, long $$2) {
        return true;
    }

    @Override
    protected void b(aqu $$0, E $$1, long $$2) {
        ((bsr)$$1).b(bua.n);
        ((bsr)$$1).a(avp.BM, 5.0f, 1.0f);
    }

    @Override
    protected void c(aqu $$0, E $$1, long $$2) {
        if (((bsr)$$1).c(bua.n)) {
            ((bsr)$$1).b(bua.a);
        }
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.c(aqu2, (cmb)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (E)((cmb)btn2), l2);
    }
}

