/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMaps
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public final class ddh {
    private static final Logger c = LogUtils.getLogger();
    private static final int d = 24;
    public static final int a = 8;
    public static final int b = 128;
    static final int e = (int)Math.pow(17.0, 2.0);
    private static final btq[] f = (btq[])Stream.of(btq.values()).filter($$0 -> $$0 != btq.h).toArray(btq[]::new);

    private ddh() {
    }

    public static d a(int $$0, Iterable<bsr> $$1, b $$2, ddg $$3) {
        ddk $$4 = new ddk();
        Object2IntOpenHashMap $$5 = new Object2IntOpenHashMap();
        for (bsr $$62 : $$1) {
            btq $$8;
            btp $$7;
            if ($$62 instanceof btp && (($$7 = (btp)$$62).fT() || $$7.Y()) || ($$8 = $$62.am().f()) == btq.h) continue;
            jd $$9 = $$62.do();
            $$2.query(dcd.a($$9), $$6 -> {
                dei.b $$7 = ddh.a($$9, (duy)$$6).b().a($$62.am());
                if ($$7 != null) {
                    $$4.a($$62.do(), $$7.b());
                }
                if ($$62 instanceof btp) {
                    $$3.a($$6.f(), $$8);
                }
                $$5.addTo((Object)$$8, 1);
            });
        }
        return new d($$0, (Object2IntOpenHashMap<btq>)$$5, $$4, $$3);
    }

    static ddw a(jd $$0, duy $$1) {
        return $$1.getNoiseBiome(jx.a($$0.u()), jx.a($$0.v()), jx.a($$0.w())).a();
    }

    public static void a(aqu $$0, dvi $$1, d $$2, boolean $$3, boolean $$4, boolean $$5) {
        $$0.ag().a("spawner");
        for (btq $$6 : f) {
            if (!$$3 && $$6.d() || !$$4 && !$$6.d() || !$$5 && $$6.e() || !$$2.a($$6, $$1.f())) continue;
            ddh.a($$6, $$0, $$1, $$2::a, $$2::a);
        }
        $$0.ag().c();
    }

    public static void a(btq $$0, aqu $$1, dvi $$2, c $$3, a $$4) {
        jd $$5 = ddh.a((dcw)$$1, $$2);
        if ($$5.v() < $$1.I_() + 1) {
            return;
        }
        ddh.a($$0, $$1, $$2, $$5, $$3, $$4);
    }

    @azt
    public static void a(btq $$02, aqu $$12, jd $$22) {
        ddh.a($$02, $$12, $$12.y($$22), $$22, (bsx<?> $$0, jd $$1, duy $$2) -> true, (btp $$0, duy $$1) -> {});
    }

    public static void a(btq $$0, aqu $$1, duy $$2, jd $$3, c $$4, a $$5) {
        ddq $$6 = $$1.a();
        duz $$7 = $$1.l().g();
        int $$8 = $$3.v();
        dtc $$9 = $$2.a_($$3);
        if ($$9.g($$2, $$3)) {
            return;
        }
        jd.a $$10 = new jd.a();
        int $$11 = 0;
        block0: for (int $$12 = 0; $$12 < 3; ++$$12) {
            int $$13 = $$3.u();
            int $$14 = $$3.w();
            int $$15 = 6;
            dei.c $$16 = null;
            buh $$17 = null;
            int $$18 = ayo.f($$1.z.i() * 4.0f);
            int $$19 = 0;
            for (int $$20 = 0; $$20 < $$18; ++$$20) {
                double $$24;
                $$10.d($$13 += $$1.z.a(6) - $$1.z.a(6), $$8, $$14 += $$1.z.a(6) - $$1.z.a(6));
                double $$21 = (double)$$13 + 0.5;
                double $$22 = (double)$$14 + 0.5;
                cmx $$23 = $$1.a($$21, (double)$$8, $$22, -1.0, false);
                if ($$23 == null || !ddh.a($$1, $$2, $$10, $$24 = $$23.i($$21, $$8, $$22))) continue;
                if ($$16 == null) {
                    Optional<dei.c> $$25 = ddh.a($$1, $$6, $$7, $$0, $$1.z, (jd)$$10);
                    if ($$25.isEmpty()) continue block0;
                    $$16 = $$25.get();
                    $$18 = $$16.c + $$1.z.a(1 + $$16.d - $$16.c);
                }
                if (!ddh.a($$1, $$0, $$6, $$7, $$16, $$10, $$24) || !$$4.test($$16.b, $$10, $$2)) continue;
                btp $$26 = ddh.a($$1, $$16.b);
                if ($$26 == null) {
                    return;
                }
                $$26.b($$21, $$8, $$22, $$1.z.i() * 360.0f, 0.0f);
                if (!ddh.a($$1, $$26, $$24)) continue;
                $$17 = $$26.a((ddl)$$1, $$1.d_($$26.do()), btr.a, $$17);
                ++$$19;
                $$1.a_($$26);
                $$5.run($$26, $$2);
                if (++$$11 >= $$26.fN()) {
                    return;
                }
                if ($$26.r($$19)) continue block0;
            }
        }
    }

    private static boolean a(aqu $$0, duy $$1, jd.a $$2, double $$3) {
        if ($$3 <= 576.0) {
            return false;
        }
        if ($$0.V().a(new exc((double)$$2.u() + 0.5, $$2.v(), (double)$$2.w() + 0.5), 24.0)) {
            return false;
        }
        return Objects.equals(new dcd($$2), $$1.f()) || $$0.g($$2);
    }

    private static boolean a(aqu $$0, btq $$1, ddq $$2, duz $$3, dei.c $$4, jd.a $$5, double $$6) {
        bsx<?> $$7 = $$4.b;
        if ($$7.f() == btq.h) {
            return false;
        }
        if (!$$7.e() && $$6 > (double)($$7.f().f() * $$7.f().f())) {
            return false;
        }
        if (!$$7.c() || !ddh.a($$0, $$2, $$3, $$1, $$4, (jd)$$5)) {
            return false;
        }
        if (!buk.a($$7, $$0, $$5)) {
            return false;
        }
        if (!buk.a($$7, $$0, btr.a, $$5, $$0.z)) {
            return false;
        }
        return $$0.b($$7.a((double)$$5.u() + 0.5, $$5.v(), (double)$$5.w() + 0.5));
    }

    @Nullable
    private static btp a(aqu $$0, bsx<?> $$1) {
        try {
            Object obj = $$1.a($$0);
            if (obj instanceof btp) {
                btp $$2 = (btp)obj;
                return $$2;
            }
            c.warn("Can't spawn entity of type: {}", (Object)lt.f.b($$1));
        }
        catch (Exception $$3) {
            c.warn("Failed to create mob", (Throwable)$$3);
        }
        return null;
    }

    private static boolean a(aqu $$0, btp $$1, double $$2) {
        if ($$2 > (double)($$1.am().f().f() * $$1.am().f().f()) && $$1.h($$2)) {
            return false;
        }
        return $$1.a((dcx)$$0, btr.a) && $$1.a((dcz)$$0);
    }

    private static Optional<dei.c> a(aqu $$0, ddq $$1, duz $$2, btq $$3, ayw $$4, jd $$5) {
        jm<ddw> $$6 = $$0.t($$5);
        if ($$3 == btq.g && $$6.a(awd.am) && $$4.i() < 0.98f) {
            return Optional.empty();
        }
        return ddh.a($$0, $$1, $$2, $$3, $$5, $$6).b($$4);
    }

    private static boolean a(aqu $$0, ddq $$1, duz $$2, btq $$3, dei.c $$4, jd $$5) {
        return ddh.a($$0, $$1, $$2, $$3, $$5, null).e().contains($$4);
    }

    private static bpf<dei.c> a(aqu $$0, ddq $$1, duz $$2, btq $$3, jd $$4, @Nullable jm<ddw> $$5) {
        if (ddh.a($$4, $$0, $$3, $$1)) {
            return ely.d;
        }
        return $$2.a($$5 != null ? $$5 : $$0.t($$4), $$1, $$3, $$4);
    }

    public static boolean a(jd $$0, aqu $$1, btq $$2, ddq $$3) {
        if ($$2 != btq.a || !$$1.a_($$0.e()).a(dga.fn)) {
            return false;
        }
        ejr $$4 = $$3.b().d(lu.aR).a(ejl.o);
        if ($$4 == null) {
            return false;
        }
        return $$3.a($$0, $$4).b();
    }

    private static jd a(dcw $$0, dvi $$1) {
        dcd $$2 = $$1.f();
        int $$3 = $$2.d() + $$0.z.a(16);
        int $$4 = $$2.e() + $$0.z.a(16);
        int $$5 = $$1.a(dyy.a.b, $$3, $$4) + 1;
        int $$6 = ayo.b($$0.z, $$0.I_(), $$5);
        return new jd($$3, $$6, $$4);
    }

    public static boolean a(dcc $$0, jd $$1, dtc $$2, epe $$3, bsx<?> $$4) {
        if ($$2.r($$0, $$1)) {
            return false;
        }
        if ($$2.m()) {
            return false;
        }
        if (!$$3.c()) {
            return false;
        }
        if ($$2.a(awe.aY)) {
            return false;
        }
        return !$$4.a($$2);
    }

    /*
     * WARNING - void declaration
     */
    public static void a(ddl $$0, jm<ddw> $$1, dcd $$2, ayw $$3) {
        dei $$4 = $$1.a().b();
        bpf<dei.c> $$5 = $$4.a(btq.b);
        if ($$5.d()) {
            return;
        }
        int $$6 = $$2.d();
        int $$7 = $$2.e();
        while ($$3.i() < $$4.a()) {
            Optional<dei.c> $$8 = $$5.b($$3);
            if ($$8.isEmpty()) continue;
            dei.c $$9 = $$8.get();
            int $$10 = $$9.c + $$3.a(1 + $$9.d - $$9.c);
            buh $$11 = null;
            int $$12 = $$6 + $$3.a(16);
            int $$13 = $$7 + $$3.a(16);
            int $$14 = $$12;
            int $$15 = $$13;
            for (int $$16 = 0; $$16 < $$10; ++$$16) {
                boolean $$17 = false;
                for (int $$18 = 0; !$$17 && $$18 < 4; ++$$18) {
                    jd $$19 = ddh.a((dcz)$$0, $$9.b, $$12, $$13);
                    if ($$9.b.c() && buk.a($$9.b, $$0, $$19)) {
                        btp $$26;
                        void $$25;
                        float $$20 = $$9.b.l();
                        double $$21 = ayo.a((double)$$12, (double)$$6 + (double)$$20, (double)$$6 + 16.0 - (double)$$20);
                        double $$22 = ayo.a((double)$$13, (double)$$7 + (double)$$20, (double)$$7 + 16.0 - (double)$$20);
                        if (!$$0.b($$9.b.a($$21, $$19.v(), $$22)) || !buk.a($$9.b, $$0, btr.b, jd.a($$21, (double)$$19.v(), $$22), $$0.E_())) continue;
                        try {
                            Object $$23 = $$9.b.a($$0.E());
                        }
                        catch (Exception $$24) {
                            c.warn("Failed to create mob", (Throwable)$$24);
                            continue;
                        }
                        if ($$25 == null) continue;
                        $$25.b($$21, $$19.v(), $$22, $$3.i() * 360.0f, 0.0f);
                        if ($$25 instanceof btp && ($$26 = (btp)$$25).a($$0, btr.b) && $$26.a($$0)) {
                            $$11 = $$26.a($$0, $$0.d_($$26.do()), btr.b, $$11);
                            $$0.a_($$26);
                            $$17 = true;
                        }
                    }
                    $$12 += $$3.a(5) - $$3.a(5);
                    $$13 += $$3.a(5) - $$3.a(5);
                    while ($$12 < $$6 || $$12 >= $$6 + 16 || $$13 < $$7 || $$13 >= $$7 + 16) {
                        $$12 = $$14 + $$3.a(5) - $$3.a(5);
                        $$13 = $$15 + $$3.a(5) - $$3.a(5);
                    }
                }
            }
        }
    }

    private static jd a(dcz $$0, bsx<?> $$1, int $$2, int $$3) {
        int $$4 = $$0.a(buk.b($$1), $$2, $$3);
        jd.a $$5 = new jd.a($$2, $$4, $$3);
        if ($$0.D_().h()) {
            do {
                $$5.c(ji.a);
            } while (!$$0.a_($$5).i());
            do {
                $$5.c(ji.a);
            } while ($$0.a_($$5).i() && $$5.v() > $$0.I_());
        }
        return buk.a($$1).a($$0, $$5.j());
    }

    @FunctionalInterface
    public static interface b {
        public void query(long var1, Consumer<dvi> var3);
    }

    public static class d {
        private final int a;
        private final Object2IntOpenHashMap<btq> b;
        private final ddk c;
        private final Object2IntMap<btq> d;
        private final ddg e;
        @Nullable
        private jd f;
        @Nullable
        private bsx<?> g;
        private double h;

        d(int $$0, Object2IntOpenHashMap<btq> $$1, ddk $$2, ddg $$3) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.e = $$3;
            this.d = Object2IntMaps.unmodifiable($$1);
        }

        private boolean a(bsx<?> $$0, jd $$1, duy $$2) {
            double $$4;
            this.f = $$1;
            this.g = $$0;
            dei.b $$3 = ddh.a($$1, $$2).b().a($$0);
            if ($$3 == null) {
                this.h = 0.0;
                return true;
            }
            this.h = $$4 = $$3.b();
            double $$5 = this.c.b($$1, $$4);
            return $$5 <= $$3.a();
        }

        private void a(btp $$0, duy $$1) {
            double $$7;
            bsx<?> $$2 = $$0.am();
            jd $$3 = $$0.do();
            if ($$3.equals(this.f) && $$2 == this.g) {
                double $$4 = this.h;
            } else {
                dei.b $$5 = ddh.a($$3, $$1).b().a($$2);
                if ($$5 != null) {
                    double $$6 = $$5.b();
                } else {
                    $$7 = 0.0;
                }
            }
            this.c.a($$3, $$7);
            btq $$8 = $$2.f();
            this.b.addTo((Object)$$8, 1);
            this.e.a(new dcd($$3), $$8);
        }

        public int a() {
            return this.a;
        }

        public Object2IntMap<btq> b() {
            return this.d;
        }

        boolean a(btq $$0, dcd $$1) {
            int $$2 = $$0.b() * this.a / e;
            if (this.b.getInt((Object)$$0) >= $$2) {
                return false;
            }
            return this.e.a($$0, $$1);
        }
    }

    @FunctionalInterface
    public static interface c {
        public boolean test(bsx<?> var1, jd var2, duy var3);
    }

    @FunctionalInterface
    public static interface a {
        public void run(btp var1, duy var2);
    }
}

