/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public abstract class dis
extends dju {
    public static final dua<dtn> K = dts.U;

    protected dis(dtb.d $$0) {
        super($$0);
    }

    protected abstract MapCodec<? extends dis> a();

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        return dis.b($$1, $$2, dis.m($$0).g());
    }

    public static boolean b(dcz $$0, jd $$1, ji $$2) {
        jd $$3 = $$1.a($$2);
        return $$0.a_($$3).d($$0, $$3, $$2.g());
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        for (ji $$1 : $$0.f()) {
            dtc $$3;
            if ($$1.o() == ji.a.b) {
                dtc $$2 = (dtc)((dtc)this.o().a(K, $$1 == ji.b ? dtn.c : dtn.a)).a(aE, $$0.g());
            } else {
                $$3 = (dtc)((dtc)this.o().a(K, dtn.b)).a(aE, $$1.g());
            }
            if (!$$3.a((dcz)$$0.q(), $$0.a())) continue;
            return $$3;
        }
        return null;
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if (dis.m($$0).g() == $$1 && !$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    protected static ji m(dtc $$0) {
        switch ($$0.c(K)) {
            case c: {
                return ji.a;
            }
            case a: {
                return ji.b;
            }
        }
        return $$0.c(aE);
    }
}

