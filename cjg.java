/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class cjg
extends bsr {
    private static final Logger g = LogUtils.getLogger();
    private dtc h = dga.I.o();
    public int b;
    public boolean c = true;
    private boolean i;
    private boolean j;
    private int k = 40;
    private float l;
    @Nullable
    public ub d;
    public boolean e;
    protected static final ajw<jd> f = aka.a(cjg.class, ajy.o);

    public cjg(bsx<? extends cjg> $$0, dcw $$1) {
        super($$0, $$1);
    }

    private cjg(dcw $$0, double $$1, double $$2, double $$3, dtc $$4) {
        this((bsx<? extends cjg>)bsx.O, $$0);
        this.h = $$4;
        this.J = true;
        this.a_($$1, $$2, $$3);
        this.i(exc.b);
        this.L = $$1;
        this.M = $$2;
        this.N = $$3;
        this.a(this.do());
    }

    public static cjg a(dcw $$0, jd $$1, dtc $$2) {
        cjg $$3 = new cjg($$0, (double)$$1.u() + 0.5, $$1.v(), (double)$$1.w() + 0.5, $$2.b(dts.C) ? (dtc)$$2.a(dts.C, false) : $$2);
        $$0.a($$1, $$2.u().g(), 3);
        $$0.b($$3);
        return $$3;
    }

    @Override
    public boolean cu() {
        return false;
    }

    public void a(jd $$0) {
        this.ao.a(f, $$0);
    }

    public jd p() {
        return this.ao.a(f);
    }

    @Override
    protected bsr.b bc() {
        return bsr.b.a;
    }

    @Override
    protected void a(aka.a $$0) {
        $$0.a(f, jd.c);
    }

    @Override
    public boolean bA() {
        return !this.dJ();
    }

    @Override
    protected double aZ() {
        return 0.04;
    }

    @Override
    public void l() {
        if (this.h.i()) {
            this.aq();
            return;
        }
        dfy $$0 = this.h.b();
        ++this.b;
        this.bb();
        this.a(bts.a, this.dr());
        this.bP();
        if (!this.dO().B && (this.bE() || this.e)) {
            ewy $$5;
            jd $$1 = this.do();
            boolean $$2 = this.h.b() instanceof dhk;
            boolean $$3 = $$2 && this.dO().b_($$1).a(awk.a);
            double $$4 = this.dr().g();
            if ($$2 && $$4 > 1.0 && ($$5 = this.dO().a(new dcf(new exc(this.L, this.M, this.N), this.dm(), dcf.a.a, dcf.b.b, this))).c() != exa.a.a && this.dO().b_($$5.a()).a(awk.a)) {
                $$1 = $$5.a();
                $$3 = true;
            }
            if (this.aF() || $$3) {
                dtc $$6 = this.dO().a_($$1);
                this.i(this.dr().d(0.7, -0.5, 0.7));
                if (!$$6.a(dga.bQ)) {
                    if (!this.i) {
                        boolean $$9;
                        boolean $$7 = $$6.a(new cye(this.dO(), $$1, ji.a, cuq.l, ji.b));
                        boolean $$8 = diu.m(this.dO().a_($$1.e())) && (!$$2 || !$$3);
                        boolean bl2 = $$9 = this.h.a((dcz)this.dO(), $$1) && !$$8;
                        if ($$7 && $$9) {
                            if (this.h.b(dts.C) && this.dO().b_($$1).a() == epf.c) {
                                this.h = (dtc)this.h.a(dts.C, true);
                            }
                            if (this.dO().a($$1, this.h, 3)) {
                                dqh $$10;
                                ((aqu)this.dO()).l().a.a(this, new acd($$1, this.dO().a_($$1)));
                                this.aq();
                                if ($$0 instanceof dit) {
                                    ((dit)((Object)$$0)).a(this.dO(), $$1, this.h, $$6, this);
                                }
                                if (this.d != null && this.h.t() && ($$10 = this.dO().c_($$1)) != null) {
                                    ub $$11 = $$10.d(this.dO().H_());
                                    for (String $$12 : this.d.e()) {
                                        $$11.a($$12, this.d.c($$12).d());
                                    }
                                    try {
                                        $$10.c($$11, this.dO().H_());
                                    }
                                    catch (Exception $$13) {
                                        g.error("Failed to load block entity from falling block", (Throwable)$$13);
                                    }
                                    $$10.e();
                                }
                            } else if (this.c && this.dO().ab().b(dcs.i)) {
                                this.aq();
                                this.a($$0, $$1);
                                this.a($$0);
                            }
                        } else {
                            this.aq();
                            if (this.c && this.dO().ab().b(dcs.i)) {
                                this.a($$0, $$1);
                                this.a($$0);
                            }
                        }
                    } else {
                        this.aq();
                        this.a($$0, $$1);
                    }
                }
            } else if (!(this.dO().B || (this.b <= 100 || $$1.v() > this.dO().I_() && $$1.v() <= this.dO().am()) && this.b <= 600)) {
                if (this.c && this.dO().ab().b(dcs.i)) {
                    this.a($$0);
                }
                this.aq();
            }
        }
        this.i(this.dr().a(0.98));
    }

    public void a(dfy $$0, jd $$1) {
        if ($$0 instanceof dit) {
            ((dit)((Object)$$0)).a(this.dO(), $$1, this);
        }
    }

    @Override
    public boolean a(float $$0, float $$1, brk $$22) {
        brk brk2;
        if (!this.j) {
            return false;
        }
        int $$3 = ayo.f($$0 - 1.0f);
        if ($$3 < 0) {
            return false;
        }
        Predicate<bsr> $$4 = bsw.e.and(bsw.b);
        dfy dfy2 = this.h.b();
        if (dfy2 instanceof dit) {
            dit $$5 = (dit)((Object)dfy2);
            brk2 = $$5.a(this);
        } else {
            brk2 = this.dP().a(this);
        }
        brk $$6 = brk2;
        float $$7 = Math.min(ayo.d((float)$$3 * this.l), this.k);
        this.dO().a((bsr)this, this.cK(), $$4).forEach($$2 -> $$2.a($$6, $$7));
        boolean $$8 = this.h.a(awe.N);
        if ($$8 && $$7 > 0.0f && this.ah.i() < 0.05f + (float)$$3 * 0.05f) {
            dtc $$9 = dey.e(this.h);
            if ($$9 == null) {
                this.i = true;
            } else {
                this.h = $$9;
            }
        }
        return false;
    }

    @Override
    protected void b(ub $$0) {
        $$0.a("BlockState", uq.a(this.h));
        $$0.a("Time", this.b);
        $$0.a("DropItem", this.c);
        $$0.a("HurtEntities", this.j);
        $$0.a("FallHurtAmount", this.l);
        $$0.a("FallHurtMax", this.k);
        if (this.d != null) {
            $$0.a("TileEntityData", this.d);
        }
        $$0.a("CancelDrop", this.i);
    }

    @Override
    protected void a(ub $$0) {
        this.h = uq.a(this.dO().a(lu.f), $$0.p("BlockState"));
        this.b = $$0.h("Time");
        if ($$0.b("HurtEntities", 99)) {
            this.j = $$0.q("HurtEntities");
            this.l = $$0.j("FallHurtAmount");
            this.k = $$0.h("FallHurtMax");
        } else if (this.h.a(awe.N)) {
            this.j = true;
        }
        if ($$0.b("DropItem", 99)) {
            this.c = $$0.q("DropItem");
        }
        if ($$0.b("TileEntityData", 10)) {
            this.d = $$0.p("TileEntityData").i();
        }
        this.i = $$0.q("CancelDrop");
        if (this.h.i()) {
            this.h = dga.I.o();
        }
    }

    public void b(float $$0, int $$1) {
        this.j = true;
        this.l = $$0;
        this.k = $$1;
    }

    public void s() {
        this.i = true;
    }

    @Override
    public boolean cy() {
        return false;
    }

    @Override
    public void a(p $$0) {
        super.a($$0);
        $$0.a("Immitating BlockState", this.h.toString());
    }

    public dtc t() {
        return this.h;
    }

    @Override
    protected wz cs() {
        return wz.a("entity.minecraft.falling_block_type", this.h.b().f());
    }

    @Override
    public boolean cP() {
        return true;
    }

    @Override
    public zg<abu> a(aqt $$0) {
        return new abv((bsr)this, $$0, dfy.i(this.t()));
    }

    @Override
    public void a(abv $$0) {
        super.a($$0);
        this.h = dfy.a($$0.p());
        this.J = true;
        double $$1 = $$0.g();
        double $$2 = $$0.h();
        double $$3 = $$0.i();
        this.a_($$1, $$2, $$3);
        this.a(this.do());
    }

    @Override
    @Nullable
    public bsr a(eqc $$0) {
        akq<dcw> $$1 = $$0.a().af();
        akq<dcw> $$2 = this.dO().af();
        boolean $$3 = ($$2 == dcw.j || $$1 == dcw.j) && $$2 != $$1;
        bsr $$4 = super.a($$0);
        this.e = $$4 != null && $$3;
        return $$4;
    }
}

