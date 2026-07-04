/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public class csu
extends cul {
    public static final int a = 10;
    private static final int b = 200;

    public csu(cul.a $$0) {
        super($$0);
    }

    @Override
    public bqr a(cyf $$0) {
        cmx $$1 = $$0.o();
        if ($$1 != null && this.a($$1).c() == exa.a.b) {
            $$1.c($$0.p());
        }
        return bqr.c;
    }

    @Override
    public cwo b(cuq $$0) {
        return cwo.j;
    }

    @Override
    public int a(cuq $$0, btn $$1) {
        return 200;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void a(dcw $$0, btn $$1, cuq $$2, int $$3) {
        boolean $$10;
        void $$5;
        block10: {
            block9: {
                if ($$3 < 0 || !($$1 instanceof cmx)) {
                    $$1.fw();
                    return;
                }
                cmx $$4 = (cmx)$$1;
                exa $$6 = this.a((cmx)$$5);
                if (!($$6 instanceof ewy)) break block9;
                ewy $$7 = (ewy)$$6;
                if ($$6.c() == exa.a.b) break block10;
            }
            $$1.fw();
            return;
        }
        int $$9 = this.a($$2, $$1) - $$3 + 1;
        boolean bl2 = $$10 = $$9 % 10 == 5;
        if ($$10) {
            dql $$17;
            boolean $$18;
            avo $$16;
            Object object;
            btg $$13;
            void $$8;
            jd $$11 = $$8.a();
            dtc $$12 = $$0.a_($$11);
            btg btg2 = $$13 = $$1.fs() == bqq.a ? $$5.fq() : $$5.fq().e();
            if ($$12.z() && $$12.l() != dmf.a) {
                this.a($$0, (ewy)$$8, $$12, $$1.g(0.0f), $$13);
            }
            if ((object = $$12.b()) instanceof dgd) {
                dgd $$14 = (dgd)object;
                avo $$15 = $$14.c();
            } else {
                $$16 = avp.cS;
            }
            $$0.a((cmx)$$5, $$11, $$16, avq.e);
            if (!$$0.x_() && (object = $$0.c_($$11)) instanceof dql && ($$18 = ($$17 = (dql)object).a($$0.Z(), (cmx)$$5, $$8.b()))) {
                bsy $$19 = $$2.equals($$5.a(bsy.b)) ? bsy.b : bsy.a;
                $$2.a(1, $$1, $$19);
            }
        }
    }

    private exa a(cmx $$02) {
        return cnr.a((bsr)$$02, (bsr $$0) -> !$$0.R_() && $$0.bA(), $$02.gy());
    }

    private void a(dcw $$0, ewy $$1, dtc $$2, exc $$3, btg $$4) {
        double $$5 = 3.0;
        int $$6 = $$4 == btg.b ? 1 : -1;
        int $$7 = $$0.E_().b(7, 12);
        le $$8 = new le(lm.b, $$2);
        ji $$9 = $$1.b();
        a $$10 = csu$a.a($$3, $$9);
        exc $$11 = $$1.e();
        for (int $$12 = 0; $$12 < $$7; ++$$12) {
            $$0.a($$8, $$11.c - (double)($$9 == ji.e ? 1.0E-6f : 0.0f), $$11.d, $$11.e - (double)($$9 == ji.c ? 1.0E-6f : 0.0f), $$10.a() * (double)$$6 * 3.0 * $$0.E_().j(), 0.0, $$10.c() * (double)$$6 * 3.0 * $$0.E_().j());
        }
    }

    record a(double a, double b, double c) {
        private static final double d = 1.0;
        private static final double e = 0.1;

        public static a a(exc $$0, ji $$1) {
            double $$2 = 0.0;
            return switch ($$1) {
                default -> throw new MatchException(null, null);
                case ji.a, ji.b -> new a($$0.c(), 0.0, -$$0.a());
                case ji.c -> new a(1.0, 0.0, -0.1);
                case ji.d -> new a(-1.0, 0.0, 0.1);
                case ji.e -> new a(-0.1, 0.0, -1.0);
                case ji.f -> new a(0.1, 0.0, 1.0);
            };
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "xd;yd;zd", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "xd;yd;zd", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "xd;yd;zd", "a", "b", "c"}, this, $$0);
        }
    }
}

