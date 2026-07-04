/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.mojang.datafixers.util.Pair
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;

public class dco {
    private static final dcp a = new dcp();
    private static final int b = 16;
    private final boolean c;
    private final a d;
    private final ayw e = ayw.a();
    private final dcw f;
    private final double g;
    private final double h;
    private final double i;
    @Nullable
    private final bsr j;
    private final float k;
    private final brk l;
    private final dcp m;
    private final lk n;
    private final lk o;
    private final jm<avo> p;
    private final ObjectArrayList<jd> q = new ObjectArrayList();
    private final Map<cmx, exc> r = Maps.newHashMap();

    public static brk a(dcw $$0, @Nullable bsr $$1) {
        return $$0.aj().d($$1, dco.b($$1));
    }

    public dco(dcw $$0, @Nullable bsr $$1, double $$2, double $$3, double $$4, float $$5, List<jd> $$6, a $$7, lk $$8, lk $$9, jm<avo> $$10) {
        this($$0, $$1, dco.a($$0, $$1), null, $$2, $$3, $$4, $$5, false, $$7, $$8, $$9, $$10);
        this.q.addAll($$6);
    }

    public dco(dcw $$0, @Nullable bsr $$1, double $$2, double $$3, double $$4, float $$5, boolean $$6, a $$7, List<jd> $$8) {
        this($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7);
        this.q.addAll($$8);
    }

    public dco(dcw $$0, @Nullable bsr $$1, double $$2, double $$3, double $$4, float $$5, boolean $$6, a $$7) {
        this($$0, $$1, dco.a($$0, $$1), null, $$2, $$3, $$4, $$5, $$6, $$7, lm.w, lm.v, avp.ke);
    }

    public dco(dcw $$0, @Nullable bsr $$1, @Nullable brk $$2, @Nullable dcp $$3, double $$4, double $$5, double $$6, float $$7, boolean $$8, a $$9, lk $$10, lk $$11, jm<avo> $$12) {
        this.f = $$0;
        this.j = $$1;
        this.k = $$7;
        this.g = $$4;
        this.h = $$5;
        this.i = $$6;
        this.c = $$8;
        this.d = $$9;
        this.l = $$2 == null ? $$0.aj().a(this) : $$2;
        this.m = $$3 == null ? this.a($$1) : $$3;
        this.n = $$10;
        this.o = $$11;
        this.p = $$12;
    }

    private dcp a(@Nullable bsr $$0) {
        return $$0 == null ? a : new dcm($$0);
    }

    public static float a(exc $$0, bsr $$1) {
        ewx $$2 = $$1.cK();
        double $$3 = 1.0 / (($$2.d - $$2.a) * 2.0 + 1.0);
        double $$4 = 1.0 / (($$2.e - $$2.b) * 2.0 + 1.0);
        double $$5 = 1.0 / (($$2.f - $$2.c) * 2.0 + 1.0);
        double $$6 = (1.0 - Math.floor(1.0 / $$3) * $$3) / 2.0;
        double $$7 = (1.0 - Math.floor(1.0 / $$5) * $$5) / 2.0;
        if ($$3 < 0.0 || $$4 < 0.0 || $$5 < 0.0) {
            return 0.0f;
        }
        int $$8 = 0;
        int $$9 = 0;
        for (double $$10 = 0.0; $$10 <= 1.0; $$10 += $$3) {
            for (double $$11 = 0.0; $$11 <= 1.0; $$11 += $$4) {
                for (double $$12 = 0.0; $$12 <= 1.0; $$12 += $$5) {
                    double $$13 = ayo.d($$10, $$2.a, $$2.d);
                    double $$14 = ayo.d($$11, $$2.b, $$2.e);
                    double $$15 = ayo.d($$12, $$2.c, $$2.f);
                    exc $$16 = new exc($$13 + $$6, $$14, $$15 + $$7);
                    if ($$1.dO().a(new dcf($$16, $$0, dcf.a.a, dcf.b.a, $$1)).c() == exa.a.a) {
                        ++$$8;
                    }
                    ++$$9;
                }
            }
        }
        return (float)$$8 / (float)$$9;
    }

