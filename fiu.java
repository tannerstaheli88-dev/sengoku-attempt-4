/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Strings
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.DataFixUtils
 *  it.unimi.dsi.fastutil.longs.LongSets
 *  it.unimi.dsi.fastutil.longs.LongSets$EmptySet
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  javax.annotation.Nullable
 */
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.mojang.datafixers.DataFixUtils;
import it.unimi.dsi.fastutil.longs.LongSets;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.client.ClientBrandRetriever;

public class fiu {
    private static final int a = 0xE0E0E0;
    private static final int b = 2;
    private static final int c = 2;
    private static final int d = 2;
    private static final Map<dyy.a, String> e = ad.a(new EnumMap(dyy.a.class), (? super T $$0) -> {
        $$0.put(dyy.a.a, "SW");
        $$0.put(dyy.a.b, "S");
        $$0.put(dyy.a.c, "OW");
        $$0.put(dyy.a.d, "O");
        $$0.put(dyy.a.e, "M");
        $$0.put(dyy.a.f, "ML");
    });
    private final fgo f;
    private final a g;
    private final fhx h;
    private exa i;
    private exa j;
    @Nullable
    private dcd k;
    @Nullable
    private dvi l;
    @Nullable
    private CompletableFuture<dvi> m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private final blr r = new blr(1);
    private final blr s = new blr(blw.values().length);
    private final blr t = new blr(1);
    private final blr u = new blr(1);
    private final Map<bls, blr> v = Map.of(bls.a, this.s);
    private final fkd w;
    private final fkf x;
    private final fke y;
    private final fkc z;

    public fiu(fgo $$0) {
        this.f = $$0;
        this.g = new a();
        this.h = $$0.h;
        this.w = new fkd(this.h, this.r);
        this.x = new fkf(this.h, this.s, () -> Float.valueOf($$0.r.s().g()));
        this.y = new fke(this.h, this.t);
        this.z = new fkc(this.h, this.u);
    }

    public void a() {
        this.m = null;
        this.l = null;
    }

    public void a(fhz $$0) {
        this.f.aH().a("debug");
        bsr $$1 = this.f.an();
        this.i = $$1.a(20.0, 0.0f, false);
        this.j = $$1.a(20.0, 0.0f, true);
        $$0.a(() -> {
            this.b($$0);
            this.c($$0);
            if (this.p) {
                int $$1 = $$0.a();
                int $$2 = $$1 / 2;
                this.w.a($$0, 0, this.w.a($$2));
                if (this.s.d() > 0) {
                    int $$3 = this.x.a($$2);
                    this.x.a($$0, $$1 - $$3, $$3);
                }
            }
            if (this.q) {
                int $$4 = $$0.a();
                int $$5 = $$4 / 2;
                if (!this.f.T()) {
                    this.z.a($$0, 0, this.z.a($$5));
                }
                int $$6 = this.y.a($$5);
                this.y.a($$0, $$4 - $$6, $$6);
            }
        });
        this.f.aH().c();
    }

    protected void b(fhz $$0) {
        List<String> $$1 = this.b();
        $$1.add("");
        boolean $$2 = this.f.V() != null;
        $$1.add("Debug charts: [F3+1] Profiler " + (this.o ? "visible" : "hidden") + "; [F3+2] " + ($$2 ? "FPS + TPS " : "FPS ") + (this.p ? "visible" : "hidden") + "; [F3+3] " + (!this.f.T() ? "Bandwidth + Ping" : "Ping") + (this.q ? " visible" : " hidden"));
        $$1.add("For help: press F3 + Q");
        this.a($$0, $$1, true);
    }

    protected void c(fhz $$0) {
        List<String> $$1 = this.c();
        this.a($$0, $$1, false);
    }

    private void a(fhz $$0, List<String> $$1, boolean $$2) {
        int $$3 = this.h.b;
        for (int $$4 = 0; $$4 < $$1.size(); ++$$4) {
            String $$5 = $$1.get($$4);
            if (Strings.isNullOrEmpty((String)$$5)) continue;
            int $$6 = this.h.b($$5);
            int $$7 = $$2 ? 2 : $$0.a() - 2 - $$6;
            int $$8 = 2 + $$3 * $$4;
            $$0.a($$7 - 1, $$8 - 1, $$7 + $$6 + 1, $$8 + $$3 - 1, -1873784752);
        }
        for (int $$9 = 0; $$9 < $$1.size(); ++$$9) {
            String $$10 = $$1.get($$9);
            if (Strings.isNullOrEmpty((String)$$10)) continue;
            int $$11 = this.h.b($$10);
            int $$12 = $$2 ? 2 : $$0.a() - 2 - $$11;
            int $$13 = 2 + $$3 * $$9;
            $$0.a(this.h, $$10, $$12, $$13, 0xE0E0E0, false);
        }
    }

