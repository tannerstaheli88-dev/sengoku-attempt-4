/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.mojang.authlib.GameProfile
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import java.io.File;
import java.net.SocketAddress;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;

public abstract class aur {
    public static final File a = new File("banned-players.json");
    public static final File b = new File("banned-ips.json");
    public static final File c = new File("ops.json");
    public static final File d = new File("whitelist.json");
    public static final wz e = wz.c("chat.filtered_full");
    public static final wz f = wz.c("multiplayer.disconnect.duplicate_login");
    private static final Logger h = LogUtils.getLogger();
    private static final int i = 600;
    private static final SimpleDateFormat j = new SimpleDateFormat("yyyy-MM-dd 'at' HH:mm:ss z");
    private final MinecraftServer k;
    private final List<aqv> l = Lists.newArrayList();
    private final Map<UUID, aqv> m = Maps.newHashMap();
    private final auy n = new auy(a);
    private final auo o = new auo(b);
    private final aus p = new aus(c);
    private final ava q = new ava(d);
    private final Map<UUID, avv> r = Maps.newHashMap();
    private final Map<UUID, akz> s = Maps.newHashMap();
    private final eri t;
    private boolean u;
    private final jt<ala> v;
    protected final int g;
    private int w;
    private int x;
    private boolean y;
    private static final boolean z = false;
    private int A;

    public aur(MinecraftServer $$0, jt<ala> $$1, eri $$2, int $$3) {
        this.k = $$0;
        this.v = $$1;
        this.g = $$3;
        this.t = $$2;
    }

    public void a(vt $$02, aqv $$12, arj $$2) {
        ub $$23;
        bsr $$24;
        xn $$21;
        aqu $$122;
        String $$7;
        GameProfile $$3 = $$12.fX();
        aun $$4 = this.k.au();
        if ($$4 != null) {
            Optional<GameProfile> $$5 = $$4.a($$3.getId());
            String $$6 = $$5.map(GameProfile::getName).orElse($$3.getName());
            $$4.a($$3);
        } else {
            $$7 = $$3.getName();
        }
        Optional<ub> $$8 = this.a($$12);
        akq<dcw> $$9 = $$8.flatMap($$0 -> dwy.a(new Dynamic((DynamicOps)up.a, (Object)$$0.c("Dimension"))).resultOrPartial(arg_0 -> ((Logger)h).error(arg_0))).orElse(dcw.h);
        aqu $$10 = this.k.a($$9);
        if ($$10 == null) {
            h.warn("Unknown respawn dimension {}, defaulting to overworld", $$9);
            aqu $$11 = this.k.I();
        } else {
            $$122 = $$10;
        }
        $$12.a($$122);
        String $$13 = $$02.a(this.k.bn());
        h.info("{}[{}] logged in with entity id {} at ({}, {}, {})", new Object[]{$$12.ah().getString(), $$13, $$12.an(), $$12.dt(), $$12.dv(), $$12.dz()});
        erb $$14 = $$122.A_();
        $$12.c((ub)$$8.orElse(null));
        aru $$15 = new aru(this.k, $$02, $$12, $$2);
        $$02.a(agh.a.a(wk.a(this.k.bc())), $$15);
        dcs $$16 = $$122.ab();
        boolean $$17 = $$16.b(dcs.D);
        boolean $$18 = $$16.b(dcs.q);
        boolean $$19 = $$16.b(dcs.w);
        $$15.b(new adl($$12.an(), $$14.l(), this.k.J(), this.n(), this.w, this.x, $$18, !$$17, $$19, $$12.b($$122), this.k.aB()));
        $$15.b(new ach($$14.q(), $$14.r()));
        $$15.b(new adu($$12.fZ()));
        $$15.b(new aeu($$12.fY().k));
        $$15.b(new agc(this.k.aJ().b()));
        this.e($$12);
        $$12.I().c();
        $$12.J().a($$12);
        this.a($$122.f(), $$12);
        this.k.aw();
        if ($$12.fX().getName().equalsIgnoreCase($$7)) {
            xn $$20 = wz.a("multiplayer.player.joined", $$12.S_());
        } else {
            $$21 = wz.a("multiplayer.player.joined.renamed", $$12.S_(), $$7);
        }
        this.a($$21.a(n.o), false);
        $$15.a($$12.dt(), $$12.dv(), $$12.dz(), $$12.dE(), $$12.dG());
        ajq $$22 = this.k.av();
        if ($$22 != null && !$$2.d()) {
            $$12.a($$22);
        }
        $$12.c.b(aea.a(this.l));
        this.l.add($$12);
        this.m.put($$12.cz(), $$12);
        this.a(aea.a(List.of($$12)));
        this.a($$12, $$122);
        $$122.a($$12);
        this.k.aN().a($$12);
        this.d($$12);
        if ($$8.isPresent() && $$8.get().b("RootVehicle", 10) && ($$24 = bsx.a(($$23 = $$8.get().p("RootVehicle")).p("Entity"), $$122, $$1 -> {
            if (!$$122.c((bsr)$$1)) {
                return null;
            }
            return $$1;
        })) != null) {
            Object $$26;
            if ($$23.b("Attach")) {
                UUID $$25 = $$23.a("Attach");
            } else {
                $$26 = null;
            }
            if ($$24.cz().equals($$26)) {
                $$12.a($$24, true);
            } else {
                for (bsr $$27 : $$24.cW()) {
                    if (!$$27.cz().equals($$26)) continue;
                    $$12.a($$27, true);
                    break;
                }
            }
            if (!$$12.bS()) {
                h.warn("Couldn't reattach entity to player");
                $$24.aq();
                for (bsr $$28 : $$24.cW()) {
                    $$28.aq();
                }
            }
        }
        $$12.h();
    }

