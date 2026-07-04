/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.hash.Hashing
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.slf4j.Logger
 */
import com.google.common.collect.Maps;
import com.google.common.hash.Hashing;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.DirectoryStream;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.slf4j.Logger;

public class frt
extends fod {
    static final Logger a = LogUtils.getLogger();
    private static final wz b = wz.c("pack.available.title");
    private static final wz c = wz.c("pack.selected.title");
    private static final wz r = wz.c("pack.openFolder");
    private static final int s = 200;
    private static final wz u = wz.c("pack.dropInfo").a(n.h);
    private static final wz v = wz.c("pack.folderInfo");
    private static final int w = 20;
    private static final akr x = akr.b("textures/misc/unknown_pack.png");
    private final flz y = new flz(this);
    private final frs z;
    @Nullable
    private a A;
    private long B;
    private fru C;
    private fru D;
    private final Path E;
    private fim F;
    private final Map<String, akr> G = Maps.newHashMap();

    public frt(atp $$0, Consumer<atp> $$1, Path $$2, wz $$3) {
        super($$3);
        this.z = new frs(this::D, this::a, $$0, $$1);
        this.E = $$2;
        this.A = frt$a.a($$2);
    }

    @Override
    public void d() {
        this.z.c();
        this.C();
    }

    private void C() {
        if (this.A != null) {
            try {
                this.A.close();
                this.A = null;
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    @Override
    protected void aT_() {
        fmd $$02 = this.y.a(fmd.d().a(5));
        $$02.c().b();
        $$02.a(new fjt(this.n(), this.o));
        $$02.a(new fjt(u, this.o));
        this.C = this.c(new fru(this.l, this, 200, this.n - 66, b));
        this.D = this.c(new fru(this.l, this, 200, this.n - 66, c));
        fmd $$12 = this.y.b(fmd.e().a(8));
        $$12.a(fim.a(r, (fim $$0) -> ad.k().a(this.E)).a(fjx.a(v)).a());
        this.F = $$12.a(fim.a(wy.d, (fim $$0) -> this.d()).a());
        this.E();
        this.y.a($$1 -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
        this.c();
    }

    @Override
    protected void c() {
        this.y.a();
        this.C.a(200, this.y);
        this.C.m(this.m / 2 - 15 - 200);
        this.D.a(200, this.y);
        this.D.m(this.m / 2 + 15);
    }

    @Override
    public void e() {
        if (this.A != null) {
            try {
                if (this.A.a()) {
                    this.B = 20L;
                }
            }
            catch (IOException $$0) {
                a.warn("Failed to poll for directory {} changes, stopping", (Object)this.E);
                this.C();
            }
        }
        if (this.B > 0L && --this.B == 0L) {
            this.E();
        }
    }

    private void D() {
        this.a(this.D, this.z.b());
        this.a(this.C, this.z.a());
        this.F.j = !this.D.aK_().isEmpty();
    }

    private void a(fru $$0, Stream<frs.a> $$1) {
        $$0.aK_().clear();
        fru.a $$22 = (fru.a)$$0.h();
        String $$3 = $$22 == null ? "" : $$22.b();
        $$0.a(null);
        $$1.forEach($$2 -> {
            fru.a $$3 = new fru.a(this.l, $$0, (frs.a)$$2);
            $$0.aK_().add($$3);
            if ($$2.c().equals($$3)) {
                $$0.a($$3);
            }
        });
    }

    public void a(fru $$0) {
        fru $$1 = this.D == $$0 ? this.C : this.D;
        this.a(fhw.a($$1.i(), new fkh[]{$$1, this}));
    }

    public void m() {
        this.D.a(null);
        this.C.a(null);
    }

    private void E() {
        this.z.d();
        this.D();
        this.B = 0L;
        this.G.clear();
    }

    protected static void a(fgo $$0, List<Path> $$1, Path $$22) {
        MutableBoolean $$3 = new MutableBoolean();
        $$1.forEach($$2 -> {
            try (Stream<Path> $$32 = Files.walk($$2, new FileVisitOption[0]);){
                $$32.forEach($$3 -> {
                    try {
                        ad.b($$2.getParent(), $$22, $$3);
                    }
                    catch (IOException $$4) {
                        a.warn("Failed to copy datapack file  from {} to {}", new Object[]{$$3, $$22, $$4});
                        $$3.setTrue();
                    }
                });
            }
            catch (IOException $$4) {
                a.warn("Failed to copy datapack file from {} to {}", $$2, (Object)$$22);
                $$3.setTrue();
            }
        });
        if ($$3.isTrue()) {
            fku.c($$0, $$22.toString());
        }
    }

    @Override
    public void a(List<Path> $$0) {
        String $$12 = frt.a($$0).collect(Collectors.joining(", "));
        this.l.a(new fnb($$1 -> {
            if ($$1) {
                ArrayList<Path> $$2 = new ArrayList<Path>($$0.size());
                HashSet<Path> $$3 = new HashSet<Path>($$0);
                ato<Path> $$4 = new ato<Path>(this, this.l.bb()){

                    protected Path a(Path $$0) {
                        return $$0;
                    }

                    protected Path b(Path $$0) {
                        return $$0;
                    }

                    @Override
                    protected /* synthetic */ Object c(Path path) throws IOException {
                        return this.b(path);
                    }

                    @Override
                    protected /* synthetic */ Object d(Path path) throws IOException {
                        return this.a(path);
                    }
                };
                ArrayList<ewt> $$5 = new ArrayList<ewt>();
                for (Path $$6 : $$0) {
                    try {
                        Path $$7 = (Path)$$4.a($$6, $$5);
                        if ($$7 == null) {
                            a.warn("Path {} does not seem like pack", (Object)$$6);
                            continue;
                        }
                        $$2.add($$7);
                        $$3.remove($$7);
                    }
                    catch (IOException $$8) {
                        a.warn("Failed to check {} for packs", (Object)$$6, (Object)$$8);
                    }
                }
                if (!$$5.isEmpty()) {
                    this.l.a(fnv.b(() -> this.l.a(this)));
                    return;
                }
                if (!$$2.isEmpty()) {
                    frt.a(this.l, $$2, this.E);
                    this.E();
                }
                if (!$$3.isEmpty()) {
                    String $$9 = frt.a($$3).collect(Collectors.joining(", "));
                    this.l.a(new fmw(() -> this.l.a(this), wz.c("pack.dropRejected.title"), wz.a("pack.dropRejected.message", new Object[]{$$9})));
                    return;
                }
            }
            this.l.a(this);
        }, wz.c("pack.dropConfirm"), wz.b($$12)));
    }

    private static Stream<String> a(Collection<Path> $$0) {
        return $$0.stream().map(Path::getFileName).map(Path::toString);
    }

    /*
     * Enabled aggressive exception aggregation
     */
    private akr a(gqm $$0, atm $$1) {
        try (asq $$2 = $$1.f();){
            akr akr2;
            block16: {
                atw<InputStream> $$3 = $$2.a("pack.png");
                if ($$3 == null) {
                    akr akr3 = x;
                    return akr3;
                }
                String $$4 = $$1.g();
                akr $$5 = akr.b("pack/" + ad.a($$4, akr::b) + "/" + String.valueOf(Hashing.sha1().hashUnencodedChars((CharSequence)$$4)) + "/icon");
                InputStream $$6 = $$3.get();
                try {
                    faj $$7 = faj.a($$6);
                    $$0.a($$5, (gpw)new gpy($$7));
                    akr2 = $$5;
                    if ($$6 == null) break block16;
                }
                catch (Throwable throwable) {
                    if ($$6 != null) {
                        try {
                            $$6.close();
                        }
                        catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                }
                $$6.close();
            }
            return akr2;
        }
        catch (Exception $$8) {
            a.warn("Failed to load icon from pack {}", (Object)$$1.g(), (Object)$$8);
            return x;
        }
    }

    private akr a(atm $$0) {
        return this.G.computeIfAbsent($$0.g(), $$1 -> this.a(this.l.aa(), $$0));
    }

    static class a
    implements AutoCloseable {
        private final WatchService a;
        private final Path b;

        public a(Path $$0) throws IOException {
            this.b = $$0;
            this.a = $$0.getFileSystem().newWatchService();
            try {
                this.b($$0);
                try (DirectoryStream<Path> $$1 = Files.newDirectoryStream($$0);){
                    for (Path $$2 : $$1) {
                        if (!Files.isDirectory($$2, LinkOption.NOFOLLOW_LINKS)) continue;
                        this.b($$2);
                    }
                }
            }
            catch (Exception $$3) {
                this.a.close();
                throw $$3;
            }
        }

        @Nullable
        public static a a(Path $$0) {
            try {
                return new a($$0);
            }
            catch (IOException $$1) {
                a.warn("Failed to initialize pack directory {} monitoring", (Object)$$0, (Object)$$1);
                return null;
            }
        }

        private void b(Path $$0) throws IOException {
            $$0.register(this.a, StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY);
        }

        public boolean a() throws IOException {
            WatchKey $$1;
            boolean $$0 = false;
            while (($$1 = this.a.poll()) != null) {
                List<WatchEvent<?>> $$2 = $$1.pollEvents();
                for (WatchEvent<?> $$3 : $$2) {
                    Path $$4;
                    $$0 = true;
                    if ($$1.watchable() != this.b || $$3.kind() != StandardWatchEventKinds.ENTRY_CREATE || !Files.isDirectory($$4 = this.b.resolve((Path)$$3.context()), LinkOption.NOFOLLOW_LINKS)) continue;
                    this.b($$4);
                }
                $$1.reset();
            }
            return $$0;
        }

        @Override
        public void close() throws IOException {
            this.a.close();
        }
    }
}

