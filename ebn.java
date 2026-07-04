/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public class ebn
extends ece<eep> {
    public ebn(Codec<eep> $$0) {
        super($$0);
    }

    @Override
    public boolean a(ecg<eep> $$0) {
        jd $$1 = $$0.e();
        dds $$2 = $$0.b();
        ayw $$3 = $$0.d();
        if ($$1.v() > $$2.z_() - 1) {
            return false;
        }
        if (!$$2.a_($$1).a(dga.G) && !$$2.a_($$1.e()).a(dga.G)) {
            return false;
        }
        boolean $$4 = false;
        for (ji $$5 : ji.values()) {
            if ($$5 == ji.a || !$$2.a_($$1.a($$5)).a(dga.iC)) continue;
            $$4 = true;
            break;
        }
        if (!$$4) {
            return false;
        }
        $$2.a($$1, dga.mW.o(), 2);
        block1: for (int $$6 = 0; $$6 < 200; ++$$6) {
            jd $$9;
            dtc $$10;
            int $$7 = $$3.a(5) - $$3.a(6);
            int $$8 = 3;
            if ($$7 < 2) {
                $$8 += $$7 / 2;
            }
            if ($$8 < 1 || !($$10 = $$2.a_($$9 = $$1.b($$3.a($$8) - $$3.a($$8), $$7, $$3.a($$8) - $$3.a($$8)))).i() && !$$10.a(dga.G) && !$$10.a(dga.iC) && !$$10.a(dga.dO)) continue;
            for (ji $$11 : ji.values()) {
                dtc $$12 = $$2.a_($$9.a($$11));
                if (!$$12.a(dga.mW)) continue;
                $$2.a($$9, dga.mW.o(), 2);
                continue block1;
            }
        }
        return true;
    }
}

