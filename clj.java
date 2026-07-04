/*
 * Decompiled with CFR 0.152.
 */
public interface clj {
    public static final int o_ = 10;

    public int gk();

    public static boolean a(btn $$0, btn $$1) {
        float $$4;
        float $$2 = (float)$$0.g(buw.c);
        if (!$$0.o_() && (int)$$2 > 0) {
            float $$3 = $$2 / 2.0f + (float)$$0.dO().z.a((int)$$2);
        } else {
            $$4 = $$2;
        }
        brk $$5 = $$0.dP().b($$0);
        boolean $$6 = $$1.a($$5, $$4);
        if ($$6) {
            dcw dcw2 = $$0.dO();
            if (dcw2 instanceof aqu) {
                aqu $$7 = (aqu)dcw2;
                dae.a($$7, (bsr)$$1, $$5);
            }
            if (!$$0.o_()) {
                clj.b($$0, $$1);
            }
        }
        return $$6;
    }

    public static void b(btn $$0, btn $$1) {
        double $$3;
        double $$2 = $$0.g(buw.d);
        double $$4 = $$2 - ($$3 = $$1.g(buw.p));
        if ($$4 <= 0.0) {
            return;
        }
        double $$5 = $$1.dt() - $$0.dt();
        double $$6 = $$1.dz() - $$0.dz();
        float $$7 = $$0.dO().z.a(21) - 10;
        double $$8 = $$4 * (double)($$0.dO().z.i() * 0.5f + 0.2f);
        exc $$9 = new exc($$5, 0.0, $$6).d().a($$8).b($$7);
        double $$10 = $$4 * (double)$$0.dO().z.i() * 0.5;
        $$1.j($$9.c, $$10, $$9.e);
        $$1.U = true;
    }
}