    public float a() {
        return this.k;
    }

    public exc b() {
        return new exc(this.g, this.h, this.i);
    }

    public void c() {
        this.f.a(this.j, dxz.w, new exc(this.g, this.h, this.i));
        HashSet $$0 = Sets.newHashSet();
        int $$1 = 16;
        for (int $$2 = 0; $$2 < 16; ++$$2) {
            for (int $$3 = 0; $$3 < 16; ++$$3) {
                block2: for (int $$4 = 0; $$4 < 16; ++$$4) {
                    if ($$2 != 0 && $$2 != 15 && $$3 != 0 && $$3 != 15 && $$4 != 0 && $$4 != 15) continue;
                    double $$5 = (float)$$2 / 15.0f * 2.0f - 1.0f;
                    double $$6 = (float)$$3 / 15.0f * 2.0f - 1.0f;
                    double $$7 = (float)$$4 / 15.0f * 2.0f - 1.0f;
                    double $$8 = Math.sqrt($$5 * $$5 + $$6 * $$6 + $$7 * $$7);
                    $$5 /= $$8;
                    $$6 /= $$8;
                    $$7 /= $$8;
                    double $$10 = this.g;
                    double $$11 = this.h;
                    double $$12 = this.i;
                    float $$13 = 0.3f;
                    for (float $$9 = this.k * (0.7f + this.f.z.i() * 0.6f); $$9 > 0.0f; $$9 -= 0.22500001f) {
                        jd $$14 = jd.a($$10, $$11, $$12);
                        dtc $$15 = this.f.a_($$14);
                        epe $$16 = this.f.b_($$14);
                        if (!this.f.k($$14)) continue block2;
                        Optional<Float> $$17 = this.m.a(this, (dcc)this.f, $$14, $$15, $$16);
                        if ($$17.isPresent()) {
                            $$9 -= ($$17.get().floatValue() + 0.3f) * 0.3f;
                        }
                        if ($$9 > 0.0f && this.m.a(this, (dcc)this.f, $$14, $$15, $$9)) {
                            $$0.add($$14);
                        }
                        $$10 += $$5 * (double)0.3f;
                        $$11 += $$6 * (double)0.3f;
                        $$12 += $$7 * (double)0.3f;
                    }
                }
            }
        }
        this.q.addAll((Collection)$$0);
        float $$18 = this.k * 2.0f;
        int $$19 = ayo.a(this.g - (double)$$18 - 1.0);
        int $$20 = ayo.a(this.g + (double)$$18 + 1.0);
        int $$21 = ayo.a(this.h - (double)$$18 - 1.0);
        int $$22 = ayo.a(this.h + (double)$$18 + 1.0);
        int $$23 = ayo.a(this.i - (double)$$18 - 1.0);
        int $$24 = ayo.a(this.i + (double)$$18 + 1.0);
        List<bsr> $$25 = this.f.a_(this.j, new ewx($$19, $$21, $$23, $$20, $$22, $$24));
        exc $$26 = new exc(this.g, this.h, this.i);
        for (bsr $$27 : $$25) {
            cmx $$38;
            double $$36;
            double $$31;
            double $$30;
            double $$29;
            double $$32;
            double $$28;
            if ($$27.a(this) || !(($$28 = Math.sqrt($$27.g($$26)) / (double)$$18) <= 1.0) || ($$32 = Math.sqrt(($$29 = $$27.dt() - this.g) * $$29 + ($$30 = ($$27 instanceof cji ? $$27.dv() : $$27.dx()) - this.h) * $$30 + ($$31 = $$27.dz() - this.i) * $$31)) == 0.0) continue;
            $$29 /= $$32;
            $$30 /= $$32;
            $$31 /= $$32;
            if (this.m.a(this, $$27)) {
                $$27.a(this.l, this.m.b(this, $$27));
            }
            double $$33 = (1.0 - $$28) * (double)dco.a($$26, $$27) * (double)this.m.a($$27);
            if ($$27 instanceof btn) {
                btn $$34 = (btn)$$27;
                double $$35 = $$33 * (1.0 - $$34.g(buw.i));
            } else {
                $$36 = $$33;
            }
            exc $$37 = new exc($$29 *= $$36, $$30 *= $$36, $$31 *= $$36);
            $$27.i($$27.dr().e($$37));
            if (!(!($$27 instanceof cmx) || ($$38 = (cmx)$$27).R_() || $$38.f() && $$38.fZ().b)) {
                this.r.put($$38, $$37);
            }
            $$27.a(this.j);
        }
    }

