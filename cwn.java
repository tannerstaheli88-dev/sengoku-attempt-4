/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class cwn
extends cul
implements cvm {
    public static final int a = 10;
    public static final float b = 8.0f;
    public static final float c = 2.5f;

    public cwn(cul.a $$0) {
        super($$0);
    }

    public static cxn h() {
        return cxn.a().a(buw.c, new buu(e, 8.0, buu.a.a), bsz.b).a(buw.e, new buu(f, -2.9f, buu.a.a), bsz.b).a();
    }

    public static cxx k() {
        return new cxx(List.of(), 1.0f, 2);
    }

    @Override
    public boolean a(dtc $$0, dcw $$1, jd $$2, cmx $$3) {
        return !$$3.f();
    }

    @Override
    public cwo b(cuq $$0) {
        return cwo.f;
    }

    @Override
    public int a(cuq $$0, btn $$1) {
        return 72000;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void a(cuq $$0, dcw $$1, btn $$2, int $$3) {
        void $$5;
        if (!($$2 instanceof cmx)) {
            return;
        }
        cmx $$4 = (cmx)$$2;
        int $$6 = this.a($$0, $$2) - $$3;
        if ($$6 < 10) {
            return;
        }
        float $$7 = dae.a($$0, (btn)$$5);
        if ($$7 > 0.0f && !$$5.bg()) {
            return;
        }
        if (cwn.i($$0)) {
            return;
        }
        jm<avo> $$8 = dae.b($$0, dad.C).orElse(avp.zG);
        if (!$$1.B) {
            $$0.a(1, (btn)$$5, btn.d($$2.fs()));
            if ($$7 == 0.0f) {
                coc $$9 = new coc($$1, (btn)$$5, $$0);
                $$9.a((bsr)$$5, $$5.dG(), $$5.dE(), 0.0f, 2.5f, 1.0f);
                if ($$5.fL()) {
                    $$9.d = cnd.a.c;
                }
                $$1.b($$9);
                $$1.a(null, $$9, $$8.a(), avq.h, 1.0f, 1.0f);
                if (!$$5.fL()) {
                    $$5.fY().h($$0);
                }
            }
        }
        $$5.b(avz.c.b(this));
        if ($$7 > 0.0f) {
            float $$10 = $$5.dE();
            float $$11 = $$5.dG();
            float $$12 = -ayo.a($$10 * ((float)Math.PI / 180)) * ayo.b($$11 * ((float)Math.PI / 180));
            float $$13 = -ayo.a($$11 * ((float)Math.PI / 180));
            float $$14 = ayo.b($$10 * ((float)Math.PI / 180)) * ayo.b($$11 * ((float)Math.PI / 180));
            float $$15 = ayo.c($$12 * $$12 + $$13 * $$13 + $$14 * $$14);
            $$5.j($$12 *= $$7 / $$15, $$13 *= $$7 / $$15, $$14 *= $$7 / $$15);
            $$5.a(20, 8.0f, $$0);
            if ($$5.aF()) {
                float $$16 = 1.1999999f;
                $$5.a(bts.a, new exc(0.0, 1.1999999284744263, 0.0));
            }
            $$1.a(null, (bsr)$$5, $$8.a(), avq.h, 1.0f, 1.0f);
        }
    }

    @Override
    public bqs<cuq> a(dcw $$0, cmx $$1, bqq $$2) {
        cuq $$3 = $$1.b($$2);
        if (cwn.i($$3)) {
            return bqs.d($$3);
        }
        if (dae.a($$3, (btn)$$1) > 0.0f && !$$1.bg()) {
            return bqs.d($$3);
        }
        $$1.c($$2);
        return bqs.b($$3);
    }

    private static boolean i(cuq $$0) {
        return $$0.n() >= $$0.o() - 1;
    }

    @Override
    public boolean a(cuq $$0, btn $$1, btn $$2) {
        return true;
    }

    @Override
    public void b(cuq $$0, btn $$1, btn $$2) {
        $$0.a(1, $$2, bsy.a);
    }

    @Override
    public int g() {
        return 1;
    }

    @Override
    public cnp a(dcw $$0, jw $$1, cuq $$2, ji $$3) {
        coc $$4 = new coc($$0, $$1.a(), $$1.b(), $$1.c(), $$2.c(1));
        $$4.d = cnd.a.b;
        return $$4;
    }
}

