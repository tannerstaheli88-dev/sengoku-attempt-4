/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public class ech
extends ece<eem> {
    public ech(Codec<eem> $$0) {
        super($$0);
    }

    @Override
    public boolean a(ecg<eem> $$0) {
        jd $$1 = $$0.e();
        eem $$2 = $$0.f();
        dds $$3 = $$0.b();
        jd.a $$4 = new jd.a();
        for (int $$5 = 0; $$5 < 16; ++$$5) {
            for (int $$6 = 0; $$6 < 16; ++$$6) {
                int $$7 = $$1.u() + $$5;
                int $$8 = $$1.w() + $$6;
                int $$9 = $$3.I_() + $$2.b;
                $$4.d($$7, $$9, $$8);
                if (!$$3.a_($$4).i()) continue;
                $$3.a((jd)$$4, $$2.c, 2);
            }
        }
        return true;
    }
}

