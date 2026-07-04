/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
import com.google.common.collect.ImmutableList;
import java.util.List;

public abstract sealed class dxa
extends Enum<dxa> {
    public static final /* enum */ dxa a = new dxa(){

        @Override
        public void a(aqu $$0, dxb $$1, List<chz> $$2, int $$3, jd $$4) {
            jd $$5 = new jd(0, 128, 0);
            for (chz $$6 : $$2) {
                $$6.a($$5);
            }
            $$1.a(b);
        }
    };
    public static final /* enum */ dxa b = new dxa(){

        @Override
        public void a(aqu $$0, dxb $$1, List<chz> $$2, int $$3, jd $$4) {
            if ($$3 < 100) {
                if ($$3 == 0 || $$3 == 50 || $$3 == 51 || $$3 == 52 || $$3 >= 95) {
                    $$0.c(3001, new jd(0, 128, 0), 0);
                }
            } else {
                $$1.a(c);
            }
        }
    };
    public static final /* enum */ dxa c = new dxa(){

        @Override
        public void a(aqu $$0, dxb $$1, List<chz> $$2, int $$3, jd $$4) {
            boolean $$7;
            int $$5 = 40;
            boolean $$6 = $$3 % 40 == 0;
            boolean bl2 = $$7 = $$3 % 40 == 39;
            if ($$6 || $$7) {
                int $$9 = $$3 / 40;
                List<edo.a> $$8 = edo.a($$0);
                if ($$9 < $$8.size()) {
                    edo.a $$10 = $$8.get($$9);
                    if ($$6) {
                        for (chz $$11 : $$2) {
                            $$11.a(new jd($$10.a(), $$10.d() + 1, $$10.b()));
                        }
                    } else {
                        int $$12 = 10;
                        for (jd $$13 : jd.c(new jd($$10.a() - 10, $$10.d() - 10, $$10.b() - 10), new jd($$10.a() + 10, $$10.d() + 10, $$10.b() + 10))) {
                            $$0.a($$13, false);
                        }
                        $$0.a(null, (double)((float)$$10.a() + 0.5f), (double)$$10.d(), (double)((float)$$10.b() + 0.5f), 5.0f, dcw.a.b);
                        efc $$14 = new efc(true, (List<edo.a>)ImmutableList.of((Object)$$10), new jd(0, 128, 0));
                        ece.K.a($$14, $$0, $$0.l().g(), ayw.a(), new jd($$10.a(), 45, $$10.b()));
                    }
                } else if ($$6) {
                    $$1.a(d);
                }
            }
        }
    };
    public static final /* enum */ dxa d = new dxa(){

        @Override
        public void a(aqu $$0, dxb $$1, List<chz> $$2, int $$3, jd $$4) {
            if ($$3 >= 100) {
                $$1.a(e);
                $$1.h();
                for (chz $$5 : $$2) {
                    $$5.a((jd)null);
                    $$0.a((bsr)$$5, $$5.dt(), $$5.dv(), $$5.dz(), 6.0f, dcw.a.a);
                    $$5.aq();
                }
            } else if ($$3 >= 80) {
                $$0.c(3001, new jd(0, 128, 0), 0);
            } else if ($$3 == 0) {
                for (chz $$6 : $$2) {
                    $$6.a(new jd(0, 128, 0));
                }
            } else if ($$3 < 5) {
                $$0.c(3001, new jd(0, 128, 0), 0);
            }
        }
    };
    public static final /* enum */ dxa e = new dxa(){

        @Override
        public void a(aqu $$0, dxb $$1, List<chz> $$2, int $$3, jd $$4) {
        }
    };
    private static final /* synthetic */ dxa[] f;

    public static dxa[] values() {
        return (dxa[])f.clone();
    }

    public static dxa valueOf(String $$0) {
        return Enum.valueOf(dxa.class, $$0);
    }

    public abstract void a(aqu var1, dxb var2, List<chz> var3, int var4, jd var5);

    private static /* synthetic */ dxa[] a() {
        return new dxa[]{a, b, c, d, e};
    }

    static {
        f = dxa.a();
    }
}

