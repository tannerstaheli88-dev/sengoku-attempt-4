/*
 * Decompiled with CFR 0.152.
 */
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class fzw {
    private static final a a = new a();
    private static final a b = new a();
    private static final a c = new a();
    private CompletableFuture<guk<cuq>> d = CompletableFuture.completedFuture(guk.empty());
    private CompletableFuture<guk<cuq>> e = CompletableFuture.completedFuture(guk.empty());
    private CompletableFuture<guk<fse>> f = CompletableFuture.completedFuture(guk.empty());
    private final Map<a, Runnable> g = new IdentityHashMap<a, Runnable>();

    private void a(a $$0, Runnable $$1) {
        $$1.run();
        this.g.put($$0, $$1);
    }

    public void a() {
        for (Runnable $$0 : this.g.values()) {
            $$0.run();
        }
    }

    private static Stream<String> a(Stream<cuq> $$02, cul.b $$1, cwm $$22) {
        return $$02.flatMap($$2 -> $$2.a($$1, null, $$22).stream()).map($$0 -> n.a($$0.getString()).trim()).filter($$0 -> !$$0.isEmpty());
    }

    public void a(fga $$0, ka.b $$1) {
        this.a(a, () -> {
            List<fse> $$2 = $$0.b();
            jz<cul> $$3 = $$1.d(lu.K);
            cul.b $$4 = cul.b.a($$1);
            cwm.a $$5 = cwm.a.a;
            CompletableFuture<guk<fse>> $$6 = this.f;
            this.f = CompletableFuture.supplyAsync(() -> new guf<fse>($$3 -> fzw.a($$3.e().stream().map($$1 -> $$1.b().a($$1)), $$4, $$5), $$22 -> $$22.e().stream().map($$2 -> $$3.b($$2.b().a($$1).g())), $$2), ad.g());
            $$6.cancel(true);
        });
    }

    public guk<fse> b() {
        return this.f.join();
    }

    public void a(List<cuq> $$0) {
        this.a(c, () -> {
            CompletableFuture<guk<cuq>> $$1 = this.e;
            this.e = CompletableFuture.supplyAsync(() -> new gug<cuq>($$0 -> $$0.i().map(awu::b), $$0), ad.g());
            $$1.cancel(true);
        });
    }

    public guk<cuq> c() {
        return this.e.join();
    }

    public void a(jo.a $$0, List<cuq> $$1) {
        this.a(b, () -> {
            cul.b $$2 = cul.b.a($$0);
            cwm.a $$3 = cwm.a.a.c();
            CompletableFuture<guk<cuq>> $$4 = this.d;
            this.d = CompletableFuture.supplyAsync(() -> new guf<cuq>($$2 -> fzw.a(Stream.of($$2), $$2, $$3), $$0 -> $$0.h().e().map(akq::a).stream(), $$1), ad.g());
            $$4.cancel(true);
        });
    }

    public guk<cuq> d() {
        return this.d.join();
    }

    static class a {
        a() {
        }
    }
}

