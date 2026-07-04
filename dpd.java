/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dpd
extends dol
implements dna {
    public static final MapCodec<dpd> a = dpd.b(dpd::new);
    public static final dtt c = dts.C;

    protected MapCodec<? extends dpd> a() {
        return a;
    }

    protected dpd(dtb.d $$0) {
        super($$0);
        this.k((dtc)this.o().a(c, false));
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        epe $$1 = $$0.q().b_($$0.a());
        return (dtc)super.a($$0).a(c, $$1.b(epf.c));
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(c).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(c).booleanValue()) {
            return epf.c.a(true);
        }
        return super.b_($$0);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{c});
    }
}

