/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.util.Optional;

public abstract class ebs
extends ece<eep> {
    public ebs(Codec<eep> $$0) {
        super($$0);
    }

    @Override
    public boolean a(ecg<eep> $$0) {
        ayw $$1 = $$0.d();
        dds $$2 = $$0.b();
        jd $$3 = $$0.e();
        Optional<dfy> $$4 = lt.e.a(awe.ar, $$1).map(jm::a);
        if ($$4.isEmpty()) {
            return false;
        }
        return this.a((dcx)$$2, $$1, $$3, $$4.get().o());
    }

    protected abstract boolean a(dcx var1, ayw var2, jd var3, dtc var4);

    protected boolean b(dcx $$0, ayw $$1, jd $$22, dtc $$32) {
        jd $$4 = $$22.d();
        dtc $$5 = $$0.a_($$22);
        if (!$$5.a(dga.G) && !$$5.a(awe.au) || !$$0.a_($$4).a(dga.G)) {
            return false;
        }
        $$0.a($$22, $$32, 3);
        if ($$1.i() < 0.25f) {
            lt.e.a(awe.au, $$1).map(jm::a).ifPresent($$2 -> $$0.a($$4, $$2.o(), 2));
        } else if ($$1.i() < 0.05f) {
            $$0.a($$4, (dtc)dga.mV.o().a(dmw.c, $$1.a(4) + 1), 2);
        }
        for (ji $$6 : ji.c.a) {
            jd $$7;
            if (!($$1.i() < 0.2f) || !$$0.a_($$7 = $$22.a($$6)).a(dga.G)) continue;
            lt.e.a(awe.as, $$1).map(jm::a).ifPresent($$3 -> {
                dtc $$4 = $$3.o();
                if ($$4.b(dfj.c)) {
                    $$4 = (dtc)$$4.a(dfj.c, $$6);
                }
                $$0.a($$7, $$4, 2);
            });
        }
        return true;
    }
}

