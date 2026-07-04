/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.google.common.base.Splitter
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.GameProfileRepository
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  com.mojang.datafixers.DataFixer
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.longs.LongIterator
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  it.unimi.dsi.fastutil.objects.ObjectArraySet
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
package net.minecraft.server;

import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Writer;
import java.lang.invoke.MethodHandle;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;
import java.lang.runtime.ObjectMethods;
import java.net.Proxy;
import java.nio.file.FileStore;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.security.KeyPair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import javax.imageio.ImageIO;
import net.minecraft.obfuscate.DontObfuscate;
import org.slf4j.Logger;

public abstract class MinecraftServer
extends bpl<aln>
implements alh,
dwg,
es,
AutoCloseable {
    private static final Logger k = LogUtils.getLogger();
    public static final String b = "vanilla";
    private static final float l = 0.8f;
    private static final int m = 100;
    private static final long n = 20L * azp.a / 20L;
    private static final int o = 20;
    private static final long p = 10L * azp.a;
    private static final int q = 100;
    private static final long r = 5L * azp.a;
    private static final long s = 10L * azp.b;
    private static final int t = 12;
    private static final int u = 5;
    private static final int v = 6000;
    private static final int w = 100;
    private static final int x = 3;
    public static final int c = 29999984;
    public static final dda d = new dda("Demo World", dct.a, false, bqo.c, false, new dcs(), ddr.c);
    public static final GameProfile e = new GameProfile(ad.e, "Anonymous Player");
    protected final erf.c f;
    protected final eri g;
    private final List<Runnable> y = Lists.newArrayList();
    private bot z = bos.a;
    private bnf A = this.z.f();
    private Consumer<bne> B = $$0 -> this.aW();
    private Consumer<Path> C = $$0 -> {};
    private boolean D;
    @Nullable
    private c E;
    private boolean F;
    private final art G;
    private final are H;
    @Nullable
    private ajq I;
    @Nullable
    private ajq.a J;
    private final ayw K = ayw.a();
    private final DataFixer L;
    private String M;
    private int N = -1;
    private final jt<ala> O;
    private final Map<akq<dcw>, aqu> P = Maps.newLinkedHashMap();
    private aur Q;
    private volatile boolean R = true;
    private boolean S;
    private int T;
    private int U = 6000;
    protected final Proxy h;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    @Nullable
    private String Z;
    private int aa;
    private final long[] ab = new long[100];
    private long ac = 0L;
    @Nullable
    private KeyPair ad;
    @Nullable
    private GameProfile ae;
    private boolean af;
    private volatile boolean ag;
    private long ah;
    protected final alm i;
    private long ai;
    private final Thread aj;
    private long ak = ad.d();
    private long al = ad.d();
    private long am;
    private long an = ad.d();
    private long ao;
    private boolean ap;
    private final atp aq;
    private final alk ar = new alk(this);
    @Nullable
    private eqw as;
    private final alt at = new alt();
    private final alg au;
    private boolean av;
    private float aw;
    private final Executor ax;
    @Nullable
    private String ay;
    private a az;
    private final enu aA;
    private final all aB;
    protected final erl j;
    private final cwt aC;
    private volatile boolean aD;
    private static final AtomicReference<RuntimeException> aE = new AtomicReference();

    public static <S extends MinecraftServer> S a(Function<Thread, S> $$02) {
        AtomicReference<MinecraftServer> $$12 = new AtomicReference<MinecraftServer>();
        Thread $$2 = new Thread(() -> ((MinecraftServer)$$12.get()).y(), "Server thread");
        $$2.setUncaughtExceptionHandler(($$0, $$1) -> k.error("Uncaught exception in server thread", $$1));
        if (Runtime.getRuntime().availableProcessors() > 4) {
            $$2.setPriority(8);
        }
        MinecraftServer $$3 = (MinecraftServer)$$02.apply($$2);
        $$12.set($$3);
        $$2.start();
        return (S)$$3;
    }

    public MinecraftServer(Thread $$02, erf.c $$1, atp $$2, alp $$3, Proxy $$4, DataFixer $$5, alm $$6, are $$7) {
        super("Server");
        this.O = $$3.c();
        this.j = $$3.d();
        if (!this.O.a().d(lu.bb).d(dwz.b)) {
            throw new IllegalStateException("Missing Overworld dimension data");
        }
        this.h = $$4;
        this.aq = $$2;
        this.az = new a($$3.a(), $$3.b());
        this.i = $$6;
        if ($$6.f() != null) {
            $$6.f().a(this);
        }
        this.G = new art(this);
        this.aB = new all(this);
        this.H = $$7;
        this.f = $$1;
        this.g = $$1.g();
        this.L = $$5;
        this.au = new alg(this, this.az.b.a());
        jo.b<dfy> $$8 = this.O.a().d(lu.f).q().a(this.j.K());
        this.aA = new enu($$3.a(), $$1, $$5, $$8);
        this.aj = $$02;
        this.ax = ad.g();
        this.aC = cwt.a(this.j.K());
    }

    @Override
    private void a(eqz $$0) {
        $$0.a(this.aK().b(), "scoreboard");
    }

    protected abstract boolean e() throws IOException;

    protected void t_() {
        if (!bnl.f.c()) {
            // empty if block
        }
        boolean $$0 = false;
        bno $$1 = bnl.f.e();
        this.j.a(this.getServerModName(), this.P().a());
        ard $$2 = this.H.create(this.j.o().c(dcs.Z));
        this.a($$2);
        this.t();
        this.b($$2);
        if ($$1 != null) {
            $$1.finish();
        }
        if ($$0) {
            try {
                bnl.f.b();
            }
            catch (Throwable $$3) {
                k.warn("Failed to stop JFR profiling", $$3);
            }
        }
    }

    protected void t() {
    }

    @Override
    protected void a(ard $$0) {
        erk $$1 = this.j.I();
        boolean $$2 = this.j.A();
        jz<dwz> $$3 = this.O.a().d(lu.bb);
        dzw $$4 = this.j.y();
        long $$5 = $$4.b();
        long $$6 = ddy.a($$5);
        ImmutableList $$7 = ImmutableList.of((Object)new dzk(), (Object)new dzj(), (Object)new cmg(), (Object)new ceq(), (Object)new cmr($$1));
        dwz $$8 = $$3.a(dwz.b);
        aqu $$9 = new aqu(this, this.ax, this.f, $$1, dcw.h, $$8, $$0, $$2, $$6, (List<dcj>)$$7, true, null);
        this.P.put(dcw.h, $$9);
        eqz $$10 = $$9.u();
        this.a($$10);
        this.as = new eqw($$10);
        dut $$11 = $$9.C_();
        if (!$$1.n()) {
            try {
                MinecraftServer.a($$9, $$1, $$4.d(), $$2);
                $$1.c(true);
                if ($$2) {
                    this.a(this.j);
                }
            }
            catch (Throwable $$12) {
                o $$13 = o.a($$12, "Exception initializing level");
                try {
                    $$9.a($$13);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                throw new z($$13);
            }
            $$1.c(true);
        }
        this.ah().a($$9);
        if (this.j.E() != null) {
            this.aN().a(this.j.E(), this.bc());
        }
        bqy $$14 = $$9.L();
        for (Map.Entry<akq<dwz>, dwz> $$15 : $$3.h()) {
            akq<dwz> $$16 = $$15.getKey();
            if ($$16 == dwz.b) continue;
            akq<dcw> $$17 = akq.a(lu.ba, $$16.a());
            eqy $$18 = new eqy(this.j, $$1);
            aqu $$19 = new aqu(this, this.ax, this.f, $$18, $$17, $$15.getValue(), $$0, $$2, $$6, (List<dcj>)ImmutableList.of(), false, $$14);
            $$11.a(new dur.a($$19.C_()));
            this.P.put($$17, $$19);
        }
        $$11.a($$1.p());
    }

    private static void a(aqu $$02, erk $$1, boolean $$2, boolean $$32) {
        if ($$32) {
            $$1.a(jd.c.b(80), 0.0f);
            return;
        }
        aqs $$4 = $$02.l();
        dcd $$5 = new dcd($$4.i().b().a());
        int $$6 = $$4.g().a($$02);
        if ($$6 < $$02.I_()) {
            jd $$7 = $$5.l();
            $$6 = $$02.a(dyy.a.b, $$7.u() + 8, $$7.w() + 8);
        }
        $$1.a($$5.l().b(8, $$6, 8), 0.0f);
        int $$8 = 0;
        int $$9 = 0;
        int $$10 = 0;
        int $$11 = -1;
        for (int $$12 = 0; $$12 < ayo.h(11); ++$$12) {
            jd $$13;
            if ($$8 >= -5 && $$8 <= 5 && $$9 >= -5 && $$9 <= 5 && ($$13 = aqp.a($$02, new dcd($$5.e + $$8, $$5.f + $$9))) != null) {
                $$1.a($$13, 0.0f);
                break;
            }
            if ($$8 == $$9 || $$8 < 0 && $$8 == -$$9 || $$8 > 0 && $$8 == 1 - $$9) {
                int $$14 = $$10;
                $$10 = -$$11;
                $$11 = $$14;
            }
            $$8 += $$10;
            $$9 += $$11;
        }
        if ($$2) {
            $$02.H_().c(lu.aI).flatMap($$0 -> $$0.b(rs.m)).ifPresent($$3 -> ((ebq)$$3.a()).a($$02, $$4.g(), $$0.z, $$1.a()));
        }
    }

    @Override
    private void a(erl $$0) {
        $$0.a(bqo.a);
        $$0.d(true);
        erk $$1 = $$0.I();
        $$1.b(false);
        $$1.a(false);
        $$1.a(1000000000);
        $$1.b(6000L);
        $$1.a(dct.d);
    }

    private void b(ard $$0) {
        int $$5;
        aqu $$1 = this.I();
        k.info("Preparing start region for dimension {}", (Object)$$1.af().a());
        jd $$2 = $$1.V();
        $$0.a(new dcd($$2));
        aqs $$3 = $$1.l();
        this.an = ad.d();
        $$1.a($$2, $$1.W());
        int $$4 = this.aM().c(dcs.Z);
        int n2 = $$5 = $$4 > 0 ? ayo.h(ard.a($$4)) : 0;
        while ($$3.b() < $$5) {
            this.an = ad.d() + s;
            this.v_();
        }
        this.an = ad.d() + s;
        this.v_();
        for (aqu $$6 : this.P.values()) {
            dcr $$7 = $$6.u().b(dcr.a(), "chunks");
            if ($$7 == null) continue;
            LongIterator $$8 = $$7.b().iterator();
            while ($$8.hasNext()) {
                long $$9 = $$8.nextLong();
                dcd $$10 = new dcd($$9);
                $$6.l().a($$10, true);
            }
        }
        this.an = ad.d() + s;
        this.v_();
        $$0.b();
        this.bH();
    }

    public dct u_() {
        return this.j.k();
    }

    public boolean j() {
        return this.j.l();
    }

    public abstract int k();

    public abstract int l();

    public abstract boolean m();

    public boolean a(boolean $$0, boolean $$1, boolean $$2) {
        boolean $$3 = false;
        for (aqu $$4 : this.K()) {
            if (!$$0) {
                k.info("Saving chunks for level '{}'/{}", (Object)$$4, (Object)$$4.af().a());
            }
            $$4.a(null, $$1, $$4.e && !$$2);
            $$3 = true;
        }
        aqu $$5 = this.I();
        erk $$6 = this.j.I();
        $$6.a($$5.C_().t());
        this.j.a(this.aN().a(this.bc()));
        this.f.a(this.bc(), this.j, this.ah().r());
        if ($$1) {
            for (aqu $$7 : this.K()) {
                k.info("ThreadedAnvilChunkStorage ({}): All chunks are saved", (Object)$$7.l().a.n());
            }
            k.info("ThreadedAnvilChunkStorage: All dimensions are saved");
        }
        return $$3;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean b(boolean $$0, boolean $$1, boolean $$2) {
        try {
            this.aD = true;
            this.ah().h();
            boolean bl2 = this.a($$0, $$1, $$2);
            return bl2;
        }
        finally {
            this.aD = false;
        }
    }

    @Override
    public void close() {
        this.v();
    }

    public void v() {
        if (this.z.e()) {
            this.aY();
        }
        k.info("Stopping server");
        this.ai().b();
        this.aD = true;
        if (this.Q != null) {
            k.info("Saving players");
            this.Q.h();
            this.Q.s();
        }
        k.info("Saving worlds");
        for (aqu $$02 : this.K()) {
            if ($$02 == null) continue;
            $$02.e = false;
        }
        while (this.P.values().stream().anyMatch($$0 -> $$0.l().a.e())) {
            this.an = ad.d() + azp.b;
            for (aqu $$1 : this.K()) {
                $$1.l().o();
                $$1.l().a(() -> true, false);
            }
            this.v_();
        }
        this.a(false, true, false);
        for (aqu $$2 : this.K()) {
            if ($$2 == null) continue;
            try {
                $$2.close();
            }
            catch (IOException $$3) {
                k.error("Exception closing the level", (Throwable)$$3);
            }
        }
        this.aD = false;
        this.az.close();
        try {
            this.f.close();
        }
        catch (IOException $$4) {
            k.error("Failed to unlock level {}", (Object)this.f.f(), (Object)$$4);
        }
    }

    public String w() {
        return this.M;
    }

    public void a_(String $$0) {
        this.M = $$0;
    }

    public boolean x() {
        return this.R;
    }

    @Override
    public void a(boolean $$0) {
        this.R = false;
        if ($$0) {
            try {
                this.aj.join();
            }
            catch (InterruptedException $$1) {
                k.error("Error while shutting down", (Throwable)$$1);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void y() {
        block28: {
            try {
                if (this.e()) {
                    this.an = ad.d();
                    this.J = this.bD().orElse(null);
                    this.I = this.bF();
                    while (this.R) {
                        boolean $$4;
                        long $$1;
                        if (!this.E() && this.aB.a() && this.aB.d()) {
                            long $$0 = 0L;
                            this.ah = this.an = ad.d();
                        } else {
                            $$1 = this.aB.h();
                            long $$2 = ad.d() - this.an;
                            if ($$2 > n + 20L * $$1 && this.an - this.ah >= p + 100L * $$1) {
                                long $$3 = $$2 / $$1;
                                k.warn("Can't keep up! Is the server overloaded? Running {}ms or {} ticks behind", (Object)($$2 / azp.b), (Object)$$3);
                                this.an += $$3 * $$1;
                                this.ah = this.an;
                            }
                        }
                        boolean bl2 = $$4 = $$1 == 0L;
                        if (this.F) {
                            this.F = false;
                            this.E = new c(ad.d(), this.T);
                        }
                        this.an += $$1;
                        this.bI();
                        this.A.a("tick");
                        this.a($$4 ? () -> false : this::bu);
                        this.A.b("nextTickWait");
                        this.ap = true;
                        this.ao = Math.max(ad.d() + $$1, this.an);
                        this.bs();
                        this.v_();
                        this.bt();
                        if ($$4) {
                            this.aB.e();
                        }
                        this.A.c();
                        this.br();
                        this.aU();
                        this.ag = true;
                        bnl.f.a(this.aw);
                    }
                    break block28;
                }
                throw new IllegalStateException("Failed to initialize server");
            }
            catch (Throwable $$6) {
                k.error("Encountered an unexpected exception", $$6);
                o $$7 = MinecraftServer.a($$6);
                this.b($$7.f());
                Path $$8 = this.D().resolve("crash-reports").resolve("crash-" + ad.f() + "-server.txt");
                if ($$7.a($$8, y.a)) {
                    k.error("This crash report has been saved to: {}", (Object)$$8.toAbsolutePath());
                } else {
                    k.error("We were unable to save this crash report to disk.");
                }
                this.a($$7);
            }
            finally {
                try {
                    this.S = true;
                    this.v();
                }
                catch (Throwable $$5) {
                    k.error("Exception stopping the server", $$5);
                }
                finally {
                    if (this.i.f() != null) {
                        this.i.f().a();
                    }
                    this.i();
                }
            }
        }
    }

    private void br() {
        long $$0 = ad.d();
        if (this.g()) {
            this.f().a($$0 - this.ak);
        }
        this.ak = $$0;
    }

    private void bs() {
        if (this.g()) {
            this.al = ad.d();
            this.am = 0L;
        }
    }

    private void bt() {
        if (this.g()) {
            blu $$0 = this.f();
            $$0.a(ad.d() - this.al - this.am, blw.c.ordinal());
            $$0.a(this.am, blw.d.ordinal());
        }
    }

    private static o a(Throwable $$0) {
        o $$5;
        z $$1 = null;
        for (Throwable $$2 = $$0; $$2 != null; $$2 = $$2.getCause()) {
            z $$3;
            if (!($$2 instanceof z)) continue;
            $$1 = $$3 = (z)$$2;
        }
        if ($$1 != null) {
            o $$4 = $$1.a();
            if ($$1 != $$0) {
                $$4.a("Wrapped in").a("Wrapping exception", $$0);
            }
        } else {
            $$5 = new o("Exception in server tick loop", $$0);
        }
        return $$5;
    }

    private boolean bu() {
        return this.bC() || ad.d() < (this.ap ? this.ao : this.an);
    }

    public static boolean z() {
        RuntimeException $$0 = aE.get();
        if ($$0 != null) {
            throw $$0;
        }
        return true;
    }

    public static void a(RuntimeException $$0) {
        aE.compareAndSet(null, $$0);
    }

    @Override
    public void b(BooleanSupplier $$0) {
        super.b(() -> MinecraftServer.z() && $$0.getAsBoolean());
    }

    protected void v_() {
        this.bB();
        this.b(() -> !this.bu());
    }

    @Override
    public void A() {
        boolean $$0 = this.g();
        long $$1 = $$0 ? ad.d() : 0L;
        super.A();
        if ($$0) {
            this.am += ad.d() - $$1;
        }
    }

    protected aln a(Runnable $$0) {
        return new aln(this.T, $$0);
    }

    protected boolean a(aln $$0) {
        return $$0.a() + 3 < this.T || this.bu();
    }

    @Override
    public boolean B() {
        boolean $$0;
        this.ap = $$0 = this.bv();
        return $$0;
    }

    private boolean bv() {
        if (super.B()) {
            return true;
        }
        if (this.aB.a() || this.bu()) {
            for (aqu $$0 : this.K()) {
                if (!$$0.l().d()) continue;
                return true;
            }
        }
        return false;
    }

    protected void b(aln $$0) {
        this.aT().d("runTask");
        super.d($$0);
    }

    private Optional<ajq.a> bD() {
        Optional<Path> $$02 = Optional.of(this.c("server-icon.png")).filter($$0 -> Files.isRegularFile($$0, new LinkOption[0])).or(() -> this.f.j().filter($$0 -> Files.isRegularFile($$0, new LinkOption[0])));
        return $$02.flatMap($$0 -> {
            try {
                BufferedImage $$1 = ImageIO.read($$0.toFile());
                Preconditions.checkState(($$1.getWidth() == 64 ? 1 : 0) != 0, (Object)"Must be 64 pixels wide");
                Preconditions.checkState(($$1.getHeight() == 64 ? 1 : 0) != 0, (Object)"Must be 64 pixels high");
                ByteArrayOutputStream $$2 = new ByteArrayOutputStream();
                ImageIO.write((RenderedImage)$$1, "PNG", $$2);
                return Optional.of(new ajq.a($$2.toByteArray()));
            }
            catch (Exception $$3) {
                k.error("Couldn't load server icon", (Throwable)$$3);
                return Optional.empty();
            }
        });
    }

    public Optional<Path> C() {
        return this.f.j();
    }

    public Path D() {
        return Path.of("", new String[0]);
    }

    @Override
    public void a(o $$0) {
    }

    public void i() {
    }

    public boolean E() {
        return false;
    }

    @Override
    public void a(BooleanSupplier $$0) {
        long $$1 = ad.d();
        ++this.T;
        this.aB.m();
        this.c($$0);
        if ($$1 - this.ai >= r) {
            this.ai = $$1;
            this.I = this.bF();
        }
        --this.U;
        if (this.U <= 0) {
            this.U = this.bE();
            k.debug("Autosave started");
            this.A.a("save");
            this.b(true, false, false);
            this.A.c();
            k.debug("Autosave finished");
        }
        this.A.a("tallying");
        long $$2 = ad.d() - $$1;
        int $$3 = this.T % 100;
        this.ac -= this.ab[$$3];
        this.ac += $$2;
        this.ab[$$3] = $$2;
        this.aw = this.aw * 0.8f + (float)$$2 / (float)azp.b * 0.19999999f;
        this.a($$1);
        this.A.c();
    }

    @Override
    private void a(long $$0) {
        if (this.g()) {
            this.f().a(ad.d() - $$0, blw.b.ordinal());
        }
    }

    private int bE() {
        float $$2;
        if (this.aB.a()) {
            long $$0 = this.aR() + 1L;
            float $$1 = (float)azp.a / (float)$$0;
        } else {
            $$2 = this.aB.f();
        }
        int $$3 = 300;
        return Math.max(100, (int)($$2 * 300.0f));
    }

    public void F() {
        int $$0 = this.bE();
        if ($$0 < this.U) {
            this.U = $$0;
        }
    }

    protected abstract blu f();

    public abstract boolean g();

    private ajq bF() {
        ajq.b $$0 = this.bG();
        return new ajq(wz.a(this.Z), Optional.of($$0), Optional.of(ajq.c.a()), Optional.ofNullable(this.J), this.aB());
    }

    private ajq.b bG() {
        List<aqv> $$0 = this.Q.t();
        int $$1 = this.N();
        if (this.ao()) {
            return new ajq.b($$1, $$0.size(), List.of());
        }
        int $$2 = Math.min($$0.size(), 12);
        ObjectArrayList $$3 = new ObjectArrayList($$2);
        int $$4 = ayo.a(this.K, 0, $$0.size() - $$2);
        for (int $$5 = 0; $$5 < $$2; ++$$5) {
            aqv $$6 = $$0.get($$4 + $$5);
            $$3.add((Object)($$6.aa() ? $$6.fX() : e));
        }
        ad.c($$3, this.K);
        return new ajq.b($$1, $$0.size(), (List<GameProfile>)$$3);
    }

    public void c(BooleanSupplier $$02) {
        this.ah().t().forEach($$0 -> $$0.c.f());
        this.A.a("commandFunctions");
        this.aF().b();
        this.A.b("levels");
        for (aqu $$1 : this.K()) {
            this.A.a(() -> String.valueOf($$1) + " " + String.valueOf($$1.af().a()));
            if (this.T % 20 == 0) {
                this.A.a("timeSync");
                this.b($$1);
                this.A.c();
            }
            this.A.a("tick");
            try {
                $$1.a($$02);
            }
            catch (Throwable $$2) {
                o $$3 = o.a($$2, "Exception ticking world");
                $$1.a($$3);
                throw new z($$3);
            }
            this.A.c();
            this.A.c();
        }
        this.A.b("connection");
        this.ai().c();
        this.A.b("players");
        this.Q.d();
        if (ab.aV && this.aB.i()) {
            td.a.b();
        }
        this.A.b("server gui refresh");
        for (int $$4 = 0; $$4 < this.y.size(); ++$$4) {
            this.y.get($$4).run();
        }
        this.A.b("send chunks");
        for (aqv $$5 : this.Q.t()) {
            $$5.c.g.a($$5);
            $$5.c.g();
        }
        this.A.c();
    }

    private void b(aqu $$0) {
        this.Q.a(new afl($$0.Z(), $$0.aa(), $$0.ab().b(dcs.l)), $$0.af());
    }

    public void G() {
        this.A.a("timeSync");
        for (aqu $$0 : this.K()) {
            this.b($$0);
        }
        this.A.c();
    }

    public boolean a(dcw $$0) {
        return true;
    }

    public void b(Runnable $$0) {
        this.y.add($$0);
    }

    protected void b(String $$0) {
        this.ay = $$0;
    }

    public boolean H() {
        return !this.aj.isAlive();
    }

    public Path c(String $$0) {
        return this.D().resolve($$0);
    }

    public final aqu I() {
        return this.P.get(dcw.h);
    }

    @Nullable
    public aqu a(akq<dcw> $$0) {
        return this.P.get($$0);
    }

    public Set<akq<dcw>> J() {
        return this.P.keySet();
    }

    public Iterable<aqu> K() {
        return this.P.values();
    }

    @Override
    public String L() {
        return ab.b().c();
    }

    @Override
    public int M() {
        return this.Q.m();
    }

    @Override
    public int N() {
        return this.Q.n();
    }

    public String[] O() {
        return this.Q.e();
    }

    @DontObfuscate
    public String getServerModName() {
        return b;
    }

    public ac b(ac $$0) {
        $$0.a("Server Running", () -> Boolean.toString(this.R));
        if (this.Q != null) {
            $$0.a("Player Count", () -> this.Q.m() + " / " + this.Q.n() + "; " + String.valueOf(this.Q.t()));
        }
        $$0.a("Active Data Packs", () -> atp.a(this.aq.f()));
        $$0.a("Available Data Packs", () -> atp.a(this.aq.c()));
        $$0.a("Enabled Feature Flags", () -> cpn.d.b(this.j.K()).stream().map(akr::toString).collect(Collectors.joining(", ")));
        $$0.a("World Generation", () -> this.j.B().toString());
        $$0.a("World Seed", () -> String.valueOf(this.j.y().b()));
        if (this.ay != null) {
            $$0.a("Server Id", () -> this.ay);
        }
        return this.a($$0);
    }

    public abstract ac a(ac var1);

    public ayn P() {
        return ayn.a(b, this::getServerModName, "Server", MinecraftServer.class);
    }

    @Override
    public void a(wz $$0) {
        k.info($$0.getString());
    }

    public KeyPair Q() {
        return this.ad;
    }

    public int R() {
        return this.N;
    }

    @Override
    public void a(int $$0) {
        this.N = $$0;
    }

    @Nullable
    public GameProfile S() {
        return this.ae;
    }

    public void b(@Nullable GameProfile $$0) {
        this.ae = $$0;
    }

    public boolean T() {
        return this.ae != null;
    }

    protected void U() {
        k.info("Generating keypair");
        try {
            this.ad = axl.b();
        }
        catch (axm $$0) {
            throw new IllegalStateException("Failed to generate key pair", $$0);
        }
    }

    public void a(bqo $$0, boolean $$1) {
        if (!$$1 && this.j.r()) {
            return;
        }
        this.j.a(this.j.l() ? bqo.d : $$0);
        this.bH();
        this.ah().t().forEach(this::c);
    }

    public int b(int $$0) {
        return $$0;
    }

    private void bH() {
        for (aqu $$0 : this.K()) {
            $$0.b(this.V(), this.ab());
        }
    }

    public void b(boolean $$0) {
        this.j.d($$0);
        this.ah().t().forEach(this::c);
    }

    private void c(aqv $$0) {
        erb $$1 = $$0.dO().A_();
        $$0.c.b(new ach($$1.q(), $$1.r()));
    }

    public boolean V() {
        return this.j.q() != bqo.a;
    }

    public boolean W() {
        return this.af;
    }

    public void c(boolean $$0) {
        this.af = $$0;
    }

    public Optional<b> X() {
        return Optional.empty();
    }

    public boolean Y() {
        return this.X().filter(b::d).isPresent();
    }

    public abstract boolean n();

    public abstract int o();

    public boolean Z() {
        return this.V;
    }

    @Override
    public void d(boolean $$0) {
        this.V = $$0;
    }

    public boolean aa() {
        return this.W;
    }

    public void e(boolean $$0) {
        this.W = $$0;
    }

    public boolean ab() {
        return true;
    }

    public boolean ac() {
        return true;
    }

    public abstract boolean p();

    public boolean ad() {
        return this.X;
    }

    public void f(boolean $$0) {
        this.X = $$0;
    }

    public boolean ae() {
        return this.Y;
    }

    public void g(boolean $$0) {
        this.Y = $$0;
    }

    public abstract boolean q();

    @Override
    public String af() {
        return this.Z;
    }

    @Override
    public void d(String $$0) {
        this.Z = $$0;
    }

    public boolean ag() {
        return this.S;
    }

    public aur ah() {
        return this.Q;
    }

    @Override
    public void a(aur $$0) {
        this.Q = $$0;
    }

    public abstract boolean r();

    @Override
    public void a(dct $$0) {
        this.j.a($$0);
    }

    public art ai() {
        return this.G;
    }

    public boolean aj() {
        return this.ag;
    }

    public boolean ak() {
        return false;
    }

    public boolean a(@Nullable dct $$0, boolean $$1, int $$2) {
        return false;
    }

    public int al() {
        return this.T;
    }

    public int am() {
        return 16;
    }

    public boolean a(aqu $$0, jd $$1, cmx $$2) {
        return false;
    }

    public boolean an() {
        return true;
    }

    public boolean ao() {
        return false;
    }

    public Proxy ap() {
        return this.h;
    }

    public int aq() {
        return this.aa;
    }

    public void c(int $$0) {
        this.aa = $$0;
    }

    public MinecraftSessionService ar() {
        return this.i.c();
    }

    @Nullable
    public azb as() {
        return this.i.a();
    }

    public GameProfileRepository at() {
        return this.i.e();
    }

    @Nullable
    public aun au() {
        return this.i.f();
    }

    @Nullable
    public ajq av() {
        return this.I;
    }

    public void aw() {
        this.ai = 0L;
    }

    public int ax() {
        return 29999984;
    }

    @Override
    public boolean ay() {
        return super.ay() && !this.ag();
    }

    @Override
    public void c(Runnable $$0) {
        if (this.ag()) {
            throw new RejectedExecutionException("Server already shutting down");
        }
        super.c($$0);
    }

    @Override
    public Thread az() {
        return this.aj;
    }

    public int aA() {
        return 256;
    }

    public boolean aB() {
        return false;
    }

    public long aC() {
        return this.an;
    }

    public DataFixer aD() {
        return this.L;
    }

    public int a(@Nullable aqu $$0) {
        if ($$0 != null) {
            return $$0.ab().c(dcs.s);
        }
        return 10;
    }

    public ale aE() {
        return this.az.b.e();
    }

    public alg aF() {
        return this.au;
    }

    @Override
    public CompletableFuture<Void> a(Collection<String> $$02) {
        CompletionStage $$12 = ((CompletableFuture)CompletableFuture.supplyAsync(() -> (ImmutableList)$$02.stream().map(this.aq::c).filter(Objects::nonNull).map(atm::f).collect(ImmutableList.toImmutableList()), this).thenCompose($$0 -> {
            atx $$12 = new atx(ass.b, (List<asq>)$$0);
            return ((CompletableFuture)alc.a($$12, this.O, this.j.K(), this.n() ? eu.a.b : eu.a.c, this.l(), this.ax, this).whenComplete(($$1, $$2) -> {
                if ($$2 != null) {
                    $$12.close();
                }
            })).thenApply($$1 -> new a($$12, (alc)$$1));
        })).thenAcceptAsync($$1 -> {
            this.az.close();
            this.az = $$1;
            this.aq.b($$02);
            ddr $$2 = new ddr(MinecraftServer.a(this.aq, true), this.j.K());
            this.j.a($$2);
            this.az.b.g();
            this.ah().h();
            this.ah().u();
            this.au.a(this.az.b.a());
            this.aA.a(this.az.a);
        }, (Executor)this);
        if (this.bx()) {
            this.b(((CompletableFuture)$$12)::isDone);
        }
        return $$12;
    }

    public static ddr a(atp $$0, ddr $$1, boolean $$2, boolean $$3) {
        dck $$4 = $$1.a();
        cpl $$5 = $$2 ? cpl.a() : $$1.b();
        cpl $$6 = $$2 ? cpn.d.a() : $$1.b();
        $$0.a();
        if ($$3) {
            return MinecraftServer.a($$0, List.of(b), $$5, false);
        }
        LinkedHashSet $$7 = Sets.newLinkedHashSet();
        for (String $$8 : $$4.a()) {
            if ($$0.d($$8)) {
                $$7.add($$8);
                continue;
            }
            k.warn("Missing data pack {}", (Object)$$8);
        }
        for (atm $$9 : $$0.c()) {
            String $$10 = $$9.g();
            if ($$4.b().contains($$10)) continue;
            cpl $$11 = $$9.e();
            boolean $$12 = $$7.contains($$10);
            if (!$$12 && $$9.l().a()) {
                if ($$11.a($$6)) {
                    k.info("Found new data pack {}, loading it automatically", (Object)$$10);
                    $$7.add($$10);
                } else {
                    k.info("Found new data pack {}, but can't load it due to missing features {}", (Object)$$10, (Object)cpn.a($$6, $$11));
                }
            }
            if (!$$12 || $$11.a($$6)) continue;
            k.warn("Pack {} requires features {} that are not enabled for this world, disabling pack.", (Object)$$10, (Object)cpn.a($$6, $$11));
            $$7.remove($$10);
        }
        if ($$7.isEmpty()) {
            k.info("No datapacks selected, forcing vanilla");
            $$7.add(b);
        }
        return MinecraftServer.a($$0, $$7, $$5, true);
    }

    private static ddr a(atp $$0, Collection<String> $$1, cpl $$2, boolean $$3) {
        $$0.b($$1);
        MinecraftServer.a($$0, $$2);
        dck $$4 = MinecraftServer.a($$0, $$3);
        cpl $$5 = $$0.e().c($$2);
        return new ddr($$4, $$5);
    }

    private static void a(atp $$0, cpl $$1) {
        cpl $$2 = $$0.e();
        cpl $$3 = $$1.d($$2);
        if ($$3.b()) {
            return;
        }
        ObjectArraySet $$4 = new ObjectArraySet($$0.d());
        for (atm $$5 : $$0.c()) {
            if ($$3.b()) break;
            if ($$5.l() != atq.d) continue;
            String $$6 = $$5.g();
            cpl $$7 = $$5.e();
            if ($$7.b() || !$$7.b($$3) || !$$7.a($$1)) continue;
            if (!$$4.add($$6)) {
                throw new IllegalStateException("Tried to force '" + $$6 + "', but it was already enabled");
            }
            k.info("Found feature pack ('{}') for requested feature, forcing to enabled", (Object)$$6);
            $$3 = $$3.d($$7);
        }
        $$0.b((Collection<String>)$$4);
    }

    private static dck a(atp $$0, boolean $$12) {
        Collection<String> $$2 = $$0.d();
        ImmutableList $$3 = ImmutableList.copyOf($$2);
        List<String> $$4 = $$12 ? $$0.b().stream().filter($$1 -> !$$2.contains($$1)).toList() : List.of();
        return new dck((List<String>)$$3, $$4);
    }

    @Override
    public void a(et $$0) {
        if (!this.aO()) {
            return;
        }
        aur $$1 = $$0.l().ah();
        ava $$2 = $$1.i();
        ArrayList $$3 = Lists.newArrayList($$1.t());
        for (aqv $$4 : $$3) {
            if ($$2.a($$4.fX())) continue;
            $$4.c.a(wz.c("multiplayer.disconnect.not_whitelisted"));
        }
    }

    public atp aG() {
        return this.aq;
    }

    public eu aH() {
        return this.az.b.d();
    }

    public et aI() {
        aqu $$0 = this.I();
        return new et(this, $$0 == null ? exc.b : exc.a($$0.V()), exb.a, $$0, 4, "Server", wz.b("Server"), this, null);
    }

    @Override
    public boolean k_() {
        return true;
    }

    @Override
    public boolean w_() {
        return true;
    }

    @Override
    public abstract boolean M_();

    public czd aJ() {
        return this.az.b.c();
    }

    public alk aK() {
        return this.ar;
    }

    public eqw aL() {
        if (this.as == null) {
            throw new NullPointerException("Called before server init");
        }
        return this.as;
    }

    public dcs aM() {
        return this.I().ab();
    }

    public alt aN() {
        return this.at;
    }

    public boolean aO() {
        return this.av;
    }

    public void h(boolean $$0) {
        this.av = $$0;
    }

    public float aP() {
        return this.aw;
    }

    public all aQ() {
        return this.aB;
    }

    public long aR() {
        return this.ac / (long)Math.min(100, Math.max(this.T, 1));
    }

    public long[] aS() {
        return this.ab;
    }

    public int c(GameProfile $$0) {
        if (this.ah().f($$0)) {
            aut $$1 = (aut)this.ah().k().b($$0);
            if ($$1 != null) {
                return $$1.a();
            }
            if (this.a($$0)) {
                return 4;
            }
            if (this.T()) {
                return this.ah().v() ? 4 : 0;
            }
            return this.k();
        }
        return 0;
    }

    public bnf aT() {
        return this.A;
    }

    public abstract boolean a(GameProfile var1);

    @Override
    public void a(Path $$0) throws IOException {
    }

    private void b(Path $$0) {
        Path $$1 = $$0.resolve("levels");
        try {
            for (Map.Entry<akq<dcw>, aqu> $$2 : this.P.entrySet()) {
                akr $$3 = $$2.getKey().a();
                Path $$4 = $$1.resolve($$3.b()).resolve($$3.a());
                Files.createDirectories($$4, new FileAttribute[0]);
                $$2.getValue().a($$4);
            }
            this.d($$0.resolve("gamerules.txt"));
            this.e($$0.resolve("classpath.txt"));
            this.c($$0.resolve("stats.txt"));
            this.f($$0.resolve("threads.txt"));
            this.a($$0.resolve("server.properties.txt"));
            this.g($$0.resolve("modules.txt"));
        }
        catch (IOException $$5) {
            k.warn("Failed to save debug report", (Throwable)$$5);
        }
    }

    private void c(Path $$0) throws IOException {
        try (BufferedWriter $$1 = Files.newBufferedWriter($$0, new OpenOption[0]);){
            $$1.write(String.format(Locale.ROOT, "pending_tasks: %d\n", this.by()));
            $$1.write(String.format(Locale.ROOT, "average_tick_time: %f\n", Float.valueOf(this.aP())));
            $$1.write(String.format(Locale.ROOT, "tick_times: %s\n", Arrays.toString(this.ab)));
            $$1.write(String.format(Locale.ROOT, "queue: %s\n", ad.g()));
        }
    }

    @Override
    private void d(Path $$0) throws IOException {
        try (BufferedWriter $$1 = Files.newBufferedWriter($$0, new OpenOption[0]);){
            final ArrayList $$2 = Lists.newArrayList();
            final dcs $$3 = this.aM();
            dcs.a(new dcs.c(){

                @Override
                public <T extends dcs.g<T>> void a(dcs.e<T> $$0, dcs.f<T> $$1) {
                    $$2.add(String.format(Locale.ROOT, "%s=%s\n", $$0.a(), $$3.a($$0)));
                }
            });
            for (String $$4 : $$2) {
                $$1.write($$4);
            }
        }
    }

    private void e(Path $$0) throws IOException {
        try (BufferedWriter $$1 = Files.newBufferedWriter($$0, new OpenOption[0]);){
            String $$2 = System.getProperty("java.class.path");
            String $$3 = System.getProperty("path.separator");
            for (String $$4 : Splitter.on((String)$$3).split((CharSequence)$$2)) {
                $$1.write($$4);
                $$1.write("\n");
            }
        }
    }

    private void f(Path $$0) throws IOException {
        ThreadMXBean $$1 = ManagementFactory.getThreadMXBean();
        ThreadInfo[] $$2 = $$1.dumpAllThreads(true, true);
        Arrays.sort($$2, Comparator.comparing(ThreadInfo::getThreadName));
        try (BufferedWriter $$3 = Files.newBufferedWriter($$0, new OpenOption[0]);){
            for (ThreadInfo $$4 : $$2) {
                $$3.write($$4.toString());
                ((Writer)$$3).write(10);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private void g(Path $$02) throws IOException {
        BufferedWriter $$1 = Files.newBufferedWriter($$02, new OpenOption[0]);
        try {
            void $$4;
            try {
                ArrayList $$2 = Lists.newArrayList(ayp.a());
            }
            catch (Throwable $$3) {
                k.warn("Failed to list native modules", $$3);
                if ($$1 != null) {
                    ((Writer)$$1).close();
                }
                return;
            }
            $$4.sort(Comparator.comparing($$0 -> $$0.a));
            for (ayp.a $$5 : $$4) {
                $$1.write($$5.toString());
                ((Writer)$$1).write(10);
            }
        }
        finally {
            if ($$1 != null) {
                try {
                    ((Writer)$$1).close();
                }
                catch (Throwable throwable) {
                    Throwable throwable2;
                    throwable2.addSuppressed(throwable);
                }
            }
        }
    }

    private void bI() {
        if (this.D) {
            this.z = bor.a(new bov(ad.c, this.n()), ad.c, ad.h(), new box("server"), this.B, $$0 -> {
                this.h(() -> this.b($$0.resolve("server")));
                this.C.accept((Path)$$0);
            });
            this.D = false;
        }
        this.A = bni.a(this.z.f(), bni.a("Server"));
        this.z.c();
        this.A.a();
    }

    public void aU() {
        this.A.b();
        this.z.d();
    }

    public boolean aV() {
        return this.z.e();
    }

    public void a(Consumer<bne> $$0, Consumer<Path> $$12) {
        this.B = $$1 -> {
            this.aW();
            $$0.accept((bne)$$1);
        };
        this.C = $$12;
        this.D = true;
    }

    public void aW() {
        this.z = bos.a;
    }

    public void aX() {
        this.z.a();
    }

    public void aY() {
        this.z.b();
        this.A = this.z.f();
    }

    public Path a(erd $$0) {
        return this.f.a($$0);
    }

    public boolean aZ() {
        return true;
    }

    public enu ba() {
        return this.aA;
    }

    public erl bb() {
        return this.j;
    }

    public ka.b bc() {
        return this.O.a();
    }

    public jt<ala> bd() {
        return this.O;
    }

    public alb.b be() {
        return this.az.b.b();
    }

    public arz a(aqv $$0) {
        return arz.a;
    }

    public aqw b(aqv $$0) {
        return this.W() ? new aqj($$0) : new aqw($$0);
    }

    @Nullable
    public dct bf() {
        return null;
    }

    public aue bg() {
        return this.az.a;
    }

    public boolean bh() {
        return this.aD;
    }

    public boolean bi() {
        return this.F || this.E != null;
    }

    public void bj() {
        this.F = true;
    }

    public bne bk() {
        if (this.E == null) {
            return bna.a;
        }
        bne $$0 = this.E.a(ad.d(), this.T);
        this.E = null;
        return $$0;
    }

    public int bl() {
        return 1000000;
    }

    public void a(wz $$0, wv.a $$1, @Nullable String $$2) {
        String $$3 = $$1.a($$0).getString();
        if ($$2 != null) {
            k.info("[{}] {}", (Object)$$2, (Object)$$3);
        } else {
            k.info("{}", (Object)$$3);
        }
    }

    public wu bm() {
        return wu.a;
    }

    public boolean bn() {
        return true;
    }

    public void a(aqv $$0, bls $$1) {
    }

    public boolean bo() {
        return false;
    }

    private void a(o $$0, dcd $$1, dws $$2) {
        ad.h().execute(() -> {
            try {
                Path $$3 = this.c("debug");
                v.c($$3);
                String $$4 = v.a($$2.a());
                Path $$5 = $$3.resolve("chunk-" + $$4 + "-" + ad.f() + "-server.txt");
                FileStore $$6 = Files.getFileStore($$3);
                long $$7 = $$6.getUsableSpace();
                if ($$7 < 8192L) {
                    k.warn("Not storing chunk IO report due to low space on drive {}", (Object)$$6.name());
                    return;
                }
                p $$8 = $$0.a("Chunk Info");
                $$8.a("Level", $$2::a);
                $$8.a("Dimension", () -> $$2.b().a().toString());
                $$8.a("Storage", $$2::c);
                $$8.a("Position", $$1::toString);
                $$0.a($$5, y.e);
                k.info("Saved details to {}", (Object)$$0.e());
            }
            catch (Exception $$9) {
                k.warn("Failed to store chunk IO exception", (Throwable)$$9);
            }
        });
    }

    @Override
    public void a(Throwable $$0, dws $$1, dcd $$2) {
        k.error("Failed to load chunk {},{}", new Object[]{$$2.e, $$2.f, $$0});
        this.a(o.a($$0, "Chunk load failure"), $$2, $$1);
    }

    @Override
    public void b(Throwable $$0, dws $$1, dcd $$2) {
        k.error("Failed to save chunk {},{}", new Object[]{$$2.e, $$2.f, $$0});
        this.a(o.a($$0, "Chunk save failure"), $$2, $$1);
    }

    public cwt bp() {
        return this.aC;
    }

    public alj bq() {
        return alj.a;
    }

    @Override
    public /* synthetic */ void d(Runnable runnable) {
        this.b((aln)runnable);
    }

    @Override
    public /* synthetic */ boolean e(Runnable runnable) {
        return this.a((aln)runnable);
    }

    @Override
    public /* synthetic */ Runnable f(Runnable runnable) {
        return this.a(runnable);
    }

    static final class a
    extends Record
    implements AutoCloseable {
        final atu a;
        final alc b;

        a(atu $$0, alc $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public void close() {
            this.a.close();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "resourceManager;managers", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "resourceManager;managers", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "resourceManager;managers", "a", "b"}, this, $$0);
        }

        public atu a() {
            return this.a;
        }

        public alc b() {
            return this.b;
        }
    }

    static class c {
        final long a;
        final int b;

        c(long $$0, int $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        bne a(final long $$0, final int $$1) {
            return new bne(){

                @Override
                public List<bnh> a(String $$02) {
                    return Collections.emptyList();
                }

                @Override
                public boolean a(Path $$02) {
                    return false;
                }

                @Override
                public long a() {
                    return a;
                }

                @Override
                public int b() {
                    return b;
                }

                @Override
                public long c() {
                    return $$0;
                }

                @Override
                public int d() {
                    return $$1;
                }

                @Override
                public String e() {
                    return "";
                }
            };
        }
    }

    public record b(UUID a, String b, String c, boolean d, @Nullable wz e) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "id;url;hash;isRequired;prompt", "a", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "id;url;hash;isRequired;prompt", "a", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "id;url;hash;isRequired;prompt", "a", "b", "c", "d", "e"}, this, $$0);
        }
    }
}