    protected List<String> b() {
        gfc $$47;
        dcw $$23;
        String $$21;
        String $$13;
        String $$8;
        guo $$0 = this.f.V();
        fzg $$12 = this.f.L();
        vt $$2 = $$12.k();
        float $$3 = $$2.p();
        float $$4 = $$2.o();
        brc $$5 = this.r().s();
        if ($$5.j()) {
            String $$6 = " (frozen - stepping)";
        } else if ($$5.l()) {
            String $$7 = " (frozen)";
        } else {
            $$8 = "";
        }
        if ($$0 != null) {
            all $$9 = $$0.aQ();
            boolean $$10 = $$9.a();
            if ($$10) {
                $$8 = " (sprinting)";
            }
            String $$11 = $$10 ? "-" : String.format(Locale.ROOT, "%.1f", Float.valueOf($$5.g()));
            String $$122 = String.format(Locale.ROOT, "Integrated server @ %.1f/%s ms%s, %.0f tx, %.0f rx", Float.valueOf($$0.aP()), $$11, $$8, Float.valueOf($$3), Float.valueOf($$4));
        } else {
            $$13 = String.format(Locale.ROOT, "\"%s\" server%s, %.0f tx, %.0f rx", $$12.f(), $$8, Float.valueOf($$3), Float.valueOf($$4));
        }
        jd $$14 = this.f.an().do();
        if (this.f.av()) {
            return Lists.newArrayList((Object[])new String[]{"Minecraft " + ab.b().c() + " (" + this.f.i() + "/" + ClientBrandRetriever.getClientModName() + ")", this.f.z, $$13, this.f.f.g(), this.f.f.l(), "P: " + this.f.g.d() + ". T: " + this.f.r.h(), this.f.r.I(), "", String.format(Locale.ROOT, "Chunk-relative: %d %d %d", $$14.u() & 0xF, $$14.v() & 0xF, $$14.w() & 0xF)});
        }
        bsr $$15 = this.f.an();
        ji $$16 = $$15.cH();
        switch ($$16) {
            case c: {
                String $$17 = "Towards negative Z";
                break;
            }
            case d: {
                String $$18 = "Towards positive Z";
                break;
            }
            case e: {
                String $$19 = "Towards negative X";
                break;
            }
            case f: {
                String $$20 = "Towards positive X";
                break;
            }
            default: {
                $$21 = "Invalid";
            }
        }
        dcd $$22 = new dcd($$14);
        if (!Objects.equals(this.k, $$22)) {
            this.k = $$22;
            this.a();
        }
        LongSets.EmptySet $$24 = ($$23 = this.r()) instanceof aqu ? ((aqu)$$23).w() : LongSets.EMPTY_SET;
        ArrayList $$25 = Lists.newArrayList((Object[])new String[]{"Minecraft " + ab.b().c() + " (" + this.f.i() + "/" + ClientBrandRetriever.getClientModName() + (String)("release".equalsIgnoreCase(this.f.j()) ? "" : "/" + this.f.j()) + ")", this.f.z, $$13, this.f.f.g(), this.f.f.l(), "P: " + this.f.g.d() + ". T: " + this.f.r.h(), this.f.r.I()});
        String $$26 = this.q();
        if ($$26 != null) {
            $$25.add($$26);
        }
        $$25.add(String.valueOf(this.f.r.af().a()) + " FC: " + $$24.size());
        $$25.add("");
        $$25.add(String.format(Locale.ROOT, "XYZ: %.3f / %.5f / %.3f", this.f.an().dt(), this.f.an().dv(), this.f.an().dz()));
        $$25.add(String.format(Locale.ROOT, "Block: %d %d %d [%d %d %d]", $$14.u(), $$14.v(), $$14.w(), $$14.u() & 0xF, $$14.v() & 0xF, $$14.w() & 0xF));
        $$25.add(String.format(Locale.ROOT, "Chunk: %d %d %d [%d %d in r.%d.%d.mca]", $$22.e, kf.a($$14.v()), $$22.f, $$22.j(), $$22.k(), $$22.h(), $$22.i()));
        $$25.add(String.format(Locale.ROOT, "Facing: %s (%s) (%.1f / %.1f)", $$16, $$21, Float.valueOf(ayo.g($$15.dE())), Float.valueOf(ayo.g($$15.dG()))));
        dvi $$27 = this.t();
        if ($$27.C()) {
            $$25.add("Waiting for chunk...");
        } else {
            int $$28 = this.f.r.i().p().a($$14, 0);
            int $$29 = this.f.r.a(ddf.a, $$14);
            int $$30 = this.f.r.a(ddf.b, $$14);
            $$25.add("Client Light: " + $$28 + " (" + $$29 + " sky, " + $$30 + " block)");
            dvi $$31 = this.s();
            StringBuilder $$32 = new StringBuilder("CH");
            for (dyy.a $$33 : dyy.a.values()) {
                if (!$$33.b()) continue;
                $$32.append(" ").append(e.get($$33)).append(": ").append($$27.a($$33, $$14.u(), $$14.w()));
            }
            $$25.add($$32.toString());
            $$32.setLength(0);
            $$32.append("SH");
            for (dyy.a $$34 : dyy.a.values()) {
                if (!$$34.d()) continue;
                $$32.append(" ").append(e.get($$34)).append(": ");
                if ($$31 != null) {
                    $$32.append($$31.a($$34, $$14.u(), $$14.w()));
                    continue;
                }
                $$32.append("??");
            }
            $$25.add($$32.toString());
            if ($$14.v() >= this.f.r.I_() && $$14.v() < this.f.r.am()) {
                $$25.add("Biome: " + fiu.a(this.f.r.t($$14)));
                if ($$31 != null) {
                    float $$35 = $$23.aq();
                    long $$36 = $$31.u();
                    bqp $$37 = new bqp($$23.al(), $$23.aa(), $$36, $$35);
                    $$25.add(String.format(Locale.ROOT, "Local Difficulty: %.2f // %.2f (Day %d)", Float.valueOf($$37.b()), Float.valueOf($$37.d()), this.f.r.aa() / 24000L));
                } else {
                    $$25.add("Local Difficulty: ??");
                }
            }
            if ($$31 != null && $$31.s()) {
                $$25.add("Blending: Old");
            }
        }
        aqu $$38 = this.p();
        if ($$38 != null) {
            aqs $$39 = $$38.l();
            duz $$40 = $$39.g();
            dzm $$41 = $$39.i();
            $$40.a($$25, $$41, $$14);
            def.f $$42 = $$41.b();
            dea $$43 = $$40.d();
            $$43.a($$25, $$14, $$42);
            ddh.d $$44 = $$39.n();
            if ($$44 != null) {
                Object2IntMap<btq> $$45 = $$44.b();
                int $$46 = $$44.a();
                $$25.add("SC: " + $$46 + ", " + Stream.of(btq.values()).map($$1 -> Character.toUpperCase($$1.a().charAt(0)) + ": " + $$45.getInt($$1)).collect(Collectors.joining(", ")));
            } else {
                $$25.add("SC: N/A");
            }
        }
        if (($$47 = this.f.j.f()) != null) {
            $$25.add("Shader: " + $$47.a());
        }
        $$25.add(this.f.aj().j() + String.format(Locale.ROOT, " (Mood %d%%)", Math.round(this.f.s.d() * 100.0f)));
        return $$25;
    }