    protected void a(alk $$0, aqv $$1) {
        HashSet $$2 = Sets.newHashSet();
        for (eyb $$3 : $$0.g()) {
            $$1.c.b(afh.a($$3, true));
        }
        for (exx $$4 : exx.values()) {
            exy $$5 = $$0.a($$4);
            if ($$5 == null || $$2.contains($$5)) continue;
            List<zg<?>> $$6 = $$0.d($$5);
            for (zg<?> $$7 : $$6) {
                $$1.c.b($$7);
            }
            $$2.add($$5);
        }
    }

    public void a(aqu $$0) {
        $$0.C_().a(new dur(){

            @Override
            public void a(dut $$0, double $$1) {
                aur.this.a(new aeq($$0));
            }

            @Override
            public void a(dut $$0, double $$1, double $$2, long $$3) {
                aur.this.a(new aep($$0));
            }

            @Override
            public void a(dut $$0, double $$1, double $$2) {
                aur.this.a(new aeo($$0));
            }

            @Override
            public void a(dut $$0, int $$1) {
                aur.this.a(new aer($$0));
            }

            @Override
            public void b(dut $$0, int $$1) {
                aur.this.a(new aes($$0));
            }

            @Override
            public void b(dut $$0, double $$1) {
            }

            @Override
            public void c(dut $$0, double $$1) {
            }
        });
    }

    public Optional<ub> a(aqv $$0) {
        Optional<ub> $$3;
        ub $$1 = this.k.bb().w();
        if (this.k.a($$0.fX()) && $$1 != null) {
            Optional<ub> $$2 = Optional.of($$1);
            $$0.g($$1);
            h.debug("loading single player");
        } else {
            $$3 = this.t.b($$0);
        }
        return $$3;
    }

    protected void b(aqv $$0) {
        akz $$2;
        this.t.a($$0);
        avv $$1 = this.r.get($$0.cz());
        if ($$1 != null) {
            $$1.a();
        }
        if (($$2 = this.s.get($$0.cz())) != null) {
            $$2.b();
        }
    }

    public void c(aqv $$02) {
        bsr $$2;
        aqu $$1 = $$02.A();
        $$02.a(avz.j);
        this.b($$02);
        if ($$02.bS() && ($$2 = $$02.cZ()).cY()) {
            h.debug("Removing player mount");
            $$02.ad();
            $$2.cV().forEach($$0 -> $$0.b(bsr.c.d));
        }
        $$02.ak();
        $$1.a($$02, bsr.c.d);
        $$02.R().a();
        this.l.remove($$02);
        this.k.aN().b($$02);
        UUID $$3 = $$02.cz();
        aqv $$4 = this.m.get($$3);
        if ($$4 == $$02) {
            this.m.remove($$3);
            this.r.remove($$3);
            this.s.remove($$3);
        }
        this.a(new adz(List.of($$02.cz())));
    }

