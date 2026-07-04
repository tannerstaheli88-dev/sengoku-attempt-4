/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public class edi
extends ece<eez> {
    public edi(Codec<eez> $$0) {
        super($$0);
    }

    @Override
    public boolean a(ecg<eez> $$0) {
        jd $$2;
        dds $$1 = $$0.b();
        if (!this.a((dcx)$$1, $$2 = $$0.e())) {
            return false;
        }
        eez $$3 = $$0.f();
        ayw $$4 = $$0.d();
        dmu $$5 = dmu.b();
        int $$6 = $$3.f() + $$3.d();
        for (int $$7 = 0; $$7 < $$6; ++$$7) {
            for (int $$8 = 0; $$8 < $$3.a(); ++$$8) {
                $$5.a($$2, $$3.b());
            }
            boolean $$9 = $$7 < $$3.f();
            for (int $$10 = 0; $$10 < $$3.c(); ++$$10) {
                $$5.a($$1, $$2, $$4, $$9);
            }
            $$5.j();
        }
        jd $$11 = $$2.e();
        if ($$4.i() <= $$3.h() && $$1.a_($$11).r($$1, $$11)) {
            $$1.a($$2, dga.qU.o(), 3);
        }
        int $$12 = $$3.g().a($$4);
        for (int $$13 = 0; $$13 < $$12; ++$$13) {
            jd $$14 = $$2.b($$4.a(5) - 2, 0, $$4.a(5) - 2);
            if (!$$1.a_($$14).i() || !$$1.a_($$14.e()).d($$1, $$14.e(), ji.b)) continue;
            $$1.a($$14, (dtc)dga.qV.o().a(dmt.d, true), 3);
        }
        return true;
    }

    private boolean a(dcx $$0, jd $$12) {
        block5: {
            block4: {
                dtc $$2 = $$0.a_($$12);
                if ($$2.b() instanceof dmp) {
                    return true;
                }
                if ($$2.i()) break block4;
                if (!$$2.a(dga.G) || !$$2.u().b()) break block5;
            }
            return ji.a().map($$12::a).anyMatch($$1 -> $$0.a_((jd)$$1).r($$0, (jd)$$1));
        }
        return false;
    }
}

