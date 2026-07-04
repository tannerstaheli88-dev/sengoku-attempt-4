/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class cld
extends bvh<ckz> {
    private static final int c = 4;
    private static final int d = 256;
    private static final int e = 5;
    private static final int f = 4;
    private static final float g = 0.7f;
    private static final int h = Math.round(15.0f);
    private static final int i = Math.round(4.0f);
    private static final int j = Math.round(10.0f);

    @VisibleForTesting
    public cld() {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.o, (Object)((Object)cct.a), ccs.aY, (Object)((Object)cct.b), ccs.aW, (Object)((Object)cct.b), ccs.aX, (Object)((Object)cct.b), ccs.aV, (Object)((Object)cct.a), ccs.m, (Object)((Object)cct.b), ccs.ba, (Object)((Object)cct.b)), h + 1 + i);
    }

    @Override
    protected boolean a(aqu $$0, ckz $$12) {
        if ($$12.at() != bua.a) {
            return false;
        }
        return $$12.dT().c(ccs.o).map($$1 -> cld.b($$12, $$1)).map($$1 -> {
            if (!$$1.booleanValue()) {
                $$12.dT().b(ccs.aV);
            }
            return $$1;
        }).orElse(false);
    }

    @Override
    protected boolean a(aqu $$0, ckz $$1, long $$2) {
        return $$1.dT().a(ccs.o) && $$1.dT().a(ccs.aV);
    }

    @Override
    protected void b(aqu $$0, ckz $$12, long $$2) {
        $$12.dT().c(ccs.o).ifPresent($$1 -> $$12.b(bua.q));
        $$12.dT().a(ccs.aW, azs.a, h);
        $$12.a(avp.cG, 1.0f, 1.0f);
    }

    @Override
    protected void c(aqu $$0, ckz $$1, long $$2) {
        if ($$1.at() == bua.q) {
            $$1.b(bua.a);
        }
        $$1.dT().a(ccs.aY, azs.a, j);
        $$1.dT().b(ccs.aV);
    }

    @Override
    protected void d(aqu $$0, ckz $$1, long $$2) {
        buq<ckz> $$3 = $$1.dT();
        btn $$4 = $$3.c(ccs.o).orElse(null);
        if ($$4 == null) {
            return;
        }
        $$1.a(ff.a.b, $$4.dm());
        if ($$3.c(ccs.aW).isPresent() || $$3.c(ccs.aX).isPresent()) {
            return;
        }
        $$3.a(ccs.aX, azs.a, i);
        if (cld.a($$1, $$4)) {
            double $$5 = $$4.dt() - $$1.dt();
            double $$6 = $$4.e($$4.bS() ? 0.8 : 0.3) - $$1.e(0.5);
            double $$7 = $$4.dz() - $$1.dz();
            cog $$8 = new cog($$1, (dcw)$$0);
            $$1.a(avp.cJ, 1.5f, 1.0f);
            $$8.c($$5, $$6, $$7, 0.7f, 5 - $$0.al().a() * 4);
            $$0.b($$8);
        }
    }

    @VisibleForTesting
    public static boolean a(ckz $$0, btn $$1) {
        exc $$3;
        exc $$2 = $$0.g(1.0f);
        return $$2.b($$3 = $$1.dm().d($$0.dm()).d()) > 0.5;
    }

    private static boolean b(ckz $$0, btn $$1) {
        double $$2 = $$0.dm().g($$1.dm());
        return $$2 > 4.0 && $$2 < 256.0;
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.c(aqu2, (ckz)btn2, l2);
    }

    @Override
    protected /* synthetic */ void c(aqu aqu2, btn btn2, long l2) {
        this.d(aqu2, (ckz)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (ckz)btn2, l2);
    }
}

