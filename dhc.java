/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import javax.annotation.Nullable;

public class dhc
extends dfk {
    public static final MapCodec<dhc> a = dhc.b(dhc::new);
    private static final int d = 6;
    public static final int b = 3;
    public static final List<dtt> c = List.of(dts.bp, dts.bq, dts.br, dts.bs, dts.bt, dts.bu);

    public MapCodec<dhc> a() {
        return a;
    }

    public dhc(dtb.d $$0) {
        super($$0);
        dtc $$1 = (dtc)((dtc)this.E.b()).a(dju.aE, ji.c);
        for (dtt $$2 : c) {
            $$1 = (dtc)$$1.a($$2, false);
        }
        this.k($$1);
    }

    @Override
    protected dmf a_(dtc $$0) {
        return dmf.c;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected bqt a(cuq $$0, dtc $$1, dcw $$2, jd $$3, cmx $$4, bqq $$5, ewy $$6) {
        void $$8;
        dqh dqh2 = $$2.c_($$3);
        if (!(dqh2 instanceof dqq)) {
            return bqt.e;
        }
        dqq $$7 = (dqq)dqh2;
        if (!$$0.a(awn.aV)) {
            return bqt.d;
        }
        OptionalInt $$9 = this.a($$6, $$1);
        if ($$9.isEmpty()) {
            return bqt.e;
        }
        if (((Boolean)$$1.c(c.get($$9.getAsInt()))).booleanValue()) {
            return bqt.d;
        }
        dhc.a($$2, $$3, $$4, (dqq)$$8, $$0, $$9.getAsInt());
        return bqt.a($$2.B);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        void $$6;
        dqh dqh2 = $$1.c_($$2);
        if (!(dqh2 instanceof dqq)) {
            return bqr.e;
        }
        dqq $$5 = (dqq)dqh2;
        OptionalInt $$7 = this.a($$4, $$0);
        if ($$7.isEmpty()) {
            return bqr.e;
        }
        if (!((Boolean)$$0.c(c.get($$7.getAsInt()))).booleanValue()) {
            return bqr.c;
        }
        dhc.a($$1, $$2, $$3, (dqq)$$6, $$7.getAsInt());
        return bqr.a($$1.B);
    }

    private OptionalInt a(ewy $$02, dtc $$1) {
        return dhc.a($$02, $$1.c(dju.aE)).map($$0 -> {
            int $$1 = $$0.j >= 0.5f ? 0 : 1;
            int $$2 = dhc.a($$0.i);
            return OptionalInt.of($$2 + $$1 * 3);
        }).orElseGet(OptionalInt::empty);
    }

    private static Optional<exb> a(ewy $$0, ji $$1) {
        ji $$2 = $$0.b();
        if ($$1 != $$2) {
            return Optional.empty();
        }
        jd $$3 = $$0.a().a($$2);
        exc $$4 = $$0.e().a($$3.u(), (double)$$3.v(), (double)$$3.w());
        double $$5 = $$4.a();
        double $$6 = $$4.b();
        double $$7 = $$4.c();
        return switch ($$2) {
            default -> throw new MatchException(null, null);
            case ji.c -> Optional.of(new exb((float)(1.0 - $$5), (float)$$6));
            case ji.d -> Optional.of(new exb((float)$$5, (float)$$6));
            case ji.e -> Optional.of(new exb((float)$$7, (float)$$6));
            case ji.f -> Optional.of(new exb((float)(1.0 - $$7), (float)$$6));
            case ji.a, ji.b -> Optional.empty();
        };
    }

    private static int a(float $$0) {
        float $$1 = 0.0625f;
        float $$2 = 0.375f;
        if ($$0 < 0.375f) {
            return 0;
        }
        float $$3 = 0.6875f;
        if ($$0 < 0.6875f) {
            return 1;
        }
        return 2;
    }

    private static void a(dcw $$0, jd $$1, cmx $$2, dqq $$3, cuq $$4, int $$5) {
        if ($$0.B) {
            return;
        }
        $$2.b(avz.c.b($$4.g()));
        avo $$6 = $$4.a(cut.uw) ? avp.fa : avp.eZ;
        $$3.a($$5, $$4.b(1, (btn)$$2));
        $$0.a(null, $$1, $$6, avq.e, 1.0f, 1.0f);
    }

    private static void a(dcw $$0, jd $$1, cmx $$2, dqq $$3, int $$4) {
        if ($$0.B) {
            return;
        }
        cuq $$5 = $$3.a($$4, 1);
        avo $$6 = $$5.a(cut.uw) ? avp.fd : avp.fc;
        $$0.a(null, $$1, $$6, avq.e, 1.0f, 1.0f);
        if (!$$2.fY().f($$5)) {
            $$2.a($$5, false);
        }
        $$0.a((bsr)$$2, dxz.c, $$1);
    }

    @Override
    @Nullable
    public dqh a(jd $$0, dtc $$1) {
        return new dqq($$0, $$1);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{dju.aE});
        c.forEach($$1 -> $$0.a(new duf[]{$$1}));
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        boolean $$10;
        dqq $$6;
        if ($$0.a($$3.b())) {
            return;
        }
        dqh $$5 = $$1.c_($$2);
        if ($$5 instanceof dqq && !($$6 = (dqq)$$5).c()) {
            for (int $$7 = 0; $$7 < 6; ++$$7) {
                cuq $$8 = $$6.a($$7);
                if ($$8.e()) continue;
                bqn.a($$1, (double)$$2.u(), (double)$$2.v(), (double)$$2.w(), $$8);
            }
            $$6.a();
            boolean $$9 = true;
        } else {
            $$10 = false;
        }
        super.a($$0, $$1, $$2, $$3, $$4);
        if ($$10) {
            $$1.c($$2, this);
        }
    }

    @Override
    public dtc a(cyd $$0) {
        return (dtc)this.o().a(dju.aE, $$0.g().g());
    }

    @Override
    public dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(dju.aE, $$1.a($$0.c(dju.aE)));
    }

    @Override
    public dtc a(dtc $$0, dkv $$1) {
        return $$0.a($$1.a($$0.c(dju.aE)));
    }

    @Override
    protected boolean c_(dtc $$0) {
        return true;
    }

    @Override
    protected int a(dtc $$0, dcw $$1, jd $$2) {
        if ($$1.x_()) {
            return 0;
        }
        dqh dqh2 = $$1.c_($$2);
        if (dqh2 instanceof dqq) {
            dqq $$3 = (dqq)dqh2;
            return $$3.j() + 1;
        }
        return 0;
    }
}

