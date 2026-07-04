/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dku
extends dfy
implements dna {
    public static final MapCodec<dku> a = dku.b(dku::new);
    public static final dtt b = dts.C;

    public MapCodec<dku> a() {
        return a;
    }

    protected dku(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.E.b()).a(b, false));
    }

    @Override
    protected boolean a(dtc $$0, dtc $$1, ji $$2) {
        return $$1.a(dga.ac) && $$2.o() == ji.a.b;
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        epe $$1 = $$0.q().b_($$0.a());
        boolean $$2 = $$1.a() == epf.c;
        return (dtc)super.a($$0).a(b, $$2);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(b).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(b).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{b});
    }
}

