/*
 * Decompiled with CFR 0.152.
 */
public class gkx
extends glp<cjz, fvr> {
    private static final akr a = akr.b("textures/entity/guardian.png");
    private static final akr i = akr.b("textures/entity/guardian_beam.png");
    private static final gfh j = gfh.e(i);

    public gkx(gkj.a $$0) {
        this($$0, 0.5f, fyj.an);
    }

    protected gkx(gkj.a $$0, float $$1, fyi $$2) {
        super($$0, new fvr($$0.a($$2)), $$1);
    }

    @Override
    public boolean a(cjz $$0, gie $$1, double $$2, double $$3, double $$4) {
        btn $$5;
        if (super.a($$0, $$1, $$2, $$3, $$4)) {
            return true;
        }
        if ($$0.gm() && ($$5 = $$0.gn()) != null) {
            exc $$6 = this.a($$5, (double)$$5.dk() * 0.5, 1.0f);
            exc $$7 = this.a($$0, $$0.cL(), 1.0f);
            return $$1.a(new ewx($$7.c, $$7.d, $$7.e, $$6.c, $$6.d, $$6.e));
        }
        return false;
    }

    private exc a(btn $$0, double $$1, float $$2) {
        double $$3 = ayo.d((double)$$2, $$0.ad, $$0.dt());
        double $$4 = ayo.d((double)$$2, $$0.ae, $$0.dv()) + $$1;
        double $$5 = ayo.d((double)$$2, $$0.af, $$0.dz());
        return new exc($$3, $$4, $$5);
    }

    @Override
    public void a(cjz $$0, float $$1, float $$2, fbi $$3, gez $$4, int $$5) {
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        btn $$6 = $$0.gn();
        if ($$6 != null) {
            float $$7 = $$0.J($$2);
            float $$8 = $$0.go() + $$2;
            float $$9 = $$8 * 0.5f % 1.0f;
            float $$10 = $$0.cL();
            $$3.a();
            $$3.a(0.0f, $$10, 0.0f);
            exc $$11 = this.a($$6, (double)$$6.dk() * 0.5, $$2);
            exc $$12 = this.a($$0, $$10, $$2);
            exc $$13 = $$11.d($$12);
            float $$14 = (float)($$13.f() + 1.0);
            $$13 = $$13.d();
            float $$15 = (float)Math.acos($$13.d);
            float $$16 = (float)Math.atan2($$13.e, $$13.c);
            $$3.a(a.d.rotationDegrees((1.5707964f - $$16) * 57.295776f));
            $$3.a(a.b.rotationDegrees($$15 * 57.295776f));
            boolean $$17 = true;
            float $$18 = $$8 * 0.05f * -1.5f;
            float $$19 = $$7 * $$7;
            int $$20 = 64 + (int)($$19 * 191.0f);
            int $$21 = 32 + (int)($$19 * 191.0f);
            int $$22 = 128 - (int)($$19 * 64.0f);
            float $$23 = 0.2f;
            float $$24 = 0.282f;
            float $$25 = ayo.b($$18 + 2.3561945f) * 0.282f;
            float $$26 = ayo.a($$18 + 2.3561945f) * 0.282f;
            float $$27 = ayo.b($$18 + 0.7853982f) * 0.282f;
            float $$28 = ayo.a($$18 + 0.7853982f) * 0.282f;
            float $$29 = ayo.b($$18 + 3.926991f) * 0.282f;
            float $$30 = ayo.a($$18 + 3.926991f) * 0.282f;
            float $$31 = ayo.b($$18 + 5.4977875f) * 0.282f;
            float $$32 = ayo.a($$18 + 5.4977875f) * 0.282f;
            float $$33 = ayo.b($$18 + (float)Math.PI) * 0.2f;
            float $$34 = ayo.a($$18 + (float)Math.PI) * 0.2f;
            float $$35 = ayo.b($$18 + 0.0f) * 0.2f;
            float $$36 = ayo.a($$18 + 0.0f) * 0.2f;
            float $$37 = ayo.b($$18 + 1.5707964f) * 0.2f;
            float $$38 = ayo.a($$18 + 1.5707964f) * 0.2f;
            float $$39 = ayo.b($$18 + 4.712389f) * 0.2f;
            float $$40 = ayo.a($$18 + 4.712389f) * 0.2f;
            float $$41 = $$14;
            float $$42 = 0.0f;
            float $$43 = 0.4999f;
            float $$44 = -1.0f + $$9;
            float $$45 = $$14 * 2.5f + $$44;
            fbm $$46 = $$4.getBuffer(j);
            fbi.a $$47 = $$3.c();
            gkx.a($$46, $$47, $$33, $$41, $$34, $$20, $$21, $$22, 0.4999f, $$45);
            gkx.a($$46, $$47, $$33, 0.0f, $$34, $$20, $$21, $$22, 0.4999f, $$44);
            gkx.a($$46, $$47, $$35, 0.0f, $$36, $$20, $$21, $$22, 0.0f, $$44);
            gkx.a($$46, $$47, $$35, $$41, $$36, $$20, $$21, $$22, 0.0f, $$45);
            gkx.a($$46, $$47, $$37, $$41, $$38, $$20, $$21, $$22, 0.4999f, $$45);
            gkx.a($$46, $$47, $$37, 0.0f, $$38, $$20, $$21, $$22, 0.4999f, $$44);
            gkx.a($$46, $$47, $$39, 0.0f, $$40, $$20, $$21, $$22, 0.0f, $$44);
            gkx.a($$46, $$47, $$39, $$41, $$40, $$20, $$21, $$22, 0.0f, $$45);
            float $$48 = 0.0f;
            if ($$0.ai % 2 == 0) {
                $$48 = 0.5f;
            }
            gkx.a($$46, $$47, $$25, $$41, $$26, $$20, $$21, $$22, 0.5f, $$48 + 0.5f);
            gkx.a($$46, $$47, $$27, $$41, $$28, $$20, $$21, $$22, 1.0f, $$48 + 0.5f);
            gkx.a($$46, $$47, $$31, $$41, $$32, $$20, $$21, $$22, 1.0f, $$48);
            gkx.a($$46, $$47, $$29, $$41, $$30, $$20, $$21, $$22, 0.5f, $$48);
            $$3.b();
        }
    }

    private static void a(fbm $$0, fbi.a $$1, float $$2, float $$3, float $$4, int $$5, int $$6, int $$7, float $$8, float $$9) {
        $$0.a($$1, $$2, $$3, $$4).a($$5, $$6, $$7, 255).a($$8, $$9).b(gqc.d).c(0xF000F0).b($$1, 0.0f, 1.0f, 0.0f);
    }

    @Override
    public akr a(cjz $$0) {
        return a;
    }
}

