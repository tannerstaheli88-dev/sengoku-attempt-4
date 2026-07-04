/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public class ecx
extends ece<eeo> {
    public ecx(Codec<eeo> $$0) {
        super($$0);
    }

    @Override
    public boolean a(ecg<eeo> $$0) {
        dds $$1 = $$0.b();
        jd $$2 = $$0.e();
        dtc $$3 = $$1.a_($$2.e());
        eeo $$4 = $$0.f();
        ayw $$5 = $$0.d();
        if (!$$3.a(awe.aM)) {
            return false;
        }
        int $$6 = $$2.v();
        if ($$6 < $$1.I_() + 1 || $$6 + 1 >= $$1.am()) {
            return false;
        }
        int $$7 = 0;
        for (int $$8 = 0; $$8 < $$4.d * $$4.d; ++$$8) {
            jd $$9 = $$2.b($$5.a($$4.d) - $$5.a($$4.d), $$5.a($$4.e) - $$5.a($$4.e), $$5.a($$4.d) - $$5.a($$4.d));
            dtc $$10 = $$4.b.a($$5, $$9);
            if (!$$1.u($$9) || $$9.v() <= $$1.I_() || !$$10.a($$1, $$9)) continue;
            $$1.a($$9, $$10, 2);
            ++$$7;
        }
        return $$7 > 0;
    }
}

