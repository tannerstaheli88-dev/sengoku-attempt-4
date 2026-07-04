/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class csv
extends cul
implements ctg {
    private final epd a;

    public csv(epd $$0, cul.a $$1) {
        super($$1);
        this.a = $$0;
    }

    @Override
    public bqs<cuq> a(dcw $$0, cmx $$12, bqq $$2) {
        cuq $$3 = $$12.b($$2);
        ewy $$4 = csv.a($$0, $$12, this.a == epf.a ? dcf.b.b : dcf.b.a);
        if ($$4.c() == exa.a.a) {
            return bqs.c($$3);
        }
        if ($$4.c() == exa.a.b) {
            jd $$13;
            jd $$5 = $$4.a();
            ji $$6 = $$4.b();
            jd $$7 = $$5.a($$6);
            if (!$$0.a($$12, $$5) || !$$12.a($$7, $$6, $$3)) {
                return bqs.d($$3);
            }
            if (this.a == epf.a) {
                dgf $$9;
                cuq $$10;
                dtc $$8 = $$0.a_($$5);
                dfy dfy2 = $$8.b();
                if (dfy2 instanceof dgf && !($$10 = ($$9 = (dgf)((Object)dfy2)).a($$12, $$0, $$5, $$8)).e()) {
                    $$12.b(avz.c.b(this));
                    $$9.aw_().ifPresent($$1 -> $$12.a((avo)$$1, 1.0f, 1.0f));
                    $$0.a((bsr)$$12, dxz.y, $$5);
                    cuq $$11 = cus.a($$3, $$12, $$10);
                    if (!$$0.B) {
                        an.k.a((aqv)$$12, $$10);
                    }
                    return bqs.a($$11, $$0.x_());
                }
                return bqs.d($$3);
            }
            dtc $$122 = $$0.a_($$5);
            jd jd2 = $$13 = $$122.b() instanceof dkp && this.a == epf.c ? $$5 : $$7;
            if (this.a($$12, $$0, $$13, $$4)) {
                this.a($$12, $$0, $$3, $$13);
                if ($$12 instanceof aqv) {
                    an.z.a((aqv)$$12, $$13, $$3);
                }
                $$12.b(avz.c.b(this));
                cuq $$14 = cus.a($$3, $$12, csv.a($$3, $$12));
                return bqs.a($$14, $$0.x_());
            }
            return bqs.d($$3);
        }
        return bqs.c($$3);
    }

    public static cuq a(cuq $$0, cmx $$1) {
        if (!$$1.fL()) {
            return new cuq(cut.qy);
        }
        return $$0;
    }

    @Override
    public void a(@Nullable cmx $$0, dcw $$1, cuq $$2, jd $$3) {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean a(@Nullable cmx $$0, dcw $$1, jd $$2, @Nullable ewy $$3) {
        dkp $$9;
        boolean $$10;
        epd epd2 = this.a;
        if (!(epd2 instanceof epc)) {
            return false;
        }
        epc $$4 = (epc)epd2;
        dtc $$6 = $$1.a_($$2);
        dfy $$7 = $$6.b();
        boolean $$8 = $$6.a(this.a);
        boolean bl2 = $$10 = $$6.i() || $$8 || $$7 instanceof dkp && ($$9 = (dkp)((Object)$$7)).a($$0, $$1, $$2, $$6, this.a);
        if (!$$10) {
            return $$3 != null && this.a($$0, $$1, $$3.a().a($$3.b()), null);
        }
        if ($$1.D_().i() && this.a.a(awk.a)) {
            int $$11 = $$2.u();
            int $$12 = $$2.v();
            int $$13 = $$2.w();
            $$1.a($$0, $$2, avp.iU, avq.e, 0.5f, 2.6f + ($$1.z.i() - $$1.z.i()) * 0.8f);
            for (int $$14 = 0; $$14 < 8; ++$$14) {
                $$1.a(lm.X, (double)$$11 + Math.random(), (double)$$12 + Math.random(), (double)$$13 + Math.random(), 0.0, 0.0, 0.0);
            }
            return true;
        }
        if ($$7 instanceof dkp) {
            dkp $$15 = (dkp)((Object)$$7);
            if (this.a == epf.c) {
                void $$5;
                $$15.a($$1, $$2, $$6, $$5.a(false));
                this.a($$0, (dcx)$$1, $$2);
                return true;
            }
        }
        if (!$$1.B && $$8 && !$$6.k()) {
            $$1.b($$2, true);
        }
        if ($$1.a($$2, this.a.g().g(), 11) || $$6.u().b()) {
            this.a($$0, (dcx)$$1, $$2);
            return true;
        }
        return false;
    }

    protected void a(@Nullable cmx $$0, dcx $$1, jd $$2) {
        avo $$3 = this.a.a(awk.b) ? avp.df : avp.dc;
        $$1.a($$0, $$2, $$3, avq.e, 1.0f, 1.0f);
        $$1.a((bsr)$$0, dxz.z, $$2);
    }
}

