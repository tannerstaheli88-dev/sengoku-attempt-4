/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.StringUtils
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import javax.annotation.Nullable;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;

public class ftn
extends fji<a> {
    public static final DateTimeFormatter a = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT).withZone(ZoneId.systemDefault());
    static final akr m = akr.b("world_list/error_highlighted");
    static final akr n = akr.b("world_list/error");
    static final akr o = akr.b("world_list/marked_join_highlighted");
    static final akr p = akr.b("world_list/marked_join");
    static final akr q = akr.b("world_list/warning_highlighted");
    static final akr r = akr.b("world_list/warning");
    static final akr s = akr.b("world_list/join_highlighted");
    static final akr u = akr.b("world_list/join");
    static final Logger v = LogUtils.getLogger();
    static final wz w = wz.c("selectWorld.tooltip.fromNewerVersion1").a(n.m);
    static final wz x = wz.c("selectWorld.tooltip.fromNewerVersion2").a(n.m);
    static final wz y = wz.c("selectWorld.tooltip.snapshot1").a(n.g);
    static final wz z = wz.c("selectWorld.tooltip.snapshot2").a(n.g);
    static final wz A = wz.c("selectWorld.locked").a(n.m);
    static final wz B = wz.c("selectWorld.conversion.tooltip").a(n.m);
    static final wz C = wz.c("selectWorld.incompatible.tooltip").a(n.m);
    static final wz D = wz.c("selectWorld.experimental");
    private final fti E;
    private CompletableFuture<List<erg>> F;
    @Nullable
    private List<erg> G;
    private String H;
    private final b I;

    public ftn(fti $$0, fgo $$1, int $$2, int $$3, int $$4, int $$5, String $$6, @Nullable ftn $$7) {
        super($$1, $$2, $$3, $$4, $$5);
        this.E = $$0;
        this.I = new b($$1);
        this.H = $$6;
        this.F = $$7 != null ? $$7.F : this.M();
        this.a(this.K());
    }

    @Override
    protected void k() {
        this.aK_().forEach(a::close);
        super.k();
    }

    @Nullable
    private List<erg> K() {
        try {
            return this.F.getNow(null);
        }
        catch (CancellationException | CompletionException $$0) {
            return null;
        }
    }

    void L() {
        this.F = this.M();
    }

    @Override
    public boolean a(int $$0, int $$1, int $$2) {
        Optional<c> $$3;
        if (fmn.a($$0) && ($$3 = this.c()).isPresent()) {
            if ($$3.get().b()) {
                this.c.aj().a(gtv.a(avp.Ar, 1.0f));
                $$3.get().c();
            }
            return true;
        }
        return super.a($$0, $$1, $$2);
    }

    @Override
    public void b(fhz $$0, int $$1, int $$2, float $$3) {
        List<erg> $$4 = this.K();
        if ($$4 != this.G) {
            this.a($$4);
        }
        super.b($$0, $$1, $$2, $$3);
    }

    @Override
    private void a(@Nullable List<erg> $$0) {
        if ($$0 == null) {
            this.N();
        } else {
            this.a(this.H, $$0);
        }
        this.G = $$0;
    }

    @Override
    public void a(String $$0) {
        if (this.G != null && !$$0.equals(this.H)) {
            this.a($$0, this.G);
        }
        this.H = $$0;
    }

    /*
     * WARNING - void declaration
     */
    private CompletableFuture<List<erg>> M() {
        void $$2;
        try {
            erf.a $$02 = this.c.m().b();
        }
        catch (ere $$1) {
            v.error("Couldn't load level list", (Throwable)$$1);
            this.c($$1.a());
            return CompletableFuture.completedFuture(List.of());
        }
        if ($$2.a()) {
            ftc.a(this.c, null);
            return CompletableFuture.completedFuture(List.of());
        }
        return this.c.m().a((erf.a)$$2).exceptionally($$0 -> {
            this.c.a(o.a($$0, "Couldn't load level list"));
            return List.of();
        });
    }

    private void a(String $$0, List<erg> $$1) {
        this.k();
        $$0 = $$0.toLowerCase(Locale.ROOT);
        for (erg $$2 : $$1) {
            if (!this.a($$0, $$2)) continue;
            this.b(new c(this, $$2));
        }
        this.O();
    }

    private boolean a(String $$0, erg $$1) {
        return $$1.b().toLowerCase(Locale.ROOT).contains($$0) || $$1.a().toLowerCase(Locale.ROOT).contains($$0);
    }

    private void N() {
        this.k();
        this.b(this.I);
        this.O();
    }

    private void O() {
        this.o();
        this.E.d(true);
    }

    @Override
    private void c(wz $$0) {
        this.c.a(new fnm(wz.c("selectWorld.unable_to_load"), $$0));
    }

    @Override
    public int b() {
        return 270;
    }

    @Override
    public void a(@Nullable a $$0) {
        erg erg2;
        super.a($$0);
        if ($$0 instanceof c) {
            c $$1 = (c)$$0;
            erg2 = $$1.f;
        } else {
            erg2 = null;
        }
        this.E.a(erg2);
    }

    public Optional<c> c() {
        a $$0 = (a)this.h();
        if ($$0 instanceof c) {
            c $$1 = (c)$$0;
            return Optional.of($$1);
        }
        return Optional.empty();
    }

    public fti J() {
        return this.E;
    }

    @Override
    public void a(fmi $$0) {
        if (this.aK_().contains(this.I)) {
            this.I.b($$0);
            return;
        }
        super.a($$0);
    }

    public static class b
    extends a {
        private static final wz a = wz.c("selectWorld.loading_list");
        private final fgo b;

        public b(fgo $$0) {
            this.b = $$0;
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
            int $$10 = (this.b.y.m - this.b.h.a(a)) / 2;
            int $$11 = $$2 + ($$5 - this.b.h.b) / 2;
            $$0.a(this.b.h, a, $$10, $$11, 0xFFFFFF, false);
            String $$12 = fns.a(ad.c());
            int $$13 = (this.b.y.m - this.b.h.b($$12)) / 2;
            int $$14 = $$11 + this.b.h.b;
            $$0.a(this.b.h, $$12, $$13, $$14, -8355712, false);
        }

        @Override
        public wz a() {
            return a;
        }
    }

    public final class c
    extends a
    implements AutoCloseable {
        private static final int b = 32;
        private static final int c = 32;
        private final fgo d;
        private final fti e;
        final erg f;
        private final fnn g;
        @Nullable
        private Path h;
        private long i;

        public c(ftn $$1, erg $$2) {
            this.d = $$1.c;
            this.e = $$1.J();
            this.f = $$2;
            this.g = fnn.a(this.d.aa(), $$2.a());
            this.h = $$2.c();
            this.j();
            this.l();
        }

        private void j() {
            if (this.h == null) {
                return;
            }
            try {
                BasicFileAttributes $$0 = Files.readAttributes(this.h, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
                if ($$0.isSymbolicLink()) {
                    List<ewt> $$1 = this.d.bb().a(this.h);
                    if (!$$1.isEmpty()) {
                        v.warn("{}", (Object)ewr.a(this.h, $$1));
                        this.h = null;
                    } else {
                        $$0 = Files.readAttributes(this.h, BasicFileAttributes.class, new LinkOption[0]);
                    }
                }
                if (!$$0.isRegularFile()) {
                    this.h = null;
                }
            }
            catch (NoSuchFileException $$2) {
                this.h = null;
            }
            catch (IOException $$3) {
                v.error("could not validate symlink", (Throwable)$$3);
                this.h = null;
            }
        }

        @Override
        public wz a() {
            xn $$0 = wz.a("narrator.select.world_info", new Object[]{this.f.b(), wz.a(new Date(this.f.f())), this.f.s()});
            if (this.f.p()) {
                $$0 = wy.a(new wz[]{$$0, A});
            }
            if (this.f.e()) {
                $$0 = wy.a(new wz[]{$$0, D});
            }
            return wz.a("narrator.select", $$0);
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
            Object $$10 = this.f.b();
            Object $$11 = this.f.a();
            long $$12 = this.f.f();
            if ($$12 != -1L) {
                $$11 = (String)$$11 + " (" + a.format(Instant.ofEpochMilli($$12)) + ")";
            }
            if (StringUtils.isEmpty((CharSequence)$$10)) {
                $$10 = grr.a("selectWorld.world", new Object[0]) + " " + ($$1 + 1);
            }
            wz $$13 = this.f.s();
            $$0.a(this.d.h, (String)$$10, $$3 + 32 + 3, $$2 + 1, 0xFFFFFF, false);
            $$0.a(this.d.h, (String)$$11, $$3 + 32 + 3, $$2 + this.d.h.b + 3, -8355712, false);
            $$0.a(this.d.h, $$13, $$3 + 32 + 3, $$2 + this.d.h.b + this.d.h.b + 3, -8355712, false);
            RenderSystem.enableBlend();
            $$0.a(this.g.b(), $$3, $$2, 0.0f, 0.0f, 32, 32, 32, 32);
            RenderSystem.disableBlend();
            if (this.d.m.Z().c().booleanValue() || $$8) {
                akr $$19;
                $$0.a($$3, $$2, $$3 + 32, $$2 + 32, -1601138544);
                int $$14 = $$6 - $$3;
                boolean $$15 = $$14 < 32;
                akr $$16 = $$15 ? s : u;
                akr $$17 = $$15 ? q : r;
                akr $$18 = $$15 ? m : n;
                akr akr2 = $$19 = $$15 ? o : p;
                if (this.f instanceof erg.c || this.f instanceof erg.b) {
                    $$0.a($$18, $$3, $$2, 32, 32);
                    $$0.a($$19, $$3, $$2, 32, 32);
                    return;
                }
                if (this.f.p()) {
                    $$0.a($$18, $$3, $$2, 32, 32);
                    if ($$15) {
                        this.e.b(this.d.h.c(A, 175));
                    }
                } else if (this.f.d()) {
                    $$0.a($$18, $$3, $$2, 32, 32);
                    if ($$15) {
                        this.e.b(this.d.h.c(B, 175));
                    }
                } else if (!this.f.r()) {
                    $$0.a($$18, $$3, $$2, 32, 32);
                    if ($$15) {
                        this.e.b(this.d.h.c(C, 175));
                    }
                } else if (this.f.m()) {
                    $$0.a($$19, $$3, $$2, 32, 32);
                    if (this.f.n()) {
                        $$0.a($$18, $$3, $$2, 32, 32);
                        if ($$15) {
                            this.e.b((List<aya>)ImmutableList.of((Object)w.g(), (Object)x.g()));
                        }
                    } else if (!ab.b().g()) {
                        $$0.a($$17, $$3, $$2, 32, 32);
                        if ($$15) {
                            this.e.b((List<aya>)ImmutableList.of((Object)y.g(), (Object)z.g()));
                        }
                    }
                } else {
                    $$0.a($$16, $$3, $$2, 32, 32);
                }
            }
        }

        @Override
        public boolean a(double $$0, double $$1, int $$2) {
            if (!this.f.u()) {
                return true;
            }
            ftn.this.a(this);
            if ($$0 - (double)ftn.this.s() <= 32.0 || ad.c() - this.i < 250L) {
                if (this.b()) {
                    this.d.aj().a(gtv.a(avp.Ar, 1.0f));
                    this.c();
                }
                return true;
            }
            this.i = ad.c();
            return super.a($$0, $$1, $$2);
        }

        public boolean b() {
            return this.f.u();
        }

        public void c() {
            if (!this.f.u()) {
                return;
            }
            if (this.f instanceof erg.c) {
                this.d.a(fnv.a(() -> this.d.a(this.e)));
                return;
            }
            this.d.x().a(this.f.a(), () -> {
                ftn.this.L();
                this.d.a(this.e);
            });
        }

        public void d() {
            this.d.a(new fnb($$0 -> {
                if ($$0) {
                    this.d.a(new foa(true));
                    this.e();
                }
                this.d.a(this.e);
            }, wz.c("selectWorld.deleteQuestion"), wz.a("selectWorld.deleteWarning", new Object[]{this.f.b()}), wz.c("selectWorld.deleteButton"), wy.e));
        }

        public void e() {
            erf $$0 = this.d.m();
            String $$1 = this.f.a();
            try (erf.c $$2 = $$0.e($$1);){
                $$2.k();
            }
            catch (IOException $$3) {
                fku.b(this.d, $$1);
                v.error("Failed to delete world {}", (Object)$$1, (Object)$$3);
            }
            ftn.this.L();
        }

        /*
         * WARNING - void declaration
         */
        public void f() {
            void $$7;
            void $$4;
            this.k();
            String $$0 = this.f.a();
            try {
                erf.c $$1 = this.d.m().d($$0);
            }
            catch (IOException $$2) {
                fku.a(this.d, $$0);
                v.error("Failed to access level {}", (Object)$$0, (Object)$$2);
                ftn.this.L();
                return;
            }
            catch (ewr $$3) {
                v.warn("{}", (Object)$$3.getMessage());
                this.d.a(fnv.a(() -> this.d.a(this.e)));
                return;
            }
            try {
                fte $$5 = fte.a(this.d, (erf.c)$$4, arg_0 -> this.a((erf.c)$$4, arg_0));
            }
            catch (IOException | um | us $$6) {
                $$4.c();
                fku.a(this.d, $$0);
                v.error("Failed to load world data {}", (Object)$$0, (Object)$$6);
                ftn.this.L();
                return;
            }
            this.d.a((fod)$$7);
        }

        public void h() {
            this.k();
            try (erf.c $$0 = this.d.m().d(this.f.a());){
                Pair<dda, ftk> $$1 = this.d.x().a($$0);
                dda $$2 = (dda)$$1.getFirst();
                ftk $$32 = (ftk)$$1.getSecond();
                Path $$4 = ftc.a($$0.a(erd.j), this.d);
                $$32.b();
                if ($$32.c().e()) {
                    this.d.a(new fnb($$3 -> this.d.a($$3 ? ftc.a(this.d, this.e, $$2, $$32, $$4) : this.e), wz.c("selectWorld.recreate.customized.title"), wz.c("selectWorld.recreate.customized.text"), wy.i, wy.e));
                } else {
                    this.d.a(ftc.a(this.d, this.e, $$2, $$32, $$4));
                }
            }
            catch (ewr $$5) {
                v.warn("{}", (Object)$$5.getMessage());
                this.d.a(fnv.a(() -> this.d.a(this.e)));
            }
            catch (Exception $$6) {
                v.error("Unable to recreate world", (Throwable)$$6);
                this.d.a(new fmw(() -> this.d.a(this.e), wz.c("selectWorld.recreate.error.title"), wz.c("selectWorld.recreate.error.text")));
            }
        }

        private void k() {
            this.d.d(new fno(wz.c("selectWorld.data_read")));
        }

        private void l() {
            boolean $$0;
            boolean bl2 = $$0 = this.h != null && Files.isRegularFile(this.h, new LinkOption[0]);
            if ($$0) {
                try (InputStream $$1 = Files.newInputStream(this.h, new OpenOption[0]);){
                    this.g.a(faj.a($$1));
                }
                catch (Throwable $$2) {
                    v.error("Invalid icon for world {}", (Object)this.f.a(), (Object)$$2);
                    this.h = null;
                }
            } else {
                this.g.a();
            }
        }

        @Override
        public void close() {
            this.g.close();
        }

        public String i() {
            return this.f.b();
        }

        private /* synthetic */ void a(erf.c $$0, boolean $$1) {
            $$0.c();
            if ($$1) {
                ftn.this.L();
            }
            this.d.a(this.e);
        }
    }

    public static abstract class a
    extends fji.a<a>
    implements AutoCloseable {
        @Override
        public void close() {
        }
    }
}

