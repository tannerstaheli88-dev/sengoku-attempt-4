/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class bzg<E extends cmb>
extends bvh<E> {
    private static final double c = 6.0;
    private static final double d = 20.0;

    public bzg(int $$0) {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.aB, (Object)((Object)cct.a), ccs.o, (Object)((Object)cct.b), ccs.m, (Object)((Object)cct.b), ccs.n, (Object)((Object)cct.c), ccs.B, (Object)((Object)cct.c), ccs.az, (Object)((Object)cct.c), ccs.aG, (Object)((Object)cct.c)), $$0);
    }

    @Override
    protected boolean a(aqu $$0, E $$1, long $$2) {
        return true;
    }

    @Override
    protected void b(aqu $$0, E $$1, long $$2) {
        ((bsr)$$1).a(avp.BV, 5.0f, 1.0f);
    }

    @Override
    protected void c(aqu $$0, E $$12, long $$2) {
        if (((bsr)$$12).c(bua.m)) {
            ((bsr)$$12).b(bua.a);
        }
        ((cmb)$$12).dT().b(ccs.aB);
        ((cmb)$$12).dT().c(ccs.B).filter(arg_0 -> $$12.c(arg_0)).ifPresent($$1 -> {
            if ($$12.a((bsr)$$1, 6.0, 20.0)) {
                $$12.e((bsr)$$1);
            }
            if (!$$12.dT().a(ccs.az)) {
                cmc.a($$12, $$1.do());
            }
        });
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

