/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.util.concurrent.RateLimiter
 *  com.mojang.authlib.yggdrasil.ProfileResult
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.StringUtils
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.RateLimiter;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.logging.LogUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;

public class fbt
extends gwq {
    static final akr a = akr.b("icon/info");
    static final akr b = akr.b("icon/new_realm");
    static final akr c = akr.b("realm_status/expired");
    static final akr B = akr.b("realm_status/expires_soon");
    static final akr C = akr.b("realm_status/open");
    static final akr D = akr.b("realm_status/closed");
    private static final akr E = akr.b("icon/invite");
    private static final akr F = akr.b("icon/news");
    static final Logger G = LogUtils.getLogger();
    private static final akr H = akr.b("textures/gui/title/realms.png");
    private static final akr I = akr.b("textures/gui/realms/no_realms.png");
    private static final wz J = wz.c("menu.online");
    private static final wz K = wz.c("mco.selectServer.loading");
    static final wz L = wz.c("mco.selectServer.uninitialized");
    static final wz M = wz.c("mco.selectServer.expiredList");
    private static final wz N = wz.c("mco.selectServer.expiredRenew");
    static final wz O = wz.c("mco.selectServer.expiredTrial");
    private static final wz P = wz.c("mco.selectServer.play");
    private static final wz Q = wz.c("mco.selectServer.leave");
    private static final wz R = wz.c("mco.selectServer.configure");
    static final wz S = wz.c("mco.selectServer.expired");
    static final wz T = wz.c("mco.selectServer.expires.soon");
    static final wz U = wz.c("mco.selectServer.expires.day");
    static final wz V = wz.c("mco.selectServer.open");
    static final wz W = wz.c("mco.selectServer.closed");
    static final wz X = wz.a("gui.narrate.button", L);
    private static final wz Y = wz.c("mco.selectServer.noRealms");
    private static final wz Z = wz.c("mco.invites.nopending");
    private static final wz aa = wz.c("mco.invites.pending");
    private static final wz ab = wz.c("mco.compatibility.incompatible.popup.title");
    private static final wz ac = wz.c("mco.compatibility.incompatible.releaseType.popup.message");
    private static final int ad = 100;
    private static final int ae = 3;
    private static final int af = 4;
    private static final int ag = 308;
    private static final int ah = 128;
    private static final int ai = 34;
    private static final int aj = 128;
    private static final int ak = 64;
    private static final int al = 5;
    private static final int am = 44;
    private static final int an = 11;
    private static final int ao = 40;
    private static final int ap = 20;
    private static final int aq = 216;
    private static final int ar = 36;
    private static final boolean as;
    private static boolean at;
    private final CompletableFuture<fbs.a> au = fbs.a();
    @Nullable
    private fev.c av;
    private final Set<UUID> aw = new HashSet<UUID>();
    private static boolean ax;
    private final RateLimiter ay;
    private final fod az;
    private fim aA;
    private fim aB;
    private fim aC;
    private fim aD;
    private fim aE;
    j aF;
    private fdo aG;
    private List<fcp> aH = List.of();
    fcs aI = new fcs();
    private volatile boolean aJ;
    @Nullable
    private volatile String aK;
    long aL;
    private final List<fco> aM = new ArrayList<fco>();
    private fim aN;
    private g aO;
    private g aP;
    private f aQ;
    @Nullable
    private flz aR;

    public fbt(fod $$0) {
        super(J);
        this.az = $$0;
        this.ay = RateLimiter.create((double)0.01666666753590107);
    }

    @Override
    public void aT_() {
        this.aG = new fdo(this.l);
        this.aF = new j();
        xn $$02 = wz.c("mco.invites.title");
        this.aO = new g($$02, E, $$1 -> this.l.a(new feh(this, $$02)));
        xn $$12 = wz.c("mco.news");
        this.aP = new g($$12, F, $$0 -> {
            String $$1 = this.aK;
            if ($$1 == null) {
                return;
            }
            fna.a((fod)this, $$1);
            if (this.aP.a() != 0) {
                ffb.a $$2 = ffb.b();
                $$2.b = false;
                ffb.b($$2);
                this.aP.a(0);
            }
        });
        this.aP.a(fjx.a($$12));
        this.aA = fim.a(P, (fim $$0) -> fbt.a(this.M(), this)).a(100).a();
        this.aD = fim.a(R, (fim $$0) -> this.f(this.M())).a(100).a();
        this.aC = fim.a(N, (fim $$0) -> this.e(this.M())).a(100).a();
        this.aE = fim.a(Q, (fim $$0) -> this.g(this.M())).a(100).a();
        this.aN = fim.a(wz.c("mco.selectServer.purchase"), (fim $$0) -> this.N()).b(100, 20).a();
        this.aB = fim.a(wy.k, (fim $$0) -> this.d()).a(100).a();
        if (fby.a == fby.b.b) {
            this.c(fit.a(wz.b("Snapshot"), wz.b("Release")).a(5, 5, 100, 20, wz.b("Realm"), ($$0, $$1) -> {
                at = $$1;
                this.aH = List.of();
                this.G();
            }));
        }
        this.a(fbt$f.a);
        this.F();
        this.au.thenAcceptAsync($$0 -> {
            fod $$1 = $$0.a(this.az);
            if ($$1 == null) {
                this.av = this.a(this.l.aY());
            } else {
                this.l.a($$1);
            }
        }, this.q);
    }

    public static boolean b() {
        return as && at;
    }

    @Override
    protected void c() {
        if (this.aR != null) {
            this.aF.a(this.m, this.aR);
            this.aR.a();
        }
    }

    @Override
    public void d() {
        this.l.a(this.az);
    }

    private void C() {
        if (this.aG.a() && this.aH.isEmpty() && this.aM.isEmpty()) {
            this.a(fbt$f.b);
        } else {
            this.a(fbt$f.c);
        }
    }

    private void a(f $$0) {
        if (this.aQ == $$0) {
            return;
        }
        if (this.aR != null) {
            this.aR.a($$1 -> this.e((fki)$$1));
        }
        this.aR = this.b($$0);
        this.aQ = $$0;
        this.aR.a($$1 -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
        this.c();
    }

    private flz b(f $$0) {
        flz $$1 = new flz(this);
        $$1.b(44);
        $$1.a(this.D());
        fma $$2 = this.c($$0);
        $$2.a();
        $$1.a($$2.w() + 22);
        $$1.b($$2);
        switch ($$0.ordinal()) {
            case 0: {
                $$1.c(new fjb(this.o, K));
                break;
            }
            case 1: {
                $$1.c(this.E());
                break;
            }
            case 2: {
                $$1.c(this.aF);
            }
        }
        return $$1;
    }

    private fma D() {
        int $$0 = 90;
        fmd $$1 = fmd.e().a(4);
        $$1.c().e();
        $$1.a(this.aO);
        $$1.a(this.aP);
        fmd $$2 = fmd.e();
        $$2.c().e();
        $$2.a(fme.a(90));
        $$2.a(fiz.a(128, 34, H, 128, 64), fmc::b);
        $$2.a(new flx(90, 44)).a($$1, fmc::c);
        return $$2;
    }

    private fma c(f $$0) {
        fly $$1 = new fly().c(4);
        fly.b $$2 = $$1.d(3);
        if ($$0 == fbt$f.c) {
            $$2.a(this.aA);
            $$2.a(this.aD);
            $$2.a(this.aC);
            $$2.a(this.aE);
        }
        $$2.a(this.aN);
        $$2.a(this.aB);
        return $$1;
    }

    private fmd E() {
        fmd $$0 = fmd.d().a(8);
        $$0.c().b();
        $$0.a(fiz.a(130, 64, I, 130, 64));
        fix $$1 = new fix(308, Y, this.o, false, 4);
        $$0.a($$1);
        return $$0;
    }

    void F() {
        fcp $$0 = this.M();
        this.aN.j = this.aQ != fbt$f.a;
        this.aA.j = $$0 != null && this.a($$0);
        this.aC.j = $$0 != null && this.b($$0);
        this.aE.j = $$0 != null && this.d($$0);
        this.aD.j = $$0 != null && this.c($$0);
    }

    boolean a(fcp $$0) {
        boolean $$1 = !$$0.j && $$0.e == fcp.c.b;
        return $$1 && ($$0.d() || $$0.e() || fbt.i($$0));
    }

    private boolean b(fcp $$0) {
        return $$0.j && fbt.i($$0);
    }

    private boolean c(fcp $$0) {
        return fbt.i($$0) && $$0.e != fcp.c.c;
    }

    private boolean d(fcp $$0) {
        return !fbt.i($$0);
    }

    @Override
    public void e() {
        super.e();
        if (this.av != null) {
            this.av.b();
        }
    }

    public static void f() {
        fgo.Q().aY().d.a();
    }

    public static void g() {
        fgo.Q().aY().c.a();
    }

    private void G() {
        for (fev.e<?> $$0 : this.l.aY().a()) {
            $$0.a();
        }
    }

    private fev.c a(fdm $$02) {
        fev.c $$12 = $$02.a.a();
        $$12.a($$02.c, (T $$0) -> {
            this.aG.a($$0.a());
            this.aH = $$0.b();
            this.J();
            boolean $$1 = false;
            for (fcp $$2 : this.aG) {
                if (!this.j($$2)) continue;
                $$1 = true;
            }
            if (!ax && $$1) {
                ax = true;
                this.K();
            }
        });
        fbt.a(fby::d, (T $$0) -> {
            this.aM.clear();
            this.aM.addAll((Collection<fco>)$$0);
            for (fco $$1 : $$0) {
                fco.a $$2;
                fjo $$3;
                if (!($$1 instanceof fco.a) || ($$3 = ($$2 = (fco.a)$$1).a(this, this::a)) == null) continue;
                this.l.a($$3);
                this.a((Collection<fco>)List.of($$1));
                break;
            }
            if (!this.aM.isEmpty() && this.aQ != fbt$f.a) {
                this.J();
            }
        });
        $$12.a($$02.d, (T $$0) -> {
            this.aO.a((int)$$0);
            this.aO.a($$0 == 0 ? fjx.a(Z) : fjx.a(aa));
            if ($$0 > 0 && this.ay.tryAcquire(1)) {
                this.l.aV().c(wz.a("mco.configure.world.invite.narration", $$0));
            }
        });
        $$12.a($$02.e, (T $$0) -> {
            this.aJ = $$0;
        });
        $$12.a($$02.g, (T $$0) -> {
            this.aI = $$0;
        });
        $$12.a($$02.f, (T $$1) -> {
            $$0.h.a((fcn)$$1);
            this.aK = $$0.h.b();
            this.aP.a($$0.h.a() ? Integer.MAX_VALUE : 0);
        });
        return $$12;
    }

    private void a(Collection<fco> $$0) {
        ArrayList<UUID> $$12 = new ArrayList<UUID>($$0.size());
        for (fco $$2 : $$0) {
            if ($$2.a() || this.aw.contains($$2.c())) continue;
            $$12.add($$2.c());
        }
        if (!$$12.isEmpty()) {
            fbt.a((fby $$1) -> {
                $$1.a($$12);
                return null;
            }, (T $$1) -> this.aw.addAll($$12));
        }
    }

    private static <T> void a(k<T> $$02, Consumer<T> $$1) {
        fgo $$2 = fgo.Q();
        ((CompletableFuture)CompletableFuture.supplyAsync(() -> {
            try {
                return $$02.request(fby.a($$2));
            }
            catch (fdj $$2) {
                throw new RuntimeException($$2);
            }
        }).thenAcceptAsync($$1, (Executor)$$2)).exceptionally($$0 -> {
            G.error("Failed to execute call to Realms Service", $$0);
            return null;
        });
    }

    private void J() {
        fcp $$0 = this.M();
        this.aF.J();
        for (fco $$1 : this.aM) {
            if (!this.a($$1)) continue;
            this.a((Collection<fco>)List.of($$1));
            break;
        }
        for (fcp $$2 : this.aH) {
            this.aF.a(new a($$2));
        }
        for (fcp $$3 : this.aG) {
            l $$5;
            if (fbt.b() && !$$3.h()) {
                if ($$3.e == fcp.c.c) continue;
                i $$4 = new i($$3);
            } else {
                $$5 = new l($$3);
            }
            this.aF.a($$5);
            if ($$0 == null || $$0.a != $$3.a) continue;
            this.aF.a($$5);
        }
        this.C();
        this.F();
    }

    private boolean a(fco $$0) {
        if ($$0 instanceof fco.c) {
            fco.c $$1 = (fco.c)$$0;
            wz $$2 = $$1.d();
            int $$3 = this.o.b($$2, 216);
            int $$4 = ayo.e($$3 + 7, 36) - 1;
            this.aF.a(new h($$2, $$4 + 2, $$1));
            for (int $$5 = 0; $$5 < $$4; ++$$5) {
                this.aF.a(new d(this));
            }
            this.aF.a(new b($$1.a(this)));
            return true;
        }
        return false;
    }

    private void K() {
        new Thread(() -> {
            List<fcx> $$0 = fbx.a();
            fby $$1 = fby.a();
            fck $$2 = new fck();
            $$2.a = $$0;
            $$2.b = this.L();
            try {
                $$1.a($$2);
            }
            catch (Throwable $$3) {
                G.warn("Could not send ping result to Realms: ", $$3);
            }
        }).start();
    }

    private List<Long> L() {
        ArrayList $$0 = Lists.newArrayList();
        for (fcp $$1 : this.aG) {
            if (!this.j($$1)) continue;
            $$0.add($$1.a);
        }
        return $$0;
    }

    private void e(@Nullable fcp $$0) {
        if ($$0 != null) {
            String $$1 = axj.a($$0.b, this.l.X().b(), $$0.k);
            this.l.o.a($$1);
            ad.k().a($$1);
        }
    }

    private void f(@Nullable fcp $$0) {
        if ($$0 != null && this.l.b($$0.g)) {
            this.l.a(new fdx(this, $$0.a));
        }
    }

    private void g(@Nullable fcp $$0) {
        if ($$0 != null && !this.l.b($$0.g)) {
            xn $$12 = wz.c("mco.configure.world.leave.question.line1");
            this.l.a(fej.a(this, $$12, (fjo $$1) -> this.h($$0)));
        }
    }

    @Nullable
    private fcp M() {
        Object e2 = this.aF.h();
        if (e2 instanceof l) {
            l $$0 = (l)e2;
            return $$0.c();
        }
        return null;
    }

    private void h(final fcp $$0) {
        new Thread("Realms-leave-server"){

            @Override
            public void run() {
                try {
                    fby $$02 = fby.a();
                    $$02.d($$0.a);
                    fbt.this.l.execute(fbt::g);
                }
                catch (fdj $$1) {
                    G.error("Couldn't configure world", (Throwable)$$1);
                    fbt.this.l.execute(() -> fbt.this.l.a(new feb($$1, (fod)fbt.this)));
                }
            }
        }.start();
        this.l.a(this);
    }

    void a(UUID $$0) {
        fbt.a((fby $$1) -> {
            $$1.b(List.of($$0));
            return null;
        }, (T $$12) -> {
            this.aM.removeIf($$1 -> $$1.b() && $$0.equals($$1.c()));
            this.J();
        });
    }

    public void h() {
        this.aF.a((e)null);
        fbt.g();
    }

    @Override
    public wz i() {
        return switch (this.aQ.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> wy.a(new wz[]{super.i(), K});
            case 1 -> wy.a(new wz[]{super.i(), Y});
            case 2 -> super.i();
        };
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        if (fbt.b()) {
            $$0.b(this.o, "Minecraft " + ab.b().c(), 2, this.n - 10, -1);
        }
        if (this.aJ && this.aN.j) {
            fds.a($$0, this.aN);
        }
        switch (fby.a) {
            case b: {
                this.a($$0, "STAGE!", -256);
                break;
            }
            case c: {
                this.a($$0, "LOCAL!", 0x7FFF7F);
            }
        }
    }

    private void N() {
        this.l.a(new fds(this, this.aJ));
    }

    public static void a(@Nullable fcp $$0, fod $$1) {
        fbt.a($$0, $$1, false);
    }

    public static void a(@Nullable fcp $$0, fod $$1, boolean $$2) {
        if ($$0 != null) {
            if (!fbt.b() || $$2 || $$0.i()) {
                fgo.Q().a(new fed($$1, new ffm($$1, $$0)));
                return;
            }
            switch ($$0.u) {
                case f: {
                    fgo.Q().a(new fed($$1, new ffm($$1, $$0)));
                    break;
                }
                case a: {
                    fbt.a($$0, $$1, wz.c("mco.compatibility.unverifiable.title").b(-171), wz.c("mco.compatibility.unverifiable.message"), wy.j);
                    break;
                }
                case d: {
                    fbt.a($$0, $$1, wz.c("selectWorld.backupQuestion.downgrade").b(-2142128), wz.a("mco.compatibility.downgrade.description", wz.b($$0.t).b(-171), wz.b(ab.b().c()).b(-171)), wz.c("mco.compatibility.downgrade"));
                    break;
                }
                case e: {
                    fbt.b($$0, $$1);
                    break;
                }
                case b: {
                    fgo.Q().a(new fjo.a($$1, ab).a(wz.a("mco.compatibility.incompatible.series.popup.message", wz.b($$0.t).b(-171), wz.b(ab.b().c()).b(-171))).a(wy.k, fjo::d).a());
                    break;
                }
                case c: {
                    fgo.Q().a(new fjo.a($$1, ab).a(ac).a(wy.k, fjo::d).a());
                }
            }
        }
    }

    private static void a(fcp $$0, fod $$1, wz $$22, wz $$3, wz $$4) {
        fgo.Q().a(new fjo.a($$1, $$22).a($$3).a($$4, (fjo $$2) -> {
            fgo.Q().a(new fed($$1, new ffm($$1, $$0)));
            fbt.g();
        }).a(wy.e, fjo::d).a());
    }

    private static void b(fcp $$0, fod $$1) {
        xn $$2 = wz.c("mco.compatibility.upgrade.title").b(-171);
        xn $$3 = wz.c("mco.compatibility.upgrade");
        xn $$4 = wz.b($$0.t).b(-171);
        xn $$5 = wz.b(ab.b().c()).b(-171);
        xn $$6 = fbt.i($$0) ? wz.a("mco.compatibility.upgrade.description", $$4, $$5) : wz.a("mco.compatibility.upgrade.friend.description", $$4, $$5);
        fbt.a($$0, $$1, $$2, $$6, $$3);
    }

    public static wz a(String $$0, boolean $$1) {
        return fbt.a($$0, $$1 ? -8355712 : -2142128);
    }

    public static wz a(String $$0, int $$1) {
        if (StringUtils.isBlank((CharSequence)$$0)) {
            return wy.a;
        }
        return wz.a("mco.version", wz.b($$0).b($$1));
    }

    static boolean i(fcp $$0) {
        return fgo.Q().b($$0.g);
    }

    private boolean j(fcp $$0) {
        return fbt.i($$0) && !$$0.j;
    }

    private void a(fhz $$0, String $$1, int $$2) {
        $$0.c().a();
        $$0.c().a(this.m / 2 - 25, 20.0f, 0.0f);
        $$0.c().a(a.f.rotationDegrees(-20.0f));
        $$0.c().b(1.5f, 1.5f, 1.5f);
        $$0.a(this.o, $$1, 0, 0, $$2, false);
        $$0.c().b();
    }

    static {
        at = as = !ab.b().g();
    }

    class j
    extends gwp<e> {
        public j() {
            super(fbt.this.m, fbt.this.n, 0, 36);
        }

        @Override
        public void a(@Nullable e $$0) {
            super.a($$0);
            fbt.this.F();
        }

        @Override
        public int a() {
            return this.l() * 36;
        }

        @Override
        public int b() {
            return 300;
        }
    }

    static class g
    extends fjr.b {
        private static final akr[] d = new akr[]{akr.b("notification/1"), akr.b("notification/2"), akr.b("notification/3"), akr.b("notification/4"), akr.b("notification/5"), akr.b("notification/more")};
        private static final int u = Integer.MAX_VALUE;
        private static final int v = 20;
        private static final int w = 14;
        private int x;

        public g(wz $$0, akr $$1, fim.c $$2) {
            super(20, 20, $$0, 14, 14, $$1, $$2, null);
        }

        int a() {
            return this.x;
        }

        public void a(int $$0) {
            this.x = $$0;
        }

        @Override
        public void b(fhz $$0, int $$1, int $$2, float $$3) {
            super.b($$0, $$1, $$2, $$3);
            if (this.j && this.x != 0) {
                this.a($$0);
            }
        }

        private void a(fhz $$0) {
            $$0.a(d[Math.min(this.x, 6) - 1], this.D() + this.y() - 5, this.E() - 3, 8, 8);
        }
    }

    static final class f
    extends Enum<f> {
        public static final /* enum */ f a = new f();
        public static final /* enum */ f b = new f();
        public static final /* enum */ f c = new f();
        private static final /* synthetic */ f[] d;

        public static f[] values() {
            return (f[])d.clone();
        }

        public static f valueOf(String $$0) {
            return Enum.valueOf(f.class, $$0);
        }

        private static /* synthetic */ f[] a() {
            return new f[]{a, b, c};
        }

        static {
            d = fbt$f.a();
        }
    }

    static interface k<T> {
        public T request(fby var1) throws fdj;
    }

    class a
    extends e {
        private static final wz f = wz.c("mco.snapshot.start");
        private static final int g = 5;
        private final fka h;
        private final fcp i;

        public a(fcp $$0) {
            this.h = new fka();
            this.i = $$0;
            this.h.a(fjx.a(wz.c("mco.snapshot.tooltip")));
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
            $$0.a(b, $$3 - 5, $$2 + $$5 / 2 - 10, 40, 20);
            int $$10 = $$2 + $$5 / 2 - ((fbt)fbt.this).o.b / 2;
            $$0.b(fbt.this.o, f, $$3 + 40 - 2, $$10 - 5, 0x7FFF7F);
            $$0.b(fbt.this.o, wz.a("mco.snapshot.description", new Object[]{this.i.c}), $$3 + 40 - 2, $$10 + 5, -8355712);
            this.h.a($$8, this.aO_(), new fms($$3, $$2, $$4, $$5));
        }

        @Override
        public boolean a(double $$0, double $$1, int $$2) {
            this.c();
            return true;
        }

        @Override
        public boolean a(int $$0, int $$1, int $$2) {
            if (fmn.a($$0)) {
                this.c();
                return true;
            }
            return super.a($$0, $$1, $$2);
        }

        private void c() {
            fbt.this.l.aj().a(gtv.a(avp.Ar, 1.0f));
            fbt.this.l.a(new fjo.a(fbt.this, wz.c("mco.snapshot.createSnapshotPopup.title")).a(wz.c("mco.snapshot.createSnapshotPopup.text")).a(wz.c("mco.selectServer.create"), $$0 -> fbt.this.l.a(new fdz(fbt.this, this.i.a))).a(wy.e, fjo::d).a());
        }

        @Override
        public wz a() {
            return wz.a("gui.narrate.button", wy.a(new wz[]{f, wz.a("mco.snapshot.description", new Object[]{this.i.c})}));
        }
    }

    class i
    extends e {
        private final fcp f;
        private final fka g;

        public i(fcp $$0) {
            this.g = new fka();
            this.f = $$0;
            if (!$$0.j) {
                this.g.a(fjx.a(wz.c("mco.snapshot.parent.tooltip")));
            }
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
            int $$10 = this.b($$3);
            int $$11 = this.a($$2);
            ffd.a($$0, $$3, $$2, 32, this.f.g);
            wz $$12 = fbt.a(this.f.t, -8355712);
            int $$13 = this.a($$3, $$4, $$12);
            this.a($$0, this.f.b(), $$10, $$11, $$13, -8355712);
            if ($$12 != wy.a) {
                $$0.a(fbt.this.o, $$12, $$13, $$11, -8355712, false);
            }
            $$0.a(fbt.this.o, this.f.a(), $$10, this.c($$11), -8355712, false);
            this.a($$0, $$2, $$3, this.f);
            this.a(this.f, $$0, $$3 + $$4, $$2, $$6, $$7);
            this.g.a($$8, this.aO_(), new fms($$3, $$2, $$4, $$5));
        }

        @Override
        public wz a() {
            return wz.b(this.f.c);
        }
    }

    class l
    extends e {
        private static final wz f = wz.c("mco.onlinePlayers");
        private static final int g = 9;
        private static final int h = 36;
        private final fcp i;
        private final fka j;

        public l(fcp $$0) {
            this.j = new fka();
            this.i = $$0;
            boolean $$1 = fbt.i($$0);
            if (fbt.b() && $$1 && $$0.h()) {
                this.j.a(fjx.a(wz.a("mco.snapshot.paired", new Object[]{$$0.s})));
            } else if (!$$1 && $$0.f()) {
                this.j.a(fjx.a(wz.a("mco.snapshot.friendsRealm.downgrade", new Object[]{$$0.t})));
            }
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
            if (this.i.e == fcp.c.c) {
                $$0.a(b, $$3 - 5, $$2 + $$5 / 2 - 10, 40, 20);
                int $$10 = $$2 + $$5 / 2 - ((fbt)fbt.this).o.b / 2;
                $$0.b(fbt.this.o, L, $$3 + 40 - 2, $$10, 0x7FFF7F);
                return;
            }
            this.a(this.i, $$0, $$3 + 36, $$2, $$6, $$7);
            ffd.a($$0, $$3, $$2, 32, this.i.g);
            this.a($$0, $$2, $$3, $$4);
            this.a($$0, $$2, $$3);
            this.a($$0, $$2, $$3, this.i);
            boolean $$11 = this.a($$0, $$2, $$3, $$4, $$5, $$6, $$7);
            this.a(this.i, $$0, $$3 + $$4, $$2, $$6, $$7);
            if (!$$11) {
                this.j.a($$8, this.aO_(), new fms($$3, $$2, $$4, $$5));
            }
        }

        private void a(fhz $$0, int $$1, int $$2, int $$3) {
            int $$4 = this.b($$2);
            int $$5 = this.a($$1);
            wz $$6 = fbt.a(this.i.t, this.i.d());
            int $$7 = this.a($$2, $$3, $$6);
            this.a($$0, this.i.b(), $$4, $$5, $$7, -1);
            if ($$6 != wy.a && !this.i.i()) {
                $$0.a(fbt.this.o, $$6, $$7, $$5, -8355712, false);
            }
        }

        private void a(fhz $$0, int $$1, int $$2) {
            int $$3 = this.b($$2);
            int $$4 = this.a($$1);
            int $$5 = this.c($$4);
            String $$6 = this.i.c();
            if (this.i.i() && $$6 != null) {
                xn $$7 = wz.b($$6).a(n.h);
                $$0.a(fbt.this.o, (wz)wz.a("mco.selectServer.minigameName", $$7).b(-171), $$3, $$5, -1, false);
            } else {
                $$0.a(fbt.this.o, this.i.a(), $$3, this.c($$4), -8355712, false);
            }
        }

        private boolean a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6) {
            List<ProfileResult> $$7 = fbt.this.aI.a(this.i.a);
            if (!$$7.isEmpty()) {
                int $$8 = $$2 + $$3 - 21;
                int $$9 = $$1 + $$4 - 9 - 2;
                int $$10 = $$8;
                for (int $$11 = 0; $$11 < $$7.size(); ++$$11) {
                    fjl.a($$0, fgo.Q().am().b($$7.get($$11).profile()), $$10 -= 9 + ($$11 == 0 ? 0 : 3), $$9, 9);
                }
                if ($$5 >= $$10 && $$5 <= $$8 && $$6 >= $$9 && $$6 <= $$9 + 9) {
                    $$0.a(fbt.this.o, List.of(f), Optional.of(new fqk.a($$7)), $$5, $$6);
                    return true;
                }
            }
            return false;
        }

        private void d() {
            fbt.this.l.aj().a(gtv.a(avp.Ar, 1.0f));
            fbt.a(this.i, fbt.this);
        }

        private void e() {
            fbt.this.l.aj().a(gtv.a(avp.Ar, 1.0f));
            fdz $$0 = new fdz(fbt.this, this.i);
            fbt.this.l.a($$0);
        }

        @Override
        public boolean a(double $$0, double $$1, int $$2) {
            if (this.i.e == fcp.c.c) {
                this.e();
            } else if (fbt.this.a(this.i)) {
                if (ad.c() - fbt.this.aL < 250L && this.aO_()) {
                    this.d();
                }
                fbt.this.aL = ad.c();
            }
            return true;
        }

        @Override
        public boolean a(int $$0, int $$1, int $$2) {
            if (fmn.a($$0)) {
                if (this.i.e == fcp.c.c) {
                    this.e();
                    return true;
                }
                if (fbt.this.a(this.i)) {
                    this.d();
                    return true;
                }
            }
            return super.a($$0, $$1, $$2);
        }

        @Override
        public wz a() {
            if (this.i.e == fcp.c.c) {
                return X;
            }
            return wz.a("narrator.select", new Object[]{this.i.c});
        }

        public fcp c() {
            return this.i;
        }
    }

    abstract class e
    extends fji.a<e> {
        protected static final int b = 10;
        private static final int a = 28;
        protected static final int c = 7;
        protected static final int d = 2;

        e() {
        }

        protected void a(fcp $$0, fhz $$1, int $$2, int $$3, int $$4, int $$5) {
            int $$6 = $$2 - 10 - 7;
            int $$7 = $$3 + 2;
            if ($$0.j) {
                this.a($$1, $$6, $$7, $$4, $$5, c, () -> S);
            } else if ($$0.e == fcp.c.a) {
                this.a($$1, $$6, $$7, $$4, $$5, D, () -> W);
            } else if (fbt.i($$0) && $$0.l < 7) {
                this.a($$1, $$6, $$7, $$4, $$5, B, () -> {
                    if ($$0.l <= 0) {
                        return T;
                    }
                    if ($$0.l == 1) {
                        return U;
                    }
                    return wz.a("mco.selectServer.expires.days", $$0.l);
                });
            } else if ($$0.e == fcp.c.b) {
                this.a($$1, $$6, $$7, $$4, $$5, C, () -> V);
            }
        }

        private void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, akr $$5, Supplier<wz> $$6) {
            $$0.a($$5, $$1, $$2, 10, 28);
            if (fbt.this.aF.c((double)$$3, (double)$$4) && $$3 >= $$1 && $$3 <= $$1 + 10 && $$4 >= $$2 && $$4 <= $$2 + 28) {
                fbt.this.d($$6.get());
            }
        }

        protected void a(fhz $$0, int $$1, int $$2, fcp $$3) {
            int $$4 = this.b($$2);
            int $$5 = this.a($$1);
            int $$6 = this.d($$5);
            if (!fbt.i($$3)) {
                $$0.a(fbt.this.o, $$3.f, $$4, this.d($$5), -8355712, false);
            } else if ($$3.j) {
                wz $$7 = $$3.k ? O : M;
                $$0.a(fbt.this.o, $$7, $$4, $$6, -2142128, false);
            }
        }

        protected void a(fhz $$0, String $$1, int $$2, int $$3, int $$4, int $$5) {
            int $$6 = $$4 - $$2;
            if (fbt.this.o.b($$1) > $$6) {
                String $$7 = fbt.this.o.a($$1, $$6 - fbt.this.o.b("... "));
                $$0.a(fbt.this.o, $$7 + "...", $$2, $$3, $$5, false);
            } else {
                $$0.a(fbt.this.o, $$1, $$2, $$3, $$5, false);
            }
        }

        protected int a(int $$0, int $$1, wz $$2) {
            return $$0 + $$1 - fbt.this.o.a($$2) - 20;
        }

        protected int a(int $$0) {
            return $$0 + 1;
        }

        protected int b() {
            return 2 + ((fbt)fbt.this).o.b;
        }

        protected int b(int $$0) {
            return $$0 + 36 + 2;
        }

        protected int c(int $$0) {
            return $$0 + this.b();
        }

        protected int d(int $$0) {
            return $$0 + this.b() * 2;
        }
    }

    class h
    extends e {
        private static final int f = 40;
        private static final int g = -12303292;
        private final wz h;
        private final int i;
        private final List<fik> j = new ArrayList<fik>();
        @Nullable
        private final c k;
        private final fjg l;
        private final fly m;
        private final flx n;
        private int o = -1;

        public h(wz $$0, int $$12, fco $$2) {
            this.h = $$0;
            this.i = $$12;
            this.m = new fly();
            int $$3 = 7;
            this.m.a(fiz.a(20, 20, a), 0, 0, this.m.b().a(7, 7, 0, 0));
            this.m.a(fme.a(40), 0, 0);
            this.n = this.m.a(new flx(0, ((fbt)fbt.this).o.b * 3 * ($$12 - 1)), 0, 1, this.m.b().c(7));
            this.l = this.n.a(new fjg($$0, fbt.this.o).b(true), this.n.b().b().d());
            this.m.a(fme.a(40), 0, 2);
            this.k = $$2.b() ? this.m.a(new c($$1 -> fbt.this.a($$2.c()), wz.c("mco.notification.dismiss")), 0, 2, this.m.b().c().a(0, 7, 7, 0)) : null;
            this.m.a(this.j::add);
        }

        @Override
        public boolean a(int $$0, int $$1, int $$2) {
            if (this.k != null && this.k.a($$0, $$1, $$2)) {
                return true;
            }
            return super.a($$0, $$1, $$2);
        }

        private void e(int $$0) {
            if (this.o != $$0) {
                this.f($$0);
                this.o = $$0;
            }
        }

        private void f(int $$0) {
            int $$1 = $$0 - 80;
            this.n.b($$1);
            this.l.d($$1);
            this.m.a();
        }

        @Override
        public void b(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
            super.b($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8, $$9);
            $$0.b($$3 - 2, $$2 - 2, $$4, 36 * this.i - 2, -12303292);
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$42, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
            this.m.c($$3, $$2);
            this.e($$42 - 4);
            this.j.forEach($$4 -> $$4.a($$0, $$6, $$7, $$9));
        }

        @Override
        public boolean a(double $$0, double $$1, int $$2) {
            if (this.k != null) {
                this.k.a($$0, $$1, $$2);
            }
            return super.a($$0, $$1, $$2);
        }

        @Override
        public wz a() {
            return this.h;
        }
    }

    class d
    extends e {
        d(fbt fbt2) {
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
        }

        @Override
        public wz a() {
            return wz.i();
        }
    }

    class b
    extends e {
        private final fim f;

        public b(fim $$0) {
            this.f = $$0;
        }

        @Override
        public boolean a(double $$0, double $$1, int $$2) {
            this.f.a($$0, $$1, $$2);
            return super.a($$0, $$1, $$2);
        }

        @Override
        public boolean a(int $$0, int $$1, int $$2) {
            if (this.f.a($$0, $$1, $$2)) {
                return true;
            }
            return super.a($$0, $$1, $$2);
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
            this.f.c(fbt.this.m / 2 - 75, $$2 + 4);
            this.f.a($$0, $$6, $$7, $$9);
        }

        @Override
        public void a(boolean $$0) {
            super.a($$0);
            this.f.a($$0);
        }

        @Override
        public wz a() {
            return this.f.z();
        }
    }

    static class c
    extends fiy {
        private static final fjz b = new fjz(akr.b("widget/cross_button"), akr.b("widget/cross_button_highlighted"));

        protected c(fim.c $$0, wz $$1) {
            super(0, 0, 14, 14, b, $$0);
            this.a(fjx.a($$1));
        }
    }
}