    public void a(boolean $$0) {
        if (this.f.B) {
            this.f.a(this.g, this.h, this.i, this.p.a(), avq.e, 4.0f, (1.0f + (this.f.z.i() - this.f.z.i()) * 0.2f) * 0.7f, false);
        }
        boolean $$12 = this.d();
        if ($$0) {
            lk $$3;
            if (this.k < 2.0f || !$$12) {
                lk $$22 = this.n;
            } else {
                $$3 = this.o;
            }
            this.f.a($$3, this.g, this.h, this.i, 1.0, 0.0, 0.0);
        }
        if ($$12) {
            this.f.ag().a("explosion_blocks");
            ArrayList $$4 = new ArrayList();
            ad.c(this.q, this.f.z);
            for (jd $$5 : this.q) {
                this.f.a_($$5).a(this.f, $$5, this, ($$1, $$2) -> dco.a($$4, $$1, $$2));
            }
            for (Pair $$6 : $$4) {
                dfy.a(this.f, (jd)$$6.getSecond(), (cuq)$$6.getFirst());
            }
            this.f.ag().c();
        }
        if (this.c) {
            for (jd $$7 : this.q) {
                if (this.e.a(3) != 0 || !this.f.a_($$7).i() || !this.f.a_($$7.e()).i(this.f, $$7.e())) continue;
                this.f.b($$7, dfl.a(this.f, $$7));
            }
        }
    }

    private static void a(List<Pair<cuq, jd>> $$0, cuq $$1, jd $$2) {
        for (int $$3 = 0; $$3 < $$0.size(); ++$$3) {
            Pair<cuq, jd> $$4 = $$0.get($$3);
            cuq $$5 = (cuq)$$4.getFirst();
            if (!cjh.a($$5, $$1)) continue;
            $$0.set($$3, (Pair<cuq, jd>)Pair.of((Object)cjh.a($$5, $$1, 16), (Object)((jd)$$4.getSecond())));
            if (!$$1.e()) continue;
            return;
        }
        $$0.add((Pair<cuq, jd>)Pair.of((Object)$$1, (Object)$$2));
    }

    public boolean d() {
        return this.d != dco$a.a;
    }

    public Map<cmx, exc> e() {
        return this.r;
    }

    @Nullable
    private static btn b(@Nullable bsr $$0) {
        cnp $$3;
        bsr $$4;
        if ($$0 == null) {
            return null;
        }
        if ($$0 instanceof cji) {
            cji $$1 = (cji)$$0;
            return $$1.p();
        }
        if ($$0 instanceof btn) {
            btn $$2 = (btn)$$0;
            return $$2;
        }
        if ($$0 instanceof cnp && ($$4 = ($$3 = (cnp)$$0).s()) instanceof btn) {
            btn $$5 = (btn)$$4;
            return $$5;
        }
        return null;
    }

    @Nullable
    public btn f() {
        return dco.b(this.j);
    }

    @Nullable
    public bsr g() {
        return this.j;
    }

    public void h() {
        this.q.clear();
    }

    public List<jd> i() {
        return this.q;
    }

    public a j() {
        return this.d;
    }

    public lk k() {
        return this.n;
    }

    public lk l() {
        return this.o;
    }

    public jm<avo> m() {
        return this.p;
    }

    public boolean n() {
        if (this.d != dco$a.d || this.f.x_()) {
            return false;
        }
        if (this.j != null && this.j.am() == bsx.n) {
            return this.f.ab().b(dcs.c);
        }
        return true;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        public static final /* enum */ a d = new a();
        private static final /* synthetic */ a[] e;

        public static a[] values() {
            return (a[])e.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        static {
            e = dco$a.a();
        }
    }
}

