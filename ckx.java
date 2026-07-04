/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import java.util.UUID;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class ckx
extends ckw
implements cmm {
    private static final Logger b = LogUtils.getLogger();
    private static final ajw<Boolean> c = aka.a(ckx.class, ajy.k);
    private static final ajw<cml> d = aka.a(ckx.class, ajy.u);
    private static final int cf = 3600;
    private static final int cg = 6000;
    private static final int ch = 14;
    private static final int ci = 4;
    private int cj;
    @Nullable
    private UUID ck;
    @Nullable
    private uy cl;
    @Nullable
    private dbv cm;
    private int cn;

    public ckx(bsx<? extends ckx> $$02, dcw $$1) {
        super((bsx<? extends ckw>)$$02, $$1);
        lt.x.a(this.ah).ifPresent($$0 -> this.a(this.gv().a((cmn)$$0.a())));
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(c, false);
        $$0.a(d, new cml(cmp.c, cmn.b, 1));
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        cml.c.encodeStart((DynamicOps)up.a, (Object)this.gv()).resultOrPartial(arg_0 -> ((Logger)b).error(arg_0)).ifPresent($$1 -> $$0.a("VillagerData", (uy)$$1));
        if (this.cm != null) {
            $$0.a("Offers", (uy)dbv.a.encodeStart(this.dQ().a(up.a), (Object)this.cm).getOrThrow());
        }
        if (this.cl != null) {
            $$0.a("Gossips", this.cl);
        }
        $$0.a("ConversionTime", this.gu() ? this.cj : -1);
        if (this.ck != null) {
            $$0.a("ConversionPlayer", this.ck);
        }
        $$0.a("Xp", this.cn);
    }

    @Override
    public void a(ub $$02) {
        super.a($$02);
        if ($$02.b("VillagerData", 10)) {
            DataResult $$1 = cml.c.parse(new Dynamic((DynamicOps)up.a, (Object)$$02.c("VillagerData")));
            $$1.resultOrPartial(arg_0 -> ((Logger)b).error(arg_0)).ifPresent(this::a);
        }
        if ($$02.e("Offers")) {
            dbv.a.parse(this.dQ().a(up.a), (Object)$$02.c("Offers")).resultOrPartial(ad.a("Failed to load offers: ", arg_0 -> ((Logger)b).warn(arg_0))).ifPresent($$0 -> {
                this.cm = $$0;
            });
        }
        if ($$02.b("Gossips", 9)) {
            this.cl = $$02.c("Gossips", 10);
        }
        if ($$02.b("ConversionTime", 99) && $$02.h("ConversionTime") > -1) {
            this.a($$02.b("ConversionPlayer") ? $$02.a("ConversionPlayer") : null, $$02.h("ConversionTime"));
        }
        if ($$02.b("Xp", 3)) {
            this.cn = $$02.h("Xp");
        }
    }

    @Override
    public void l() {
        if (!this.dO().B && this.bE() && this.gu()) {
            int $$0 = this.gx();
            this.cj -= $$0;
            if (this.cj <= 0) {
                this.a((aqu)this.dO());
            }
        }
        super.l();
    }

    @Override
    public bqr b(cmx $$0, bqq $$1) {
        cuq $$2 = $$0.b($$1);
        if ($$2.a(cut.qa)) {
            if (this.b(bsb.r)) {
                $$2.a(1, (btn)$$0);
                if (!this.dO().B) {
                    this.a($$0.cz(), this.ah.a(2401) + 3600);
                }
                return bqr.a;
            }
            return bqr.c;
        }
        return super.b($$0, $$1);
    }

    @Override
    protected boolean gm() {
        return false;
    }

    @Override
    public boolean h(double $$0) {
        return !this.gu() && this.cn == 0;
    }

    public boolean gu() {
        return this.ar().a(c);
    }

    private void a(@Nullable UUID $$0, int $$1) {
        this.ck = $$0;
        this.cj = $$1;
        this.ar().a(c, true);
        this.e(bsb.r);
        this.b(new brz(bsb.e, $$1, Math.min(this.dO().al().a() - 1, 0)));
        this.dO().a((bsr)this, (byte)16);
    }

    @Override
    public void b(byte $$0) {
        if ($$0 == 16) {
            if (!this.aX()) {
                this.dO().a(this.dt(), this.dx(), this.dz(), avp.DM, this.de(), 1.0f + this.ah.i(), this.ah.i() * 0.7f + 0.3f, false);
            }
            return;
        }
        super.b($$0);
    }

    @Override
    private void a(aqu $$02) {
        cmx $$4;
        cmk $$1 = this.a(bsx.bj, false);
        if ($$1 == null) {
            return;
        }
        for (bsy $$2 : this.c((cuq $$0) -> !dae.a($$0, dad.E))) {
            bug $$3 = $$1.a_($$2.b() + 300);
            $$3.a(this.a($$2));
        }
        $$1.a(this.gv());
        if (this.cl != null) {
            $$1.a(this.cl);
        }
        if (this.cm != null) {
            $$1.b(this.cm.a());
        }
        $$1.u(this.cn);
        $$1.a((ddl)$$02, $$02.d_($$1.do()), btr.i, null);
        $$1.a($$02);
        if (this.ck != null && ($$4 = $$02.b(this.ck)) instanceof aqv) {
            an.s.a((aqv)$$4, this, $$1);
            $$02.a(cep.a, (bsr)$$4, $$1);
        }
        $$1.b(new brz(bsb.i, 200, 0));
        if (!this.aX()) {
            $$02.a(null, 1027, this.do(), 0);
        }
    }

    private int gx() {
        int $$0 = 1;
        if (this.ah.i() < 0.01f) {
            int $$1 = 0;
            jd.a $$2 = new jd.a();
            for (int $$3 = (int)this.dt() - 4; $$3 < (int)this.dt() + 4 && $$1 < 14; ++$$3) {
                for (int $$4 = (int)this.dv() - 4; $$4 < (int)this.dv() + 4 && $$1 < 14; ++$$4) {
                    for (int $$5 = (int)this.dz() - 4; $$5 < (int)this.dz() + 4 && $$1 < 14; ++$$5) {
                        dtc $$6 = this.dO().a_($$2.d($$3, $$4, $$5));
                        if (!$$6.a(dga.eW) && !($$6.b() instanceof dfr)) continue;
                        if (this.ah.i() < 0.3f) {
                            ++$$0;
                        }
                        ++$$1;
                    }
                }
            }
        }
        return $$0;
    }

    @Override
    public float fb() {
        if (this.o_()) {
            return (this.ah.i() - this.ah.i()) * 0.2f + 2.0f;
        }
        return (this.ah.i() - this.ah.i()) * 0.2f + 1.0f;
    }

    @Override
    public avo v() {
        return avp.DK;
    }

    @Override
    public avo d(brk $$0) {
        return avp.DO;
    }

    @Override
    public avo n_() {
        return avp.DN;
    }

    @Override
    public avo gk() {
        return avp.DP;
    }

    @Override
    protected cuq gl() {
        return cuq.l;
    }

    @Override
    public void a(dbv $$0) {
        this.cm = $$0;
    }

    @Override
    public void a(uy $$0) {
        this.cl = $$0;
    }

    @Override
    @Nullable
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        this.a(this.gv().a(cmp.a($$0.t(this.do()))));
        return super.a($$0, $$1, $$2, $$3);
    }

    @Override
    public void a(cml $$0) {
        cml $$1 = this.gv();
        if ($$1.b() != $$0.b()) {
            this.cm = null;
        }
        this.ao.a(d, $$0);
    }

    @Override
    public cml gv() {
        return this.ao.a(d);
    }

    public int gw() {
        return this.cn;
    }

    public void b(int $$0) {
        this.cn = $$0;
    }
}

