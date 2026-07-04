/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.collect.Lists
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  javax.annotation.Nullable
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;

public class clc
extends bvh<ckz> {
    private static final int c = 4;
    private static final int d = 10;
    private static final int e = 2;
    private static final int f = Math.round(10.0f);
    private static final float g = 1.4f;
    private static final ObjectArrayList<Integer> h = new ObjectArrayList((Collection)Lists.newArrayList((Object[])new Integer[]{40, 55, 60, 75, 80}));

    @VisibleForTesting
    public clc() {
        super(Map.of(ccs.o, cct.a, ccs.aU, cct.b, ccs.aZ, cct.c, ccs.ba, cct.c, ccs.aV, cct.b, ccs.m, cct.b, ccs.bb, cct.c), 200);
    }

    public static boolean a(aqu $$0, ckz $$1) {
        if (!$$1.aF() && !$$1.bf()) {
            return false;
        }
        if (byb.a($$1)) {
            return false;
        }
        if ($$1.dT().a(ccs.ba, cct.a)) {
            return true;
        }
        btn $$2 = $$1.dT().c(ccs.o).orElse(null);
        if ($$2 == null) {
            return false;
        }
        if (clc.a($$1, $$2)) {
            $$1.dT().b(ccs.o);
            return false;
        }
        if (clc.b($$1, $$2)) {
            return false;
        }
        if (!clc.c($$0, $$1)) {
            return false;
        }
        jd $$3 = clc.a((btn)$$1, clb.a($$2, $$1.dR()));
        if ($$3 == null) {
            return false;
        }
        dtc $$4 = $$0.a_($$3.e());
        if ($$1.am().a($$4)) {
            return false;
        }
        if (!clb.a($$1, $$3.b()) && !clb.a($$1, $$3.b(4).b())) {
            return false;
        }
        $$1.dT().a(ccs.ba, $$3);
        return true;
    }

    protected boolean b(aqu $$0, ckz $$1) {
        return clc.a($$0, $$1);
    }

    @Override
    protected boolean a(aqu $$0, ckz $$1, long $$2) {
        return $$1.at() != bua.a && !$$1.dT().a(ccs.aU);
    }

    @Override
    protected void b(aqu $$0, ckz $$12, long $$2) {
        if ($$12.dT().a(ccs.aZ, cct.b)) {
            $$12.dT().a(ccs.aZ, azs.a, f);
        }
        $$12.b(bua.r);
        $$0.a(null, $$12, avp.cE, avq.f, 1.0f, 1.0f);
        $$12.dT().c(ccs.ba).ifPresent($$1 -> $$12.a(ff.a.b, $$1.b()));
    }

    @Override
    protected void c(aqu $$0, ckz $$12, long $$2) {
        boolean $$3 = $$12.bf();
        if (!$$3 && $$12.dT().a(ccs.bb, cct.a)) {
            $$12.dT().b(ccs.bb);
        }
        if (clc.a($$12)) {
            exc $$4 = $$12.dT().c(ccs.ba).flatMap($$1 -> clc.a($$12, $$12.dR(), exc.c($$1))).orElse(null);
            if ($$4 == null) {
                $$12.b(bua.a);
                return;
            }
            if ($$3) {
                $$12.dT().a(ccs.bb, azs.a);
            }
            $$12.a(avp.cK, 1.0f, 1.0f);
            $$12.b(bua.g);
            $$12.t($$12.aY);
            $$12.r(true);
            $$12.i($$4);
        } else if (clc.b($$12)) {
            $$12.a(avp.cL, 1.0f, 1.0f);
            $$12.b(bua.a);
            $$12.r(false);
            boolean $$5 = $$12.dT().a(ccs.x);
            $$12.dT().a(ccs.aU, azs.a, $$5 ? 2L : 10L);
            $$12.dT().a(ccs.aV, azs.a, 100L);
        }
    }

    @Override
    protected void d(aqu $$0, ckz $$1, long $$2) {
        if ($$1.at() == bua.g || $$1.at() == bua.r) {
            $$1.b(bua.a);
        }
        $$1.dT().b(ccs.ba);
        $$1.dT().b(ccs.aZ);
        $$1.dT().b(ccs.bb);
    }

    private static boolean a(ckz $$0) {
        return $$0.dT().c(ccs.aZ).isEmpty() && $$0.at() == bua.r;
    }

    private static boolean b(ckz $$0) {
        boolean $$1 = $$0.at() == bua.g;
        boolean $$2 = $$0.aF();
        boolean $$3 = $$0.bf() && $$0.dT().a(ccs.bb, cct.b);
        return $$1 && ($$2 || $$3);
    }

    @Nullable
    private static jd a(btn $$0, exc $$1) {
        dcf $$2 = new dcf($$1, $$1.a(ji.a, 10.0), dcf.a.a, dcf.b.a, $$0);
        ewy $$3 = $$0.dO().a($$2);
        if (((exa)$$3).c() == exa.a.b) {
            return jd.a($$3.e()).d();
        }
        dcf $$4 = new dcf($$1, $$1.a(ji.b, 10.0), dcf.a.a, dcf.b.a, $$0);
        ewy $$5 = $$0.dO().a($$4);
        if (((exa)$$5).c() == exa.a.b) {
            return jd.a($$5.e()).d();
        }
        return null;
    }

    private static boolean a(ckz $$0, btn $$1) {
        return !$$1.a((bsr)$$0, 24.0);
    }

    private static boolean b(ckz $$0, btn $$1) {
        return $$1.f((bsr)$$0) - 4.0f <= 0.0f;
    }

    private static boolean c(aqu $$0, ckz $$1) {
        jd $$2 = $$1.do();
        for (int $$3 = 1; $$3 <= 4; ++$$3) {
            jd $$4 = $$2.a(ji.b, $$3);
            if ($$0.a_($$4).i() || $$0.b_($$4).a(awk.a)) continue;
            return false;
        }
        return true;
    }

    private static Optional<exc> a(ckz $$0, ayw $$1, exc $$2) {
        List<Integer> $$3 = ad.a(h, $$1);
        for (int $$4 : $$3) {
            Optional<exc> $$5 = bwl.a($$0, $$2, 1.4f, $$4, false);
            if (!$$5.isPresent()) continue;
            return $$5;
        }
        return Optional.empty();
    }

    @Override
    protected /* synthetic */ boolean a(aqu aqu2, btn btn2) {
        return this.b(aqu2, (ckz)btn2);
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.d(aqu2, (ckz)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (ckz)btn2, l2);
    }
}