    @Nullable
    public wz a(SocketAddress $$0, GameProfile $$1) {
        if (this.n.a($$1)) {
            auz $$2 = (auz)this.n.b($$1);
            xn $$3 = wz.a("multiplayer.disconnect.banned.reason", new Object[]{$$2.d()});
            if ($$2.c() != null) {
                $$3.b(wz.a("multiplayer.disconnect.banned.expiration", new Object[]{j.format($$2.c())}));
            }
            return $$3;
        }
        if (!this.c($$1)) {
            return wz.c("multiplayer.disconnect.not_whitelisted");
        }
        if (this.o.a($$0)) {
            aup $$4 = this.o.b($$0);
            xn $$5 = wz.a("multiplayer.disconnect.banned_ip.reason", new Object[]{$$4.d()});
            if ($$4.c() != null) {
                $$5.b(wz.a("multiplayer.disconnect.banned_ip.expiration", new Object[]{j.format($$4.c())}));
            }
            return $$5;
        }
        if (this.l.size() >= this.g && !this.d($$1)) {
            return wz.c("multiplayer.disconnect.server_full");
        }
        return null;
    }

    public aqv a(GameProfile $$0, aqh $$1) {
        return new aqv(this.k, this.k.I(), $$0, $$1);
    }

    public boolean e(GameProfile $$0) {
        UUID $$1 = $$0.getId();
        Set $$2 = Sets.newIdentityHashSet();
        for (aqv $$3 : this.l) {
            if (!$$3.cz().equals($$1)) continue;
            $$2.add($$3);
        }
        aqv $$4 = this.m.get($$0.getId());
        if ($$4 != null) {
            $$2.add($$4);
        }
        for (aqv $$5 : $$2) {
            $$5.c.a(f);
        }
        return !$$2.isEmpty();
    }

    public aqv a(aqv $$0, boolean $$1, bsr.c $$2) {
        jd $$11;
        dtc $$12;
        this.l.remove($$0);
        $$0.A().a($$0, $$2);
        eqc $$3 = $$0.a($$1, eqc.a);
        aqu $$4 = $$3.a();
        aqv $$5 = new aqv(this.k, $$4, $$0.fX(), $$0.C());
        $$5.c = $$0.c;
        $$5.a($$0, $$1);
        $$5.e($$0.an());
        $$5.a($$0.fq());
        if (!$$3.f()) {
            $$5.b($$0);
        }
        for (String $$6 : $$0.ao()) {
            $$5.a($$6);
        }
        exc $$7 = $$3.b();
        $$5.b($$7.c, $$7.d, $$7.e, $$3.d(), $$3.e());
        if ($$3.f()) {
            $$5.c.b(new adb(adb.b, 0.0f));
        }
        byte $$8 = $$1 ? (byte)1 : 0;
        aqu $$9 = $$5.A();
        erb $$10 = $$9.A_();
        $$5.c.b(new aei($$5.b($$9), $$8));
        $$5.c.a($$5.dt(), $$5.dv(), $$5.dz(), $$5.dE(), $$5.dG());
        $$5.c.b(new aex($$4.V(), $$4.W()));
        $$5.c.b(new ach($$10.q(), $$10.r()));
        $$5.c.b(new afd($$5.cs, $$5.cr, $$5.cq));
        this.d($$5);
        this.a($$5, $$4);
        this.e($$5);
        $$4.b($$5);
        this.l.add($$5);
        this.m.put($$5.cz(), $$5);
        $$5.h();
        $$5.v($$5.ew());
        if (!$$1 && ($$12 = $$4.a_($$11 = jd.a($$3.b()))).a(dga.pl)) {
            $$5.c.b(new afp(avp.vy, avq.e, $$11.u(), $$11.v(), $$11.w(), 1.0f, 1.0f, $$4.E_().g()));
        }
        return $$5;
    }

    public void d(aqv $$0) {
        this.a((btn)$$0, $$0.c);
    }

    public void a(btn $$0, aru $$1) {
        for (brz $$2 : $$0.et()) {
            $$1.b(new agb($$0.an(), $$2, false));
        }
    }

    public void e(aqv $$0) {
        GameProfile $$1 = $$0.fX();
        int $$2 = this.k.c($$1);
        this.a($$0, $$2);
    }

    public void d() {
        if (++this.A > 600) {
            this.a(new aea(EnumSet.of(aea.a.e), this.l));
            this.A = 0;
        }
    }

    public void a(zg<?> $$0) {
        for (aqv $$1 : this.l) {
            $$1.c.b($$0);
        }
    }

    public void a(zg<?> $$0, akq<dcw> $$1) {
        for (aqv $$2 : this.l) {
            if ($$2.dO().af() != $$1) continue;
            $$2.c.b($$0);
        }
    }