    private static String a(jm<ddw> $$02) {
        return (String)$$02.d().map($$0 -> $$0.a().toString(), $$0 -> "[unregistered " + String.valueOf($$0) + "]");
    }

    @Nullable
    private aqu p() {
        guo $$0 = this.f.V();
        if ($$0 != null) {
            return $$0.a(this.f.r.af());
        }
        return null;
    }

    @Nullable
    private String q() {
        aqu $$0 = this.p();
        if ($$0 != null) {
            return $$0.I();
        }
        return null;
    }

    private dcw r() {
        return (dcw)DataFixUtils.orElse(Optional.ofNullable(this.f.V()).flatMap($$0 -> Optional.ofNullable($$0.a(this.f.r.af()))), (Object)this.f.r);
    }

    @Nullable
    private dvi s() {
        if (this.m == null) {
            aqu $$02 = this.p();
            if ($$02 == null) {
                return null;
            }
            this.m = $$02.l().b(this.k.e, this.k.f, dvz.n, false).thenApply($$0 -> $$0.b(null));
        }
        return this.m.getNow(null);
    }

    private dvi t() {
        if (this.l == null) {
            this.l = this.f.r.d(this.k.e, this.k.f);
        }
        return this.l;
    }

    protected List<String> c() {
        bsr $$11;
        long $$02 = Runtime.getRuntime().maxMemory();
        long $$1 = Runtime.getRuntime().totalMemory();
        long $$2 = Runtime.getRuntime().freeMemory();
        long $$3 = $$1 - $$2;
        ArrayList $$4 = Lists.newArrayList((Object[])new String[]{String.format(Locale.ROOT, "Java: %s", System.getProperty("java.version")), String.format(Locale.ROOT, "Mem: %2d%% %03d/%03dMB", $$3 * 100L / $$02, fiu.b($$3), fiu.b($$02)), String.format(Locale.ROOT, "Allocation rate: %03dMB/s", fiu.b(this.g.a($$3))), String.format(Locale.ROOT, "Allocated: %2d%% %03dMB", $$1 * 100L / $$02, fiu.b($$1)), "", String.format(Locale.ROOT, "CPU: %s", fac.b()), "", String.format(Locale.ROOT, "Display: %dx%d (%s)", fgo.Q().aM().l(), fgo.Q().aM().m(), fac.a()), fac.c(), fac.d()});
        if (this.f.av()) {
            return $$4;
        }
        if (this.i.c() == exa.a.b) {
            jd $$5 = ((ewy)this.i).a();
            dtc $$6 = this.f.r.a_($$5);
            $$4.add("");
            $$4.add(String.valueOf(n.t) + "Targeted Block: " + $$5.u() + ", " + $$5.v() + ", " + $$5.w());
            $$4.add(String.valueOf(lt.e.b($$6.b())));
            for (Map.Entry<duf<?>, Comparable<?>> $$7 : $$6.C().entrySet()) {
                $$4.add(this.a($$7));
            }
            $$6.s().map($$0 -> "#" + String.valueOf($$0.b())).forEach($$4::add);
        }
        if (this.j.c() == exa.a.b) {
            jd $$8 = ((ewy)this.j).a();
            epe $$9 = this.f.r.b_($$8);
            $$4.add("");
            $$4.add(String.valueOf(n.t) + "Targeted Fluid: " + $$8.u() + ", " + $$8.v() + ", " + $$8.w());
            $$4.add(String.valueOf(lt.c.b($$9.a())));
            for (Map.Entry<duf<?>, Comparable<?>> $$10 : $$9.C().entrySet()) {
                $$4.add(this.a($$10));
            }
            $$9.k().map($$0 -> "#" + String.valueOf($$0.b())).forEach($$4::add);
        }
        if (($$11 = this.f.u) != null) {
            $$4.add("");
            $$4.add(String.valueOf(n.t) + "Targeted Entity");
            $$4.add(String.valueOf(lt.f.b($$11.am())));
        }
        return $$4;
    }

