/*
 * Decompiled with CFR 0.152.
 */
public class ghq
implements ggz<drx> {
    public ghq(gha.a $$0) {
    }

    @Override
    public void a(drx $$0, float $$1, fbi $$2, gez $$3, int $$4, int $$5) {
        double $$33;
        double $$32;
        double $$31;
        double $$30;
        double $$17;
        double $$16;
        if (!fgo.Q().s.gv() && !fgo.Q().s.R_()) {
            return;
        }
        jd $$6 = $$0.f();
        kh $$7 = $$0.j();
        if ($$7.u() < 1 || $$7.v() < 1 || $$7.w() < 1) {
            return;
        }
        if ($$0.v() != dum.a && $$0.v() != dum.b) {
            return;
        }
        double $$8 = $$6.u();
        double $$9 = $$6.w();
        double $$10 = $$6.v();
        double $$11 = $$10 + (double)$$7.v();
        switch ($$0.k()) {
            case b: {
                double $$12 = $$7.u();
                double $$13 = -$$7.w();
                break;
            }
            case c: {
                double $$14 = -$$7.u();
                double $$15 = $$7.w();
                break;
            }
            default: {
                $$16 = $$7.u();
                $$17 = $$7.w();
            }
        }
        switch ($$0.l()) {
            case b: {
                double $$18 = $$17 < 0.0 ? $$8 : $$8 + 1.0;
                double $$19 = $$16 < 0.0 ? $$9 + 1.0 : $$9;
                double $$20 = $$18 - $$17;
                double $$21 = $$19 + $$16;
                break;
            }
            case c: {
                double $$22 = $$16 < 0.0 ? $$8 : $$8 + 1.0;
                double $$23 = $$17 < 0.0 ? $$9 : $$9 + 1.0;
                double $$24 = $$22 - $$16;
                double $$25 = $$23 - $$17;
                break;
            }
            case d: {
                double $$26 = $$17 < 0.0 ? $$8 + 1.0 : $$8;
                double $$27 = $$16 < 0.0 ? $$9 : $$9 + 1.0;
                double $$28 = $$26 + $$17;
                double $$29 = $$27 - $$16;
                break;
            }
            default: {
                $$30 = $$16 < 0.0 ? $$8 + 1.0 : $$8;
                $$31 = $$17 < 0.0 ? $$9 + 1.0 : $$9;
                $$32 = $$30 + $$16;
                $$33 = $$31 + $$17;
            }
        }
        float $$34 = 1.0f;
        float $$35 = 0.9f;
        float $$36 = 0.5f;
        if ($$0.v() == dum.a || $$0.F()) {
            fbm $$37 = $$3.getBuffer(gfh.y());
            gex.a($$2, $$37, $$30, $$10, $$31, $$32, $$11, $$33, 0.9f, 0.9f, 0.9f, 1.0f, 0.5f, 0.5f, 0.5f);
        }
        if ($$0.v() == dum.a && $$0.E()) {
            this.a($$0, $$3, $$2);
        }
    }

    private void a(drx $$0, gez $$1, fbi $$2) {
        dcw $$3 = $$0.i();
        fbm $$4 = $$1.getBuffer(gfh.y());
        jd $$5 = $$0.aD_();
        jd $$6 = tn.c($$0);
        for (jd $$7 : jd.c($$6, $$6.a($$0.j()).b(-1, -1, -1))) {
            boolean $$13;
            dtc $$8 = $$3.a_($$7);
            boolean $$9 = $$8.i();
            boolean $$10 = $$8.a(dga.kN);
            boolean $$11 = $$8.a(dga.hW);
            boolean $$12 = $$8.a(dga.hX);
            boolean bl2 = $$13 = $$10 || $$11 || $$12;
            if (!$$9 && !$$13) continue;
            float $$14 = $$9 ? 0.05f : 0.0f;
            double $$15 = (float)($$7.u() - $$5.u()) + 0.45f - $$14;
            double $$16 = (float)($$7.v() - $$5.v()) + 0.45f - $$14;
            double $$17 = (float)($$7.w() - $$5.w()) + 0.45f - $$14;
            double $$18 = (float)($$7.u() - $$5.u()) + 0.55f + $$14;
            double $$19 = (float)($$7.v() - $$5.v()) + 0.55f + $$14;
            double $$20 = (float)($$7.w() - $$5.w()) + 0.55f + $$14;
            if ($$9) {
                gex.a($$2, $$4, $$15, $$16, $$17, $$18, $$19, $$20, 0.5f, 0.5f, 1.0f, 1.0f, 0.5f, 0.5f, 1.0f);
                continue;
            }
            if ($$10) {
                gex.a($$2, $$4, $$15, $$16, $$17, $$18, $$19, $$20, 1.0f, 0.75f, 0.75f, 1.0f, 1.0f, 0.75f, 0.75f);
                continue;
            }
            if ($$11) {
                gex.a($$2, $$4, $$15, $$16, $$17, $$18, $$19, $$20, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f);
                continue;
            }
            if (!$$12) continue;
            gex.a($$2, $$4, $$15, $$16, $$17, $$18, $$19, $$20, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f);
        }
    }

    private void a(drx $$0, fbm $$1, fbi $$2) {
        dcw $$3 = $$0.i();
        if ($$3 == null) {
            return;
        }
        jd $$42 = $$0.aD_();
        jd $$52 = tn.c($$0);
        kh $$62 = $$0.j();
        exf $$72 = new exf($$62.u(), $$62.v(), $$62.w());
        for (jd $$8 : jd.c($$52, $$52.a($$62).b(-1, -1, -1))) {
            if (!$$3.a_($$8).a(dga.kN)) continue;
            ((exl)$$72).c($$8.u() - $$52.u(), $$8.v() - $$52.v(), $$8.w() - $$52.w());
        }
        $$72.a((ji $$4, int $$5, int $$6, int $$7) -> {
            float $$8 = 0.48f;
            float $$9 = (float)($$5 + $$52.u() - $$42.u()) + 0.5f - 0.48f;
            float $$10 = (float)($$6 + $$52.v() - $$42.v()) + 0.5f - 0.48f;
            float $$11 = (float)($$7 + $$52.w() - $$42.w()) + 0.5f - 0.48f;
            float $$12 = (float)($$5 + $$52.u() - $$42.u()) + 0.5f + 0.48f;
            float $$13 = (float)($$6 + $$52.v() - $$42.v()) + 0.5f + 0.48f;
            float $$14 = (float)($$7 + $$52.w() - $$42.w()) + 0.5f + 0.48f;
            gex.a($$2, $$1, $$4, $$9, $$10, $$11, $$12, $$13, $$14, 0.75f, 0.75f, 1.0f, 0.2f);
        });
    }

    @Override
    public boolean a(drx $$0) {
        return true;
    }

    @Override
    public int aW_() {
        return 96;
    }
}

