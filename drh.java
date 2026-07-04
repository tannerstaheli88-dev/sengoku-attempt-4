/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.List;
import java.util.function.BooleanSupplier;
import javax.annotation.Nullable;

public class drh
extends drn
implements drg {
    public static final int d = 8;
    public static final int e = 5;
    private static final int[][] f = new int[54][];
    private jv<cuq> g = jv.a(5, cuq.l);
    private int h = -1;
    private long i;
    private ji j;

    public drh(jd $$0, dtc $$1) {
        super(dqj.r, $$0, $$1);
        this.j = $$1.c(djt.b);
    }

    @Override
    protected void a(ub $$0, jo.a $$1) {
        super.a($$0, $$1);
        this.g = jv.a(this.b(), cuq.l);
        if (!this.b_($$0)) {
            bql.b($$0, this.g, $$1);
        }
        this.h = $$0.h("TransferCooldown");
    }

    @Override
    protected void b(ub $$0, jo.a $$1) {
        super.b($$0, $$1);
        if (!this.c_($$0)) {
            bql.a($$0, this.g, $$1);
        }
        $$0.a("TransferCooldown", this.h);
    }

    @Override
    public int b() {
        return this.g.size();
    }

    @Override
    public cuq a(int $$0, int $$1) {
        this.e_((cmx)null);
        return bql.a(this.j(), $$0, $$1);
    }

    @Override
    public void a(int $$0, cuq $$1) {
        this.e_((cmx)null);
        this.j().set($$0, $$1);
        $$1.f(this.e_($$1));
    }

    @Override
    public void c(dtc $$0) {
        super.c($$0);
        this.j = $$0.c(djt.b);
    }

    @Override
    protected wz k() {
        return wz.c("container.hopper");
    }

    public static void a(dcw $$0, jd $$1, dtc $$2, drh $$3) {
        --$$3.h;
        $$3.i = $$0.Z();
        if (!$$3.u()) {
            $$3.d(0);
            drh.a($$0, $$1, $$2, $$3, () -> drh.a($$0, (drg)$$3));
        }
    }

    private static boolean a(dcw $$0, jd $$1, dtc $$2, drh $$3, BooleanSupplier $$4) {
        if ($$0.B) {
            return false;
        }
        if (!$$3.u() && $$2.c(djt.c).booleanValue()) {
            boolean $$5 = false;
            if (!$$3.c()) {
                $$5 = drh.a($$0, $$1, $$3);
            }
            if (!$$3.l()) {
                $$5 |= $$4.getAsBoolean();
            }
            if ($$5) {
                $$3.d(8);
                drh.a($$0, $$1, $$2);
                return true;
            }
        }
        return false;
    }

    private boolean l() {
        for (cuq $$0 : this.g) {
            if (!$$0.e() && $$0.H() == $$0.j()) continue;
            return false;
        }
        return true;
    }

    private static boolean a(dcw $$0, jd $$1, drh $$2) {
        bqk $$3 = drh.b($$0, $$1, $$2);
        if ($$3 == null) {
            return false;
        }
        ji $$4 = $$2.j.g();
        if (drh.b($$3, $$4)) {
            return false;
        }
        for (int $$5 = 0; $$5 < $$2.b(); ++$$5) {
            cuq $$6 = $$2.a($$5);
            if ($$6.e()) continue;
            int $$7 = $$6.H();
            cuq $$8 = drh.a((bqk)$$2, $$3, $$2.a($$5, 1), $$4);
            if ($$8.e()) {
                $$3.e();
                return true;
            }
            $$6.e($$7);
            if ($$7 != 1) continue;
            $$2.a($$5, $$6);
        }
        return false;
    }

    private static int[] a(bqk $$0, ji $$1) {
        if ($$0 instanceof brd) {
            brd $$2 = (brd)$$0;
            return $$2.a($$1);
        }
        int $$3 = $$0.b();
        if ($$3 < f.length) {
            int[] $$4 = f[$$3];
            if ($$4 != null) {
                return $$4;
            }
            int[] $$5 = drh.c($$3);
            drh.f[$$3] = $$5;
            return $$5;
        }
        return drh.c($$3);
    }

    private static int[] c(int $$0) {
        int[] $$1 = new int[$$0];
        for (int $$2 = 0; $$2 < $$1.length; ++$$2) {
            $$1[$$2] = $$2;
        }
        return $$1;
    }

    private static boolean b(bqk $$0, ji $$1) {
        int[] $$2;
        for (int $$3 : $$2 = drh.a($$0, $$1)) {
            cuq $$4 = $$0.a($$3);
            if ($$4.H() >= $$4.j()) continue;
            return false;
        }
        return true;
    }

    public static boolean a(dcw $$0, drg $$1) {
        boolean $$7;
        dtc $$3;
        jd $$2 = jd.a($$1.H(), $$1.I() + 1.0, $$1.J());
        bqk $$4 = drh.a($$0, $$1, $$2, $$3 = $$0.a_($$2));
        if ($$4 != null) {
            ji $$5 = ji.a;
            for (int $$6 : drh.a($$4, $$5)) {
                if (!drh.a($$1, $$4, $$6, $$5)) continue;
                return true;
            }
            return false;
        }
        boolean bl2 = $$7 = $$1.K() && $$3.r($$0, $$2) && !$$3.a(awe.cA);
        if (!$$7) {
            for (cjh $$8 : drh.b($$0, $$1)) {
                if (!drh.a((bqk)$$1, $$8)) continue;
                return true;
            }
        }
        return false;
    }

    private static boolean a(drg $$0, bqk $$1, int $$2, ji $$3) {
        cuq $$4 = $$1.a($$2);
        if (!$$4.e() && drh.a($$0, $$1, $$4, $$2, $$3)) {
            int $$5 = $$4.H();
            cuq $$6 = drh.a($$1, (bqk)$$0, $$1.a($$2, 1), null);
            if ($$6.e()) {
                $$1.e();
                return true;
            }
            $$4.e($$5);
            if ($$5 == 1) {
                $$1.a($$2, $$4);
            }
        }
        return false;
    }

    public static boolean a(bqk $$0, cjh $$1) {
        boolean $$2 = false;
        cuq $$3 = $$1.p().s();
        cuq $$4 = drh.a(null, $$0, $$3, null);
        if ($$4.e()) {
            $$2 = true;
            $$1.a(cuq.l);
            $$1.aq();
        } else {
            $$1.a($$4);
        }
        return $$2;
    }

    /*
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static cuq a(@Nullable bqk $$0, bqk $$1, cuq $$2, @Nullable ji $$3) {
        if ($$1 instanceof brd) {
            brd $$4 = (brd)$$1;
            if ($$3 != null) {
                int[] $$5 = $$4.a($$3);
                int $$6 = 0;
                while ($$6 < $$5.length) {
                    if ($$2.e()) return $$2;
                    $$2 = drh.b($$0, $$1, $$2, $$5[$$6], $$3);
                    ++$$6;
                }
                return $$2;
            }
        }
        int $$7 = $$1.b();
        int $$8 = 0;
        while ($$8 < $$7) {
            if ($$2.e()) return $$2;
            $$2 = drh.b($$0, $$1, $$2, $$8, $$3);
            ++$$8;
        }
        return $$2;
    }

    private static boolean a(bqk $$0, cuq $$1, int $$2, @Nullable ji $$3) {
        brd $$4;
        if (!$$0.b($$2, $$1)) {
            return false;
        }
        return !($$0 instanceof brd) || ($$4 = (brd)$$0).a($$2, $$1, $$3);
    }

    private static boolean a(bqk $$0, bqk $$1, cuq $$2, int $$3, ji $$4) {
        brd $$5;
        if (!$$1.a($$0, $$3, $$2)) {
            return false;
        }
        return !($$1 instanceof brd) || ($$5 = (brd)$$1).b($$3, $$2, $$4);
    }

    private static cuq b(@Nullable bqk $$0, bqk $$1, cuq $$2, int $$3, @Nullable ji $$4) {
        cuq $$5 = $$1.a($$3);
        if (drh.a($$1, $$2, $$3, $$4)) {
            boolean $$6 = false;
            boolean $$7 = $$1.c();
            if ($$5.e()) {
                $$1.a($$3, $$2);
                $$2 = cuq.l;
                $$6 = true;
            } else if (drh.a($$5, $$2)) {
                int $$8 = $$2.j() - $$5.H();
                int $$9 = Math.min($$2.H(), $$8);
                $$2.h($$9);
                $$5.g($$9);
                boolean bl2 = $$6 = $$9 > 0;
            }
            if ($$6) {
                drh $$10;
                if ($$7 && $$1 instanceof drh && !($$10 = (drh)$$1).v()) {
                    int $$11 = 0;
                    if ($$0 instanceof drh) {
                        drh $$12 = (drh)$$0;
                        if ($$10.i >= $$12.i) {
                            $$11 = 1;
                        }
                    }
                    $$10.d(8 - $$11);
                }
                $$1.e();
            }
        }
        return $$2;
    }

    @Nullable
    private static bqk b(dcw $$0, jd $$1, drh $$2) {
        return drh.a($$0, $$1.a($$2.j));
    }

    @Nullable
    private static bqk a(dcw $$0, drg $$1, jd $$2, dtc $$3) {
        return drh.a($$0, $$2, $$3, $$1.H(), $$1.I() + 1.0, $$1.J());
    }

    public static List<cjh> b(dcw $$0, drg $$1) {
        ewx $$2 = $$1.am_().d($$1.H() - 0.5, $$1.I() - 0.5, $$1.J() - 0.5);
        return $$0.a(cjh.class, $$2, bsw.a);
    }

    @Nullable
    public static bqk a(dcw $$0, jd $$1) {
        return drh.a($$0, $$1, $$0.a_($$1), (double)$$1.u() + 0.5, (double)$$1.v() + 0.5, (double)$$1.w() + 0.5);
    }

    @Nullable
    private static bqk a(dcw $$0, jd $$1, dtc $$2, double $$3, double $$4, double $$5) {
        bqk $$6 = drh.b($$0, $$1, $$2);
        if ($$6 == null) {
            $$6 = drh.a($$0, $$3, $$4, $$5);
        }
        return $$6;
    }

    @Nullable
    private static bqk b(dcw $$0, jd $$1, dtc $$2) {
        dqh $$4;
        dfy $$3 = $$2.b();
        if ($$3 instanceof bre) {
            return ((bre)((Object)$$3)).a($$2, $$0, $$1);
        }
        if ($$2.t() && ($$4 = $$0.c_($$1)) instanceof bqk) {
            bqk $$5 = (bqk)((Object)$$4);
            if ($$5 instanceof dqo && $$3 instanceof dhb) {
                $$5 = dhb.a((dhb)$$3, $$2, $$0, $$1, true);
            }
            return $$5;
        }
        return null;
    }

    @Nullable
    private static bqk a(dcw $$0, double $$1, double $$2, double $$3) {
        List<bsr> $$4 = $$0.a((bsr)null, new ewx($$1 - 0.5, $$2 - 0.5, $$3 - 0.5, $$1 + 0.5, $$2 + 0.5, $$3 + 0.5), bsw.d);
        if (!$$4.isEmpty()) {
            return (bqk)((Object)$$4.get($$0.z.a($$4.size())));
        }
        return null;
    }

    private static boolean a(cuq $$0, cuq $$1) {
        return $$0.H() <= $$0.j() && cuq.c($$0, $$1);
    }

    @Override
    public double H() {
        return (double)this.o.u() + 0.5;
    }

    @Override
    public double I() {
        return (double)this.o.v() + 0.5;
    }

    @Override
    public double J() {
        return (double)this.o.w() + 0.5;
    }

    @Override
    public boolean K() {
        return true;
    }

    private void d(int $$0) {
        this.h = $$0;
    }

    private boolean u() {
        return this.h > 0;
    }

    private boolean v() {
        return this.h > 8;
    }

    @Override
    protected jv<cuq> j() {
        return this.g;
    }

    @Override
    protected void a(jv<cuq> $$0) {
        this.g = $$0;
    }

    public static void a(dcw $$0, jd $$1, dtc $$2, bsr $$3, drh $$4) {
        cjh $$5;
        if ($$3 instanceof cjh && !($$5 = (cjh)$$3).p().e() && $$3.cK().d(-$$1.u(), -$$1.v(), -$$1.w()).c($$4.am_())) {
            drh.a($$0, $$1, $$2, $$4, () -> drh.a((bqk)$$4, $$5));
        }
    }

    @Override
    protected cpu a(int $$0, cmw $$1) {
        return new cqu($$0, $$1, this);
    }
}