    private String a(Map.Entry<duf<?>, Comparable<?>> $$0) {
        duf<?> $$1 = $$0.getKey();
        Comparable<?> $$2 = $$0.getValue();
        Object $$3 = ad.a($$1, $$2);
        if (Boolean.TRUE.equals($$2)) {
            $$3 = String.valueOf(n.k) + (String)$$3;
        } else if (Boolean.FALSE.equals($$2)) {
            $$3 = String.valueOf(n.m) + (String)$$3;
        }
        return $$1.f() + ": " + (String)$$3;
    }

    private static long b(long $$0) {
        return $$0 / 1024L / 1024L;
    }

    public boolean d() {
        return this.n && !this.f.m.Y;
    }

    public boolean e() {
        return this.d() && this.o;
    }

    public boolean f() {
        return this.d() && this.q;
    }

    public boolean g() {
        return this.d() && this.p;
    }

    public void h() {
        this.n = !this.n;
    }

    public void i() {
        boolean bl2 = this.q = !this.n || !this.q;
        if (this.q) {
            this.n = true;
            this.p = false;
        }
    }

    public void j() {
        boolean bl2 = this.p = !this.n || !this.p;
        if (this.p) {
            this.n = true;
            this.q = false;
        }
    }

    public void k() {
        boolean bl2 = this.o = !this.n || !this.o;
        if (this.o) {
            this.n = true;
        }
    }

    public void a(long $$0) {
        this.r.a($$0);
    }

    public blr l() {
        return this.s;
    }

    public blr m() {
        return this.t;
    }

    public blr n() {
        return this.u;
    }

    public void a(long[] $$0, bls $$1) {
        blr $$2 = this.v.get((Object)$$1);
        if ($$2 != null) {
            $$2.a($$0);
        }
    }

    public void o() {
        this.n = false;
        this.s.e();
        this.t.e();
        this.u.e();
    }

    static class a {
        private static final int a = 500;
        private static final List<GarbageCollectorMXBean> b = ManagementFactory.getGarbageCollectorMXBeans();
        private long c = 0L;
        private long d = -1L;
        private long e = -1L;
        private long f = 0L;

        a() {
        }

        long a(long $$0) {
            long $$1 = System.currentTimeMillis();
            if ($$1 - this.c < 500L) {
                return this.f;
            }
            long $$2 = fiu$a.a();
            if (this.c != 0L && $$2 == this.e) {
                double $$3 = (double)TimeUnit.SECONDS.toMillis(1L) / (double)($$1 - this.c);
                long $$4 = $$0 - this.d;
                this.f = Math.round((double)$$4 * $$3);
            }
            this.c = $$1;
            this.d = $$0;
            this.e = $$2;
            return this.f;
        }

        private static long a() {
            long $$0 = 0L;
            for (GarbageCollectorMXBean $$1 : b) {
                $$0 += $$1.getCollectionCount();
            }
            return $$0;
        }
    }
}

