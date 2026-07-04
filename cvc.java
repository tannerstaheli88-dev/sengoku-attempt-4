/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.LinkedHashMultiset
 *  com.google.common.collect.Multiset
 *  com.google.common.collect.Multisets
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Iterables;
import com.google.common.collect.LinkedHashMultiset;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import java.util.List;
import javax.annotation.Nullable;

public class cvc
extends csz {
    public static final int a = 128;
    public static final int b = 128;

    public cvc(cul.a $$0) {
        super($$0);
    }

    public static cuq a(dcw $$0, int $$1, int $$2, byte $$3, boolean $$4, boolean $$5) {
        cuq $$6 = new cuq(cut.rU);
        eqr $$7 = cvc.a($$0, $$1, $$2, $$3, $$4, $$5, $$0.af());
        $$6.b(kq.B, $$7);
        return $$6;
    }

    @Nullable
    public static eqt a(@Nullable eqr $$0, dcw $$1) {
        return $$0 == null ? null : $$1.a($$0);
    }

    @Nullable
    public static eqt b(cuq $$0, dcw $$1) {
        eqr $$2 = $$0.a(kq.B);
        return cvc.a($$2, $$1);
    }

    private static eqr a(dcw $$0, int $$1, int $$2, int $$3, boolean $$4, boolean $$5, akq<dcw> $$6) {
        eqt $$7 = eqt.a($$1, $$2, (byte)$$3, $$4, $$5, $$6);
        eqr $$8 = $$0.v();
        $$0.a($$8, $$7);
        return $$8;
    }

    public void a(dcw $$0, bsr $$1, eqt $$2) {
        if ($$0.af() != $$2.e || !($$1 instanceof cmx)) {
            return;
        }
        int $$3 = 1 << $$2.f;
        int $$4 = $$2.c;
        int $$5 = $$2.d;
        int $$6 = ayo.a($$1.dt() - (double)$$4) / $$3 + 64;
        int $$7 = ayo.a($$1.dz() - (double)$$5) / $$3 + 64;
        int $$8 = 128 / $$3;
        if ($$0.D_().h()) {
            $$8 /= 2;
        }
        eqt.a $$9 = $$2.a((cmx)$$1);
        ++$$9.b;
        jd.a $$10 = new jd.a();
        jd.a $$11 = new jd.a();
        boolean $$12 = false;
        for (int $$13 = $$6 - $$8 + 1; $$13 < $$6 + $$8; ++$$13) {
            if (($$13 & 0xF) != ($$9.b & 0xF) && !$$12) continue;
            $$12 = false;
            double $$14 = 0.0;
            for (int $$15 = $$7 - $$8 - 1; $$15 < $$7 + $$8; ++$$15) {
                epi.a $$40;
                if ($$13 < 0 || $$15 < -1 || $$13 >= 128 || $$15 >= 128) continue;
                int $$16 = ayo.h($$13 - $$6) + ayo.h($$15 - $$7);
                boolean $$17 = $$16 > ($$8 - 2) * ($$8 - 2);
                int $$18 = ($$4 / $$3 + $$13 - 64) * $$3;
                int $$19 = ($$5 / $$3 + $$15 - 64) * $$3;
                LinkedHashMultiset $$20 = LinkedHashMultiset.create();
                dvi $$21 = $$0.d(kf.a($$18), kf.a($$19));
                if ($$21.C()) continue;
                int $$22 = 0;
                double $$23 = 0.0;
                if ($$0.D_().h()) {
                    int $$24 = $$18 + $$19 * 231871;
                    if ((($$24 = $$24 * $$24 * 31287121 + $$24 * 11) >> 20 & 1) == 0) {
                        $$20.add((Object)dga.j.o().d($$0, jd.c), 10);
                    } else {
                        $$20.add((Object)dga.b.o().d($$0, jd.c), 100);
                    }
                    $$23 = 100.0;
                } else {
                    for (int $$25 = 0; $$25 < $$3; ++$$25) {
                        for (int $$26 = 0; $$26 < $$3; ++$$26) {
                            dtc $$31;
                            $$10.d($$18 + $$25, 0, $$19 + $$26);
                            int $$27 = $$21.a(dyy.a.b, $$10.u(), $$10.w()) + 1;
                            if ($$27 > $$0.I_() + 1) {
                                dtc $$28;
                                do {
                                    $$10.q(--$$27);
                                } while (($$28 = $$21.a_($$10)).d($$0, $$10) == epi.a && $$27 > $$0.I_());
                                if ($$27 > $$0.I_() && !$$28.u().c()) {
                                    dtc $$30;
                                    int $$29 = $$27 - 1;
                                    $$11.g($$10);
                                    do {
                                        $$11.q($$29--);
                                        $$30 = $$21.a_($$11);
                                        ++$$22;
                                    } while ($$29 > $$0.I_() && !$$30.u().c());
                                    $$28 = this.a($$0, $$28, $$10);
                                }
                            } else {
                                $$31 = dga.F.o();
                            }
                            $$2.a($$0, $$10.u(), $$10.w());
                            $$23 += (double)$$27 / (double)($$3 * $$3);
                            $$20.add((Object)$$31.d($$0, $$10));
                        }
                    }
                }
                $$22 /= $$3 * $$3;
                epi $$32 = (epi)Iterables.getFirst((Iterable)Multisets.copyHighestCountFirst((Multiset)$$20), (Object)epi.a);
                if ($$32 == epi.m) {
                    double $$33 = (double)$$22 * 0.1 + (double)($$13 + $$15 & 1) * 0.2;
                    if ($$33 < 0.5) {
                        epi.a $$34 = epi.a.c;
                    } else if ($$33 > 0.9) {
                        epi.a $$35 = epi.a.a;
                    } else {
                        epi.a $$36 = epi.a.b;
                    }
                } else {
                    double $$37 = ($$23 - $$14) * 4.0 / (double)($$3 + 4) + ((double)($$13 + $$15 & 1) - 0.5) * 0.4;
                    if ($$37 > 0.6) {
                        epi.a $$38 = epi.a.c;
                    } else if ($$37 < -0.6) {
                        epi.a $$39 = epi.a.a;
                    } else {
                        $$40 = epi.a.b;
                    }
                }
                $$14 = $$23;
                if ($$15 < 0 || $$16 >= $$8 * $$8 || $$17 && ($$13 + $$15 & 1) == 0) continue;
                $$12 |= $$2.a($$13, $$15, $$32.b($$40));
            }
        }
    }

    private dtc a(dcw $$0, dtc $$1, jd $$2) {
        epe $$3 = $$1.u();
        if (!$$3.c() && !$$1.d($$0, $$2, ji.b)) {
            return $$3.g();
        }
        return $$1;
    }

    private static boolean a(boolean[] $$0, int $$1, int $$2) {
        return $$0[$$2 * 128 + $$1];
    }

    public static void a(aqu $$0, cuq $$1) {
        eqt $$2 = cvc.b($$1, $$0);
        if ($$2 == null) {
            return;
        }
        if ($$0.af() != $$2.e) {
            return;
        }
        int $$3 = 1 << $$2.f;
        int $$4 = $$2.c;
        int $$5 = $$2.d;
        boolean[] $$6 = new boolean[16384];
        int $$7 = $$4 / $$3 - 64;
        int $$8 = $$5 / $$3 - 64;
        jd.a $$9 = new jd.a();
        for (int $$10 = 0; $$10 < 128; ++$$10) {
            for (int $$11 = 0; $$11 < 128; ++$$11) {
                jm<ddw> $$12 = $$0.t($$9.d(($$7 + $$11) * $$3, 0, ($$8 + $$10) * $$3));
                $$6[$$10 * 128 + $$11] = $$12.a(awd.ab);
            }
        }
        for (int $$13 = 1; $$13 < 127; ++$$13) {
            for (int $$14 = 1; $$14 < 127; ++$$14) {
                int $$15 = 0;
                for (int $$16 = -1; $$16 < 2; ++$$16) {
                    for (int $$17 = -1; $$17 < 2; ++$$17) {
                        if ($$16 == 0 && $$17 == 0 || !cvc.a($$6, $$13 + $$16, $$14 + $$17)) continue;
                        ++$$15;
                    }
                }
                epi.a $$18 = epi.a.d;
                epi $$19 = epi.a;
                if (cvc.a($$6, $$13, $$14)) {
                    $$19 = epi.p;
                    if ($$15 > 7 && $$14 % 2 == 0) {
                        switch (($$13 + (int)(ayo.a((float)$$14 + 0.0f) * 7.0f)) / 8 % 5) {
                            case 0: 
                            case 4: {
                                $$18 = epi.a.a;
                                break;
                            }
                            case 1: 
                            case 3: {
                                $$18 = epi.a.b;
                                break;
                            }
                            case 2: {
                                $$18 = epi.a.c;
                            }
                        }
                    } else if ($$15 > 7) {
                        $$19 = epi.a;
                    } else if ($$15 > 5) {
                        $$18 = epi.a.b;
                    } else if ($$15 > 3) {
                        $$18 = epi.a.a;
                    } else if ($$15 > 1) {
                        $$18 = epi.a.a;
                    }
                } else if ($$15 > 0) {
                    $$19 = epi.A;
                    $$18 = $$15 > 3 ? epi.a.b : epi.a.d;
                }
                if ($$19 == epi.a) continue;
                $$2.b($$13, $$14, $$19.b($$18));
            }
        }
    }

    @Override
    public void a(cuq $$0, dcw $$1, bsr $$2, int $$3, boolean $$4) {
        if ($$1.B) {
            return;
        }
        eqt $$5 = cvc.b($$0, $$1);
        if ($$5 == null) {
            return;
        }
        if ($$2 instanceof cmx) {
            cmx $$6 = (cmx)$$2;
            $$5.a($$6, $$0);
        }
        if (!$$5.h && ($$4 || $$2 instanceof cmx && ((cmx)$$2).eU() == $$0)) {
            this.a($$1, $$2, $$5);
        }
    }

    @Override
    @Nullable
    public zg<?> a(cuq $$0, dcw $$1, cmx $$2) {
        eqr $$3 = $$0.a(kq.B);
        eqt $$4 = cvc.a($$3, $$1);
        if ($$4 != null) {
            return $$4.a($$3, $$2);
        }
        return null;
    }

    @Override
    public void a(cuq $$0, dcw $$1) {
        cxt $$2 = $$0.c(kq.D);
        if ($$2 == null) {
            return;
        }
        switch ($$2) {
            case a: {
                cvc.a($$1, $$0);
                break;
            }
            case b: {
                cvc.c($$0, $$1);
            }
        }
    }

    private static void c(cuq $$0, dcw $$1) {
        eqt $$2 = cvc.b($$0, $$1);
        if ($$2 != null) {
            eqr $$3 = $$1.v();
            $$1.a($$3, $$2.e());
            $$0.b(kq.B, $$3);
        }
    }

    public static void a(dcw $$0, cuq $$1) {
        eqt $$2 = cvc.b($$1, $$0);
        if ($$2 != null) {
            eqr $$3 = $$0.v();
            eqt $$4 = $$2.b();
            $$0.a($$3, $$4);
            $$1.b(kq.B, $$3);
        }
    }

    @Override
    public void a(cuq $$0, cul.b $$1, List<wz> $$2, cwm $$3) {
        eqr $$4 = $$0.a(kq.B);
        eqt $$5 = $$4 != null ? $$1.a($$4) : null;
        cxt $$6 = $$0.a(kq.D);
        if ($$5 != null && ($$5.h || $$6 == cxt.a)) {
            $$2.add(wz.a("filled_map.locked", $$4.b()).a(n.h));
        }
        if ($$3.a()) {
            if ($$5 != null) {
                if ($$6 == null) {
                    $$2.add(cvc.a($$4));
                }
                byte $$7 = $$6 == cxt.b ? (byte)1 : 0;
                int $$8 = Math.min($$5.f + $$7, 4);
                $$2.add(wz.a("filled_map.scale", 1 << $$8).a(n.h));
                $$2.add(wz.a("filled_map.level", $$8, 4).a(n.h));
            } else {
                $$2.add(wz.c("filled_map.unknown").a(n.h));
            }
        }
    }

    public static wz a(eqr $$0) {
        return wz.a("filled_map.id", $$0.b()).a(n.h);
    }

    @Override
    public bqr a(cyf $$0) {
        dtc $$1 = $$0.q().a_($$0.a());
        if ($$1.a(awe.H)) {
            eqt $$2;
            if (!$$0.q().B && ($$2 = cvc.b($$0.n(), $$0.q())) != null && !$$2.a($$0.q(), $$0.a())) {
                return bqr.f;
            }
            return bqr.a($$0.q().B);
        }
        return super.a($$0);
    }
}

