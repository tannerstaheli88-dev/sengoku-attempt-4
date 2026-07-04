/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dmq
extends dii
implements dmp {
    public static final MapCodec<dmq> b = dmq.b(dmq::new);

    public MapCodec<dmq> a() {
        return b;
    }

    public dmq(dtb.d $$0) {
        super(bpt.a(1), $$0);
    }

    @Override
    public int a(dmu.a $$0, dcx $$1, jd $$2, ayw $$3, dmu $$4, boolean $$5) {
        int $$6 = $$0.b();
        if ($$6 == 0 || $$3.a($$4.f()) != 0) {
            return $$6;
        }
        jd $$7 = $$0.a();
        boolean $$8 = $$7.a($$2, (double)$$4.e());
        if ($$8 || !dmq.a($$1, $$7)) {
            if ($$3.a($$4.g()) != 0) {
                return $$6;
            }
            return $$6 - ($$8 ? 1 : dmq.a($$4, $$7, $$2, $$6));
        }
        int $$9 = $$4.d();
        if ($$3.a($$9) < $$6) {
            jd $$10 = $$7.d();
            dtc $$11 = this.a($$1, $$10, $$3, $$4.h());
            $$1.a($$10, $$11, 3);
            $$1.a(null, $$7, $$11.w().e(), avq.e, 1.0f, 1.0f);
        }
        return Math.max(0, $$6 - $$9);
    }

    private static int a(dmu $$0, jd $$1, jd $$2, int $$3) {
        int $$4 = $$0.e();
        float $$5 = ayo.k((float)Math.sqrt($$1.j($$2)) - (float)$$4);
        int $$6 = ayo.h(24 - $$4);
        float $$7 = Math.min(1.0f, $$5 / (float)$$6);
        return Math.max(1, (int)((float)$$3 * $$7 * 0.5f));
    }

    private dtc a(dcx $$0, jd $$1, ayw $$2, boolean $$3) {
        dtc $$5;
        if ($$2.a(11) == 0) {
            dtc $$4 = (dtc)dga.qV.o().a(dmt.d, $$3);
        } else {
            $$5 = dga.qQ.o();
        }
        if ($$5.b(dts.C) && !$$0.b_($$1).c()) {
            return (dtc)$$5.a(dts.C, true);
        }
        return $$5;
    }

    private static boolean a(dcx $$0, jd $$1) {
        dtc $$2 = $$0.a_($$1.d());
        if (!($$2.i() || $$2.a(dga.G) && $$2.u().b(epf.c))) {
            return false;
        }
        int $$3 = 0;
        for (jd $$4 : jd.c($$1.b(-4, 0, -4), $$1.b(4, 2, 4))) {
            dtc $$5 = $$0.a_($$4);
            if ($$5.a(dga.qQ) || $$5.a(dga.qV)) {
                ++$$3;
            }
            if ($$3 <= 2) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean d() {
        return false;
    }
}

