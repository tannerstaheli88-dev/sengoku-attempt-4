/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class gqk
extends gpw
implements gpx,
gqn {
    private static final Logger g = LogUtils.getLogger();
    @Deprecated
    public static final akr e = cqw.x;
    @Deprecated
    public static final akr f = akr.b("textures/atlas/particles.png");
    private List<gqf> h = List.of();
    private List<gql.a> i = List.of();
    private Map<akr, gql> j = Map.of();
    @Nullable
    private gql k;
    private final akr l;
    private final int m;
    private int n;
    private int o;
    private int p;

    public gqk(akr $$0) {
        this.l = $$0;
        this.m = RenderSystem.maxSupportedTextureSize();
    }

    @Override
    public void a(aue $$0) {
    }

    public void a(gqg.a $$0) {
        g.info("Created: {}x{}x{} {}-atlas", new Object[]{$$0.b(), $$0.c(), $$0.d(), this.l});
        TextureUtil.prepareImage(this.a(), $$0.d(), $$0.b(), $$0.c());
        this.n = $$0.b();
        this.o = $$0.c();
        this.p = $$0.d();
        this.f();
        this.j = Map.copyOf($$0.f());
        this.k = this.j.get(gqb.b());
        if (this.k == null) {
            throw new IllegalStateException("Atlas '" + String.valueOf(this.l) + "' (" + this.j.size() + " sprites) has no missing texture sprite");
        }
        ArrayList<gqf> $$1 = new ArrayList<gqf>();
        ArrayList<gql.a> $$2 = new ArrayList<gql.a>();
        for (gql $$3 : $$0.f().values()) {
            $$1.add($$3.e());
            try {
                $$3.j();
            }
            catch (Throwable $$4) {
                o $$5 = o.a($$4, "Stitching texture atlas");
                p $$6 = $$5.a("Texture being stitched together");
                $$6.a("Atlas path", this.l);
                $$6.a("Sprite", $$3);
                throw new z($$5);
            }
            gql.a $$7 = $$3.f();
            if ($$7 == null) continue;
            $$2.add($$7);
        }
        this.h = List.copyOf($$1);
        this.i = List.copyOf($$2);
    }

    @Override
    public void a(akr $$0, Path $$1) throws IOException {
        String $$2 = $$0.c();
        TextureUtil.writeAsPNG($$1, $$2, this.a(), this.p, this.n, this.o);
        gqk.a($$1, $$2, this.j);
    }

    private static void a(Path $$0, String $$1, Map<akr, gql> $$2) {
        Path $$3 = $$0.resolve($$1 + ".txt");
        try (BufferedWriter $$4 = Files.newBufferedWriter($$3, new OpenOption[0]);){
            for (Map.Entry $$5 : $$2.entrySet().stream().sorted(Map.Entry.comparingByKey()).toList()) {
                gql $$6 = (gql)$$5.getValue();
                $$4.write(String.format(Locale.ROOT, "%s\tx=%d\ty=%d\tw=%d\th=%d%n", $$5.getKey(), $$6.a(), $$6.b(), $$6.e().a(), $$6.e().b()));
            }
        }
        catch (IOException $$7) {
            g.warn("Failed to write file {}", (Object)$$3, (Object)$$7);
        }
    }

    public void d() {
        this.c();
        for (gql.a $$0 : this.i) {
            $$0.a();
        }
    }

    @Override
    public void e() {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(this::d);
        } else {
            this.d();
        }
    }

    public gql a(akr $$0) {
        gql $$1 = this.j.getOrDefault($$0, this.k);
        if ($$1 == null) {
            throw new IllegalStateException("Tried to lookup sprite, but atlas is not initialized");
        }
        return $$1;
    }

    public void f() {
        this.h.forEach(gqf::close);
        this.i.forEach(gql.a::close);
        this.h = List.of();
        this.i = List.of();
        this.j = Map.of();
        this.k = null;
    }

    public akr g() {
        return this.l;
    }

    public int h() {
        return this.m;
    }

    int i() {
        return this.n;
    }

    int j() {
        return this.o;
    }

    public void b(gqg.a $$0) {
        this.a(false, $$0.d() > 0);
    }
}

