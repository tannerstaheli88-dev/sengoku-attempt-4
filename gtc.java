/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.hash.HashCode
 *  com.google.common.hash.HashFunction
 *  com.google.common.hash.Hashing
 *  com.mojang.logging.LogUtils
 *  com.mojang.util.UndashedUuid
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.common.hash.HashCode;
import com.google.common.hash.HashFunction;
import com.google.common.hash.Hashing;
import com.mojang.logging.LogUtils;
import com.mojang.util.UndashedUuid;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.Proxy;
import java.net.URL;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class gtc
implements AutoCloseable {
    private static final wz a = wz.c("resourcePack.server.name");
    private static final Pattern b = Pattern.compile("^[a-fA-F0-9]{40}$");
    static final Logger c = LogUtils.getLogger();
    private static final atr d = $$0 -> {};
    private static final asr e = new asr(true, atm.b.a, true);
    private static final gte f = new gte(){

        @Override
        public void a(UUID $$0, gte.b $$1) {
            c.debug("Downloaded pack {} changed state to {}", (Object)$$0, (Object)$$1);
        }

        @Override
        public void a(UUID $$0, gte.a $$1) {
            c.debug("Downloaded pack {} finished with state {}", (Object)$$0, (Object)$$1);
        }
    };
    final fgo g;
    private atr h = d;
    @Nullable
    private gtf.a i;
    final gtg j;
    private final asl k;
    private atq l = atq.f;
    gte m = f;
    private int n;

    public gtc(fgo $$0, Path $$1, fua.d $$2) {
        this.g = $$0;
        try {
            this.k = new asl($$1);
        }
        catch (IOException $$3) {
            throw new UncheckedIOException("Failed to open download queue in directory " + String.valueOf($$1), $$3);
        }
        Executor $$4 = $$0::i;
        this.j = new gtg(this.a(this.k, $$4, $$2.a, $$2.d), new gte(){

            @Override
            public void a(UUID $$0, gte.b $$1) {
                gtc.this.m.a($$0, $$1);
            }

            @Override
            public void a(UUID $$0, gte.a $$1) {
                gtc.this.m.a($$0, $$1);
            }
        }, this.j(), this.a($$4), gtg.c.a);
    }

    ayf.a a(final int $$0) {
        return new ayf.a(){
            private final fku.a c = new fku.a();
            private wz d = wz.i();
            @Nullable
            private wz e = null;
            private int f;
            private int g;
            private OptionalLong h = OptionalLong.empty();

            private void b() {
                fku.b(gtc.this.g.aw(), this.c, this.d, this.e);
            }

            private void b(long $$02) {
                this.e = this.h.isPresent() ? wz.a("download.pack.progress.percent", $$02 * 100L / this.h.getAsLong()) : wz.a("download.pack.progress.bytes", new Object[]{fbu.b($$02)});
                this.b();
            }

            @Override
            public void a() {
                ++this.f;
                this.d = wz.a("download.pack.title", this.f, $$0);
                this.b();
                c.debug("Starting pack {}/{} download", (Object)this.f, (Object)$$0);
            }

            @Override
            public void a(OptionalLong $$02) {
                c.debug("File size = {} bytes", (Object)$$02);
                this.h = $$02;
                this.b(0L);
            }

            @Override
            public void a(long $$02) {
                c.debug("Progress for pack {}: {} bytes", (Object)this.f, (Object)$$02);
                this.b($$02);
            }

            @Override
            public void a(boolean $$02) {
                if (!$$02) {
                    c.info("Pack {} failed to download", (Object)this.f);
                    ++this.g;
                } else {
                    c.debug("Download ended for pack {}", (Object)this.f);
                }
                if (this.f == $$0) {
                    if (this.g > 0) {
                        this.d = wz.a("download.pack.failed", this.g, $$0);
                        this.e = null;
                        this.b();
                    } else {
                        fku.a(gtc.this.g.aw(), this.c);
                    }
                }
            }
        };
    }

    private gtd a(final asl $$0, final Executor $$1, final fhb $$2, final Proxy $$3) {
        return new gtd(){
            private static final int f = 0xFA00000;
            private static final HashFunction g = Hashing.sha1();

            private Map<String, String> a() {
                ae $$02 = ab.b();
                return Map.of("X-Minecraft-Username", $$2.c(), "X-Minecraft-UUID", UndashedUuid.toString((UUID)$$2.b()), "X-Minecraft-Version", $$02.c(), "X-Minecraft-Version-ID", $$02.b(), "X-Minecraft-Pack-Format", String.valueOf($$02.a(ass.a)), "User-Agent", "Minecraft Java/" + $$02.c());
            }

            @Override
            public void a(Map<UUID, asl.c> $$02, Consumer<asl.b> $$12) {
                $$0.a(new asl.a(g, 0xFA00000, this.a(), $$3, gtc.this.a($$02.size())), $$02).thenAcceptAsync((Consumer)$$12, $$1);
            }
        };
    }

    private Runnable a(final Executor $$0) {
        return new Runnable(){
            private boolean c;
            private boolean d;

            @Override
            public void run() {
                this.d = true;
                if (!this.c) {
                    this.c = true;
                    $$0.execute(this::a);
                }
            }

            private void a() {
                while (this.d) {
                    this.d = false;
                    gtc.this.j.e();
                }
                this.c = false;
            }
        };
    }

    private gtf j() {
        return this::a;
    }

    @Nullable
    private List<atm> a(List<gtf.b> $$0) {
        ArrayList<atm> $$1 = new ArrayList<atm>($$0.size());
        for (gtf.b $$2 : Lists.reverse($$0)) {
            int $$7;
            asn.a $$6;
            String $$3 = String.format(Locale.ROOT, "server/%08X/%s", this.n++, $$2.a());
            Path $$4 = $$2.b();
            asp $$5 = new asp($$3, a, this.l, Optional.empty());
            atm.a $$8 = atm.a($$5, $$6 = new asn.a($$4), $$7 = ab.b().a(ass.a));
            if ($$8 == null) {
                c.warn("Invalid pack metadata in {}, ignoring all", (Object)$$4);
                return null;
            }
            $$1.add(new atm($$5, $$6, $$8, e));
        }
        return $$1;
    }

    public atr a() {
        return $$0 -> this.h.loadPacks($$0);
    }

    private static atr b(List<atm> $$0) {
        if ($$0.isEmpty()) {
            return d;
        }
        return $$0::forEach;
    }

    private void a(gtf.a $$0) {
        this.i = $$0;
        List<gtf.b> $$1 = $$0.b();
        List<atm> $$2 = this.a($$1);
        if ($$2 == null) {
            $$0.a(false);
            List<gtf.b> $$3 = $$0.b();
            $$2 = this.a($$3);
            if ($$2 == null) {
                c.warn("Double failure in loading server packs");
                $$2 = List.of();
            }
        }
        this.h = gtc.b($$2);
        this.g.l();
    }

    public void b() {
        if (this.i != null) {
            this.i.a(false);
            List<atm> $$0 = this.a(this.i.b());
            if ($$0 == null) {
                c.warn("Double failure in loading server packs");
                $$0 = List.of();
            }
            this.h = gtc.b($$0);
        }
    }

    public void c() {
        if (this.i != null) {
            this.i.a(true);
            this.i = null;
            this.h = d;
        }
    }

    public void d() {
        if (this.i != null) {
            this.i.a();
            this.i = null;
        }
    }

    @Nullable
    private static HashCode a(@Nullable String $$0) {
        if ($$0 != null && b.matcher($$0).matches()) {
            return HashCode.fromString((String)$$0.toLowerCase(Locale.ROOT));
        }
        return null;
    }

    public void a(UUID $$0, URL $$1, @Nullable String $$2) {
        HashCode $$3 = gtc.a($$2);
        this.j.a($$0, $$1, $$3);
    }

    public void a(UUID $$0, Path $$1) {
        this.j.a($$0, $$1);
    }

    public void a(UUID $$0) {
        this.j.a($$0);
    }

    public void e() {
        this.j.a();
    }

    private static gte a(final vt $$0) {
        return new gte(){

            @Override
            public void a(UUID $$02, gte.b $$1) {
                c.debug("Pack {} changed status to {}", (Object)$$02, (Object)$$1);
                aae.a $$2 = switch ($$1) {
                    default -> throw new MatchException(null, null);
                    case gte.b.a -> aae.a.d;
                    case gte.b.b -> aae.a.e;
                };
                $$0.a(new aae($$02, $$2));
            }

            @Override
            public void a(UUID $$02, gte.a $$1) {
                c.debug("Pack {} changed status to {}", (Object)$$02, (Object)$$1);
                aae.a $$2 = switch ($$1) {
                    default -> throw new MatchException(null, null);
                    case gte.a.b -> aae.a.a;
                    case gte.a.d -> aae.a.c;
                    case gte.a.a -> aae.a.b;
                    case gte.a.c -> aae.a.h;
                    case gte.a.e -> aae.a.g;
                };
                $$0.a(new aae($$02, $$2));
            }
        };
    }

    public void a(vt $$0, gtg.c $$1) {
        this.l = atq.f;
        this.m = gtc.a($$0);
        switch ($$1) {
            case b: {
                this.j.b();
                break;
            }
            case c: {
                this.j.c();
                break;
            }
            case a: {
                this.j.d();
            }
        }
    }

    public void f() {
        this.l = atq.e;
        this.m = f;
        this.j.b();
    }

    public void g() {
        this.j.b();
    }

    public void h() {
        this.j.c();
    }

    public CompletableFuture<Void> b(final UUID $$0) {
        final CompletableFuture<Void> $$1 = new CompletableFuture<Void>();
        final gte $$2 = this.m;
        this.m = new gte(){

            @Override
            public void a(UUID $$02, gte.b $$12) {
                $$2.a($$02, $$12);
            }

            @Override
            public void a(UUID $$02, gte.a $$12) {
                if ($$0.equals($$02)) {
                    gtc.this.m = $$2;
                    if ($$12 == gte.a.b) {
                        $$1.complete(null);
                    } else {
                        $$1.completeExceptionally(new IllegalStateException("Failed to apply pack " + String.valueOf($$02) + ", reason: " + String.valueOf((Object)$$12)));
                    }
                }
                $$2.a($$02, $$12);
            }
        };
        return $$1;
    }

    public void i() {
        this.j.a();
        this.m = f;
        this.j.d();
    }

    @Override
    public void close() throws IOException {
        this.k.close();
    }
}

