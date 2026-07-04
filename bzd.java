/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class bzd
extends bvh<cmb> {
    private static final int c = 25;
    private static final int d = 20;

    public bzd() {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.ay, (Object)((Object)cct.a), ccs.o, (Object)((Object)cct.b), ccs.aF, (Object)((Object)cct.c), ccs.aD, (Object)((Object)cct.c)), cmc.b);
    }

    protected void a(aqu $$0, cmb $$1, long $$2) {
        buq<cmb> $$3 = $$1.dT();
        $$3.a(ccs.aD, azs.a, 25L);
        $$3.b(ccs.m);
        btn $$4 = $$1.dT().c(ccs.ay).get();
        bvj.a((btn)$$1, $$4);
        $$1.b(bua.l);
        $$1.a((bsr)$$4, 20, false);
    }

    protected boolean b(aqu $$0, cmb $$1, long $$2) {
        return true;
    }

    @Override
    protected void c(aqu $$0, cmb $$1, long $$2) {
        if ($$1.dT().a(ccs.aD) || $$1.dT().a(ccs.aF)) {
            return;
        }
        $$1.dT().a(ccs.aF, azs.a, cmc.b - 25);
        $$1.a(avp.BU, 3.0f, 1.0f);
    }

    @Override
    protected void d(aqu $$0, cmb $$1, long $$2) {
        if ($$1.c(bua.l)) {
            $$1.b(bua.a);
        }
        $$1.dT().c(ccs.ay).ifPresent($$1::j);
        $$1.dT().b(ccs.ay);
    }

    @Override
    protected /* synthetic */ boolean a(aqu aqu2, btn btn2, long l2) {
        return this.b(aqu2, (cmb)btn2, l2);
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.d(aqu2, (cmb)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.a(aqu2, (cmb)btn2, l2);
    }
}

