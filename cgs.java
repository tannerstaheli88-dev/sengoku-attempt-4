/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class cgs
extends bvh<cgq> {
    public cgs() {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.N, (Object)((Object)cct.a), ccs.y, (Object)((Object)cct.a)), 200);
    }

    @Override
    protected boolean a(aqu $$0, cgq $$1) {
        return $$1.bi();
    }

    @Override
    protected boolean a(aqu $$0, cgq $$1, long $$2) {
        return $$1.bi() && $$1.dT().a(ccs.N);
    }

    @Override
    protected void b(aqu $$0, cgq $$1, long $$2) {
        buq<cgq> $$3 = $$1.dT();
        $$3.b(ccs.m);
        $$3.b(ccs.n);
        $$1.b(new brz(bsb.j, 200, 0));
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (cgq)btn2, l2);
    }
}

