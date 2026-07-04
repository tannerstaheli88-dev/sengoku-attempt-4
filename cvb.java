/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.function.Predicate;

public class cvb
extends cul {
    private static final int c = 5;
    private static final float j = -3.4f;
    public static final float a = 1.5f;
    private static final float k = 5.0f;
    public static final float b = 3.5f;
    private static final float l = 0.7f;

    public cvb(cul.a $$0) {
        super($$0);
    }

    public static cxn h() {
        return cxn.a().a(buw.c, new buu(e, 5.0, buu.a.a), bsz.b).a(buw.e, new buu(f, -3.4f, buu.a.a), bsz.b).a();
    }

    public static cxx k() {
        return new cxx(List.of(), 1.0f, 2);
    }

    @Override
    public boolean a(dtc $$0, dcw $$1, jd $$2, cmx $$3) {
        return !$$3.f();
    }

    @Override
    public int g() {
        return 15;
    }

    @Override
    public boolean a(cuq $$0, btn $$1, btn $$2) {
        aqv $$3;
        if ($$2 instanceof aqv && cvb.a($$3 = (aqv)$$2)) {
            aqu $$4 = (aqu)$$2.dO();
            if ($$3.gA() && $$3.cx != null) {
                if ($$3.cx.d > $$3.dm().d) {
                    $$3.cx = $$3.dm();
                }
            } else {
                $$3.cx = $$3.dm();
            }
            $$3.w(true);
            $$3.i($$3.dr().a(ji.a.b, (double)0.01f));
            $$3.c.b(new afb($$3));
            if ($$1.aF()) {
                $$3.b(true);
                avo $$5 = $$3.ac > 5.0f ? avp.oq : avp.op;
                $$4.a(null, $$3.dt(), $$3.dv(), $$3.dz(), $$5, $$3.de(), 1.0f, 1.0f);
            } else {
                $$4.a(null, $$3.dt(), $$3.dv(), $$3.dz(), avp.oo, $$3.de(), 1.0f, 1.0f);
            }
            cvb.a((dcw)$$4, (cmx)$$3, (bsr)$$1);
        }
        return true;
    }

    @Override
    public void b(cuq $$0, btn $$1, btn $$2) {
        $$0.a(1, $$2, bsy.a);
        if (cvb.a($$2)) {
            $$2.n();
        }
    }

    @Override
    public boolean a(cuq $$0, cuq $$1) {
        return $$1.a(cut.yG);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public float a(bsr $$0, float $$1, brk $$2) {
        float $$10;
        void $$4;
        bsr bsr2 = $$2.c();
        if (!(bsr2 instanceof btn)) {
            return 0.0f;
        }
        btn $$3 = (btn)bsr2;
        if (!cvb.a((btn)$$4)) {
            return 0.0f;
        }
        float $$5 = 3.0f;
        float $$6 = 8.0f;
        float $$7 = $$4.ac;
        if ($$7 <= 3.0f) {
            float $$8 = 4.0f * $$7;
        } else if ($$7 <= 8.0f) {
            float $$9 = 12.0f + 2.0f * ($$7 - 3.0f);
        } else {
            $$10 = 22.0f + $$7 - 8.0f;
        }
        dcw dcw2 = $$4.dO();
        if (dcw2 instanceof aqu) {
            aqu $$11 = (aqu)dcw2;
            return $$10 + dae.b($$11, $$4.dS(), $$0, $$2, 0.0f) * $$7;
        }
        return $$10;
    }

    private static void a(dcw $$0, cmx $$1, bsr $$22) {
        $$0.c(2013, $$22.aM(), 750);
        $$0.a(btn.class, $$22.cK().g(3.5), cvb.a($$1, $$22)).forEach($$2 -> {
            exc $$3 = $$2.dm().d($$22.dm());
            double $$4 = cvb.a($$1, $$2, $$3);
            exc $$5 = $$3.d().a($$4);
            if ($$4 > 0.0) {
                $$2.j($$5.c, 0.7f, $$5.e);
                if ($$2 instanceof aqv) {
                    aqv $$6 = (aqv)$$2;
                    $$6.c.b(new afb($$6));
                }
            }
        });
    }

    private static Predicate<btn> a(cmx $$0, bsr $$1) {
        return $$2 -> {
            ciw $$8;
            bul $$6;
            boolean $$3 = !$$2.R_();
            boolean $$4 = $$2 != $$0 && $$2 != $$1;
            boolean $$5 = !$$0.s((bsr)$$2);
            boolean $$7 = !($$2 instanceof bul && ($$6 = (bul)$$2).s() && $$0.cz().equals($$6.aa_()));
            boolean $$10 = !($$2 instanceof ciw) || !($$8 = (ciw)$$2).z();
            boolean $$11 = $$1.g((bsr)$$2) <= Math.pow(3.5, 2.0);
            return $$3 && $$4 && $$5 && $$7 && $$10 && $$11;
        };
    }

    private static double a(cmx $$0, btn $$1, exc $$2) {
        return (3.5 - $$2.f()) * (double)0.7f * (double)($$0.ac > 5.0f ? 2 : 1) * (1.0 - $$1.g(buw.p));
    }

    public static boolean a(btn $$0) {
        return $$0.ac > 1.5f && !$$0.fA();
    }
}

