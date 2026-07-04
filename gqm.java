/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import org.slf4j.Logger;

public class gqm
implements aty,
gqn,
AutoCloseable {
    private static final Logger b = LogUtils.getLogger();
    public static final akr a = akr.b("");
    private final Map<akr, gpw> c = Maps.newHashMap();
    private final Set<gqn> d = Sets.newHashSet();
    private final Map<String, Integer> e = Maps.newHashMap();
    private final aue f;

    public gqm(aue $$0) {
        this.f = $$0;
    }

    public void a(akr $$0) {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> this.d($$0));
        } else {
            this.d($$0);
        }
    }

    private void d(akr $$0) {
        gpw $$1 = this.c.get($$0);
        if ($$1 == null) {
            $$1 = new gqe($$0);
            this.a($$0, $$1);
        }
        $$1.c();
    }

    public void a(akr $$0, gpw $$1) {
        gpw $$2 = this.c.put($$0, $$1 = this.d($$0, $$1));
        if ($$2 != $$1) {
            if ($$2 != null && $$2 != gqb.c()) {
                this.c($$0, $$2);
            }
            if ($$1 instanceof gqn) {
                this.d.add((gqn)((Object)$$1));
            }
        }
    }

    private void c(akr $$0, gpw $$1) {
        if ($$1 != gqb.c()) {
            this.d.remove($$1);
            try {
                $$1.close();
            }
            catch (Exception $$2) {
                b.warn("Failed to close texture {}", (Object)$$0, (Object)$$2);
            }
        }
        $$1.b();
    }

    private gpw d(akr $$0, gpw $$1) {
        try {
            $$1.a(this.f);
            return $$1;
        }
        catch (IOException $$2) {
            if ($$0 != a) {
                b.warn("Failed to load texture: {}", (Object)$$0, (Object)$$2);
            }
            return gqb.c();
        }
        catch (Throwable $$3) {
            o $$4 = o.a($$3, "Registering texture");
            p $$5 = $$4.a("Resource location being registered");
            $$5.a("Resource location", $$0);
            $$5.a("Texture object class", () -> $$1.getClass().getName());
            throw new z($$4);
        }
    }

    public gpw b(akr $$0) {
        gpw $$1 = this.c.get($$0);
        if ($$1 == null) {
            $$1 = new gqe($$0);
            this.a($$0, $$1);
        }
        return $$1;
    }

    public gpw b(akr $$0, gpw $$1) {
        return this.c.getOrDefault($$0, $$1);
    }

    public akr a(String $$0, gpy $$1) {
        Integer $$2 = this.e.get($$0);
        if ($$2 == null) {
            $$2 = 1;
        } else {
            Integer n2 = $$2;
            $$2 = $$2 + 1;
        }
        this.e.put($$0, $$2);
        akr $$3 = akr.b(String.format(Locale.ROOT, "dynamic/%s_%d", $$0, $$2));
        this.a($$3, (gpw)$$1);
        return $$3;
    }

    public CompletableFuture<Void> a(akr $$0, Executor $$1) {
        if (!this.c.containsKey($$0)) {
            gqd $$2 = new gqd(this.f, $$0, $$1);
            this.c.put($$0, $$2);
            return $$2.d().thenRunAsync(() -> this.a($$0, (gpw)$$2), gqm::a);
        }
        return CompletableFuture.completedFuture(null);
    }

    private static void a(Runnable $$0) {
        fgo.Q().execute(() -> RenderSystem.recordRenderCall($$0::run));
    }

    @Override
    public void e() {
        for (gqn $$0 : this.d) {
            $$0.e();
        }
    }

    public void c(akr $$0) {
        gpw $$1 = this.c.remove($$0);
        if ($$1 != null) {
            this.c($$0, $$1);
        }
    }

    @Override
    public void close() {
        this.c.forEach(this::c);
        this.c.clear();
        this.d.clear();
        this.e.clear();
    }

    @Override
    public CompletableFuture<Void> a(aty.a $$02, aue $$1, bnf $$2, bnf $$32, Executor $$4, Executor $$5) {
        CompletableFuture<Void> $$6 = new CompletableFuture<Void>();
        ((CompletableFuture)fof.a(this, $$4).thenCompose($$02::a)).thenAcceptAsync($$3 -> {
            gqb.c();
            fds.a(this.f);
            Iterator<Map.Entry<akr, gpw>> $$4 = this.c.entrySet().iterator();
            while ($$4.hasNext()) {
                Map.Entry<akr, gpw> $$5 = $$4.next();
                akr $$6 = $$5.getKey();
                gpw $$7 = $$5.getValue();
                if ($$7 == gqb.c() && !$$6.equals(gqb.b())) {
                    $$4.remove();
                    continue;
                }
                $$7.a(this, $$1, $$6, $$5);
            }
            fgo.Q().i(() -> $$6.complete(null));
        }, $$0 -> RenderSystem.recordRenderCall($$0::run));
        return $$6;
    }

    public void a(Path $$0) {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> this.b($$0));
        } else {
            this.b($$0);
        }
    }

    private void b(Path $$0) {
        try {
            Files.createDirectories($$0, new FileAttribute[0]);
        }
        catch (IOException $$12) {
            b.error("Failed to create directory {}", (Object)$$0, (Object)$$12);
            return;
        }
        this.c.forEach(($$1, $$2) -> {
            if ($$2 instanceof gpx) {
                gpx $$3 = (gpx)((Object)$$2);
                try {
                    $$3.a((akr)$$1, $$0);
                }
                catch (IOException $$4) {
                    b.error("Failed to dump texture {}", $$1, (Object)$$4);
                }
            }
        });
    }
}

