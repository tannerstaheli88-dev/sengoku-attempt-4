/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonSyntaxException
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fStack
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonSyntaxException;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.slf4j.Logger;

public class ges
implements AutoCloseable {
    private static final akr f = akr.b("textures/misc/nausea.png");
    private static final akr g = akr.b("shaders/post/blur.json");
    public static final int a = 10;
    static final Logger h = LogUtils.getLogger();
    private static final boolean i = false;
    public static final float b = 0.05f;
    private static final float j = 1000.0f;
    final fgo k;
    private final aue l;
    private final ayw m = ayw.a();
    private float n;
    public final gev c;
    private final fic o;
    private final gff p;
    private int q;
    private float r;
    private float s;
    private float t;
    private float u;
    private boolean v = true;
    private boolean w = true;
    private long x;
    private boolean y;
    private long z = ad.c();
    private final gey A;
    private final gqc B = new gqc();
    private boolean C;
    private float D = 1.0f;
    private float E;
    private float F;
    public static final int d = 40;
    @Nullable
    private cuq G;
    private int H;
    private float I;
    private float J;
    @Nullable
    gfc K;
    @Nullable
    private gfc L;
    private boolean M;
    private final ffy N = new ffy();
    @Nullable
    public gfn e;
    private final Map<String, gfn> O = Maps.newHashMap();
    @Nullable
    private static gfn P;
    @Nullable
    private static gfn Q;
    @Nullable
    private static gfn R;
    @Nullable
    private static gfn S;
    @Nullable
    private static gfn T;
    @Nullable
    private static gfn U;
    @Nullable
    private static gfn V;
    @Nullable
    private static gfn W;
    @Nullable
    private static gfn X;
    @Nullable
    private static gfn Y;
    @Nullable
    private static gfn Z;
    @Nullable
    private static gfn aa;
    @Nullable
    private static gfn ab;
    @Nullable
    private static gfn ac;
    @Nullable
    private static gfn ad;
    @Nullable
    private static gfn ae;
    @Nullable
    private static gfn af;
    @Nullable
    private static gfn ag;
    @Nullable
    private static gfn ah;
    @Nullable
    private static gfn ai;
    @Nullable
    private static gfn aj;
    @Nullable
    private static gfn ak;
    @Nullable
    private static gfn al;
    @Nullable
    private static gfn am;
    @Nullable
    private static gfn an;
    @Nullable
    private static gfn ao;
    @Nullable
    private static gfn ap;
    @Nullable
    private static gfn aq;
    @Nullable
    private static gfn ar;
    @Nullable
    private static gfn as;
    @Nullable
    private static gfn at;
    @Nullable
    private static gfn au;
    @Nullable
    private static gfn av;
    @Nullable
    private static gfn aw;
    @Nullable
    private static gfn ax;
    @Nullable
    private static gfn ay;
    @Nullable
    private static gfn az;
    @Nullable
    private static gfn aA;
    @Nullable
    private static gfn aB;
    @Nullable
    private static gfn aC;
    @Nullable
    private static gfn aD;
    @Nullable
    private static gfn aE;
    @Nullable
    private static gfn aF;
    @Nullable
    private static gfn aG;
    @Nullable
    private static gfn aH;
    @Nullable
    private static gfn aI;
    @Nullable
    private static gfn aJ;
    @Nullable
    private static gfn aK;
    @Nullable
    private static gfn aL;
    @Nullable
    private static gfn aM;
    @Nullable
    private static gfn aN;
    @Nullable
    private static gfn aO;
    @Nullable
    private static gfn aP;
    @Nullable
    private static gfn aQ;
    @Nullable
    private static gfn aR;
    @Nullable
    private static gfn aS;
    @Nullable
    private static gfn aT;

    public ges(fgo $$0, gev $$1, aue $$2, gff $$3) {
        this.k = $$0;
        this.l = $$2;
        this.c = $$1;
        this.o = new fic($$0.aa(), $$0.aF());
        this.A = new gey(this, $$0);
        this.p = $$3;
        this.K = null;
    }

    @Override
    public void close() {
        this.A.close();
        this.o.close();
        this.B.close();
        this.b();
        this.at();
        if (this.L != null) {
            this.L.close();
        }
        if (this.e != null) {
            this.e.close();
        }
    }

    public void a(boolean $$0) {
        this.v = $$0;
    }

    public void b(boolean $$0) {
        this.w = $$0;
    }

    public void c(boolean $$0) {
        this.C = $$0;
    }

    public boolean a() {
        return this.C;
    }

    public void b() {
        if (this.K != null) {
            this.K.close();
        }
        this.K = null;
    }

    public void c() {
        this.M = !this.M;
    }

    public void a(@Nullable bsr $$0) {
        if (this.K != null) {
            this.K.close();
        }
        this.K = null;
        if ($$0 instanceof cjp) {
            this.a(akr.b("shaders/post/creeper.json"));
        } else if ($$0 instanceof cko) {
            this.a(akr.b("shaders/post/spider.json"));
        } else if ($$0 instanceof cjt) {
            this.a(akr.b("shaders/post/invert.json"));
        }
    }

    private void a(akr $$0) {
        if (this.K != null) {
            this.K.close();
        }
        try {
            this.K = new gfc(this.k.aa(), this.l, this.k.h(), $$0);
            this.K.a(this.k.aM().l(), this.k.aM().m());
            this.M = true;
        }
        catch (IOException $$1) {
            h.warn("Failed to load shader: {}", (Object)$$0, (Object)$$1);
            this.M = false;
        }
        catch (JsonSyntaxException $$2) {
            h.warn("Failed to parse shader: {}", (Object)$$0, (Object)$$2);
            this.M = false;
        }
    }

    private void b(auh $$0) {
        if (this.L != null) {
            this.L.close();
        }
        try {
            this.L = new gfc(this.k.aa(), $$0, this.k.h(), g);
            this.L.a(this.k.aM().l(), this.k.aM().m());
        }
        catch (IOException $$1) {
            h.warn("Failed to load shader: {}", (Object)g, (Object)$$1);
        }
        catch (JsonSyntaxException $$2) {
            h.warn("Failed to parse shader: {}", (Object)g, (Object)$$2);
        }
    }

    public void a(float $$0) {
        float $$1 = this.k.m.q();
        if (this.L != null && $$1 >= 1.0f) {
            this.L.a("Radius", $$1);
            this.L.a($$0);
        }
    }

    public aty d() {
        return new auj<a>(){

            protected a a(aue $$02, bnf $$12) {
                Map<akr, auc> $$22 = $$02.b("shaders", (akr $$0) -> {
                    String $$1 = $$0.a();
                    return $$1.endsWith(".json") || $$1.endsWith(faw.a.b.b()) || $$1.endsWith(faw.a.a.b()) || $$1.endsWith(".glsl");
                });
                HashMap<akr, auc> $$3 = new HashMap<akr, auc>();
                $$22.forEach(($$1, $$2) -> {
                    try (InputStream $$3 = $$2.d();){
                        byte[] $$4 = $$3.readAllBytes();
                        $$3.put((akr)$$1, new auc($$2.a(), () -> new ByteArrayInputStream($$4)));
                    }
                    catch (Exception $$5) {
                        h.warn("Failed to read resource {}", $$1, (Object)$$5);
                    }
                });
                return new a($$02, $$3);
            }

            @Override
            protected void a(a $$0, aue $$1, bnf $$2) {
                ges.this.c($$0);
                if (ges.this.K != null) {
                    ges.this.K.close();
                }
                ges.this.K = null;
                ges.this.a(ges.this.k.an());
            }

            @Override
            public String c() {
                return "Shader Loader";
            }

            @Override
            protected /* synthetic */ Object b(aue aue2, bnf bnf2) {
                return this.a(aue2, bnf2);
            }
        };
    }

    public void a(auh $$0) {
        if (this.e != null) {
            throw new RuntimeException("Blit shader already preloaded");
        }
        try {
            this.e = new gfn($$0, "blit_screen", fbg.a);
        }
        catch (IOException $$1) {
            throw new RuntimeException("could not preload blit shader", $$1);
        }
        aQ = this.a($$0, "rendertype_gui", fbg.f);
        aR = this.a($$0, "rendertype_gui_overlay", fbg.f);
        P = this.a($$0, "position", fbg.e);
        Q = this.a($$0, "position_color", fbg.f);
        R = this.a($$0, "position_tex", fbg.i);
        S = this.a($$0, "position_tex_color", fbg.j);
        aD = this.a($$0, "rendertype_text", fbg.k);
    }

    private gfn a(auh $$0, String $$1, fbn $$2) {
        try {
            gfn $$3 = new gfn($$0, $$1, $$2);
            this.O.put($$1, $$3);
            return $$3;
        }
        catch (Exception $$4) {
            throw new IllegalStateException("could not preload shader " + $$1, $$4);
        }
    }

    void c(auh $$02) {
        RenderSystem.assertOnRenderThread();
        ArrayList $$1 = Lists.newArrayList();
        $$1.addAll(faw.a.b.c().values());
        $$1.addAll(faw.a.a.c().values());
        $$1.forEach(faw::a);
        ArrayList $$2 = Lists.newArrayListWithCapacity((int)this.O.size());
        try {
            $$2.add(Pair.of((Object)new gfn($$02, "particle", fbg.d), $$0 -> {
                T = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "position", fbg.e), $$0 -> {
                P = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "position_color", fbg.f), $$0 -> {
                Q = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "position_color_lightmap", fbg.h), $$0 -> {
                U = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "position_color_tex_lightmap", fbg.k), $$0 -> {
                V = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "position_tex", fbg.i), $$0 -> {
                R = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "position_tex_color", fbg.j), $$0 -> {
                S = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_solid", fbg.b), $$0 -> {
                W = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_cutout_mipped", fbg.b), $$0 -> {
                X = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_cutout", fbg.b), $$0 -> {
                Y = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_translucent", fbg.b), $$0 -> {
                Z = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_translucent_moving_block", fbg.b), $$0 -> {
                aa = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_armor_cutout_no_cull", fbg.c), $$0 -> {
                ab = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_solid", fbg.c), $$0 -> {
                ac = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_cutout", fbg.c), $$0 -> {
                ad = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_cutout_no_cull", fbg.c), $$0 -> {
                ae = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_cutout_no_cull_z_offset", fbg.c), $$0 -> {
                af = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_item_entity_translucent_cull", fbg.c), $$0 -> {
                ag = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_translucent_cull", fbg.c), $$0 -> {
                ah = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_translucent", fbg.c), $$0 -> {
                ai = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_translucent_emissive", fbg.c), $$0 -> {
                aj = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_smooth_cutout", fbg.c), $$0 -> {
                ak = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_beacon_beam", fbg.b), $$0 -> {
                al = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_decal", fbg.c), $$0 -> {
                am = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_no_outline", fbg.c), $$0 -> {
                an = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_shadow", fbg.c), $$0 -> {
                ao = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_alpha", fbg.c), $$0 -> {
                ap = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_eyes", fbg.c), $$0 -> {
                aq = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_energy_swirl", fbg.c), $$0 -> {
                ar = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_leash", fbg.h), $$0 -> {
                at = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_water_mask", fbg.e), $$0 -> {
                au = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_outline", fbg.j), $$0 -> {
                av = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_armor_entity_glint", fbg.i), $$0 -> {
                ax = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_glint_translucent", fbg.i), $$0 -> {
                ay = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_glint", fbg.i), $$0 -> {
                az = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_glint", fbg.i), $$0 -> {
                aB = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_entity_glint_direct", fbg.i), $$0 -> {
                aC = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_text", fbg.k), $$0 -> {
                aD = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_text_background", fbg.h), $$0 -> {
                aE = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_text_intensity", fbg.k), $$0 -> {
                aF = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_text_see_through", fbg.k), $$0 -> {
                aG = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_text_background_see_through", fbg.h), $$0 -> {
                aH = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_text_intensity_see_through", fbg.k), $$0 -> {
                aI = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_lightning", fbg.f), $$0 -> {
                aJ = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_tripwire", fbg.b), $$0 -> {
                aK = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_end_portal", fbg.e), $$0 -> {
                aL = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_end_gateway", fbg.e), $$0 -> {
                aM = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_clouds", fbg.m), $$0 -> {
                aN = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_lines", fbg.g), $$0 -> {
                aO = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_crumbling", fbg.b), $$0 -> {
                aP = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_gui", fbg.f), $$0 -> {
                aQ = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_gui_overlay", fbg.f), $$0 -> {
                aR = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_gui_text_highlight", fbg.f), $$0 -> {
                aS = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_gui_ghost_recipe_overlay", fbg.f), $$0 -> {
                aT = $$0;
            }));
            $$2.add(Pair.of((Object)new gfn($$02, "rendertype_breeze_wind", fbg.c), $$0 -> {
                as = $$0;
            }));
            this.b($$02);
        }
        catch (IOException $$3) {
            $$2.forEach($$0 -> ((gfn)$$0.getFirst()).close());
            throw new RuntimeException("could not reload shaders", $$3);
        }
        this.at();
        $$2.forEach($$0 -> {
            gfn $$1 = (gfn)$$0.getFirst();
            this.O.put($$1.i(), $$1);
            ((Consumer)$$0.getSecond()).accept($$1);
        });
    }

    private void at() {
        RenderSystem.assertOnRenderThread();
        this.O.values().forEach(gfn::close);
        this.O.clear();
    }

    @Nullable
    public gfn a(@Nullable String $$0) {
        if ($$0 == null) {
            return null;
        }
        return this.O.get($$0);
    }

    public void e() {
        this.au();
        this.A.a();
        if (this.k.an() == null) {
            this.k.a(this.k.s);
        }
        this.N.a();
        this.c.a();
        ++this.q;
        if (!this.k.r.s().i()) {
            return;
        }
        this.k.f.a(this.N);
        this.u = this.t;
        if (this.k.l.j().c()) {
            this.t += 0.05f;
            if (this.t > 1.0f) {
                this.t = 1.0f;
            }
        } else if (this.t > 0.0f) {
            this.t -= 0.0125f;
        }
        if (this.H > 0) {
            --this.H;
            if (this.H == 0) {
                this.G = null;
            }
        }
    }

    @Nullable
    public gfc f() {
        return this.K;
    }

    public void a(int $$0, int $$1) {
        if (this.K != null) {
            this.K.a($$0, $$1);
        }
        if (this.L != null) {
            this.L.a($$0, $$1);
        }
        this.k.f.a($$0, $$1);
    }

    public void b(float $$0) {
        bsr bsr2;
        exa $$4;
        bsr $$1 = this.k.an();
        if ($$1 == null) {
            return;
        }
        if (this.k.r == null || this.k.s == null) {
            return;
        }
        this.k.aH().a("pick");
        double $$2 = this.k.s.gy();
        double $$3 = this.k.s.gz();
        this.k.v = $$4 = this.a($$1, $$2, $$3, $$0);
        if ($$4 instanceof ewz) {
            ewz $$5 = (ewz)$$4;
            bsr2 = $$5.a();
        } else {
            bsr2 = null;
        }
        this.k.u = bsr2;
        this.k.aH().c();
    }

    private exa a(bsr $$02, double $$1, double $$2, float $$3) {
        double $$4 = Math.max($$1, $$2);
        double $$5 = ayo.k($$4);
        exc $$6 = $$02.k($$3);
        exa $$7 = $$02.a($$4, $$3, false);
        double $$8 = $$7.e().g($$6);
        if ($$7.c() != exa.a.a) {
            $$5 = $$8;
            $$4 = Math.sqrt($$5);
        }
        exc $$9 = $$02.g($$3);
        exc $$10 = $$6.b($$9.c * $$4, $$9.d * $$4, $$9.e * $$4);
        float $$11 = 1.0f;
        ewx $$12 = $$02.cK().b($$9.a($$4)).c(1.0, 1.0, 1.0);
        ewz $$13 = cnr.a($$02, $$6, $$10, $$12, $$0 -> !$$0.R_() && $$0.bA(), $$5);
        if ($$13 != null && $$13.e().g($$6) < $$8) {
            return ges.a($$13, $$6, $$2);
        }
        return ges.a($$7, $$6, $$1);
    }

    private static exa a(exa $$0, exc $$1, double $$2) {
        exc $$3 = $$0.e();
        if (!$$3.a((jw)$$1, $$2)) {
            exc $$4 = $$0.e();
            ji $$5 = ji.a($$4.c - $$1.c, $$4.d - $$1.d, $$4.e - $$1.e);
            return ewy.a($$4, $$5, jd.a($$4));
        }
        return $$0;
    }

    private void au() {
        float $$0 = 1.0f;
        bsr bsr2 = this.k.an();
        if (bsr2 instanceof gdy) {
            gdy $$1 = (gdy)bsr2;
            $$0 = $$1.c();
        }
        this.s = this.r;
        this.r += ($$0 - this.r) * 0.5f;
        if (this.r > 1.5f) {
            this.r = 1.5f;
        }
        if (this.r < 0.1f) {
            this.r = 0.1f;
        }
    }

    private double a(ffy $$0, float $$1, boolean $$2) {
        epg $$5;
        if (this.C) {
            return 90.0;
        }
        double $$3 = 70.0;
        if ($$2) {
            $$3 = this.k.m.ah().c().intValue();
            $$3 *= (double)ayo.i($$1, this.s, this.r);
        }
        if ($$0.g() instanceof btn && ((btn)$$0.g()).ex()) {
            float $$4 = Math.min((float)((btn)$$0.g()).aQ + $$1, 20.0f);
            $$3 /= (double)((1.0f - 500.0f / ($$4 + 500.0f)) * 2.0f + 1.0f);
        }
        if (($$5 = $$0.k()) == epg.a || $$5 == epg.b) {
            $$3 *= ayo.d(this.k.m.ak().c(), 1.0, 0.8571428656578064);
        }
        return $$3;
    }

    private void a(fbi $$0, float $$1) {
        bsr bsr2 = this.k.an();
        if (bsr2 instanceof btn) {
            btn $$2 = (btn)bsr2;
            float $$3 = (float)$$2.aO - $$1;
            if ($$2.ex()) {
                float $$4 = Math.min((float)$$2.aQ + $$1, 20.0f);
                $$0.a(a.f.rotationDegrees(40.0f - 8000.0f / ($$4 + 200.0f)));
            }
            if ($$3 < 0.0f) {
                return;
            }
            $$3 /= (float)$$2.aP;
            $$3 = ayo.a($$3 * $$3 * $$3 * $$3 * (float)Math.PI);
            float $$5 = $$2.eE();
            $$0.a(a.d.rotationDegrees(-$$5));
            float $$6 = (float)((double)(-$$3) * 14.0 * this.k.m.ao().c());
            $$0.a(a.f.rotationDegrees($$6));
            $$0.a(a.d.rotationDegrees($$5));
        }
    }

    private void b(fbi $$0, float $$1) {
        if (!(this.k.an() instanceof cmx)) {
            return;
        }
        cmx $$2 = (cmx)this.k.an();
        float $$3 = $$2.Z - $$2.Y;
        float $$4 = -($$2.Z + $$3 * $$1);
        float $$5 = ayo.i($$1, $$2.cg, $$2.ch);
        $$0.a(ayo.a($$4 * (float)Math.PI) * $$5 * 0.5f, -Math.abs(ayo.b($$4 * (float)Math.PI) * $$5), 0.0f);
        $$0.a(a.f.rotationDegrees(ayo.a($$4 * (float)Math.PI) * $$5 * 3.0f));
        $$0.a(a.b.rotationDegrees(Math.abs(ayo.b($$4 * (float)Math.PI - 0.2f) * $$5) * 5.0f));
    }

    public void a(float $$0, float $$1, float $$2) {
        this.D = $$0;
        this.E = $$1;
        this.F = $$2;
        this.b(false);
        this.a(false);
        this.a(fgf.a);
        this.D = 1.0f;
    }

    private void a(ffy $$0, float $$1, Matrix4f $$2) {
        boolean $$5;
        if (this.C) {
            return;
        }
        this.a(this.a(this.a($$0, $$1, false)));
        fbi $$3 = new fbi();
        $$3.a();
        $$3.a($$2.invert(new Matrix4f()));
        Matrix4fStack $$4 = RenderSystem.getModelViewStack();
        $$4.pushMatrix().mul((Matrix4fc)$$2);
        RenderSystem.applyModelViewMatrix();
        this.a($$3, $$1);
        if (this.k.m.ab().c().booleanValue()) {
            this.b($$3, $$1);
        }
        boolean bl2 = $$5 = this.k.an() instanceof btn && ((btn)this.k.an()).fH();
        if (this.k.m.aB().a() && !$$5 && !this.k.m.Y && this.k.q.j() != dct.d) {
            this.A.c();
            this.c.a($$1, $$3, this.p.c(), this.k.s, this.k.ap().a(this.k.s, $$1));
            this.A.b();
        }
        $$4.popMatrix();
        RenderSystem.applyModelViewMatrix();
        $$3.b();
        if (this.k.m.aB().a() && !$$5) {
            gfj.a(this.k, $$3);
        }
    }

    public void a(Matrix4f $$0) {
        RenderSystem.setProjectionMatrix($$0, fbq.a);
    }

    public Matrix4f a(double $$0) {
        Matrix4f $$1 = new Matrix4f();
        if (this.D != 1.0f) {
            $$1.translate(this.E, -this.F, 0.0f);
            $$1.scale(this.D, this.D, 1.0f);
        }
        return $$1.perspective((float)($$0 * 0.01745329238474369), (float)this.k.aM().l() / (float)this.k.aM().m(), 0.05f, this.g());
    }

    public float g() {
        return this.n * 4.0f;
    }

    public static float a(btn $$0, float $$1) {
        brz $$2 = $$0.c(bsb.p);
        if (!$$2.a(200)) {
            return 1.0f;
        }
        return 0.7f + ayo.a(((float)$$2.d() - $$1) * (float)Math.PI * 0.2f) * 0.3f;
    }

    public void a(fgf $$0, boolean $$1) {
        if (this.k.aA() || !this.k.m.n || this.k.m.Z().c().booleanValue() && this.k.n.d()) {
            this.z = ad.c();
        } else if (ad.c() - this.z > 500L) {
            this.k.b(false);
        }
        if (this.k.x) {
            return;
        }
        boolean $$2 = this.k.c();
        int $$3 = (int)(this.k.n.e() * (double)this.k.aM().p() / (double)this.k.aM().n());
        int $$4 = (int)(this.k.n.f() * (double)this.k.aM().q() / (double)this.k.aM().o());
        RenderSystem.viewport(0, 0, this.k.aM().l(), this.k.aM().m());
        if ($$2 && $$1 && this.k.r != null) {
            this.k.aH().a("level");
            this.a($$0);
            this.av();
            this.k.f.b();
            if (this.K != null && this.M) {
                RenderSystem.disableBlend();
                RenderSystem.disableDepthTest();
                RenderSystem.resetTextureMatrix();
                this.K.a($$0.a());
            }
            this.k.h().a(true);
        }
        fam $$5 = this.k.aM();
        RenderSystem.clear(256, fgo.a);
        Matrix4f $$6 = new Matrix4f().setOrtho(0.0f, (float)((double)$$5.l() / $$5.t()), (float)((double)$$5.m() / $$5.t()), 0.0f, 1000.0f, 21000.0f);
        RenderSystem.setProjectionMatrix($$6, fbq.b);
        Matrix4fStack $$7 = RenderSystem.getModelViewStack();
        $$7.pushMatrix();
        $$7.translation(0.0f, 0.0f, -11000.0f);
        RenderSystem.applyModelViewMatrix();
        faf.d();
        fhz $$8 = new fhz(this.k, this.p.c());
        if ($$2 && $$1 && this.k.r != null) {
            this.k.aH().b("gui");
            if (this.k.s != null) {
                float $$9 = ayo.i($$0.a(false), this.k.s.cI, this.k.s.cH);
                float $$10 = this.k.m.aj().c().floatValue();
                if ($$9 > 0.0f && this.k.s.b(bsb.i) && $$10 < 1.0f) {
                    this.b($$8, $$9 * (1.0f - $$10));
                }
            }
            if (!this.k.m.Y) {
                this.a($$8, $$0.a(false));
            }
            this.k.l.a($$8, $$0);
            RenderSystem.clear(256, fgo.a);
            this.k.aH().c();
        }
        if (this.k.aK() != null) {
            try {
                this.k.aK().a($$8, $$3, $$4, $$0.b());
            }
            catch (Throwable $$11) {
                o $$12 = o.a($$11, "Rendering overlay");
                p $$13 = $$12.a("Overlay render details");
                $$13.a("Overlay name", () -> this.k.aK().getClass().getCanonicalName());
                throw new z($$12);
            }
        }
        if ($$2 && this.k.y != null) {
            try {
                this.k.y.c($$8, $$3, $$4, $$0.b());
            }
            catch (Throwable $$14) {
                o $$15 = o.a($$14, "Rendering screen");
                p $$16 = $$15.a("Screen render details");
                $$16.a("Screen name", () -> this.k.y.getClass().getCanonicalName());
                $$16.a("Mouse location", () -> String.format(Locale.ROOT, "Scaled: (%d, %d). Absolute: (%f, %f)", $$3, $$4, this.k.n.e(), this.k.n.f()));
                $$16.a("Screen size", () -> String.format(Locale.ROOT, "Scaled: (%d, %d). Absolute: (%d, %d). Scale factor of %f", this.k.aM().p(), this.k.aM().q(), this.k.aM().l(), this.k.aM().m(), this.k.aM().t()));
                throw new z($$15);
            }
            try {
                if (this.k.y != null) {
                    this.k.y.y();
                }
            }
            catch (Throwable $$17) {
                o $$18 = o.a($$17, "Narrating screen");
                p $$19 = $$18.a("Screen details");
                $$19.a("Screen name", () -> this.k.y.getClass().getCanonicalName());
                throw new z($$18);
            }
        }
        if ($$2 && $$1 && this.k.r != null) {
            this.k.l.b($$8, $$0);
        }
        if ($$2) {
            this.k.aH().a("toasts");
            this.k.aw().a($$8);
            this.k.aH().c();
        }
        $$8.e();
        $$7.popMatrix();
        RenderSystem.applyModelViewMatrix();
    }

    private void av() {
        if (this.y || !this.k.T()) {
            return;
        }
        long $$02 = ad.c();
        if ($$02 - this.x < 1000L) {
            return;
        }
        this.x = $$02;
        guo $$1 = this.k.V();
        if ($$1 == null || $$1.ag()) {
            return;
        }
        $$1.C().ifPresent($$0 -> {
            if (Files.isRegularFile($$0, new LinkOption[0])) {
                this.y = true;
            } else {
                this.a((Path)$$0);
            }
        });
    }

    private void a(Path $$0) {
        if (this.k.f.k() > 10 && this.k.f.q()) {
            faj $$1 = fgy.a(this.k.h());
            ad.h().execute(() -> {
                int $$2 = $$1.a();
                int $$3 = $$1.b();
                int $$4 = 0;
                int $$5 = 0;
                if ($$2 > $$3) {
                    $$4 = ($$2 - $$3) / 2;
                    $$2 = $$3;
                } else {
                    $$5 = ($$3 - $$2) / 2;
                    $$3 = $$2;
                }
                try (faj $$6 = new faj(64, 64, false);){
                    $$1.a($$4, $$5, $$2, $$3, $$6);
                    $$6.a($$0);
                }
                catch (IOException $$7) {
                    h.warn("Couldn't save auto screenshot", (Throwable)$$7);
                }
                finally {
                    $$1.close();
                }
            });
        }
    }

    private boolean aw() {
        boolean $$1;
        if (!this.w) {
            return false;
        }
        bsr $$0 = this.k.an();
        boolean bl2 = $$1 = $$0 instanceof cmx && !this.k.m.Y;
        if ($$1 && !((cmx)$$0).fZ().e) {
            cuq $$2 = ((btn)$$0).eT();
            exa $$3 = this.k.v;
            if ($$3 != null && $$3.c() == exa.a.b) {
                jd $$4 = ((ewy)$$3).a();
                dtc $$5 = this.k.r.a_($$4);
                if (this.k.q.j() == dct.d) {
                    $$1 = $$5.b(this.k.r, $$4) != null;
                } else {
                    dtg $$6 = new dtg(this.k.r, $$4, false);
                    jz<dfy> $$7 = this.k.r.H_().d(lu.f);
                    $$1 = !$$2.e() && ($$2.b($$6) || $$2.a($$6));
                }
            }
        }
        return $$1;
    }

    public void a(fgf $$0) {
        float $$1 = $$0.a(true);
        this.A.a($$1);
        if (this.k.an() == null) {
            this.k.a(this.k.s);
        }
        this.b($$1);
        this.k.aH().a("center");
        boolean $$2 = this.aw();
        this.k.aH().b("camera");
        ffy $$3 = this.N;
        bsr $$4 = this.k.an() == null ? this.k.s : this.k.an();
        float $$5 = this.k.r.s().a($$4) ? 1.0f : $$1;
        $$3.a(this.k.r, $$4, !this.k.m.aB().a(), this.k.m.aB().b(), $$5);
        this.n = this.k.m.aE() * 16;
        double $$6 = this.a($$3, $$1, true);
        Matrix4f $$7 = this.a($$6);
        fbi $$8 = new fbi();
        this.a($$8, $$3.p());
        if (this.k.m.ab().c().booleanValue()) {
            this.b($$8, $$3.p());
        }
        $$7.mul((Matrix4fc)$$8.c().a());
        float $$9 = this.k.m.aj().c().floatValue();
        float $$10 = ayo.i($$1, this.k.s.cI, this.k.s.cH) * ($$9 * $$9);
        if ($$10 > 0.0f) {
            int $$11 = this.k.s.b(bsb.i) ? 7 : 20;
            float $$12 = 5.0f / ($$10 * $$10 + 5.0f) - $$10 * 0.04f;
            $$12 *= $$12;
            Vector3f $$13 = new Vector3f(0.0f, ayo.g / 2.0f, ayo.g / 2.0f);
            float $$14 = ((float)this.q + $$1) * (float)$$11 * ((float)Math.PI / 180);
            $$7.rotate($$14, (Vector3fc)$$13);
            $$7.scale(1.0f / $$12, 1.0f, 1.0f);
            $$7.rotate(-$$14, (Vector3fc)$$13);
        }
        this.a($$7);
        Quaternionf $$15 = $$3.f().conjugate(new Quaternionf());
        Matrix4f $$16 = new Matrix4f().rotation((Quaternionfc)$$15);
        this.k.f.a($$3.b(), $$16, this.a(Math.max($$6, (double)this.k.m.ah().c().intValue())));
        this.k.f.a($$0, $$2, $$3, this, this.A, $$16, $$7);
        this.k.aH().b("hand");
        if (this.v) {
            RenderSystem.clear(256, fgo.a);
            this.a($$3, $$1, $$16);
        }
        this.k.aH().c();
    }

    public void h() {
        this.G = null;
        this.o.a();
        this.N.o();
        this.y = false;
    }

    public fic i() {
        return this.o;
    }

    public void a(cuq $$0) {
        this.G = $$0;
        this.H = 40;
        this.I = this.m.i() * 2.0f - 1.0f;
        this.J = this.m.i() * 2.0f - 1.0f;
    }

    private void a(fhz $$0, float $$1) {
        if (this.G == null || this.H <= 0) {
            return;
        }
        int $$2 = 40 - this.H;
        float $$3 = ((float)$$2 + $$1) / 40.0f;
        float $$4 = $$3 * $$3;
        float $$5 = $$3 * $$4;
        float $$6 = 10.25f * $$5 * $$4 - 24.95f * $$4 * $$4 + 25.5f * $$5 - 13.8f * $$4 + 4.0f * $$3;
        float $$7 = $$6 * (float)Math.PI;
        float $$8 = this.I * (float)($$0.a() / 4);
        float $$9 = this.J * (float)($$0.b() / 4);
        fbi $$10 = new fbi();
        $$10.a();
        $$10.a((float)($$0.a() / 2) + $$8 * ayo.e(ayo.a($$7 * 2.0f)), (float)($$0.b() / 2) + $$9 * ayo.e(ayo.a($$7 * 2.0f)), -50.0f);
        float $$11 = 50.0f + 175.0f * ayo.a($$7);
        $$10.b($$11, -$$11, $$11);
        $$10.a(a.d.rotationDegrees(900.0f * ayo.e(ayo.a($$7))));
        $$10.a(a.b.rotationDegrees(6.0f * ayo.b($$3 * 8.0f)));
        $$10.a(a.f.rotationDegrees(6.0f * ayo.b($$3 * 8.0f)));
        $$0.a(() -> this.k.ar().a(this.G, cun.i, 0xF000F0, gqc.d, $$10, $$0.d(), this.k.r, 0));
        $$10.b();
    }

    private void b(fhz $$0, float $$1) {
        int $$2 = $$0.a();
        int $$3 = $$0.b();
        $$0.c().a();
        float $$4 = ayo.i($$1, 2.0f, 1.0f);
        $$0.c().a((float)$$2 / 2.0f, (float)$$3 / 2.0f, 0.0f);
        $$0.c().b($$4, $$4, $$4);
        $$0.c().a((float)(-$$2) / 2.0f, (float)(-$$3) / 2.0f, 0.0f);
        float $$5 = 0.2f * $$1;
        float $$6 = 0.4f * $$1;
        float $$7 = 0.2f * $$1;
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE);
        $$0.a($$5, $$6, $$7, 1.0f);
        $$0.a(f, 0, 0, -90, 0.0f, 0.0f, $$2, $$3, $$2, $$3);
        $$0.a(1.0f, 1.0f, 1.0f, 1.0f);
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        $$0.c().b();
    }

    public fgo j() {
        return this.k;
    }

    public float c(float $$0) {
        return ayo.i($$0, this.u, this.t);
    }

    public float k() {
        return this.n;
    }

    public ffy l() {
        return this.N;
    }

    public gey m() {
        return this.A;
    }

    public gqc n() {
        return this.B;
    }

    @Nullable
    public static gfn o() {
        return P;
    }

    @Nullable
    public static gfn p() {
        return Q;
    }

    @Nullable
    public static gfn q() {
        return R;
    }

    @Nullable
    public static gfn r() {
        return S;
    }

    @Nullable
    public static gfn s() {
        return T;
    }

    @Nullable
    public static gfn t() {
        return U;
    }

    @Nullable
    public static gfn u() {
        return V;
    }

    @Nullable
    public static gfn v() {
        return W;
    }

    @Nullable
    public static gfn w() {
        return X;
    }

    @Nullable
    public static gfn x() {
        return Y;
    }

    @Nullable
    public static gfn y() {
        return Z;
    }

    @Nullable
    public static gfn z() {
        return aa;
    }

    @Nullable
    public static gfn A() {
        return ab;
    }

    @Nullable
    public static gfn B() {
        return ac;
    }

    @Nullable
    public static gfn C() {
        return ad;
    }

    @Nullable
    public static gfn D() {
        return ae;
    }

    @Nullable
    public static gfn E() {
        return af;
    }

    @Nullable
    public static gfn F() {
        return ag;
    }

    @Nullable
    public static gfn G() {
        return ah;
    }

    @Nullable
    public static gfn H() {
        return ai;
    }

    @Nullable
    public static gfn I() {
        return aj;
    }

    @Nullable
    public static gfn J() {
        return ak;
    }

    @Nullable
    public static gfn K() {
        return al;
    }

    @Nullable
    public static gfn L() {
        return am;
    }

    @Nullable
    public static gfn M() {
        return an;
    }

    @Nullable
    public static gfn N() {
        return ao;
    }

    @Nullable
    public static gfn O() {
        return ap;
    }

    @Nullable
    public static gfn P() {
        return aq;
    }

    @Nullable
    public static gfn Q() {
        return ar;
    }

    @Nullable
    public static gfn R() {
        return as;
    }

    @Nullable
    public static gfn S() {
        return at;
    }

    @Nullable
    public static gfn T() {
        return au;
    }

    @Nullable
    public static gfn U() {
        return av;
    }

    @Nullable
    public static gfn V() {
        return aw;
    }

    @Nullable
    public static gfn W() {
        return ax;
    }

    @Nullable
    public static gfn X() {
        return ay;
    }

    @Nullable
    public static gfn Y() {
        return az;
    }

    @Nullable
    public static gfn Z() {
        return aA;
    }

    @Nullable
    public static gfn aa() {
        return aB;
    }

    @Nullable
    public static gfn ab() {
        return aC;
    }

    @Nullable
    public static gfn ac() {
        return aD;
    }

    @Nullable
    public static gfn ad() {
        return aE;
    }

    @Nullable
    public static gfn ae() {
        return aF;
    }

    @Nullable
    public static gfn af() {
        return aG;
    }

    @Nullable
    public static gfn ag() {
        return aH;
    }

    @Nullable
    public static gfn ah() {
        return aI;
    }

    @Nullable
    public static gfn ai() {
        return aJ;
    }

    @Nullable
    public static gfn aj() {
        return aK;
    }

    @Nullable
    public static gfn ak() {
        return aL;
    }

    @Nullable
    public static gfn al() {
        return aM;
    }

    @Nullable
    public static gfn am() {
        return aN;
    }

    @Nullable
    public static gfn an() {
        return aO;
    }

    @Nullable
    public static gfn ao() {
        return aP;
    }

    @Nullable
    public static gfn ap() {
        return aQ;
    }

    @Nullable
    public static gfn aq() {
        return aR;
    }

    @Nullable
    public static gfn ar() {
        return aS;
    }

    @Nullable
    public static gfn as() {
        return aT;
    }

    public static final class a
    extends Record
    implements auh {
        private final auh a;
        private final Map<akr, auc> c;

        public a(auh $$0, Map<akr, auc> $$1) {
            this.a = $$0;
            this.c = $$1;
        }

        @Override
        public Optional<auc> getResource(akr $$0) {
            auc $$1 = this.c.get($$0);
            if ($$1 != null) {
                return Optional.of($$1);
            }
            return this.a.getResource($$0);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "original;cache", "a", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "original;cache", "a", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "original;cache", "a", "c"}, this, $$0);
        }

        public auh a() {
            return this.a;
        }

        public Map<akr, auc> b() {
            return this.c;
        }
    }
}