    public void a(cmx $$0, wz $$1) {
        eyb $$2 = $$0.ck();
        if ($$2 == null) {
            return;
        }
        Collection<String> $$3 = ((eyi)$$2).g();
        for (String $$4 : $$3) {
            aqv $$5 = this.a($$4);
            if ($$5 == null || $$5 == $$0) continue;
            $$5.a($$1);
        }
    }

    public void b(cmx $$0, wz $$1) {
        eyb $$2 = $$0.ck();
        if ($$2 == null) {
            this.a($$1, false);
            return;
        }
        for (int $$3 = 0; $$3 < this.l.size(); ++$$3) {
            aqv $$4 = this.l.get($$3);
            if ($$4.ck() == $$2) continue;
            $$4.a($$1);
        }
    }

    public String[] e() {
        String[] $$0 = new String[this.l.size()];
        for (int $$1 = 0; $$1 < this.l.size(); ++$$1) {
            $$0[$$1] = this.l.get($$1).fX().getName();
        }
        return $$0;
    }

    public auy f() {
        return this.n;
    }

    public auo g() {
        return this.o;
    }

    public void a(GameProfile $$0) {
        this.p.a(new aut($$0, this.k.k(), this.p.a($$0)));
        aqv $$1 = this.a($$0.getId());
        if ($$1 != null) {
            this.e($$1);
        }
    }

    public void b(GameProfile $$0) {
        this.p.c($$0);
        aqv $$1 = this.a($$0.getId());
        if ($$1 != null) {
            this.e($$1);
        }
    }

    private void a(aqv $$0, int $$1) {
        if ($$0.c != null) {
            byte $$4;
            if ($$1 <= 0) {
                int $$2 = 24;
            } else if ($$1 >= 4) {
                int $$3 = 28;
            } else {
                $$4 = (byte)(24 + $$1);
            }
            $$0.c.b(new acy($$0, $$4));
        }
        this.k.aH().a($$0);
    }

    public boolean c(GameProfile $$0) {
        return !this.u || this.p.d($$0) || this.q.d($$0);
    }

    public boolean f(GameProfile $$0) {
        return this.p.d($$0) || this.k.a($$0) && this.k.bb().m() || this.y;
    }

    @Nullable
    public aqv a(String $$0) {
        int $$1 = this.l.size();
        for (int $$2 = 0; $$2 < $$1; ++$$2) {
            aqv $$3 = this.l.get($$2);
            if (!$$3.fX().getName().equalsIgnoreCase($$0)) continue;
            return $$3;
        }
        return null;
    }

    public void a(@Nullable cmx $$0, double $$1, double $$2, double $$3, double $$4, akq<dcw> $$5, zg<?> $$6) {
        for (int $$7 = 0; $$7 < this.l.size(); ++$$7) {
            double $$11;
            double $$10;
            double $$9;
            aqv $$8 = this.l.get($$7);
            if ($$8 == $$0 || $$8.dO().af() != $$5 || !(($$9 = $$1 - $$8.dt()) * $$9 + ($$10 = $$2 - $$8.dv()) * $$10 + ($$11 = $$3 - $$8.dz()) * $$11 < $$4 * $$4)) continue;
            $$8.c.b($$6);
        }
    }

    public void h() {
        for (int $$0 = 0; $$0 < this.l.size(); ++$$0) {
            this.b(this.l.get($$0));
        }
    }

    public ava i() {
        return this.q;
    }

    public String[] j() {
        return this.q.a();
    }

    public aus k() {
        return this.p;
    }

    public String[] l() {
        return this.p.a();
    }

    public void a() {
    }

    public void a(aqv $$0, aqu $$1) {
        dut $$2 = this.k.I().C_();
        $$0.c.b(new ade($$2));
        $$0.c.b(new afl($$1.Z(), $$1.aa(), $$1.ab().b(dcs.l)));
        $$0.c.b(new aex($$1.V(), $$1.W()));
        if ($$1.ad()) {
            $$0.c.b(new adb(adb.c, 0.0f));
            $$0.c.b(new adb(adb.i, $$1.d(1.0f)));
            $$0.c.b(new adb(adb.j, $$1.b(1.0f)));
        }
        $$0.c.b(new adb(adb.o, 0.0f));
        this.k.aQ().a($$0);
    }

    public void f(aqv $$0) {
        $$0.cc.b();
        $$0.x();
        $$0.c.b(new aeu($$0.fY().k));
    }

    public int m() {
        return this.l.size();
    }

    public int n() {
        return this.g;
    }

