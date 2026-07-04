/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.JsonOps
 *  com.mojang.serialization.Lifecycle
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.mutable.MutableObject
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.Lifecycle;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.lang3.mutable.MutableObject;
import org.slf4j.Logger;

public class ftc
extends fod {
    private static final int b = 1;
    private static final int c = 210;
    private static final Logger r = LogUtils.getLogger();
    private static final String s = "mcworld-";
    static final wz u = wz.c("selectWorld.gameMode");
    static final wz v = wz.c("selectWorld.enterName");
    static final wz w = wz.c("selectWorld.experiments");
    static final wz x = wz.c("selectWorld.allowCommands.info");
    private static final wz y = wz.c("createWorld.preparing");
    private static final int z = 10;
    private static final int A = 8;
    public static final akr a = akr.b("textures/gui/tab_header_background.png");
    private final flz B = new flz(this);
    final ftl C;
    private final fkp D = new fkp(this::c, $$1 -> this.e((fki)$$1));
    private boolean E;
    private final ews F;
    @Nullable
    private final fod G;
    @Nullable
    private Path H;
    @Nullable
    private atp I;
    @Nullable
    private fkq J;

    public static void a(fgo $$02, @Nullable fod $$12) {
        ftc.a($$02, y);
        atp $$22 = new atp(new ats($$02.bb()));
        alo.c $$32 = ftc.a($$22, ddr.c);
        CompletableFuture<ftk> $$4 = alo.a($$32, (alo.a $$0) -> new alo.b<a>(new a(new dzu(dzw.a(), ejh.a($$0.c())), $$0.b()), $$0.d()), (atu $$0, alc $$1, jt<ala> $$2, D $$3) -> {
            $$0.close();
            return new ftk($$3.a(), $$2, $$1, $$3.b());
        }, ad.g(), $$02);
        $$02.b($$4::isDone);
        $$02.a(new ftc($$02, $$12, $$4.join(), Optional.of(ejh.a), OptionalLong.empty()));
    }

    public static ftc a(fgo $$0, @Nullable fod $$1, dda $$2, ftk $$3, @Nullable Path $$4) {
        ftc $$5 = new ftc($$0, $$1, $$3, ejh.a($$3.e()), OptionalLong.of($$3.c().b()));
        $$5.E = true;
        $$5.C.a($$2.a());
        $$5.C.a($$2.e());
        $$5.C.a($$2.d());
        $$5.C.q().a($$2.f(), null);
        if ($$2.c()) {
            $$5.C.a(ftl.a.b);
        } else if ($$2.b().h()) {
            $$5.C.a(ftl.a.a);
        } else if ($$2.b().g()) {
            $$5.C.a(ftl.a.c);
        }
        $$5.H = $$4;
        return $$5;
    }

    private ftc(fgo $$0, @Nullable fod $$12, ftk $$2, Optional<akq<ejg>> $$3, OptionalLong $$4) {
        super(wz.c("selectWorld.create"));
        this.G = $$12;
        this.F = $$0.bb();
        this.C = new ftl($$0.m().c(), $$2, $$3, $$4);
    }

    public ftl m() {
        return this.C;
    }

    @Override
    protected void aT_() {
        this.J = fkq.a(this.D, this.m).a(new b(), new d(), new c()).a();
        this.c(this.J);
        fmd $$02 = this.B.b(fmd.e().a(8));
        $$02.a(fim.a(wz.c("selectWorld.create"), (fim $$0) -> this.D()).a());
        $$02.a(fim.a(wy.e, (fim $$0) -> this.C()).a());
        this.B.a($$0 -> {
            $$0.o(1);
            this.c($$0);
        });
        this.J.a(0, false);
        this.C.a();
        this.c();
    }

    @Override
    protected void aI_() {
    }

    @Override
    public void c() {
        if (this.J == null) {
            return;
        }
        this.J.a(this.m);
        this.J.b();
        int $$0 = this.J.H().c();
        fms $$1 = new fms(0, $$0, this.m, this.n - this.B.b() - $$0);
        this.D.a($$1);
        this.B.b($$0);
        this.B.a();
    }

    private static void a(fgo $$0, wz $$1) {
        $$0.d(new fno($$1));
    }

    private void D() {
        ftk $$0 = this.C.k();
        dzt.b $$1 = $$0.e().a($$0.d());
        jt<ala> $$2 = $$0.f().a(ala.c, $$1.b());
        Lifecycle $$3 = cpn.a($$0.h().b()) ? Lifecycle.experimental() : Lifecycle.stable();
        Lifecycle $$4 = $$2.a().e();
        Lifecycle $$5 = $$4.add($$3);
        boolean $$6 = !this.E && $$4 == Lifecycle.stable();
        ftm.a(this.l, this, $$5, () -> this.a($$1.d(), $$2, $$5), $$6);
    }

    private void a(erj.a $$0, jt<ala> $$1, Lifecycle $$2) {
        ftc.a(this.l, y);
        Optional<erf.c> $$3 = this.G();
        if ($$3.isEmpty()) {
            return;
        }
        this.F();
        boolean $$4 = $$0 == erj.a.c;
        ftk $$5 = this.C.k();
        dda $$6 = this.c($$4);
        erj $$7 = new erj($$6, $$5.c(), $$0, $$2);
        this.l.x().a($$3.get(), $$5.g(), $$1, $$7);
    }

    private dda c(boolean $$0) {
        String $$1 = this.C.b().trim();
        if ($$0) {
            dcs $$2 = new dcs();
            $$2.a(dcs.l).a(false, (MinecraftServer)null);
            return new dda($$1, dct.d, false, bqo.a, true, $$2, ddr.c);
        }
        return new dda($$1, this.C.d().e, this.C.f(), this.C.e(), this.C.g(), this.C.q(), this.C.k().h());
    }

    @Override
    public boolean a(int $$0, int $$1, int $$2) {
        if (this.J.b($$0)) {
            return true;
        }
        if (super.a($$0, $$1, $$2)) {
            return true;
        }
        if ($$0 == 257 || $$0 == 335) {
            this.D();
            return true;
        }
        return false;
    }

    @Override
    public void d() {
        this.C();
    }

    public void C() {
        this.l.a(this.G);
        this.F();
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        RenderSystem.enableBlend();
        $$0.a(fod.h, 0, this.n - this.B.b() - 2, 0.0f, 0.0f, this.m, 2, 32, 2);
        RenderSystem.disableBlend();
    }

    @Override
    protected void a(fhz $$0) {
        $$0.a(a, 0, 0, 0.0f, 0.0f, this.m, this.B.c(), 16, 16);
        this.a($$0, 0, this.B.c(), this.m, this.n);
    }

    @Override
    protected <T extends fki & fmg> T d(T $$0) {
        return super.d($$0);
    }

    @Override
    protected <T extends fki & fjp> T c(T $$0) {
        return super.c($$0);
    }

    @Nullable
    private Path E() {
        if (this.H == null) {
            try {
                this.H = Files.createTempDirectory(s, new FileAttribute[0]);
            }
            catch (IOException $$0) {
                r.warn("Failed to create temporary dir", (Throwable)$$0);
                fku.c(this.l, this.C.c());
                this.C();
            }
        }
        return this.H;
    }

    void a(ddr $$02) {
        Pair<Path, atp> $$1 = this.c($$02);
        if ($$1 != null) {
            this.l.a(new ftf(this, (atp)$$1.getSecond(), $$0 -> this.a((atp)$$0, false, this::a)));
        }
    }

    void b(ddr $$02) {
        Pair<Path, atp> $$1 = this.c($$02);
        if ($$1 != null) {
            this.l.a(new frt((atp)$$1.getSecond(), $$0 -> this.a((atp)$$0, true, this::b), (Path)$$1.getFirst(), wz.c("dataPack.title")));
        }
    }

    private void a(atp $$0, boolean $$1, Consumer<ddr> $$2) {
        List $$4;
        ImmutableList $$32 = ImmutableList.copyOf($$0.d());
        ddr $$5 = new ddr(new dck((List<String>)$$32, $$4 = (List)$$0.b().stream().filter(arg_0 -> ftc.a((List)$$32, arg_0)).collect(ImmutableList.toImmutableList())), this.C.k().h().b());
        if (this.C.a($$5)) {
            this.l.a(this);
            return;
        }
        cpl $$6 = $$0.e();
        if (cpn.a($$6) && $$1) {
            this.l.a(new ftb($$0.f(), $$3 -> {
                if ($$3) {
                    this.a($$0, $$5, $$2);
                } else {
                    $$2.accept(this.C.k().h());
                }
            }));
        } else {
            this.a($$0, $$5, $$2);
        }
    }

    private void a(atp $$03, ddr $$13, Consumer<ddr> $$22) {
        this.l.d(new fno(wz.c("dataPack.validation.working")));
        alo.c $$32 = ftc.a($$03, $$13);
        ((CompletableFuture)((CompletableFuture)alo.a($$32, (alo.a $$02) -> {
            if ($$02.c().d(lu.aY).c() == 0) {
                throw new IllegalStateException("Needs at least one world preset to continue");
            }
            if ($$02.c().d(lu.aF).c() == 0) {
                throw new IllegalStateException("Needs at least one biome continue");
            }
            ftk $$12 = this.C.k();
            akp $$2 = $$12.a().a(JsonOps.INSTANCE);
            DataResult $$3 = dzu.a($$2, $$12.c(), $$12.e()).setLifecycle(Lifecycle.stable());
            akp $$4 = $$02.c().a(JsonOps.INSTANCE);
            dzu $$5 = (dzu)$$3.flatMap($$1 -> dzu.a.parse($$4, $$1)).getOrThrow($$0 -> new IllegalStateException("Error parsing worldgen settings after loading data packs: " + $$0));
            return new alo.b<a>(new a($$5, $$02.b()), $$02.d());
        }, (atu $$0, alc $$1, jt<ala> $$2, D $$3) -> {
            $$0.close();
            return new ftk($$3.a(), $$2, $$1, $$3.b());
        }, ad.g(), this.l).thenApply($$0 -> {
            $$0.b();
            return $$0;
        })).thenAcceptAsync(this.C::a, (Executor)this.l)).handleAsync(($$12, $$2) -> {
            if ($$2 != null) {
                r.warn("Failed to validate datapack", $$2);
                this.l.a(new fnb($$1 -> {
                    if ($$1) {
                        $$22.accept(this.C.k().h());
                    } else {
                        $$22.accept(ddr.c);
                    }
                }, wz.c("dataPack.validation.failed"), wy.a, wz.c("dataPack.validation.back"), wz.c("dataPack.validation.reset")));
            } else {
                this.l.a(this);
            }
            return null;
        }, (Executor)this.l);
    }

    private static alo.c a(atp $$0, ddr $$1) {
        alo.d $$2 = new alo.d($$0, $$1, false, true);
        return new alo.c($$2, eu.a.c, 2);
    }

    private void F() {
        if (this.H != null) {
            try (Stream<Path> $$02 = Files.walk(this.H, new FileVisitOption[0]);){
                $$02.sorted(Comparator.reverseOrder()).forEach($$0 -> {
                    try {
                        Files.delete($$0);
                    }
                    catch (IOException $$1) {
                        r.warn("Failed to remove temporary file {}", $$0, (Object)$$1);
                    }
                });
            }
            catch (IOException $$1) {
                r.warn("Failed to list temporary dir {}", (Object)this.H);
            }
            this.H = null;
        }
    }

    private static void a(Path $$0, Path $$1, Path $$2) {
        try {
            ad.b($$0, $$1, $$2);
        }
        catch (IOException $$3) {
            r.warn("Failed to copy datapack file from {} to {}", (Object)$$2, (Object)$$1);
            throw new UncheckedIOException($$3);
        }
    }

    private Optional<erf.c> G() {
        Optional<erf.c> optional;
        String $$02;
        block12: {
            erf.c $$12;
            block11: {
                $$02 = this.C.c();
                $$12 = this.l.m().e($$02);
                if (this.H != null) break block11;
                return Optional.of($$12);
            }
            Stream<Path> $$2 = Files.walk(this.H, new FileVisitOption[0]);
            try {
                Path $$3 = $$12.a(erd.j);
                v.c($$3);
                $$2.filter($$0 -> !$$0.equals(this.H)).forEach($$1 -> ftc.a(this.H, $$3, $$1));
                optional = Optional.of($$12);
                if ($$2 == null) break block12;
            }
            catch (Throwable throwable) {
                try {
                    try {
                        if ($$2 != null) {
                            try {
                                $$2.close();
                            }
                            catch (Throwable throwable2) {
                                throwable.addSuppressed(throwable2);
                            }
                        }
                        throw throwable;
                    }
                    catch (IOException | UncheckedIOException $$4) {
                        r.warn("Failed to copy datapacks to world {}", (Object)$$02, (Object)$$4);
                        $$12.close();
                    }
                }
                catch (IOException | UncheckedIOException $$5) {
                    r.warn("Failed to create access for {}", (Object)$$02, (Object)$$5);
                }
            }
            $$2.close();
        }
        return optional;
        fku.c(this.l, $$02);
        this.C();
        return Optional.empty();
    }

    @Nullable
    public static Path a(Path $$0, fgo $$12) {
        MutableObject $$22 = new MutableObject();
        try (Stream<Path> $$3 = Files.walk($$0, new FileVisitOption[0]);){
            $$3.filter($$1 -> !$$1.equals($$0)).forEach($$2 -> {
                Path $$3 = (Path)$$22.getValue();
                if ($$3 == null) {
                    try {
                        $$3 = Files.createTempDirectory(s, new FileAttribute[0]);
                    }
                    catch (IOException $$4) {
                        r.warn("Failed to create temporary dir");
                        throw new UncheckedIOException($$4);
                    }
                    $$22.setValue((Object)$$3);
                }
                ftc.a($$0, $$3, $$2);
            });
        }
        catch (IOException | UncheckedIOException $$4) {
            r.warn("Failed to copy datapacks from world {}", (Object)$$0, (Object)$$4);
            fku.c($$12, $$0.toString());
            return null;
        }
        return (Path)$$22.getValue();
    }

    @Nullable
    private Pair<Path, atp> c(ddr $$0) {
        Path $$1 = this.E();
        if ($$1 != null) {
            if (this.I == null) {
                this.I = ats.a($$1, this.F);
                this.I.a();
            }
            this.I.b($$0.a().a());
            return Pair.of((Object)$$1, (Object)this.I);
        }
        return null;
    }

    private static /* synthetic */ boolean a(List $$0, String $$1) {
        return !$$0.contains($$1);
    }

    class b
    extends fkn {
        private static final wz c = wz.c("createWorld.tab.game.title");
        private static final wz d = wz.c("selectWorld.allowCommands.new");
        private final fiv e;

        b() {
            super(c);
            fly.b $$02 = this.a.b(8).d(1);
            fmc $$12 = $$02.b();
            this.e = new fiv(ftc.this.o, 208, 20, wz.c("selectWorld.enterName"));
            this.e.a(ftc.this.C.b());
            this.e.b(ftc.this.C::a);
            ftc.this.C.a((ftl $$0) -> this.e.a(fjx.a(wz.a("selectWorld.targetFolder", wz.b($$0.c()).a(n.u)))));
            ftc.this.b(this.e);
            $$02.a(flv.a(ftc.this.o, this.e, v), $$02.b().b());
            fit<ftl.a> $$2 = $$02.a(fit.a((T $$0) -> $$0.f).a((ftl.a)new ftl.a[]{ftl.a.a, ftl.a.b, ftl.a.c}).a(0, 0, 210, 20, u, ($$0, $$1) -> ftc.this.C.a((ftl.a)((Object)$$1))), $$12);
            ftc.this.C.a((ftl $$1) -> {
                $$2.a($$1.d());
                $$0.j = !$$1.l();
                $$2.a((ftl.a)((Object)fjx.a($$1.d().a())));
            });
            fit<bqo> $$3 = $$02.a(fit.a(bqo::b).a((bqo)bqo.values()).a(0, 0, 210, 20, wz.c("options.difficulty"), ($$0, $$1) -> ftc.this.C.a((bqo)$$1)), $$12);
            ftc.this.C.a((ftl $$1) -> {
                $$3.a(ftc.this.C.e());
                $$0.j = !ftc.this.C.f();
                $$3.a((bqo)((Object)fjx.a(ftc.this.C.e().d())));
            });
            fit<Boolean> $$4 = $$02.a(fit.e().a((Boolean)((Object)((fgr.l<Boolean>)$$0 -> fjx.a(x)))).a(0, 0, 210, 20, d, ($$0, $$1) -> ftc.this.C.a((boolean)$$1)));
            ftc.this.C.a((ftl $$1) -> {
                $$4.a(Boolean.valueOf(ftc.this.C.g()));
                $$0.j = !ftc.this.C.l() && !ftc.this.C.f();
            });
            if (!ab.b().g()) {
                $$02.a(fim.a(w, $$0 -> ftc.this.a(ftc.this.C.k().h())).a(210).a());
            }
        }
    }

    class d
    extends fkn {
        private static final wz c = wz.c("createWorld.tab.world.title");
        private static final wz d = wz.c("generator.minecraft.amplified.info");
        private static final wz e = wz.c("selectWorld.mapFeatures");
        private static final wz f = wz.c("selectWorld.mapFeatures.info");
        private static final wz g = wz.c("selectWorld.bonusItems");
        private static final wz h = wz.c("selectWorld.enterSeed");
        static final wz i = wz.c("selectWorld.seedInfo").a(n.i);
        private static final int j = 310;
        private final fiv k;
        private final fim l;

        d() {
            super(c);
            fly.b $$02 = this.a.a(10).b(8).d(2);
            fit<ftl.b> $$12 = $$02.a(fit.a(ftl.b::a).a((ftl.b)((Object)this.c())).a(d::a).a(0, 0, 150, 20, wz.c("selectWorld.mapType"), ($$0, $$1) -> ftc.this.C.a((ftl.b)$$1)));
            $$12.a(ftc.this.C.m());
            ftc.this.C.a((ftl $$1) -> {
                ftl.b $$2 = $$1.m();
                $$12.a($$2);
                if ($$2.b()) {
                    $$12.a((ftl.b)((Object)fjx.a(d)));
                } else {
                    $$12.a((ftl.b)null);
                }
                $$0.j = ftc.this.C.m().c() != null;
            });
            this.l = $$02.a(fim.a(wz.c("selectWorld.customizeType"), (fim $$0) -> this.b()).a());
            ftc.this.C.a((ftl $$0) -> {
                this.l.j = !$$0.l() && $$0.n() != null;
            });
            this.k = new fiv(this, ftc.this.o, 308, 20, wz.c("selectWorld.enterSeed")){

                @Override
                protected xn aQ_() {
                    return super.aQ_().b(wy.t).b(i);
                }
            };
            this.k.c(i);
            this.k.a(ftc.this.C.h());
            this.k.b($$0 -> ftc.this.C.b(this.k.a()));
            $$02.a(flv.a(ftc.this.o, this.k, h), 2);
            ftj.a $$2 = ftj.a(310);
            $$2.a(e, ftc.this.C::i, ftc.this.C::b).a(() -> !ftc.this.C.l()).a(f);
            $$2.a(g, ftc.this.C::j, ftc.this.C::c).a(() -> !ftc.this.C.f() && !ftc.this.C.l());
            ftj $$3 = $$2.a((fmb $$1) -> $$02.a($$1, 2));
            ftc.this.C.a((ftl $$1) -> $$3.a());
        }

        private void b() {
            fth $$0 = ftc.this.C.n();
            if ($$0 != null) {
                ftc.this.l.a($$0.createEditScreen(ftc.this, ftc.this.C.k()));
            }
        }

        private fit.c<ftl.b> c() {
            return new fit.c<ftl.b>(){

                @Override
                public List<ftl.b> a() {
                    return fit.a.getAsBoolean() ? ftc.this.C.p() : ftc.this.C.o();
                }

                @Override
                public List<ftl.b> b() {
                    return ftc.this.C.o();
                }
            };
        }

        private static xn a(fit<ftl.b> $$0) {
            if ($$0.a().b()) {
                return wy.a(new wz[]{$$0.c(), d});
            }
            return $$0.c();
        }
    }

    class c
    extends fkn {
        private static final wz c = wz.c("createWorld.tab.more.title");
        private static final wz d = wz.c("selectWorld.gameRules");
        private static final wz e = wz.c("selectWorld.dataPacks");

        c() {
            super(c);
            fly.b $$02 = this.a.b(8).d(1);
            $$02.a(fim.a(d, $$0 -> this.b()).a(210).a());
            $$02.a(fim.a(w, $$0 -> ftc.this.a(ftc.this.C.k().h())).a(210).a());
            $$02.a(fim.a(e, $$0 -> ftc.this.b(ftc.this.C.k().h())).a(210).a());
        }

        private void b() {
            ftc.this.l.a(new ftd(ftc.this.C.q().b(), $$0 -> {
                ftc.this.l.a(ftc.this);
                $$0.ifPresent(ftc.this.C::a);
            }));
        }
    }

    record a(dzu a, ddr b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "worldGenSettings;dataConfiguration", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "worldGenSettings;dataConfiguration", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "worldGenSettings;dataConfiguration", "a", "b"}, this, $$0);
        }
    }
}

