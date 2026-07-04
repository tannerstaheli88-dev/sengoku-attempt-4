/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public class ecb
extends ece<eep> {
    public ecb(Codec<eep> $$0) {
        super($$0);
    }

    @Override
    public boolean a(ecg<eep> $$0) {
        dds $$1 = $$0.b();
        ayw $$2 = $$0.d();
        jd $$3 = $$0.e();
        float $$4 = (float)$$2.a(3) + 4.0f;
        int $$5 = 0;
        while ($$4 > 0.5f) {
            for (int $$6 = ayo.d(-$$4); $$6 <= ayo.f($$4); ++$$6) {
                for (int $$7 = ayo.d(-$$4); $$7 <= ayo.f($$4); ++$$7) {
                    if (!((float)($$6 * $$6 + $$7 * $$7) <= ($$4 + 1.0f) * ($$4 + 1.0f))) continue;
                    this.a($$1, $$3.b($$6, $$5, $$7), dga.fz.o());
                }
            }
            $$4 -= (float)$$2.a(2) + 0.5f;
            --$$5;
        }
        return true;
    }
}

