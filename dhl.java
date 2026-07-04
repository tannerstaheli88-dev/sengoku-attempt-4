/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dhl
extends dfk
implements dna {
    public static final MapCodec<dhl> a = dhl.b(dhl::new);
    public static final dtt b = dts.C;
    private static final int d = 3;
    protected static final exv c = dfy.a(5.0, 5.0, 5.0, 11.0, 11.0, 11.0);

    public MapCodec<dhl> a() {
        return a;
    }

    public dhl(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.E.b()).a(b, true));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{b});
    }

    @Override
    public dqh a(jd $$0, dtc $$1) {
        return new dqt($$0, $$1);
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$0, dtc $$1, dqj<T> $$2) {
        return dhl.a($$2, dqj.z, $$0.B ? dqt::a : dqt::b);
    }

    @Override
    protected dmf a_(dtc $$0) {
        return dmf.b;
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(b).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(b).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return c;
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        epe $$1 = $$0.q().b_($$0.a());
        return (dtc)this.o().a(b, $$1.a(awk.a) && $$1.e() == 8);
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }
}

