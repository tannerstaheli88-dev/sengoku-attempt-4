/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dnj
extends dfy {
    public static final MapCodec<dnj> b = dnj.b(dnj::new);
    public static final dtt c = dts.z;

    protected MapCodec<? extends dnj> a() {
        return b;
    }

    protected dnj(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.E.b()).a(c, false));
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1 == ji.b) {
            return (dtc)$$0.a(c, dnj.m($$2));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    public dtc a(cyd $$0) {
        dtc $$1 = $$0.q().a_($$0.a().d());
        return (dtc)this.o().a(c, dnj.m($$1));
    }

    private static boolean m(dtc $$0) {
        return $$0.a(awe.bA);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{c});
    }
}

