/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dkq
extends dju {
    public static final MapCodec<dkq> a = dkq.b(dkq::new);
    private static final wz b = wz.c("container.loom");

    public MapCodec<dkq> a() {
        return a;
    }

    protected dkq(dtb.d $$0) {
        super($$0);
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        if ($$1.B) {
            return bqr.a;
        }
        $$3.a($$0.b($$1, $$2));
        $$3.a(avz.ax);
        return bqr.c;
    }

    @Override
    protected bqv b(dtc $$0, dcw $$1, jd $$22) {
        return new brb(($$2, $$3, $$4) -> new cra($$2, $$3, cqg.a($$1, $$22)), b);
    }

    @Override
    public dtc a(cyd $$0) {
        return (dtc)this.o().a(aE, $$0.g().g());
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{aE});
    }
}