    public boolean o() {
        return this.u;
    }

    public void a(boolean $$0) {
        this.u = $$0;
    }

    public List<aqv> b(String $$0) {
        ArrayList $$1 = Lists.newArrayList();
        for (aqv $$2 : this.l) {
            if (!$$2.B().equals($$0)) continue;
            $$1.add($$2);
        }
        return $$1;
    }

    public int p() {
        return this.w;
    }

    public int q() {
        return this.x;
    }

    public MinecraftServer c() {
        return this.k;
    }

    @Nullable
    public ub r() {
        return null;
    }

    public void b(boolean $$0) {
        this.y = $$0;
    }

    public void s() {
        for (int $$0 = 0; $$0 < this.l.size(); ++$$0) {
            this.l.get((int)$$0).c.a(wz.c("multiplayer.disconnect.server_shutdown"));
        }
    }

    public void a(wz $$0, boolean $$12) {
        this.a($$0, (aqv $$1) -> $$0, $$12);
    }

    public void a(wz $$0, Function<aqv, wz> $$1, boolean $$2) {
        this.k.a($$0);
        for (aqv $$3 : this.l) {
            wz $$4 = $$1.apply($$3);
            if ($$4 == null) continue;
            $$3.b($$4, $$2);
        }
    }

    public void a(xp $$0, et $$1, wv.a $$2) {
        this.a($$0, $$1::a, $$1.i(), $$2);
    }

    public void a(xp $$0, aqv $$1, wv.a $$2) {
        this.a($$0, $$1::c, $$1, $$2);
    }

    private void a(xp $$0, Predicate<aqv> $$1, @Nullable aqv $$2, wv.a $$3) {
        boolean $$4 = this.a($$0);
        this.k.a($$0.d(), $$3, $$4 ? null : "Not Secure");
        xo $$5 = xo.a($$0);
        boolean $$6 = false;
        for (aqv $$7 : this.l) {
            boolean $$8 = $$1.test($$7);
            $$7.a($$5, $$8, $$3);
            $$6 |= $$8 && $$0.j();
        }
        if ($$6 && $$2 != null) {
            $$2.a(e);
        }
    }

    private boolean a(xp $$0) {
        return $$0.i() && !$$0.a(Instant.now());
    }

    public avv a(cmx $$0) {
        UUID $$1 = $$0.cz();
        avv $$2 = this.r.get($$1);
        if ($$2 == null) {
            File $$5;
            Path $$6;
            File $$3 = this.k.a(erd.b).toFile();
            File $$4 = new File($$3, String.valueOf($$1) + ".json");
            if (!$$4.exists() && v.a($$6 = ($$5 = new File($$3, $$0.ah().getString() + ".json")).toPath()) && v.b($$6) && $$6.startsWith($$3.getPath()) && $$5.isFile()) {
                $$5.renameTo($$4);
            }
            $$2 = new avv(this.k, $$4);
            this.r.put($$1, $$2);
        }
        return $$2;
    }

    public akz g(aqv $$0) {
        UUID $$1 = $$0.cz();
        akz $$2 = this.s.get($$1);
        if ($$2 == null) {
            Path $$3 = this.k.a(erd.a).resolve(String.valueOf($$1) + ".json");
            $$2 = new akz(this.k.aD(), this, this.k.aE(), $$3, $$0);
            this.s.put($$1, $$2);
        }
        $$2.a($$0);
        return $$2;
    }

    public void a(int $$0) {
        this.w = $$0;
        this.a(new aew($$0));
        for (aqu $$1 : this.k.K()) {
            if ($$1 == null) continue;
            $$1.l().a($$0);
        }
    }

    public void b(int $$0) {
        this.x = $$0;
        this.a(new afj($$0));
        for (aqu $$1 : this.k.K()) {
            if ($$1 == null) continue;
            $$1.l().b($$0);
        }
    }

    public List<aqv> t() {
        return this.l;
    }

    @Nullable
    public aqv a(UUID $$0) {
        return this.m.get($$0);
    }

    public boolean d(GameProfile $$0) {
        return false;
    }

    public void u() {
        for (akz $$0 : this.s.values()) {
            $$0.a(this.k.aE());
        }
        this.a(new zx(awx.a(this.v)));
        agc $$1 = new agc(this.k.aJ().b());
        for (aqv $$2 : this.l) {
            $$2.c.b($$1);
            $$2.J().a($$2);
        }
    }

    public boolean v() {
        return this.y;
    }
}

