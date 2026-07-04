/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public class dhy
extends dfk
implements dna {
    public static final MapCodec<dhy> a = dhy.b(dhy::new);
    public static final akr b = akr.b("sherds");
    private static final exv d = dfy.a(1.0, 0.0, 1.0, 15.0, 16.0, 15.0);
    private static final dtw e = dts.R;
    public static final dtt c = dts.bw;
    private static final dtt f = dts.C;

    public MapCodec<dhy> a() {
        return a;
    }

    protected dhy(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)((dtc)this.E.b()).a(e, ji.c)).a(f, false)).a(c, false));
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(f).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    public dtc a(cyd $$0) {
        epe $$1 = $$0.q().b_($$0.a());
        return (dtc)((dtc)((dtc)this.o().a(e, $$0.g())).a(f, $$1.a() == epf.c)).a(c, false);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected bqt a(cuq $$0, dtc $$1, dcw $$2, jd $$3, cmx $$4, bqq $$5, ewy $$6) {
        void $$8;
        dqh dqh2 = $$2.c_($$3);
        if (!(dqh2 instanceof dqx)) {
            return bqt.e;
        }
        dqx $$7 = (dqx)dqh2;
        if ($$2.B) {
            return bqt.b;
        }
        cuq $$9 = $$8.f();
        if (!$$0.e() && ($$9.e() || cuq.c($$9, $$0) && $$9.H() < $$9.j())) {
            float $$12;
            $$8.a(dqx.a.a);
            $$4.b(avz.c.b($$0.g()));
            cuq $$10 = $$0.b(1, (btn)$$4);
            if ($$8.c()) {
                $$8.b($$10);
                float $$11 = (float)$$10.H() / (float)$$10.j();
            } else {
                $$9.g(1);
                $$12 = (float)$$9.H() / (float)$$9.j();
            }
            $$2.a(null, $$3, avp.gy, avq.e, 1.0f, 0.7f + 0.5f * $$12);
            if ($$2 instanceof aqu) {
                aqu $$13 = (aqu)$$2;
                $$13.a(lm.aX, (double)$$3.u() + 0.5, (double)$$3.v() + 1.2, (double)$$3.w() + 0.5, 7, 0.0, 0.0, 0.0, 0.0);
            }
            $$8.e();
            $$2.a((bsr)$$4, dxz.c, $$3);
            return bqt.a;
        }
        return bqt.d;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        void $$6;
        dqh dqh2 = $$1.c_($$2);
        if (!(dqh2 instanceof dqx)) {
            return bqr.e;
        }
        dqx $$5 = (dqx)dqh2;
        $$1.a(null, $$2, avp.gz, avq.e, 1.0f, 1.0f);
        $$6.a(dqx.a.b);
        $$1.a((bsr)$$3, dxz.c, $$2);
        return bqr.a;
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return d;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(e, f, c);
    }

    @Override
    @Nullable
    public dqh a(jd $$0, dtc $$1) {
        return new dqx($$0, $$1);
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        bqn.a($$0, $$3, $$1, $$2);
        super.a($$0, $$1, $$2, $$3, $$4);
    }

    @Override
    protected List<cuq> a(dtc $$0, eru.a $$12) {
        dqh $$2 = $$12.b(eun.h);
        if ($$2 instanceof dqx) {
            dqx $$3 = (dqx)$$2;
            $$12.a(b, (Consumer<cuq> $$1) -> {
                for (cul $$2 : $$3.l().a()) {
                    $$1.accept($$2.w());
                }
            });
        }
        return super.a($$0, $$12);
    }

    @Override
    public dtc a(dcw $$0, jd $$1, dtc $$2, cmx $$3) {
        cuq $$4 = $$3.eT();
        dtc $$5 = $$2;
        if ($$4.a(awn.bv) && !dae.a($$4, awh.r)) {
            $$5 = (dtc)$$2.a(c, true);
            $$0.a($$1, $$5, 4);
        }
        return super.a($$0, $$1, $$5, $$3);
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(f).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    protected dnm g_(dtc $$0) {
        if ($$0.c(c).booleanValue()) {
            return dnm.bc;
        }
        return dnm.bb;
    }

    @Override
    public void a(cuq $$0, cul.b $$12, List<wz> $$2, cwm $$3) {
        super.a($$0, $$12, $$2, $$3);
        drm $$4 = $$0.a(kq.aa, drm.a);
        if ($$4.equals(drm.a)) {
            return;
        }
        $$2.add(wy.a);
        Stream.of($$4.e(), $$4.c(), $$4.d(), $$4.b()).forEach($$1 -> $$2.add(new cuq($$1.orElse(cut.qL), 1).w().e().a(n.h)));
    }

    @Override
    protected void a(dcw $$0, dtc $$1, ewy $$2, cnp $$3) {
        jd $$4 = $$2.a();
        if (!$$0.B && $$3.a($$0, $$4) && $$3.b($$0)) {
            $$0.a($$4, (dtc)$$1.a(c, true), 4);
            $$0.a($$4, true, $$3);
        }
    }

    @Override
    public cuq a(dcz $$0, jd $$1, dtc $$2) {
        dqh dqh2 = $$0.c_($$1);
        if (dqh2 instanceof dqx) {
            dqx $$3 = (dqx)dqh2;
            return $$3.u();
        }
        return super.a($$0, $$1, $$2);
    }

    @Override
    protected boolean c_(dtc $$0) {
        return true;
    }

    @Override
    protected int a(dtc $$0, dcw $$1, jd $$2) {
        return cpu.a($$1.c_($$2));
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(e, $$1.a($$0.c(e)));
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        return $$0.a($$1.a($$0.c(e)));
    }
}

