/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class bzh
extends bvh<cmb> {
    private static final int d = 15;
    private static final int e = 20;
    private static final double f = 0.5;
    private static final double g = 2.5;
    public static final int c = 40;
    private static final int h = ayo.c(34.0);
    private static final int i = ayo.f(60.0f);

    public bzh() {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.o, (Object)((Object)cct.a), ccs.aJ, (Object)((Object)cct.b), ccs.aK, (Object)((Object)cct.c), ccs.aL, (Object)((Object)cct.c)), i);
    }

    @Override
    protected boolean a(aqu $$0, cmb $$1) {
        return $$1.a((bsr)$$1.dT().c(ccs.o).get(), 15.0, 20.0);
    }

    @Override
    protected boolean a(aqu $$0, cmb $$1, long $$2) {
        return true;
    }

    @Override
    protected void b(aqu $$0, cmb $$1, long $$2) {
        $$1.dT().a(ccs.p, true, i);
        $$1.dT().a(ccs.aL, azs.a, h);
        $$0.a((bsr)$$1, (byte)62);
        $$1.a(avp.BX, 3.0f, 1.0f);
    }

    @Override
    protected void c(aqu $$0, cmb $$12, long $$22) {
        $$12.dT().c(ccs.o).ifPresent($$1 -> $$12.I().a($$1.dm()));
        if ($$12.dT().a(ccs.aL) || $$12.dT().a(ccs.aK)) {
            return;
        }
        $$12.dT().a(ccs.aK, azs.a, i - h);
        $$12.dT().c(ccs.o).filter($$12::c).filter($$1 -> $$12.a((bsr)$$1, 15.0, 20.0)).ifPresent($$2 -> {
            exc $$3 = $$12.dm().e($$12.dl().b(bss.d, 0, $$12.dE()));
            exc $$4 = $$2.by().d($$3);
            exc $$5 = $$4.d();
            int $$6 = ayo.a($$4.f()) + 7;
            for (int $$7 = 1; $$7 < $$6; ++$$7) {
                exc $$8 = $$3.e($$5.a((double)$$7));
                $$0.a(lm.B, $$8.c, $$8.d, $$8.e, 1, 0.0, 0.0, 0.0, 0.0);
            }
            $$12.a(avp.BW, 3.0f, 1.0f);
            if ($$2.a($$0.aj().e($$12), 10.0f)) {
                double $$9 = 0.5 * (1.0 - $$2.g(buw.p));
                double $$10 = 2.5 * (1.0 - $$2.g(buw.p));
                $$2.j($$5.a() * $$10, $$5.b() * $$9, $$5.c() * $$10);
            }
        });
    }

    @Override
    protected void d(aqu $$0, cmb $$1, long $$2) {
        bzh.a((btn)$$1, 40);
    }

    public static void a(btn $$0, int $$1) {
        $$0.dT().a(ccs.aJ, azs.a, $$1);
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.d(aqu2, (cmb)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (cmb)btn2, l2);
    }
}

