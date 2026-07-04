/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public abstract class dfi
extends dfy
implements dna {
    public static final dtt d = dts.C;
    private static final exv a = dfy.a(2.0, 0.0, 2.0, 14.0, 4.0, 14.0);

    protected dfi(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.E.b()).a(d, true));
    }

    protected abstract MapCodec<? extends dfi> a();

    protected void a(dtc $$0, dcx $$1, jd $$2) {
        if (!dfi.e($$0, $$1, $$2)) {
            $$1.a($$2, this, 60 + $$1.E_().a(40));
        }
    }

    protected static boolean e(dtc $$0, dcc $$1, jd $$2) {
        if ($$0.c(d).booleanValue()) {
            return true;
        }
        for (ji $$3 : ji.values()) {
            if (!$$1.b_($$2.a($$3)).a(awk.a)) continue;
            return true;
        }
        return false;
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        epe $$1 = $$0.q().b_($$0.a());
        return (dtc)this.o().a(d, $$1.a(awk.a) && $$1.e() == 8);
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return a;
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(d).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        if ($$1 == ji.a && !this.a($$0, (dcz)$$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        jd $$3 = $$2.e();
        return $$1.a_($$3).d($$1, $$3, ji.b);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{d});
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(d).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }
}

