/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonSyntaxException
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  it.unimi.dsi.fastutil.objects.ObjectIterator
 *  it.unimi.dsi.fastutil.objects.ObjectListIterator
 *  javax.annotation.Nullable
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fStack
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3d
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonSyntaxException;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.slf4j.Logger;

public class gex
implements auf,
AutoCloseable {
    private static final Logger e = LogUtils.getLogger();
    public static final int a = 16;
    public static final int b = 8;
    private static final float f = 512.0f;
    private static final int g = 32;
    private static final int h = 10;
    private static final int i = 21;
    private static final int j = 15;
    private static final akr k = akr.b("textures/environment/moon_phases.png");
    private static final akr l = akr.b("textures/environment/sun.png");
    protected static final akr c = akr.b("textures/environment/clouds.png");
    private static final akr m = akr.b("textures/environment/end_sky.png");
    private static final akr n = akr.b("textures/misc/forcefield.png");
    private static final akr o = akr.b("textures/environment/rain.png");
    private static final akr p = akr.b("textures/environment/snow.png");
    public static final ji[] d = ji.values();
    private final fgo q;
    private final gkh r;
    private final ggy s;
    private final gff t;
    @Nullable
    private fzf u;
    private final gfm v = new gfm();
    private final ObjectArrayList<gia.b> w = new ObjectArrayList(10000);
    private final Set<dqh> x = Sets.newHashSet();
    @Nullable
    private gfq y;
    @Nullable
    private fbl z;
    @Nullable
    private fbl A;
    @Nullable
    private fbl B;
    private boolean C = true;
    @Nullable
    private fbl D;
    private final gfi E = new gfi(100);
    private int F;
    private final Int2ObjectMap<apx> G = new Int2ObjectOpenHashMap();
    private final Long2ObjectMap<SortedSet<apx>> H = new Long2ObjectOpenHashMap();
    private final Map<jd, gua> I = Maps.newHashMap();
    @Nullable
    private ezv J;
    @Nullable
    private gfc K;
    @Nullable
    private ezv L;
    @Nullable
    private ezv M;
    @Nullable
    private ezv N;
    @Nullable
    private ezv O;
    @Nullable
    private ezv P;
    @Nullable
    private gfc Q;
    private int R = Integer.MIN_VALUE;
    private int S = Integer.MIN_VALUE;
    private int T = Integer.MIN_VALUE;
    private double U = Double.MIN_VALUE;
    private double V = Double.MIN_VALUE;
    private double W = Double.MIN_VALUE;
    private double X = Double.MIN_VALUE;
    private double Y = Double.MIN_VALUE;
    private int Z = Integer.MIN_VALUE;
    private int aa = Integer.MIN_VALUE;
    private int ab = Integer.MIN_VALUE;
    private exc ac = exc.b;
    @Nullable
    private fgb ad;
    @Nullable
    private gia ae;
    private int af = -1;
    private int ag;
    private int ah;
    private gie ai;
    private boolean aj;
    @Nullable
    private gie ak;
    private final Vector4f[] al = new Vector4f[8];
    private final Vector3d am = new Vector3d(0.0, 0.0, 0.0);
    private double an;
    private double ao;
    private double ap;
    private int aq;
    private final float[] ar = new float[1024];
    private final float[] as = new float[1024];

    public gex(fgo $$0, gkh $$1, ggy $$2, gff $$3) {
        this.q = $$0;
        this.r = $$1;
        this.s = $$2;
        this.t = $$3;
        for (int $$4 = 0; $$4 < 32; ++$$4) {
            for (int $$5 = 0; $$5 < 32; ++$$5) {
                float $$6 = $$5 - 16;
                float $$7 = $$4 - 16;
                float $$8 = ayo.c($$6 * $$6 + $$7 * $$7);
                this.ar[$$4 << 5 | $$5] = -$$7 / $$8;
                this.as[$$4 << 5 | $$5] = $$6 / $$8;
            }
        }
        this.C();
        this.B();
        this.A();
    }

    private void a(gey $$0, float $$1, double $$2, double $$3, double $$4) {
        float $$5 = this.q.r.d($$1);
        if ($$5 <= 0.0f) {
            return;
        }
        $$0.c();
        fzf $$6 = this.q.r;
        int $$7 = ayo.a($$2);
        int $$8 = ayo.a($$3);
        int $$9 = ayo.a($$4);
        fbk $$10 = fbk.b();
        fbd $$11 = null;
        RenderSystem.disableCull();
        RenderSystem.enableBlend();
        RenderSystem.enableDepthTest();
        int $$12 = 5;
        if (fgo.N()) {
            $$12 = 10;
        }
        RenderSystem.depthMask(fgo.O());
        int $$13 = -1;
        float $$14 = (float)this.F + $$1;
        RenderSystem.setShader(ges::s);
        jd.a $$15 = new jd.a();
        for (int $$16 = $$9 - $$12; $$16 <= $$9 + $$12; ++$$16) {
            for (int $$17 = $$7 - $$12; $$17 <= $$7 + $$12; ++$$17) {
                int $$25;
                int $$18 = ($$16 - $$9 + 16) * 32 + $$17 - $$7 + 16;
                double $$19 = (double)this.ar[$$18] * 0.5;
                double $$20 = (double)this.as[$$18] * 0.5;
                $$15.b((double)$$17, $$3, (double)$$16);
                ddw $$21 = $$6.t($$15).a();
                if (!$$21.c()) continue;
                int $$22 = $$6.a(dyy.a.e, $$17, $$16);
                int $$23 = $$8 - $$12;
                int $$24 = $$8 + $$12;
                if ($$23 < $$22) {
                    $$23 = $$22;
                }
                if ($$24 < $$22) {
                    $$24 = $$22;
                }
                if (($$25 = $$22) < $$8) {
                    $$25 = $$8;
                }
                if ($$23 == $$24) continue;
                ayw $$26 = ayw.a($$17 * $$17 * 3121 + $$17 * 45238971 ^ $$16 * $$16 * 418711 + $$16 * 13761);
                $$15.d($$17, $$23, $$16);
                ddw.c $$27 = $$21.a($$15);
                if ($$27 == ddw.c.b) {
                    if ($$13 != 0) {
                        if ($$13 >= 0) {
                            fbe.a($$11.b());
                        }
                        $$13 = 0;
                        RenderSystem.setShaderTexture(0, o);
                        $$11 = $$10.a(fbn.c.h, fbg.d);
                    }
                    int $$28 = this.F & 0x1FFFF;
                    int $$29 = $$17 * $$17 * 3121 + $$17 * 45238971 + $$16 * $$16 * 418711 + $$16 * 13761 & 0xFF;
                    float $$30 = 3.0f + $$26.i();
                    float $$31 = -((float)($$28 + $$29) + $$1) / 32.0f * $$30;
                    float $$32 = $$31 % 32.0f;
                    double $$33 = (double)$$17 + 0.5 - $$2;
                    double $$34 = (double)$$16 + 0.5 - $$4;
                    float $$35 = (float)Math.sqrt($$33 * $$33 + $$34 * $$34) / (float)$$12;
                    float $$36 = ((1.0f - $$35 * $$35) * 0.5f + 0.5f) * $$5;
                    $$15.d($$17, $$25, $$16);
                    int $$37 = gex.a($$6, $$15);
                    $$11.a((float)((double)$$17 - $$2 - $$19 + 0.5), (float)((double)$$24 - $$3), (float)((double)$$16 - $$4 - $$20 + 0.5)).a(0.0f, (float)$$23 * 0.25f + $$32).a(1.0f, 1.0f, 1.0f, $$36).c($$37);
                    $$11.a((float)((double)$$17 - $$2 + $$19 + 0.5), (float)((double)$$24 - $$3), (float)((double)$$16 - $$4 + $$20 + 0.5)).a(1.0f, (float)$$23 * 0.25f + $$32).a(1.0f, 1.0f, 1.0f, $$36).c($$37);
                    $$11.a((float)((double)$$17 - $$2 + $$19 + 0.5), (float)((double)$$23 - $$3), (float)((double)$$16 - $$4 + $$20 + 0.5)).a(1.0f, (float)$$24 * 0.25f + $$32).a(1.0f, 1.0f, 1.0f, $$36).c($$37);
                    $$11.a((float)((double)$$17 - $$2 - $$19 + 0.5), (float)((double)$$23 - $$3), (float)((double)$$16 - $$4 - $$20 + 0.5)).a(0.0f, (float)$$24 * 0.25f + $$32).a(1.0f, 1.0f, 1.0f, $$36).c($$37);
                    continue;
                }
                if ($$27 != ddw.c.c) continue;
                if ($$13 != 1) {
                    if ($$13 >= 0) {
                        fbe.a($$11.b());
                    }
                    $$13 = 1;
                    RenderSystem.setShaderTexture(0, p);
                    $$11 = $$10.a(fbn.c.h, fbg.d);
                }
                float $$38 = -((float)(this.F & 0x1FF) + $$1) / 512.0f;
                float $$39 = (float)($$26.j() + (double)$$14 * 0.01 * (double)((float)$$26.k()));
                float $$40 = (float)($$26.j() + (double)($$14 * (float)$$26.k()) * 0.001);
                double $$41 = (double)$$17 + 0.5 - $$2;
                double $$42 = (double)$$16 + 0.5 - $$4;
                float $$43 = (float)Math.sqrt($$41 * $$41 + $$42 * $$42) / (float)$$12;
                float $$44 = ((1.0f - $$43 * $$43) * 0.3f + 0.5f) * $$5;
                $$15.d($$17, $$25, $$16);
                int $$45 = gex.a($$6, $$15);
                int $$46 = $$45 >> 16 & 0xFFFF;
                int $$47 = $$45 & 0xFFFF;
                int $$48 = ($$46 * 3 + 240) / 4;
                int $$49 = ($$47 * 3 + 240) / 4;
                $$11.a((float)((double)$$17 - $$2 - $$19 + 0.5), (float)((double)$$24 - $$3), (float)((double)$$16 - $$4 - $$20 + 0.5)).a(0.0f + $$39, (float)$$23 * 0.25f + $$38 + $$40).a(1.0f, 1.0f, 1.0f, $$44).b($$49, $$48);
                $$11.a((float)((double)$$17 - $$2 + $$19 + 0.5), (float)((double)$$24 - $$3), (float)((double)$$16 - $$4 + $$20 + 0.5)).a(1.0f + $$39, (float)$$23 * 0.25f + $$38 + $$40).a(1.0f, 1.0f, 1.0f, $$44).b($$49, $$48);
                $$11.a((float)((double)$$17 - $$2 + $$19 + 0.5), (float)((double)$$23 - $$3), (float)((double)$$16 - $$4 + $$20 + 0.5)).a(1.0f + $$39, (float)$$24 * 0.25f + $$38 + $$40).a(1.0f, 1.0f, 1.0f, $$44).b($$49, $$48);
                $$11.a((float)((double)$$17 - $$2 - $$19 + 0.5), (float)((double)$$23 - $$3), (float)((double)$$16 - $$4 - $$20 + 0.5)).a(0.0f + $$39, (float)$$24 * 0.25f + $$38 + $$40).a(1.0f, 1.0f, 1.0f, $$44).b($$49, $$48);
            }
        }
        if ($$13 >= 0) {
            fbe.a($$11.b());
        }
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        $$0.b();
    }

    public void a(ffy $$0) {
        float $$1 = this.q.r.d(1.0f) / (fgo.N() ? 1.0f : 2.0f);
        if ($$1 <= 0.0f) {
            return;
        }
        ayw $$2 = ayw.a((long)this.F * 312987231L);
        fzf $$3 = this.q.r;
        jd $$4 = jd.a($$0.b());
        kh $$5 = null;
        int $$6 = (int)(100.0f * $$1 * $$1) / (this.q.m.ar().c() == fgt.b ? 2 : 1);
        for (int $$7 = 0; $$7 < $$6; ++$$7) {
            ddw $$11;
            int $$9;
            int $$8 = $$2.a(21) - 10;
            jd $$10 = $$3.a(dyy.a.e, $$4.b($$8, 0, $$9 = $$2.a(21) - 10));
            if ($$10.v() <= $$3.I_() || $$10.v() > $$4.v() + 10 || $$10.v() < $$4.v() - 10 || ($$11 = $$3.t($$10).a()).a($$10) != ddw.c.b) continue;
            $$5 = $$10.e();
            if (this.q.m.ar().c() == fgt.c) break;
            double $$12 = $$2.j();
            double $$13 = $$2.j();
            dtc $$14 = $$3.a_((jd)$$5);
            epe $$15 = $$3.b_((jd)$$5);
            exv $$16 = $$14.k($$3, (jd)$$5);
            double $$17 = $$16.b(ji.a.b, $$12, $$13);
            double $$18 = $$15.a((dcc)$$3, (jd)$$5);
            double $$19 = Math.max($$17, $$18);
            lq $$20 = $$15.a(awk.b) || $$14.a(dga.kJ) || dgm.g($$14) ? lm.ae : lm.ad;
            this.q.r.a($$20, (double)$$5.u() + $$12, (double)$$5.v() + $$19, (double)$$5.w() + $$13, 0.0, 0.0, 0.0);
        }
        if ($$5 != null && $$2.a(3) < this.aq++) {
            this.aq = 0;
            if ($$5.v() > $$4.v() + 1 && $$3.a(dyy.a.e, $$4).v() > ayo.d((float)$$4.v())) {
                this.q.r.a((jd)$$5, avp.Ce, avq.d, 0.1f, 0.5f, false);
            } else {
                this.q.r.a((jd)$$5, avp.Cd, avq.d, 0.2f, 1.0f, false);
            }
        }
    }

    @Override
    public void close() {
        if (this.K != null) {
            this.K.close();
        }
        if (this.Q != null) {
            this.Q.close();
        }
    }

    @Override
    public void a(aue $$0) {
        this.a();
        if (fgo.O()) {
            this.y();
        }
    }

    public void a() {
        if (this.K != null) {
            this.K.close();
        }
        akr $$0 = akr.b("shaders/post/entity_outline.json");
        try {
            this.K = new gfc(this.q.aa(), this.q.ab(), this.q.h(), $$0);
            this.K.a(this.q.aM().l(), this.q.aM().m());
            this.J = this.K.a("final");
        }
        catch (IOException $$1) {
            e.warn("Failed to load shader: {}", (Object)$$0, (Object)$$1);
            this.K = null;
            this.J = null;
        }
        catch (JsonSyntaxException $$2) {
            e.warn("Failed to parse shader: {}", (Object)$$0, (Object)$$2);
            this.K = null;
            this.J = null;
        }
    }

    private void y() {
        this.z();
        akr $$02 = akr.b("shaders/post/transparency.json");
        try {
            gfc $$1 = new gfc(this.q.aa(), this.q.ab(), this.q.h(), $$02);
            $$1.a(this.q.aM().l(), this.q.aM().m());
            ezv $$2 = $$1.a("translucent");
            ezv $$3 = $$1.a("itemEntity");
            ezv $$4 = $$1.a("particles");
            ezv $$5 = $$1.a("weather");
            ezv $$6 = $$1.a("clouds");
            this.Q = $$1;
            this.L = $$2;
            this.M = $$3;
            this.N = $$4;
            this.O = $$5;
            this.P = $$6;
        }
        catch (Exception $$7) {
            String $$8 = $$7 instanceof JsonSyntaxException ? "parse" : "load";
            String $$9 = "Failed to " + $$8 + " shader: " + String.valueOf($$02);
            a $$10 = new a($$9, $$7);
            if (this.q.ac().d().size() > 1) {
                wz $$11 = this.q.ab().b().findFirst().map($$0 -> wz.b($$0.b())).orElse(null);
                this.q.m.j().a(fgh.b);
                this.q.a($$10, $$11, null);
            }
            this.q.m.j().a(fgh.b);
            this.q.m.aw();
            e.error(LogUtils.FATAL_MARKER, $$9, (Throwable)$$10);
            this.q.c(new o($$9, $$10));
        }
    }

    private void z() {
        if (this.Q != null) {
            this.Q.close();
            this.L.a();
            this.M.a();
            this.N.a();
            this.O.a();
            this.P.a();
            this.Q = null;
            this.L = null;
            this.M = null;
            this.N = null;
            this.O = null;
            this.P = null;
        }
    }

    public void b() {
        if (this.d()) {
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ZERO, GlStateManager.DestFactor.ONE);
            this.J.c(this.q.aM().l(), this.q.aM().m(), false);
            RenderSystem.disableBlend();
            RenderSystem.defaultBlendFunc();
        }
    }

    protected boolean d() {
        return !this.q.j.a() && this.J != null && this.K != null && this.q.s != null;
    }

    private void A() {
        if (this.B != null) {
            this.B.close();
        }
        this.B = new fbl(fbl.a.a);
        this.B.a();
        this.B.a(gex.a(fbk.b(), -16.0f));
        fbl.b();
    }

    private void B() {
        if (this.A != null) {
            this.A.close();
        }
        this.A = new fbl(fbl.a.a);
        this.A.a();
        this.A.a(gex.a(fbk.b(), 16.0f));
        fbl.b();
    }

    private static fbh a(fbk $$0, float $$1) {
        float $$2 = Math.signum($$1) * 512.0f;
        float $$3 = 512.0f;
        fbd $$4 = $$0.a(fbn.c.g, fbg.e);
        $$4.a(0.0f, $$1, 0.0f);
        for (int $$5 = -180; $$5 <= 180; $$5 += 45) {
            $$4.a($$2 * ayo.b((float)$$5 * ((float)Math.PI / 180)), $$1, 512.0f * ayo.a((float)$$5 * ((float)Math.PI / 180)));
        }
        return $$4.b();
    }

    private void C() {
        if (this.z != null) {
            this.z.close();
        }
        this.z = new fbl(fbl.a.a);
        this.z.a();
        this.z.a(this.a(fbk.b()));
        fbl.b();
    }

    private fbh a(fbk $$0) {
        ayw $$1 = ayw.a(10842L);
        int $$2 = 1500;
        float $$3 = 100.0f;
        fbd $$4 = $$0.a(fbn.c.h, fbg.e);
        for (int $$5 = 0; $$5 < 1500; ++$$5) {
            float $$6 = $$1.i() * 2.0f - 1.0f;
            float $$7 = $$1.i() * 2.0f - 1.0f;
            float $$8 = $$1.i() * 2.0f - 1.0f;
            float $$9 = 0.15f + $$1.i() * 0.1f;
            float $$10 = ayo.k($$6, $$7, $$8);
            if ($$10 <= 0.010000001f || $$10 >= 1.0f) continue;
            Vector3f $$11 = new Vector3f($$6, $$7, $$8).normalize(100.0f);
            float $$12 = (float)($$1.j() * 3.1415927410125732 * 2.0);
            Quaternionf $$13 = new Quaternionf().rotateTo((Vector3fc)new Vector3f(0.0f, 0.0f, -1.0f), (Vector3fc)$$11).rotateZ($$12);
            $$4.a($$11.add((Vector3fc)new Vector3f($$9, -$$9, 0.0f).rotate((Quaternionfc)$$13)));
            $$4.a($$11.add((Vector3fc)new Vector3f($$9, $$9, 0.0f).rotate((Quaternionfc)$$13)));
            $$4.a($$11.add((Vector3fc)new Vector3f(-$$9, $$9, 0.0f).rotate((Quaternionfc)$$13)));
            $$4.a($$11.add((Vector3fc)new Vector3f(-$$9, -$$9, 0.0f).rotate((Quaternionfc)$$13)));
        }
        return $$4.b();
    }

    public void a(@Nullable fzf $$0) {
        this.R = Integer.MIN_VALUE;
        this.S = Integer.MIN_VALUE;
        this.T = Integer.MIN_VALUE;
        this.r.a($$0);
        this.u = $$0;
        if ($$0 != null) {
            this.f();
        } else {
            if (this.y != null) {
                this.y.a();
                this.y = null;
            }
            if (this.ae != null) {
                this.ae.i();
            }
            this.ae = null;
            this.x.clear();
            this.v.a((gfq)null);
            this.w.clear();
        }
    }

    public void e() {
        if (fgo.O()) {
            this.y();
        } else {
            this.z();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void f() {
        if (this.u == null) {
            return;
        }
        this.e();
        this.u.g();
        if (this.ae == null) {
            this.ae = new gia(this.u, this, ad.g(), this.t, this.q.ao(), this.q.aq());
        } else {
            this.ae.a(this.u);
        }
        this.C = true;
        geu.a(fgo.N());
        this.af = this.q.m.aE();
        if (this.y != null) {
            this.y.a();
        }
        this.ae.g();
        Set<dqh> set = this.x;
        synchronized (set) {
            this.x.clear();
        }
        this.y = new gfq(this.ae, this.u, this.q.m.aE(), this);
        this.v.a(this.y);
        this.w.clear();
        bsr $$0 = this.q.an();
        if ($$0 != null) {
            this.y.a($$0.dt(), $$0.dz());
        }
    }

    public void a(int $$0, int $$1) {
        this.r();
        if (this.K != null) {
            this.K.a($$0, $$1);
        }
        if (this.Q != null) {
            this.Q.a($$0, $$1);
        }
    }

    public String g() {
        int $$0 = this.y.f.length;
        int $$1 = this.k();
        return String.format(Locale.ROOT, "C: %d/%d %sD: %d, %s", $$1, $$0, this.q.D ? "(s) " : "", this.af, this.ae == null ? "null" : this.ae.a());
    }

    public gia h() {
        return this.ae;
    }

    public double i() {
        return this.y.f.length;
    }

    public double j() {
        return this.af;
    }

    public int k() {
        int $$0 = 0;
        for (gia.b $$1 : this.w) {
            if ($$1.d().a()) continue;
            ++$$0;
        }
        return $$0;
    }

    public String l() {
        return "E: " + this.ag + "/" + this.u.h() + ", B: " + this.ah + ", SD: " + this.u.m();
    }

    private void a(ffy $$0, gie $$1, boolean $$2, boolean $$3) {
        exc $$4 = $$0.b();
        if (this.q.m.aE() != this.af) {
            this.f();
        }
        this.u.ag().a("camera");
        double $$5 = this.q.s.dt();
        double $$6 = this.q.s.dv();
        double $$7 = this.q.s.dz();
        int $$8 = kf.a($$5);
        int $$9 = kf.a($$6);
        int $$10 = kf.a($$7);
        if (this.R != $$8 || this.S != $$9 || this.T != $$10) {
            this.R = $$8;
            this.S = $$9;
            this.T = $$10;
            this.y.a($$5, $$7);
        }
        this.ae.a($$4);
        this.u.ag().b("cull");
        this.q.aH().b("culling");
        jd $$11 = $$0.c();
        double $$12 = Math.floor($$4.c / 8.0);
        double $$13 = Math.floor($$4.d / 8.0);
        double $$14 = Math.floor($$4.e / 8.0);
        if ($$12 != this.U || $$13 != this.V || $$14 != this.W) {
            this.v.a();
        }
        this.U = $$12;
        this.V = $$13;
        this.W = $$14;
        this.q.aH().b("update");
        if (!$$2) {
            boolean $$15 = this.q.D;
            if ($$3 && this.u.a_($$11).i(this.u, $$11)) {
                $$15 = false;
            }
            bsr.b(ayo.a((double)this.q.m.aE() / 8.0, 1.0, 2.5) * this.q.m.g().c());
            this.q.aH().a("section_occlusion_graph");
            this.v.a($$15, $$0, $$1, (List<gia.b>)this.w);
            this.q.aH().c();
            double $$16 = Math.floor($$0.d() / 2.0f);
            double $$17 = Math.floor($$0.e() / 2.0f);
            if (this.v.b() || $$16 != this.X || $$17 != this.Y) {
                this.b(gex.a($$1));
                this.X = $$16;
                this.Y = $$17;
            }
        }
        this.q.aH().c();
    }

    public static gie a(gie $$0) {
        return new gie($$0).a(8);
    }

    private void b(gie $$0) {
        if (!fgo.Q().bx()) {
            throw new IllegalStateException("applyFrustum called from wrong thread: " + Thread.currentThread().getName());
        }
        this.q.aH().a("apply_frustum");
        this.w.clear();
        this.v.a($$0, (List<gia.b>)this.w);
        this.q.aH().c();
    }

    public void a(gia.b $$0) {
        this.v.a($$0);
    }

    private void a(Matrix4f $$0, Matrix4f $$1, double $$2, double $$3, double $$4, gie $$5) {
        this.ak = $$5;
        Matrix4f $$6 = new Matrix4f((Matrix4fc)$$1);
        $$6.mul((Matrix4fc)$$0);
        $$6.invert();
        this.am.x = $$2;
        this.am.y = $$3;
        this.am.z = $$4;
        this.al[0] = new Vector4f(-1.0f, -1.0f, -1.0f, 1.0f);
        this.al[1] = new Vector4f(1.0f, -1.0f, -1.0f, 1.0f);
        this.al[2] = new Vector4f(1.0f, 1.0f, -1.0f, 1.0f);
        this.al[3] = new Vector4f(-1.0f, 1.0f, -1.0f, 1.0f);
        this.al[4] = new Vector4f(-1.0f, -1.0f, 1.0f, 1.0f);
        this.al[5] = new Vector4f(1.0f, -1.0f, 1.0f, 1.0f);
        this.al[6] = new Vector4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.al[7] = new Vector4f(-1.0f, 1.0f, 1.0f, 1.0f);
        for (int $$7 = 0; $$7 < 8; ++$$7) {
            $$6.transform(this.al[$$7]);
            this.al[$$7].div(this.al[$$7].w());
        }
    }

    public void a(exc $$0, Matrix4f $$1, Matrix4f $$2) {
        this.ai = new gie($$1, $$2);
        this.ai.a($$0.a(), $$0.b(), $$0.c());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(fgf $$0, boolean $$1, ffy $$22, ges $$3, gey $$4, Matrix4f $$5, Matrix4f $$6) {
        gie $$16;
        boolean $$14;
        brc $$7 = this.q.r.s();
        float $$8 = $$0.a(false);
        RenderSystem.setShaderGameTime(this.u.Z(), $$8);
        this.s.a(this.u, $$22, this.q.v);
        this.r.a(this.u, $$22, this.q.u);
        bnf $$9 = this.u.ag();
        $$9.b("light_update_queue");
        this.u.b();
        $$9.b("light_updates");
        this.u.i().p().a();
        exc $$10 = $$22.b();
        double $$11 = $$10.a();
        double $$12 = $$10.b();
        double $$13 = $$10.c();
        $$9.b("culling");
        boolean bl2 = $$14 = this.ak != null;
        if ($$14) {
            gie $$15 = this.ak;
            $$15.a(this.am.x, this.am.y, this.am.z);
        } else {
            $$16 = this.ai;
        }
        this.q.aH().b("captureFrustum");
        if (this.aj) {
            this.a($$5, $$6, $$10.c, $$10.d, $$10.e, $$14 ? new gie($$5, $$6) : $$16);
            this.aj = false;
        }
        $$9.b("clear");
        ger.a($$22, $$8, this.q.r, this.q.m.aE(), $$3.c($$8));
        ger.b();
        RenderSystem.clear(16640, fgo.a);
        float $$17 = $$3.k();
        boolean $$18 = this.q.r.d().a(ayo.a($$11), ayo.a($$12)) || this.q.l.j().d();
        $$9.b("sky");
        RenderSystem.setShader(ges::o);
        this.a($$5, $$6, $$8, $$22, $$18, () -> ger.a($$22, ger.d.a, $$17, $$18, $$8));
        $$9.b("fog");
        ger.a($$22, ger.d.b, Math.max($$17, 32.0f), $$18, $$8);
        $$9.b("terrain_setup");
        this.a($$22, $$16, $$14, this.q.s.R_());
        $$9.b("compile_sections");
        this.c($$22);
        $$9.b("terrain");
        this.a(gfh.c(), $$11, $$12, $$13, $$5, $$6);
        this.a(gfh.d(), $$11, $$12, $$13, $$5, $$6);
        this.a(gfh.e(), $$11, $$12, $$13, $$5, $$6);
        if (this.u.d().e()) {
            faf.a();
        } else {
            faf.b();
        }
        $$9.b("entities");
        this.ag = 0;
        this.ah = 0;
        if (this.M != null) {
            this.M.b(fgo.a);
            this.M.a(this.q.h());
            this.q.h().a(false);
        }
        if (this.O != null) {
            this.O.b(fgo.a);
        }
        if (this.d()) {
            this.J.b(fgo.a);
            this.q.h().a(false);
        }
        Matrix4fStack $$19 = RenderSystem.getModelViewStack();
        $$19.pushMatrix();
        $$19.mul((Matrix4fc)$$5);
        RenderSystem.applyModelViewMatrix();
        boolean $$20 = false;
        fbi $$21 = new fbi();
        gez.a $$222 = this.t.c();
        for (bsr $$23 : this.u.e()) {
            gez.a $$28;
            jd $$24;
            if (!this.r.a($$23, $$16, $$11, $$12, $$13) && !$$23.z(this.q.s) || !this.u.d(($$24 = $$23.do()).v()) && !this.b($$24) || $$23 == $$22.g() && !$$22.i() && (!($$22.g() instanceof btn) || !((btn)$$22.g()).fH()) || $$23 instanceof geb && $$22.g() != $$23) continue;
            ++this.ag;
            if ($$23.ai == 0) {
                $$23.ad = $$23.dt();
                $$23.ae = $$23.dv();
                $$23.af = $$23.dz();
            }
            if (this.d() && this.q.b($$23)) {
                gfa $$25;
                $$20 = true;
                gfa $$26 = $$25 = this.t.e();
                int $$27 = $$23.q_();
                $$25.a(axy.b.b($$27), axy.b.c($$27), axy.b.d($$27), 255);
            } else {
                $$28 = $$222;
            }
            float $$29 = $$0.a(!$$7.a($$23));
            this.a($$23, $$11, $$12, $$13, $$29, $$21, $$28);
        }
        $$222.a();
        this.a($$21);
        $$222.a(gfh.c(gqk.e));
        $$222.a(gfh.d(gqk.e));
        $$222.a(gfh.e(gqk.e));
        $$222.a(gfh.k(gqk.e));
        $$9.b("blockentities");
        for (Object $$30 : this.w) {
            List<dqh> $$31 = ((gia.b)$$30).d().b();
            if ($$31.isEmpty()) continue;
            for (dqh $$32 : $$31) {
                int $$36;
                jd $$33 = $$32.aD_();
                gez $$34 = $$222;
                $$21.a();
                $$21.a((double)$$33.u() - $$11, (double)$$33.v() - $$12, (double)$$33.w() - $$13);
                SortedSet $$35 = (SortedSet)this.H.get($$33.a());
                if ($$35 != null && !$$35.isEmpty() && ($$36 = ((apx)$$35.last()).c()) >= 0) {
                    fbi.a $$37 = $$21.c();
                    fbj $$38 = new fbj(this.t.d().getBuffer(gss.l.get($$36)), $$37, 1.0f);
                    $$34 = $$2 -> {
                        fbm $$3 = $$222.getBuffer($$2);
                        if ($$2.O()) {
                            return fbp.a($$38, $$3);
                        }
                        return $$3;
                    };
                }
                this.s.a($$32, $$8, $$21, $$34);
                $$21.b();
            }
        }
        Set<dqh> set = this.x;
        synchronized (set) {
            for (dqh $$39 : this.x) {
                jd $$40 = $$39.aD_();
                $$21.a();
                $$21.a((double)$$40.u() - $$11, (double)$$40.v() - $$12, (double)$$40.w() - $$13);
                this.s.a($$39, $$8, $$21, $$222);
                $$21.b();
            }
        }
        this.a($$21);
        $$222.a(gfh.c());
        $$222.a(gfh.u());
        $$222.a(gfh.v());
        $$222.a(gfo.h());
        $$222.a(gfo.i());
        $$222.a(gfo.c());
        $$222.a(gfo.d());
        $$222.a(gfo.e());
        $$222.a(gfo.f());
        $$222.a(gfo.g());
        this.t.e().a();
        if ($$20) {
            this.K.a($$0.a());
            this.q.h().a(false);
        }
        $$9.b("destroyProgress");
        for (Long2ObjectMap.Entry $$41 : this.H.long2ObjectEntrySet()) {
            SortedSet $$46;
            double $$45;
            double $$44;
            jd $$42 = jd.d($$41.getLongKey());
            double $$43 = (double)$$42.u() - $$11;
            if ($$43 * $$43 + ($$44 = (double)$$42.v() - $$12) * $$44 + ($$45 = (double)$$42.w() - $$13) * $$45 > 1024.0 || ($$46 = (SortedSet)$$41.getValue()) == null || $$46.isEmpty()) continue;
            int $$47 = ((apx)$$46.last()).c();
            $$21.a();
            $$21.a((double)$$42.u() - $$11, (double)$$42.v() - $$12, (double)$$42.w() - $$13);
            fbi.a $$48 = $$21.c();
            fbj $$49 = new fbj(this.t.d().getBuffer(gss.l.get($$47)), $$48, 1.0f);
            this.q.ao().a(this.u.a_($$42), $$42, this.u, $$21, $$49);
            $$21.b();
        }
        this.a($$21);
        exa $$50 = this.q.v;
        if ($$1 && $$50 != null && $$50.c() == exa.a.b) {
            $$9.b("outline");
            jd $$51 = ((ewy)$$50).a();
            dtc $$52 = this.u.a_($$51);
            if (!$$52.i() && this.u.C_().a($$51)) {
                fbm $$53 = $$222.getBuffer(gfh.y());
                this.a($$21, $$53, $$22.g(), $$11, $$12, $$13, $$51, $$52);
            }
        }
        this.q.k.a($$21, $$222, $$11, $$12, $$13);
        $$222.a();
        $$222.a(gfo.k());
        $$222.a(gfo.a());
        $$222.a(gfo.b());
        $$222.a(gfh.j());
        $$222.a(gfh.l());
        $$222.a(gfh.k());
        $$222.a(gfh.m());
        $$222.a(gfh.n());
        $$222.a(gfh.i());
        this.t.d().b();
        if (this.Q != null) {
            $$222.a(gfh.y());
            $$222.b();
            this.L.b(fgo.a);
            this.L.a(this.q.h());
            $$9.b("translucent");
            this.a(gfh.f(), $$11, $$12, $$13, $$5, $$6);
            $$9.b("string");
            this.a(gfh.t(), $$11, $$12, $$13, $$5, $$6);
            this.N.b(fgo.a);
            this.N.a(this.q.h());
            gfg.aJ.a();
            $$9.b("particles");
            this.q.g.a($$4, $$22, $$8);
            gfg.aJ.b();
        } else {
            $$9.b("translucent");
            if (this.L != null) {
                this.L.b(fgo.a);
            }
            this.a(gfh.f(), $$11, $$12, $$13, $$5, $$6);
            $$222.a(gfh.y());
            $$222.b();
            $$9.b("string");
            this.a(gfh.t(), $$11, $$12, $$13, $$5, $$6);
            $$9.b("particles");
            this.q.g.a($$4, $$22, $$8);
        }
        if (this.q.m.az() != fgb.a) {
            if (this.Q != null) {
                this.P.b(fgo.a);
            }
            $$9.b("clouds");
            this.a($$21, $$5, $$6, $$8, $$11, $$12, $$13);
        }
        if (this.Q != null) {
            gfg.aK.a();
            $$9.b("weather");
            this.a($$4, $$8, $$11, $$12, $$13);
            this.d($$22);
            gfg.aK.b();
            this.Q.a($$0.a());
            this.q.h().a(false);
        } else {
            RenderSystem.depthMask(false);
            $$9.b("weather");
            this.a($$4, $$8, $$11, $$12, $$13);
            this.d($$22);
            RenderSystem.depthMask(true);
        }
        this.a($$21, $$222, $$22);
        $$222.a();
        $$19.popMatrix();
        RenderSystem.applyModelViewMatrix();
        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
        ger.a();
    }

    private void a(fbi $$0) {
        if (!$$0.d()) {
            throw new IllegalStateException("Pose stack not empty");
        }
    }

    private void a(bsr $$0, double $$1, double $$2, double $$3, float $$4, fbi $$5, gez $$6) {
        double $$7 = ayo.d((double)$$4, $$0.ad, $$0.dt());
        double $$8 = ayo.d((double)$$4, $$0.ae, $$0.dv());
        double $$9 = ayo.d((double)$$4, $$0.af, $$0.dz());
        float $$10 = ayo.i($$4, $$0.O, $$0.dE());
        this.r.a($$0, $$7 - $$1, $$8 - $$2, $$9 - $$3, $$10, $$4, $$5, $$6, this.r.a($$0, $$4));
    }

    private void a(gfh $$0, double $$1, double $$2, double $$3, Matrix4f $$4, Matrix4f $$5) {
        RenderSystem.assertOnRenderThread();
        $$0.a();
        if ($$0 == gfh.f()) {
            this.q.aH().a("translucent_sort");
            double $$6 = $$1 - this.an;
            double $$7 = $$2 - this.ao;
            double $$8 = $$3 - this.ap;
            if ($$6 * $$6 + $$7 * $$7 + $$8 * $$8 > 1.0) {
                int $$9 = kf.a($$1);
                int $$10 = kf.a($$2);
                int $$11 = kf.a($$3);
                boolean $$12 = $$9 != kf.a(this.an) || $$11 != kf.a(this.ap) || $$10 != kf.a(this.ao);
                this.an = $$1;
                this.ao = $$2;
                this.ap = $$3;
                int $$13 = 0;
                for (gia.b $$14 : this.w) {
                    if ($$13 >= 15 || !$$12 && !$$14.b($$9, $$10, $$11) || !$$14.a($$0, this.ae)) continue;
                    ++$$13;
                }
            }
            this.q.aH().c();
        }
        this.q.aH().a("filterempty");
        this.q.aH().b(() -> "render_" + String.valueOf($$0));
        boolean $$15 = $$0 != gfh.f();
        ObjectListIterator $$16 = this.w.listIterator($$15 ? 0 : this.w.size());
        gfn $$17 = RenderSystem.getShader();
        $$17.a(fbn.c.h, $$4, $$5, this.q.aM());
        $$17.g();
        faz $$18 = $$17.p;
        while ($$15 ? $$16.hasNext() : $$16.hasPrevious()) {
            gia.b $$19;
            gia.b b2 = $$19 = $$15 ? (gia.b)$$16.next() : (gia.b)$$16.previous();
            if ($$19.d().a($$0)) continue;
            fbl $$20 = $$19.a($$0);
            jd $$21 = $$19.f();
            if ($$18 != null) {
                $$18.a((float)((double)$$21.u() - $$1), (float)((double)$$21.v() - $$2), (float)((double)$$21.w() - $$3));
                $$18.b();
            }
            $$20.a();
            $$20.c();
        }
        if ($$18 != null) {
            $$18.a(0.0f, 0.0f, 0.0f);
        }
        $$17.f();
        fbl.b();
        this.q.aH().c();
        $$0.b();
    }

    private void a(fbi $$0, gez $$1, ffy $$2) {
        if (this.q.B || this.q.C) {
            double $$3 = $$2.b().a();
            double $$4 = $$2.b().b();
            double $$5 = $$2.b().c();
            for (gia.b $$6 : this.w) {
                gfm.d $$7 = this.v.b($$6);
                if ($$7 == null) continue;
                jd $$8 = $$6.f();
                $$0.a();
                $$0.a((double)$$8.u() - $$3, (double)$$8.v() - $$4, (double)$$8.w() - $$5);
                Matrix4f $$9 = $$0.c().a();
                if (this.q.B) {
                    fbm $$10 = $$1.getBuffer(gfh.y());
                    int $$11 = $$7.b == 0 ? 0 : ayo.h((float)$$7.b / 50.0f, 0.9f, 0.9f);
                    int $$12 = $$11 >> 16 & 0xFF;
                    int $$13 = $$11 >> 8 & 0xFF;
                    int $$14 = $$11 & 0xFF;
                    for (int $$15 = 0; $$15 < d.length; ++$$15) {
                        if (!$$7.a($$15)) continue;
                        ji $$16 = d[$$15];
                        $$10.a($$9, 8.0f, 8.0f, 8.0f).a($$12, $$13, $$14, 255).b($$16.j(), $$16.k(), $$16.l());
                        $$10.a($$9, (float)(8 - 16 * $$16.j()), (float)(8 - 16 * $$16.k()), (float)(8 - 16 * $$16.l())).a($$12, $$13, $$14, 255).b($$16.j(), $$16.k(), $$16.l());
                    }
                }
                if (this.q.C && !$$6.d().a()) {
                    fbm $$17 = $$1.getBuffer(gfh.y());
                    int $$18 = 0;
                    for (ji $$19 : d) {
                        for (ji $$20 : d) {
                            boolean $$21 = $$6.d().a($$19, $$20);
                            if ($$21) continue;
                            ++$$18;
                            $$17.a($$9, (float)(8 + 8 * $$19.j()), (float)(8 + 8 * $$19.k()), (float)(8 + 8 * $$19.l())).a(255, 0, 0, 255).b($$19.j(), $$19.k(), $$19.l());
                            $$17.a($$9, (float)(8 + 8 * $$20.j()), (float)(8 + 8 * $$20.k()), (float)(8 + 8 * $$20.l())).a(255, 0, 0, 255).b($$20.j(), $$20.k(), $$20.l());
                        }
                    }
                    if ($$18 > 0) {
                        fbm $$22 = $$1.getBuffer(gfh.B());
                        float $$23 = 0.5f;
                        float $$24 = 0.2f;
                        $$22.a($$9, 0.5f, 15.5f, 0.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 15.5f, 15.5f, 0.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 15.5f, 15.5f, 15.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 0.5f, 15.5f, 15.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 0.5f, 0.5f, 15.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 15.5f, 0.5f, 15.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 15.5f, 0.5f, 0.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 0.5f, 0.5f, 0.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 0.5f, 15.5f, 0.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 0.5f, 15.5f, 15.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 0.5f, 0.5f, 15.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 0.5f, 0.5f, 0.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 15.5f, 0.5f, 0.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 15.5f, 0.5f, 15.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 15.5f, 15.5f, 15.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 15.5f, 15.5f, 0.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 0.5f, 0.5f, 0.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 15.5f, 0.5f, 0.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 15.5f, 15.5f, 0.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 0.5f, 15.5f, 0.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 0.5f, 15.5f, 15.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 15.5f, 15.5f, 15.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 15.5f, 0.5f, 15.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                        $$22.a($$9, 0.5f, 0.5f, 15.5f).a(0.9f, 0.9f, 0.0f, 0.2f);
                    }
                }
                $$0.b();
            }
        }
        if (this.ak != null) {
            $$0.a();
            $$0.a((float)(this.am.x - $$2.b().c), (float)(this.am.y - $$2.b().d), (float)(this.am.z - $$2.b().e));
            Matrix4f $$25 = $$0.c().a();
            fbm $$26 = $$1.getBuffer(gfh.B());
            this.a($$26, $$25, 0, 1, 2, 3, 0, 1, 1);
            this.a($$26, $$25, 4, 5, 6, 7, 1, 0, 0);
            this.a($$26, $$25, 0, 1, 5, 4, 1, 1, 0);
            this.a($$26, $$25, 2, 3, 7, 6, 0, 0, 1);
            this.a($$26, $$25, 0, 4, 7, 3, 0, 1, 0);
            this.a($$26, $$25, 1, 5, 6, 2, 1, 0, 1);
            fbm $$27 = $$1.getBuffer(gfh.y());
            this.a($$27, $$25, 0);
            this.a($$27, $$25, 1);
            this.a($$27, $$25, 1);
            this.a($$27, $$25, 2);
            this.a($$27, $$25, 2);
            this.a($$27, $$25, 3);
            this.a($$27, $$25, 3);
            this.a($$27, $$25, 0);
            this.a($$27, $$25, 4);
            this.a($$27, $$25, 5);
            this.a($$27, $$25, 5);
            this.a($$27, $$25, 6);
            this.a($$27, $$25, 6);
            this.a($$27, $$25, 7);
            this.a($$27, $$25, 7);
            this.a($$27, $$25, 4);
            this.a($$27, $$25, 0);
            this.a($$27, $$25, 4);
            this.a($$27, $$25, 1);
            this.a($$27, $$25, 5);
            this.a($$27, $$25, 2);
            this.a($$27, $$25, 6);
            this.a($$27, $$25, 3);
            this.a($$27, $$25, 7);
            $$0.b();
        }
    }

    private void a(fbm $$0, Matrix4f $$1, int $$2) {
        $$0.a($$1, this.al[$$2].x(), this.al[$$2].y(), this.al[$$2].z()).a(-16777216).b(0.0f, 0.0f, -1.0f);
    }

    private void a(fbm $$0, Matrix4f $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, int $$8) {
        float $$9 = 0.25f;
        $$0.a($$1, this.al[$$2].x(), this.al[$$2].y(), this.al[$$2].z()).a((float)$$6, (float)$$7, (float)$$8, 0.25f);
        $$0.a($$1, this.al[$$3].x(), this.al[$$3].y(), this.al[$$3].z()).a((float)$$6, (float)$$7, (float)$$8, 0.25f);
        $$0.a($$1, this.al[$$4].x(), this.al[$$4].y(), this.al[$$4].z()).a((float)$$6, (float)$$7, (float)$$8, 0.25f);
        $$0.a($$1, this.al[$$5].x(), this.al[$$5].y(), this.al[$$5].z()).a((float)$$6, (float)$$7, (float)$$8, 0.25f);
    }

    public void m() {
        this.aj = true;
    }

    public void n() {
        this.ak = null;
    }

    public void o() {
        if (this.u.s().i()) {
            ++this.F;
        }
        if (this.F % 20 != 0) {
            return;
        }
        ObjectIterator $$0 = this.G.values().iterator();
        while ($$0.hasNext()) {
            apx $$1 = (apx)$$0.next();
            int $$2 = $$1.d();
            if (this.F - $$2 <= 400) continue;
            $$0.remove();
            this.a($$1);
        }
    }

    private void a(apx $$0) {
        long $$1 = $$0.b().a();
        Set $$2 = (Set)this.H.get($$1);
        $$2.remove($$0);
        if ($$2.isEmpty()) {
            this.H.remove($$1);
        }
    }

    private void b(fbi $$0) {
        RenderSystem.enableBlend();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(ges::r);
        RenderSystem.setShaderTexture(0, m);
        fbk $$1 = fbk.b();
        for (int $$2 = 0; $$2 < 6; ++$$2) {
            $$0.a();
            if ($$2 == 1) {
                $$0.a(a.b.rotationDegrees(90.0f));
            }
            if ($$2 == 2) {
                $$0.a(a.b.rotationDegrees(-90.0f));
            }
            if ($$2 == 3) {
                $$0.a(a.b.rotationDegrees(180.0f));
            }
            if ($$2 == 4) {
                $$0.a(a.f.rotationDegrees(90.0f));
            }
            if ($$2 == 5) {
                $$0.a(a.f.rotationDegrees(-90.0f));
            }
            Matrix4f $$3 = $$0.c().a();
            fbd $$4 = $$1.a(fbn.c.h, fbg.j);
            $$4.a($$3, -100.0f, -100.0f, -100.0f).a(0.0f, 0.0f).a(-14145496);
            $$4.a($$3, -100.0f, -100.0f, 100.0f).a(0.0f, 16.0f).a(-14145496);
            $$4.a($$3, 100.0f, -100.0f, 100.0f).a(16.0f, 16.0f).a(-14145496);
            $$4.a($$3, 100.0f, -100.0f, -100.0f).a(16.0f, 0.0f).a(-14145496);
            fbe.a($$4.b());
            $$0.b();
        }
        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
    }

    public void a(Matrix4f $$0, Matrix4f $$1, float $$2, ffy $$3, boolean $$4, Runnable $$5) {
        $$5.run();
        if ($$4) {
            return;
        }
        epg $$6 = $$3.k();
        if ($$6 == epg.c || $$6 == epg.a || this.b($$3)) {
            return;
        }
        fbi $$7 = new fbi();
        $$7.a($$0);
        if (this.q.r.d().c() == geo.d.c) {
            this.b($$7);
            return;
        }
        if (this.q.r.d().c() != geo.d.b) {
            return;
        }
        exc $$8 = this.u.a(this.q.j.l().b(), $$2);
        float $$9 = (float)$$8.c;
        float $$10 = (float)$$8.d;
        float $$11 = (float)$$8.e;
        ger.b();
        fbk $$12 = fbk.b();
        RenderSystem.depthMask(false);
        RenderSystem.setShaderColor($$9, $$10, $$11, 1.0f);
        gfn $$13 = RenderSystem.getShader();
        this.A.a();
        this.A.a($$7.c().a(), $$1, $$13);
        fbl.b();
        RenderSystem.enableBlend();
        float[] $$14 = this.u.d().a(this.u.f($$2), $$2);
        if ($$14 != null) {
            RenderSystem.setShader(ges::p);
            RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
            $$7.a();
            $$7.a(a.b.rotationDegrees(90.0f));
            float $$15 = ayo.a(this.u.a($$2)) < 0.0f ? 180.0f : 0.0f;
            $$7.a(a.f.rotationDegrees($$15));
            $$7.a(a.f.rotationDegrees(90.0f));
            float $$16 = $$14[0];
            float $$17 = $$14[1];
            float $$18 = $$14[2];
            Matrix4f $$19 = $$7.c().a();
            fbd $$20 = $$12.a(fbn.c.g, fbg.f);
            $$20.a($$19, 0.0f, 100.0f, 0.0f).a($$16, $$17, $$18, $$14[3]);
            int $$21 = 16;
            for (int $$22 = 0; $$22 <= 16; ++$$22) {
                float $$23 = (float)$$22 * ((float)Math.PI * 2) / 16.0f;
                float $$24 = ayo.a($$23);
                float $$25 = ayo.b($$23);
                $$20.a($$19, $$24 * 120.0f, $$25 * 120.0f, -$$25 * 40.0f * $$14[3]).a($$14[0], $$14[1], $$14[2], 0.0f);
            }
            fbe.a($$20.b());
            $$7.b();
        }
        RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        $$7.a();
        float $$26 = 1.0f - this.u.d($$2);
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, $$26);
        $$7.a(a.d.rotationDegrees(-90.0f));
        $$7.a(a.b.rotationDegrees(this.u.f($$2) * 360.0f));
        Matrix4f $$27 = $$7.c().a();
        float $$28 = 30.0f;
        RenderSystem.setShader(ges::q);
        RenderSystem.setShaderTexture(0, l);
        fbd $$29 = $$12.a(fbn.c.h, fbg.i);
        $$29.a($$27, -$$28, 100.0f, -$$28).a(0.0f, 0.0f);
        $$29.a($$27, $$28, 100.0f, -$$28).a(1.0f, 0.0f);
        $$29.a($$27, $$28, 100.0f, $$28).a(1.0f, 1.0f);
        $$29.a($$27, -$$28, 100.0f, $$28).a(0.0f, 1.0f);
        fbe.a($$29.b());
        $$28 = 20.0f;
        RenderSystem.setShaderTexture(0, k);
        int $$30 = this.u.ar();
        int $$31 = $$30 % 4;
        int $$32 = $$30 / 4 % 2;
        float $$33 = (float)($$31 + 0) / 4.0f;
        float $$34 = (float)($$32 + 0) / 2.0f;
        float $$35 = (float)($$31 + 1) / 4.0f;
        float $$36 = (float)($$32 + 1) / 2.0f;
        $$29 = $$12.a(fbn.c.h, fbg.i);
        $$29.a($$27, -$$28, -100.0f, $$28).a($$35, $$36);
        $$29.a($$27, $$28, -100.0f, $$28).a($$33, $$36);
        $$29.a($$27, $$28, -100.0f, -$$28).a($$33, $$34);
        $$29.a($$27, -$$28, -100.0f, -$$28).a($$35, $$34);
        fbe.a($$29.b());
        float $$37 = this.u.i($$2) * $$26;
        if ($$37 > 0.0f) {
            RenderSystem.setShaderColor($$37, $$37, $$37, $$37);
            ger.a();
            this.z.a();
            this.z.a($$7.c().a(), $$1, ges.o());
            fbl.b();
            $$5.run();
        }
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
        $$7.b();
        RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
        double $$38 = this.q.s.k((float)$$2).d - this.u.k().a(this.u);
        if ($$38 < 0.0) {
            $$7.a();
            $$7.a(0.0f, 12.0f, 0.0f);
            this.B.a();
            this.B.a($$7.c().a(), $$1, $$13);
            fbl.b();
            $$7.b();
        }
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        RenderSystem.depthMask(true);
    }

    private boolean b(ffy $$0) {
        bsr bsr2 = $$0.g();
        if (bsr2 instanceof btn) {
            btn $$1 = (btn)bsr2;
            return $$1.b(bsb.o) || $$1.b(bsb.G);
        }
        return false;
    }

    public void a(fbi $$0, Matrix4f $$1, Matrix4f $$2, float $$3, double $$4, double $$5, double $$6) {
        float $$7 = this.u.d().a();
        if (Float.isNaN($$7)) {
            return;
        }
        float $$8 = 12.0f;
        float $$9 = 4.0f;
        double $$10 = 2.0E-4;
        double $$11 = ((float)this.F + $$3) * 0.03f;
        double $$12 = ($$4 + $$11) / 12.0;
        double $$13 = $$7 - (float)$$5 + 0.33f;
        double $$14 = $$6 / 12.0 + (double)0.33f;
        $$12 -= (double)(ayo.a($$12 / 2048.0) * 2048);
        $$14 -= (double)(ayo.a($$14 / 2048.0) * 2048);
        float $$15 = (float)($$12 - (double)ayo.a($$12));
        float $$16 = (float)($$13 / 4.0 - (double)ayo.a($$13 / 4.0)) * 4.0f;
        float $$17 = (float)($$14 - (double)ayo.a($$14));
        exc $$18 = this.u.h($$3);
        int $$19 = (int)Math.floor($$12);
        int $$20 = (int)Math.floor($$13 / 4.0);
        int $$21 = (int)Math.floor($$14);
        if ($$19 != this.Z || $$20 != this.aa || $$21 != this.ab || this.q.m.az() != this.ad || this.ac.g($$18) > 2.0E-4) {
            this.Z = $$19;
            this.aa = $$20;
            this.ab = $$21;
            this.ac = $$18;
            this.ad = this.q.m.az();
            this.C = true;
        }
        if (this.C) {
            this.C = false;
            if (this.D != null) {
                this.D.close();
            }
            this.D = new fbl(fbl.a.a);
            this.D.a();
            this.D.a(this.a(fbk.b(), $$12, $$13, $$14, $$18));
            fbl.b();
        }
        ger.b();
        $$0.a();
        $$0.a($$1);
        $$0.b(12.0f, 1.0f, 12.0f);
        $$0.a(-$$15, $$16, -$$17);
        if (this.D != null) {
            int $$22;
            this.D.a();
            for (int $$23 = $$22 = this.ad == fgb.c ? 0 : 1; $$23 < 2; ++$$23) {
                gfh $$24 = $$23 == 0 ? gfh.x() : gfh.w();
                $$24.a();
                gfn $$25 = RenderSystem.getShader();
                this.D.a($$0.c().a(), $$2, $$25);
                $$24.b();
            }
            fbl.b();
        }
        $$0.b();
    }

    private fbh a(fbk $$0, double $$1, double $$2, double $$3, exc $$4) {
        float $$5 = 4.0f;
        float $$6 = 0.00390625f;
        int $$7 = 8;
        int $$8 = 4;
        float $$9 = 9.765625E-4f;
        float $$10 = (float)ayo.a($$1) * 0.00390625f;
        float $$11 = (float)ayo.a($$3) * 0.00390625f;
        float $$12 = (float)$$4.c;
        float $$13 = (float)$$4.d;
        float $$14 = (float)$$4.e;
        float $$15 = $$12 * 0.9f;
        float $$16 = $$13 * 0.9f;
        float $$17 = $$14 * 0.9f;
        float $$18 = $$12 * 0.7f;
        float $$19 = $$13 * 0.7f;
        float $$20 = $$14 * 0.7f;
        float $$21 = $$12 * 0.8f;
        float $$22 = $$13 * 0.8f;
        float $$23 = $$14 * 0.8f;
        fbd $$24 = $$0.a(fbn.c.h, fbg.m);
        float $$25 = (float)Math.floor($$2 / 4.0) * 4.0f;
        if (this.ad == fgb.c) {
            for (int $$26 = -3; $$26 <= 4; ++$$26) {
                for (int $$27 = -3; $$27 <= 4; ++$$27) {
                    float $$28 = $$26 * 8;
                    float $$29 = $$27 * 8;
                    if ($$25 > -5.0f) {
                        $$24.a($$28 + 0.0f, $$25 + 0.0f, $$29 + 8.0f).a(($$28 + 0.0f) * 0.00390625f + $$10, ($$29 + 8.0f) * 0.00390625f + $$11).a($$18, $$19, $$20, 0.8f).b(0.0f, -1.0f, 0.0f);
                        $$24.a($$28 + 8.0f, $$25 + 0.0f, $$29 + 8.0f).a(($$28 + 8.0f) * 0.00390625f + $$10, ($$29 + 8.0f) * 0.00390625f + $$11).a($$18, $$19, $$20, 0.8f).b(0.0f, -1.0f, 0.0f);
                        $$24.a($$28 + 8.0f, $$25 + 0.0f, $$29 + 0.0f).a(($$28 + 8.0f) * 0.00390625f + $$10, ($$29 + 0.0f) * 0.00390625f + $$11).a($$18, $$19, $$20, 0.8f).b(0.0f, -1.0f, 0.0f);
                        $$24.a($$28 + 0.0f, $$25 + 0.0f, $$29 + 0.0f).a(($$28 + 0.0f) * 0.00390625f + $$10, ($$29 + 0.0f) * 0.00390625f + $$11).a($$18, $$19, $$20, 0.8f).b(0.0f, -1.0f, 0.0f);
                    }
                    if ($$25 <= 5.0f) {
                        $$24.a($$28 + 0.0f, $$25 + 4.0f - 9.765625E-4f, $$29 + 8.0f).a(($$28 + 0.0f) * 0.00390625f + $$10, ($$29 + 8.0f) * 0.00390625f + $$11).a($$12, $$13, $$14, 0.8f).b(0.0f, 1.0f, 0.0f);
                        $$24.a($$28 + 8.0f, $$25 + 4.0f - 9.765625E-4f, $$29 + 8.0f).a(($$28 + 8.0f) * 0.00390625f + $$10, ($$29 + 8.0f) * 0.00390625f + $$11).a($$12, $$13, $$14, 0.8f).b(0.0f, 1.0f, 0.0f);
                        $$24.a($$28 + 8.0f, $$25 + 4.0f - 9.765625E-4f, $$29 + 0.0f).a(($$28 + 8.0f) * 0.00390625f + $$10, ($$29 + 0.0f) * 0.00390625f + $$11).a($$12, $$13, $$14, 0.8f).b(0.0f, 1.0f, 0.0f);
                        $$24.a($$28 + 0.0f, $$25 + 4.0f - 9.765625E-4f, $$29 + 0.0f).a(($$28 + 0.0f) * 0.00390625f + $$10, ($$29 + 0.0f) * 0.00390625f + $$11).a($$12, $$13, $$14, 0.8f).b(0.0f, 1.0f, 0.0f);
                    }
                    if ($$26 > -1) {
                        for (int $$30 = 0; $$30 < 8; ++$$30) {
                            $$24.a($$28 + (float)$$30 + 0.0f, $$25 + 0.0f, $$29 + 8.0f).a(($$28 + (float)$$30 + 0.5f) * 0.00390625f + $$10, ($$29 + 8.0f) * 0.00390625f + $$11).a($$15, $$16, $$17, 0.8f).b(-1.0f, 0.0f, 0.0f);
                            $$24.a($$28 + (float)$$30 + 0.0f, $$25 + 4.0f, $$29 + 8.0f).a(($$28 + (float)$$30 + 0.5f) * 0.00390625f + $$10, ($$29 + 8.0f) * 0.00390625f + $$11).a($$15, $$16, $$17, 0.8f).b(-1.0f, 0.0f, 0.0f);
                            $$24.a($$28 + (float)$$30 + 0.0f, $$25 + 4.0f, $$29 + 0.0f).a(($$28 + (float)$$30 + 0.5f) * 0.00390625f + $$10, ($$29 + 0.0f) * 0.00390625f + $$11).a($$15, $$16, $$17, 0.8f).b(-1.0f, 0.0f, 0.0f);
                            $$24.a($$28 + (float)$$30 + 0.0f, $$25 + 0.0f, $$29 + 0.0f).a(($$28 + (float)$$30 + 0.5f) * 0.00390625f + $$10, ($$29 + 0.0f) * 0.00390625f + $$11).a($$15, $$16, $$17, 0.8f).b(-1.0f, 0.0f, 0.0f);
                        }
                    }
                    if ($$26 <= 1) {
                        for (int $$31 = 0; $$31 < 8; ++$$31) {
                            $$24.a($$28 + (float)$$31 + 1.0f - 9.765625E-4f, $$25 + 0.0f, $$29 + 8.0f).a(($$28 + (float)$$31 + 0.5f) * 0.00390625f + $$10, ($$29 + 8.0f) * 0.00390625f + $$11).a($$15, $$16, $$17, 0.8f).b(1.0f, 0.0f, 0.0f);
                            $$24.a($$28 + (float)$$31 + 1.0f - 9.765625E-4f, $$25 + 4.0f, $$29 + 8.0f).a(($$28 + (float)$$31 + 0.5f) * 0.00390625f + $$10, ($$29 + 8.0f) * 0.00390625f + $$11).a($$15, $$16, $$17, 0.8f).b(1.0f, 0.0f, 0.0f);
                            $$24.a($$28 + (float)$$31 + 1.0f - 9.765625E-4f, $$25 + 4.0f, $$29 + 0.0f).a(($$28 + (float)$$31 + 0.5f) * 0.00390625f + $$10, ($$29 + 0.0f) * 0.00390625f + $$11).a($$15, $$16, $$17, 0.8f).b(1.0f, 0.0f, 0.0f);
                            $$24.a($$28 + (float)$$31 + 1.0f - 9.765625E-4f, $$25 + 0.0f, $$29 + 0.0f).a(($$28 + (float)$$31 + 0.5f) * 0.00390625f + $$10, ($$29 + 0.0f) * 0.00390625f + $$11).a($$15, $$16, $$17, 0.8f).b(1.0f, 0.0f, 0.0f);
                        }
                    }
                    if ($$27 > -1) {
                        for (int $$32 = 0; $$32 < 8; ++$$32) {
                            $$24.a($$28 + 0.0f, $$25 + 4.0f, $$29 + (float)$$32 + 0.0f).a(($$28 + 0.0f) * 0.00390625f + $$10, ($$29 + (float)$$32 + 0.5f) * 0.00390625f + $$11).a($$21, $$22, $$23, 0.8f).b(0.0f, 0.0f, -1.0f);
                            $$24.a($$28 + 8.0f, $$25 + 4.0f, $$29 + (float)$$32 + 0.0f).a(($$28 + 8.0f) * 0.00390625f + $$10, ($$29 + (float)$$32 + 0.5f) * 0.00390625f + $$11).a($$21, $$22, $$23, 0.8f).b(0.0f, 0.0f, -1.0f);
                            $$24.a($$28 + 8.0f, $$25 + 0.0f, $$29 + (float)$$32 + 0.0f).a(($$28 + 8.0f) * 0.00390625f + $$10, ($$29 + (float)$$32 + 0.5f) * 0.00390625f + $$11).a($$21, $$22, $$23, 0.8f).b(0.0f, 0.0f, -1.0f);
                            $$24.a($$28 + 0.0f, $$25 + 0.0f, $$29 + (float)$$32 + 0.0f).a(($$28 + 0.0f) * 0.00390625f + $$10, ($$29 + (float)$$32 + 0.5f) * 0.00390625f + $$11).a($$21, $$22, $$23, 0.8f).b(0.0f, 0.0f, -1.0f);
                        }
                    }
                    if ($$27 > 1) continue;
                    for (int $$33 = 0; $$33 < 8; ++$$33) {
                        $$24.a($$28 + 0.0f, $$25 + 4.0f, $$29 + (float)$$33 + 1.0f - 9.765625E-4f).a(($$28 + 0.0f) * 0.00390625f + $$10, ($$29 + (float)$$33 + 0.5f) * 0.00390625f + $$11).a($$21, $$22, $$23, 0.8f).b(0.0f, 0.0f, 1.0f);
                        $$24.a($$28 + 8.0f, $$25 + 4.0f, $$29 + (float)$$33 + 1.0f - 9.765625E-4f).a(($$28 + 8.0f) * 0.00390625f + $$10, ($$29 + (float)$$33 + 0.5f) * 0.00390625f + $$11).a($$21, $$22, $$23, 0.8f).b(0.0f, 0.0f, 1.0f);
                        $$24.a($$28 + 8.0f, $$25 + 0.0f, $$29 + (float)$$33 + 1.0f - 9.765625E-4f).a(($$28 + 8.0f) * 0.00390625f + $$10, ($$29 + (float)$$33 + 0.5f) * 0.00390625f + $$11).a($$21, $$22, $$23, 0.8f).b(0.0f, 0.0f, 1.0f);
                        $$24.a($$28 + 0.0f, $$25 + 0.0f, $$29 + (float)$$33 + 1.0f - 9.765625E-4f).a(($$28 + 0.0f) * 0.00390625f + $$10, ($$29 + (float)$$33 + 0.5f) * 0.00390625f + $$11).a($$21, $$22, $$23, 0.8f).b(0.0f, 0.0f, 1.0f);
                    }
                }
            }
        } else {
            boolean $$34 = true;
            int $$35 = 32;
            for (int $$36 = -32; $$36 < 32; $$36 += 32) {
                for (int $$37 = -32; $$37 < 32; $$37 += 32) {
                    $$24.a($$36 + 0, $$25, $$37 + 32).a((float)($$36 + 0) * 0.00390625f + $$10, (float)($$37 + 32) * 0.00390625f + $$11).a($$12, $$13, $$14, 0.8f).b(0.0f, -1.0f, 0.0f);
                    $$24.a($$36 + 32, $$25, $$37 + 32).a((float)($$36 + 32) * 0.00390625f + $$10, (float)($$37 + 32) * 0.00390625f + $$11).a($$12, $$13, $$14, 0.8f).b(0.0f, -1.0f, 0.0f);
                    $$24.a($$36 + 32, $$25, $$37 + 0).a((float)($$36 + 32) * 0.00390625f + $$10, (float)($$37 + 0) * 0.00390625f + $$11).a($$12, $$13, $$14, 0.8f).b(0.0f, -1.0f, 0.0f);
                    $$24.a($$36 + 0, $$25, $$37 + 0).a((float)($$36 + 0) * 0.00390625f + $$10, (float)($$37 + 0) * 0.00390625f + $$11).a($$12, $$13, $$14, 0.8f).b(0.0f, -1.0f, 0.0f);
                }
            }
        }
        return $$24.b();
    }

    private void c(ffy $$0) {
        this.q.aH().a("populate_sections_to_compile");
        eot $$1 = this.u.y_();
        ghy $$2 = new ghy();
        jd $$3 = $$0.c();
        ArrayList $$4 = Lists.newArrayList();
        for (gia.b $$5 : this.w) {
            kf $$6 = kf.a($$5.f());
            if (!$$5.h() || !$$1.a($$6)) continue;
            boolean $$7 = false;
            if (this.q.m.l().c() == fgv.c) {
                jd $$8 = $$5.f().b(8, 8, 8);
                $$7 = $$8.j($$3) < 768.0 || $$5.i();
            } else if (this.q.m.l().c() == fgv.b) {
                $$7 = $$5.i();
            }
            if ($$7) {
                this.q.aH().a("build_near_sync");
                this.ae.a($$5, $$2);
                $$5.g();
                this.q.aH().c();
                continue;
            }
            $$4.add($$5);
        }
        this.q.aH().b("upload");
        this.ae.f();
        this.q.aH().b("schedule_async_compile");
        for (gia.b $$9 : $$4) {
            $$9.a(this.ae, $$2);
            $$9.g();
        }
        this.q.aH().c();
    }

    private void d(ffy $$0) {
        fbh $$34;
        dut $$1 = this.u.C_();
        double $$2 = this.q.m.aE() * 16;
        if ($$0.b().c < $$1.g() - $$2 && $$0.b().c > $$1.e() + $$2 && $$0.b().e < $$1.h() - $$2 && $$0.b().e > $$1.f() + $$2) {
            return;
        }
        double $$3 = 1.0 - $$1.b($$0.b().c, $$0.b().e) / $$2;
        $$3 = Math.pow($$3, 4.0);
        $$3 = ayo.a($$3, 0.0, 1.0);
        double $$4 = $$0.b().c;
        double $$5 = $$0.b().e;
        double $$6 = this.q.j.g();
        RenderSystem.enableBlend();
        RenderSystem.enableDepthTest();
        RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        RenderSystem.setShaderTexture(0, n);
        RenderSystem.depthMask(fgo.O());
        int $$7 = $$1.d().a();
        float $$8 = (float)($$7 >> 16 & 0xFF) / 255.0f;
        float $$9 = (float)($$7 >> 8 & 0xFF) / 255.0f;
        float $$10 = (float)($$7 & 0xFF) / 255.0f;
        RenderSystem.setShaderColor($$8, $$9, $$10, (float)$$3);
        RenderSystem.setShader(ges::q);
        RenderSystem.polygonOffset(-3.0f, -3.0f);
        RenderSystem.enablePolygonOffset();
        RenderSystem.disableCull();
        float $$11 = (float)(ad.c() % 3000L) / 3000.0f;
        float $$12 = (float)(-ayo.e($$0.b().d * 0.5));
        float $$13 = $$12 + (float)$$6;
        fbd $$14 = fbk.b().a(fbn.c.h, fbg.i);
        double $$15 = Math.max((double)ayo.a($$5 - $$2), $$1.f());
        double $$16 = Math.min((double)ayo.c($$5 + $$2), $$1.h());
        float $$17 = (float)(ayo.a($$15) & 1) * 0.5f;
        if ($$4 > $$1.g() - $$2) {
            float $$18 = $$17;
            double $$19 = $$15;
            while ($$19 < $$16) {
                double $$20 = Math.min(1.0, $$16 - $$19);
                float $$21 = (float)$$20 * 0.5f;
                $$14.a((float)($$1.g() - $$4), (float)(-$$6), (float)($$19 - $$5)).a($$11 - $$18, $$11 + $$13);
                $$14.a((float)($$1.g() - $$4), (float)(-$$6), (float)($$19 + $$20 - $$5)).a($$11 - ($$21 + $$18), $$11 + $$13);
                $$14.a((float)($$1.g() - $$4), (float)$$6, (float)($$19 + $$20 - $$5)).a($$11 - ($$21 + $$18), $$11 + $$12);
                $$14.a((float)($$1.g() - $$4), (float)$$6, (float)($$19 - $$5)).a($$11 - $$18, $$11 + $$12);
                $$19 += 1.0;
                $$18 += 0.5f;
            }
        }
        if ($$4 < $$1.e() + $$2) {
            float $$22 = $$17;
            double $$23 = $$15;
            while ($$23 < $$16) {
                double $$24 = Math.min(1.0, $$16 - $$23);
                float $$25 = (float)$$24 * 0.5f;
                $$14.a((float)($$1.e() - $$4), (float)(-$$6), (float)($$23 - $$5)).a($$11 + $$22, $$11 + $$13);
                $$14.a((float)($$1.e() - $$4), (float)(-$$6), (float)($$23 + $$24 - $$5)).a($$11 + $$25 + $$22, $$11 + $$13);
                $$14.a((float)($$1.e() - $$4), (float)$$6, (float)($$23 + $$24 - $$5)).a($$11 + $$25 + $$22, $$11 + $$12);
                $$14.a((float)($$1.e() - $$4), (float)$$6, (float)($$23 - $$5)).a($$11 + $$22, $$11 + $$12);
                $$23 += 1.0;
                $$22 += 0.5f;
            }
        }
        $$15 = Math.max((double)ayo.a($$4 - $$2), $$1.e());
        $$16 = Math.min((double)ayo.c($$4 + $$2), $$1.g());
        $$17 = (float)(ayo.a($$15) & 1) * 0.5f;
        if ($$5 > $$1.h() - $$2) {
            float $$26 = $$17;
            double $$27 = $$15;
            while ($$27 < $$16) {
                double $$28 = Math.min(1.0, $$16 - $$27);
                float $$29 = (float)$$28 * 0.5f;
                $$14.a((float)($$27 - $$4), (float)(-$$6), (float)($$1.h() - $$5)).a($$11 + $$26, $$11 + $$13);
                $$14.a((float)($$27 + $$28 - $$4), (float)(-$$6), (float)($$1.h() - $$5)).a($$11 + $$29 + $$26, $$11 + $$13);
                $$14.a((float)($$27 + $$28 - $$4), (float)$$6, (float)($$1.h() - $$5)).a($$11 + $$29 + $$26, $$11 + $$12);
                $$14.a((float)($$27 - $$4), (float)$$6, (float)($$1.h() - $$5)).a($$11 + $$26, $$11 + $$12);
                $$27 += 1.0;
                $$26 += 0.5f;
            }
        }
        if ($$5 < $$1.f() + $$2) {
            float $$30 = $$17;
            double $$31 = $$15;
            while ($$31 < $$16) {
                double $$32 = Math.min(1.0, $$16 - $$31);
                float $$33 = (float)$$32 * 0.5f;
                $$14.a((float)($$31 - $$4), (float)(-$$6), (float)($$1.f() - $$5)).a($$11 - $$30, $$11 + $$13);
                $$14.a((float)($$31 + $$32 - $$4), (float)(-$$6), (float)($$1.f() - $$5)).a($$11 - ($$33 + $$30), $$11 + $$13);
                $$14.a((float)($$31 + $$32 - $$4), (float)$$6, (float)($$1.f() - $$5)).a($$11 - ($$33 + $$30), $$11 + $$12);
                $$14.a((float)($$31 - $$4), (float)$$6, (float)($$1.f() - $$5)).a($$11 - $$30, $$11 + $$12);
                $$31 += 1.0;
                $$30 += 0.5f;
            }
        }
        if (($$34 = $$14.a()) != null) {
            fbe.a($$34);
        }
        RenderSystem.enableCull();
        RenderSystem.polygonOffset(0.0f, 0.0f);
        RenderSystem.disablePolygonOffset();
        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        RenderSystem.depthMask(true);
    }

    private void a(fbi $$0, fbm $$1, bsr $$2, double $$3, double $$4, double $$5, jd $$6, dtc $$7) {
        gex.a($$0, $$1, $$7.a((dcc)this.u, $$6, exh.a($$2)), (double)$$6.u() - $$3, (double)$$6.v() - $$4, (double)$$6.w() - $$5, 0.0f, 0.0f, 0.0f, 0.4f);
    }

    private static exc a(float $$0) {
        float $$1 = 5.99999f;
        int $$2 = (int)(ayo.a($$0, 0.0f, 1.0f) * 5.99999f);
        float $$3 = $$0 * 5.99999f - (float)$$2;
        return switch ($$2) {
            case 0 -> new exc(1.0, $$3, 0.0);
            case 1 -> new exc(1.0f - $$3, 1.0, 0.0);
            case 2 -> new exc(0.0, 1.0, $$3);
            case 3 -> new exc(0.0, 1.0 - (double)$$3, 1.0);
            case 4 -> new exc($$3, 0.0, 1.0);
            case 5 -> new exc(1.0, 0.0, 1.0 - (double)$$3);
            default -> throw new IllegalStateException("Unexpected value: " + $$2);
        };
    }

    private static exc a(float $$0, float $$1, float $$2, float $$3) {
        exc $$4 = gex.a($$3).a((double)$$0);
        exc $$5 = gex.a(($$3 + 0.33333334f) % 1.0f).a((double)$$1);
        exc $$6 = gex.a(($$3 + 0.6666667f) % 1.0f).a((double)$$2);
        exc $$7 = $$4.e($$5).e($$6);
        double $$8 = Math.max(Math.max(1.0, $$7.c), Math.max($$7.d, $$7.e));
        return new exc($$7.c / $$8, $$7.d / $$8, $$7.e / $$8);
    }

    public static void a(fbi $$0, fbm $$1, exv $$2, double $$3, double $$4, double $$5, float $$6, float $$7, float $$8, float $$9, boolean $$10) {
        List<ewx> $$11 = $$2.e();
        if ($$11.isEmpty()) {
            return;
        }
        int $$12 = $$10 ? $$11.size() : $$11.size() * 8;
        gex.a($$0, $$1, exs.a($$11.get(0)), $$3, $$4, $$5, $$6, $$7, $$8, $$9);
        for (int $$13 = 1; $$13 < $$11.size(); ++$$13) {
            ewx $$14 = $$11.get($$13);
            float $$15 = (float)$$13 / (float)$$12;
            exc $$16 = gex.a($$6, $$7, $$8, $$15);
            gex.a($$0, $$1, exs.a($$14), $$3, $$4, $$5, (float)$$16.c, (float)$$16.d, (float)$$16.e, $$9);
        }
    }

    private static void a(fbi $$0, fbm $$1, exv $$2, double $$3, double $$4, double $$5, float $$6, float $$7, float $$8, float $$92) {
        fbi.a $$102 = $$0.c();
        $$2.a((double $$9, double $$10, double $$11, double $$12, double $$13, double $$14) -> {
            float $$15 = (float)($$12 - $$9);
            float $$16 = (float)($$13 - $$10);
            float $$17 = (float)($$14 - $$11);
            float $$18 = ayo.c($$15 * $$15 + $$16 * $$16 + $$17 * $$17);
            $$1.a($$102, (float)($$9 + $$3), (float)($$10 + $$4), (float)($$11 + $$5)).a($$6, $$7, $$8, $$92).b($$102, $$15 /= $$18, $$16 /= $$18, $$17 /= $$18);
            $$1.a($$102, (float)($$12 + $$3), (float)($$13 + $$4), (float)($$14 + $$5)).a($$6, $$7, $$8, $$92).b($$102, $$15, $$16, $$17);
        });
    }

    public static void a(fbm $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6, float $$7, float $$8, float $$9, float $$10) {
        gex.a(new fbi(), $$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8, $$9, $$10, $$7, $$8, $$9);
    }

    public static void a(fbi $$0, fbm $$1, ewx $$2, float $$3, float $$4, float $$5, float $$6) {
        gex.a($$0, $$1, $$2.a, $$2.b, $$2.c, $$2.d, $$2.e, $$2.f, $$3, $$4, $$5, $$6, $$3, $$4, $$5);
    }

    public static void a(fbi $$0, fbm $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7, float $$8, float $$9, float $$10, float $$11) {
        gex.a($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8, $$9, $$10, $$11, $$8, $$9, $$10);
    }

    public static void a(fbi $$0, fbm $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7, float $$8, float $$9, float $$10, float $$11, float $$12, float $$13, float $$14) {
        fbi.a $$15 = $$0.c();
        float $$16 = (float)$$2;
        float $$17 = (float)$$3;
        float $$18 = (float)$$4;
        float $$19 = (float)$$5;
        float $$20 = (float)$$6;
        float $$21 = (float)$$7;
        $$1.a($$15, $$16, $$17, $$18).a($$8, $$13, $$14, $$11).b($$15, 1.0f, 0.0f, 0.0f);
        $$1.a($$15, $$19, $$17, $$18).a($$8, $$13, $$14, $$11).b($$15, 1.0f, 0.0f, 0.0f);
        $$1.a($$15, $$16, $$17, $$18).a($$12, $$9, $$14, $$11).b($$15, 0.0f, 1.0f, 0.0f);
        $$1.a($$15, $$16, $$20, $$18).a($$12, $$9, $$14, $$11).b($$15, 0.0f, 1.0f, 0.0f);
        $$1.a($$15, $$16, $$17, $$18).a($$12, $$13, $$10, $$11).b($$15, 0.0f, 0.0f, 1.0f);
        $$1.a($$15, $$16, $$17, $$21).a($$12, $$13, $$10, $$11).b($$15, 0.0f, 0.0f, 1.0f);
        $$1.a($$15, $$19, $$17, $$18).a($$8, $$9, $$10, $$11).b($$15, 0.0f, 1.0f, 0.0f);
        $$1.a($$15, $$19, $$20, $$18).a($$8, $$9, $$10, $$11).b($$15, 0.0f, 1.0f, 0.0f);
        $$1.a($$15, $$19, $$20, $$18).a($$8, $$9, $$10, $$11).b($$15, -1.0f, 0.0f, 0.0f);
        $$1.a($$15, $$16, $$20, $$18).a($$8, $$9, $$10, $$11).b($$15, -1.0f, 0.0f, 0.0f);
        $$1.a($$15, $$16, $$20, $$18).a($$8, $$9, $$10, $$11).b($$15, 0.0f, 0.0f, 1.0f);
        $$1.a($$15, $$16, $$20, $$21).a($$8, $$9, $$10, $$11).b($$15, 0.0f, 0.0f, 1.0f);
        $$1.a($$15, $$16, $$20, $$21).a($$8, $$9, $$10, $$11).b($$15, 0.0f, -1.0f, 0.0f);
        $$1.a($$15, $$16, $$17, $$21).a($$8, $$9, $$10, $$11).b($$15, 0.0f, -1.0f, 0.0f);
        $$1.a($$15, $$16, $$17, $$21).a($$8, $$9, $$10, $$11).b($$15, 1.0f, 0.0f, 0.0f);
        $$1.a($$15, $$19, $$17, $$21).a($$8, $$9, $$10, $$11).b($$15, 1.0f, 0.0f, 0.0f);
        $$1.a($$15, $$19, $$17, $$21).a($$8, $$9, $$10, $$11).b($$15, 0.0f, 0.0f, -1.0f);
        $$1.a($$15, $$19, $$17, $$18).a($$8, $$9, $$10, $$11).b($$15, 0.0f, 0.0f, -1.0f);
        $$1.a($$15, $$16, $$20, $$21).a($$8, $$9, $$10, $$11).b($$15, 1.0f, 0.0f, 0.0f);
        $$1.a($$15, $$19, $$20, $$21).a($$8, $$9, $$10, $$11).b($$15, 1.0f, 0.0f, 0.0f);
        $$1.a($$15, $$19, $$17, $$21).a($$8, $$9, $$10, $$11).b($$15, 0.0f, 1.0f, 0.0f);
        $$1.a($$15, $$19, $$20, $$21).a($$8, $$9, $$10, $$11).b($$15, 0.0f, 1.0f, 0.0f);
        $$1.a($$15, $$19, $$20, $$18).a($$8, $$9, $$10, $$11).b($$15, 0.0f, 0.0f, 1.0f);
        $$1.a($$15, $$19, $$20, $$21).a($$8, $$9, $$10, $$11).b($$15, 0.0f, 0.0f, 1.0f);
    }

    public static void b(fbi $$0, fbm $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7, float $$8, float $$9, float $$10, float $$11) {
        gex.a($$0, $$1, (float)$$2, (float)$$3, (float)$$4, (float)$$5, (float)$$6, (float)$$7, $$8, $$9, $$10, $$11);
    }

    public static void a(fbi $$0, fbm $$1, float $$2, float $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9, float $$10, float $$11) {
        Matrix4f $$12 = $$0.c().a();
        $$1.a($$12, $$2, $$3, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$3, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$3, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$3, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$6, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$6, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$6, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$3, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$6, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$3, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$3, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$3, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$6, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$6, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$6, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$3, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$6, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$3, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$3, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$3, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$3, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$3, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$3, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$6, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$6, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$2, $$6, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$6, $$4).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$6, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$6, $$7).a($$8, $$9, $$10, $$11);
        $$1.a($$12, $$5, $$6, $$7).a($$8, $$9, $$10, $$11);
    }

    public static void a(fbi $$0, fbm $$1, ji $$2, float $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9, float $$10, float $$11, float $$12) {
        Matrix4f $$13 = $$0.c().a();
        switch ($$2) {
            case a: {
                $$1.a($$13, $$3, $$4, $$5).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$6, $$4, $$5).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$6, $$4, $$8).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$3, $$4, $$8).a($$9, $$10, $$11, $$12);
                break;
            }
            case b: {
                $$1.a($$13, $$3, $$7, $$5).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$3, $$7, $$8).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$6, $$7, $$8).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$6, $$7, $$5).a($$9, $$10, $$11, $$12);
                break;
            }
            case c: {
                $$1.a($$13, $$3, $$4, $$5).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$3, $$7, $$5).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$6, $$7, $$5).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$6, $$4, $$5).a($$9, $$10, $$11, $$12);
                break;
            }
            case d: {
                $$1.a($$13, $$3, $$4, $$8).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$6, $$4, $$8).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$6, $$7, $$8).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$3, $$7, $$8).a($$9, $$10, $$11, $$12);
                break;
            }
            case e: {
                $$1.a($$13, $$3, $$4, $$5).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$3, $$4, $$8).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$3, $$7, $$8).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$3, $$7, $$5).a($$9, $$10, $$11, $$12);
                break;
            }
            case f: {
                $$1.a($$13, $$6, $$4, $$5).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$6, $$7, $$5).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$6, $$7, $$8).a($$9, $$10, $$11, $$12);
                $$1.a($$13, $$6, $$4, $$8).a($$9, $$10, $$11, $$12);
            }
        }
    }

    public void a(dcc $$0, jd $$1, dtc $$2, dtc $$3, int $$4) {
        this.a($$1, ($$4 & 8) != 0);
    }

    private void a(jd $$0, boolean $$1) {
        for (int $$2 = $$0.w() - 1; $$2 <= $$0.w() + 1; ++$$2) {
            for (int $$3 = $$0.u() - 1; $$3 <= $$0.u() + 1; ++$$3) {
                for (int $$4 = $$0.v() - 1; $$4 <= $$0.v() + 1; ++$$4) {
                    this.a(kf.a($$3), kf.a($$4), kf.a($$2), $$1);
                }
            }
        }
    }

    public void a(int $$0, int $$1, int $$2, int $$3, int $$4, int $$5) {
        for (int $$6 = $$2 - 1; $$6 <= $$5 + 1; ++$$6) {
            for (int $$7 = $$0 - 1; $$7 <= $$3 + 1; ++$$7) {
                for (int $$8 = $$1 - 1; $$8 <= $$4 + 1; ++$$8) {
                    this.b(kf.a($$7), kf.a($$8), kf.a($$6));
                }
            }
        }
    }

    public void a(jd $$0, dtc $$1, dtc $$2) {
        if (this.q.aC().a($$1, $$2)) {
            this.a($$0.u(), $$0.v(), $$0.w(), $$0.u(), $$0.v(), $$0.w());
        }
    }

    public void a(int $$0, int $$1, int $$2) {
        for (int $$3 = $$2 - 1; $$3 <= $$2 + 1; ++$$3) {
            for (int $$4 = $$0 - 1; $$4 <= $$0 + 1; ++$$4) {
                for (int $$5 = $$1 - 1; $$5 <= $$1 + 1; ++$$5) {
                    this.b($$4, $$5, $$3);
                }
            }
        }
    }

    public void b(int $$0, int $$1, int $$2) {
        this.a($$0, $$1, $$2, false);
    }

    private void a(int $$0, int $$1, int $$2, boolean $$3) {
        this.y.a($$0, $$1, $$2, $$3);
    }

    public void a(jm<cuv> $$0, jd $$1) {
        if (this.u == null) {
            return;
        }
        this.c($$1);
        cuv $$2 = $$0.a();
        avo $$3 = $$2.b().a();
        gtv $$4 = gtv.a($$3, exc.b($$1));
        this.I.put($$1, $$4);
        this.q.aj().a($$4);
        this.q.l.a($$2.c());
        this.a(this.u, $$1, true);
    }

    private void c(jd $$0) {
        gua $$1 = this.I.remove($$0);
        if ($$1 != null) {
            this.q.aj().b($$1);
        }
    }

    public void a(jd $$0) {
        this.c($$0);
        if (this.u != null) {
            this.a(this.u, $$0, false);
        }
    }

    private void a(dcw $$0, jd $$1, boolean $$2) {
        List<btn> $$3 = $$0.a(btn.class, new ewx($$1).g(3.0));
        for (btn $$4 : $$3) {
            $$4.a($$1, $$2);
        }
    }

    public void a(lk $$0, boolean $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
        this.a($$0, $$1, false, $$2, $$3, $$4, $$5, $$6, $$7);
    }

    public void a(lk $$0, boolean $$1, boolean $$2, double $$3, double $$4, double $$5, double $$6, double $$7, double $$8) {
        try {
            this.b($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8);
        }
        catch (Throwable $$9) {
            o $$10 = o.a($$9, "Exception while adding particle");
            p $$11 = $$10.a("Particle being added");
            $$11.a("ID", lt.i.b($$0.a()));
            $$11.a("Parameters", () -> lm.bf.encodeStart(this.u.H_().a(up.a), (Object)$$0).toString());
            $$11.a("Position", () -> p.a((dcy)this.u, $$3, $$4, $$5));
            throw new z($$10);
        }
    }

    private <T extends lk> void a(T $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6) {
        this.a($$0, $$0.a().b(), $$1, $$2, $$3, $$4, $$5, $$6);
    }

    @Nullable
    private gcn b(lk $$0, boolean $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
        return this.b($$0, $$1, false, $$2, $$3, $$4, $$5, $$6, $$7);
    }

    @Nullable
    private gcn b(lk $$0, boolean $$1, boolean $$2, double $$3, double $$4, double $$5, double $$6, double $$7, double $$8) {
        ffy $$9 = this.q.j.l();
        fgt $$10 = this.a($$2);
        if ($$1) {
            return this.q.g.a($$0, $$3, $$4, $$5, $$6, $$7, $$8);
        }
        if ($$9.b().c($$3, $$4, $$5) > 1024.0) {
            return null;
        }
        if ($$10 == fgt.c) {
            return null;
        }
        return this.q.g.a($$0, $$3, $$4, $$5, $$6, $$7, $$8);
    }

    private fgt a(boolean $$0) {
        fgt $$1 = this.q.m.ar().c();
        if ($$0 && $$1 == fgt.c && this.u.z.a(10) == 0) {
            $$1 = fgt.b;
        }
        if ($$1 == fgt.b && this.u.z.a(3) == 0) {
            $$1 = fgt.c;
        }
        return $$1;
    }

    public void p() {
    }

    public void a(int $$0, jd $$1, int $$2) {
        switch ($$0) {
            case 1023: 
            case 1028: 
            case 1038: {
                ffy $$3 = this.q.j.l();
                if (!$$3.h()) break;
                double $$4 = (double)$$1.u() - $$3.b().c;
                double $$5 = (double)$$1.v() - $$3.b().d;
                double $$6 = (double)$$1.w() - $$3.b().e;
                double $$7 = Math.sqrt($$4 * $$4 + $$5 * $$5 + $$6 * $$6);
                double $$8 = $$3.b().c;
                double $$9 = $$3.b().d;
                double $$10 = $$3.b().e;
                if ($$7 > 0.0) {
                    $$8 += $$4 / $$7 * 2.0;
                    $$9 += $$5 / $$7 * 2.0;
                    $$10 += $$6 / $$7 * 2.0;
                }
                if ($$0 == 1023) {
                    this.u.a($$8, $$9, $$10, avp.CH, avq.f, 1.0f, 1.0f, false);
                    break;
                }
                if ($$0 == 1038) {
                    this.u.a($$8, $$9, $$10, avp.iw, avq.f, 1.0f, 1.0f, false);
                    break;
                }
                this.u.a($$8, $$9, $$10, avp.ib, avq.f, 5.0f, 1.0f, false);
            }
        }
    }

    public void b(int $$0, jd $$12, int $$2) {
        ayw $$3 = this.u.z;
        switch ($$0) {
            case 1035: {
                this.u.a($$12, avp.cR, avq.e, 1.0f, 1.0f, false);
                break;
            }
            case 1033: {
                this.u.a($$12, avp.fg, avq.e, 1.0f, 1.0f, false);
                break;
            }
            case 1034: {
                this.u.a($$12, avp.ff, avq.e, 1.0f, 1.0f, false);
                break;
            }
            case 1032: {
                this.q.aj().a(gtv.b(avp.uI, $$3.i() * 0.4f + 0.8f, 0.25f));
                break;
            }
            case 1001: {
                this.u.a($$12, avp.gT, avq.e, 1.0f, 1.2f, false);
                break;
            }
            case 1000: {
                this.u.a($$12, avp.gS, avq.e, 1.0f, 1.0f, false);
                break;
            }
            case 1049: {
                this.u.a($$12, avp.gg, avq.e, 1.0f, 1.0f, false);
                break;
            }
            case 1050: {
                this.u.a($$12, avp.gh, avq.e, 1.0f, 1.0f, false);
                break;
            }
            case 1004: {
                this.u.a($$12, avp.iQ, avq.g, 1.0f, 1.2f, false);
                break;
            }
            case 1002: {
                this.u.a($$12, avp.gU, avq.e, 1.0f, 1.2f, false);
                break;
            }
            case 1051: {
                this.u.a($$12, avp.Cr, avq.e, 0.5f, 0.4f / (this.u.E_().i() * 0.4f + 0.8f), false);
            }
            case 2010: {
                this.a($$2, $$12, $$3, lm.af);
                break;
            }
            case 2000: {
                this.a($$2, $$12, $$3, lm.ae);
                break;
            }
            case 2003: {
                double $$4 = (double)$$12.u() + 0.5;
                double $$5 = $$12.v();
                double $$6 = (double)$$12.w() + 0.5;
                for (int $$7 = 0; $$7 < 8; ++$$7) {
                    this.a(new li(lm.S, new cuq(cut.ss)), $$4, $$5, $$6, $$3.k() * 0.15, $$3.j() * 0.2, $$3.k() * 0.15);
                }
                for (double $$8 = 0.0; $$8 < Math.PI * 2; $$8 += 0.15707963267948966) {
                    this.a(lm.ac, $$4 + Math.cos($$8) * 5.0, $$5 - 0.4, $$6 + Math.sin($$8) * 5.0, Math.cos($$8) * -5.0, 0.0, Math.sin($$8) * -5.0);
                    this.a(lm.ac, $$4 + Math.cos($$8) * 5.0, $$5 - 0.4, $$6 + Math.sin($$8) * 5.0, Math.cos($$8) * -7.0, 0.0, Math.sin($$8) * -7.0);
                }
                break;
            }
            case 2002: 
            case 2007: {
                exc $$9 = exc.c($$12);
                for (int $$10 = 0; $$10 < 8; ++$$10) {
                    this.a(new li(lm.S, new cuq(cut.vo)), $$9.c, $$9.d, $$9.e, $$3.k() * 0.15, $$3.j() * 0.2, $$3.k() * 0.15);
                }
                float $$11 = (float)($$2 >> 16 & 0xFF) / 255.0f;
                float $$122 = (float)($$2 >> 8 & 0xFF) / 255.0f;
                float $$13 = (float)($$2 >> 0 & 0xFF) / 255.0f;
                lq $$14 = $$0 == 2007 ? lm.R : lm.p;
                for (int $$15 = 0; $$15 < 100; ++$$15) {
                    double $$16 = $$3.j() * 4.0;
                    double $$17 = $$3.j() * Math.PI * 2.0;
                    double $$18 = Math.cos($$17) * $$16;
                    double $$19 = 0.01 + $$3.j() * 0.5;
                    double $$20 = Math.sin($$17) * $$16;
                    gcn $$21 = this.b($$14, $$14.a().b(), $$9.c + $$18 * 0.1, $$9.d + 0.3, $$9.e + $$20 * 0.1, $$18, $$19, $$20);
                    if ($$21 == null) continue;
                    float $$22 = 0.75f + $$3.i() * 0.25f;
                    $$21.a($$11 * $$22, $$122 * $$22, $$13 * $$22);
                    $$21.c((float)$$16);
                }
                this.u.a($$12, avp.yP, avq.g, 1.0f, $$3.i() * 0.1f + 0.9f, false);
                break;
            }
            case 2001: {
                dtc $$23 = dfy.a($$2);
                if (!$$23.i()) {
                    dnm $$24 = $$23.w();
                    this.u.a($$12, $$24.c(), avq.e, ($$24.a() + 1.0f) / 2.0f, $$24.b() * 0.8f, false);
                }
                this.u.a($$12, $$23);
                break;
            }
            case 3008: {
                dtc $$25 = dfy.a($$2);
                dfy $$13 = $$25.b();
                if ($$13 instanceof dgd) {
                    dgd $$26 = (dgd)$$13;
                    this.u.a($$12, $$26.d(), avq.h, 1.0f, 1.0f, false);
                }
                this.u.a($$12, $$25);
                break;
            }
            case 2004: {
                for (int $$27 = 0; $$27 < 20; ++$$27) {
                    double $$28 = (double)$$12.u() + 0.5 + ($$3.j() - 0.5) * 2.0;
                    double $$29 = (double)$$12.v() + 0.5 + ($$3.j() - 0.5) * 2.0;
                    double $$30 = (double)$$12.w() + 0.5 + ($$3.j() - 0.5) * 2.0;
                    this.u.a(lm.ae, $$28, $$29, $$30, 0.0, 0.0, 0.0);
                    this.u.a(lm.F, $$28, $$29, $$30, 0.0, 0.0, 0.0);
                }
                break;
            }
            case 3011: {
                dsf.a(this.u, $$12, $$3, dsf.a.a((int)$$2).c);
                break;
            }
            case 3012: {
                this.u.a($$12, avp.mc, avq.e, 1.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, true);
                dsf.a(this.u, $$12, $$3, dsf.a.a((int)$$2).c);
                break;
            }
            case 3021: {
                this.u.a($$12, avp.me, avq.e, 1.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, true);
                dsf.a(this.u, $$12, $$3, dsf.a.a((int)$$2).c);
                break;
            }
            case 3013: {
                this.u.a($$12, avp.mg, avq.e, 1.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, true);
                dsf.a(this.u, $$12, $$3, $$2, lm.aY);
                break;
            }
            case 3019: {
                this.u.a($$12, avp.mg, avq.e, 1.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, true);
                dsf.a(this.u, $$12, $$3, $$2, lm.aZ);
                break;
            }
            case 3020: {
                this.u.a($$12, avp.mh, avq.e, $$2 == 0 ? 0.3f : 1.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, true);
                dsf.a(this.u, $$12, $$3, 0, lm.aZ);
                dsf.a((dcw)this.u, $$12, $$3);
                break;
            }
            case 3014: {
                this.u.a($$12, avp.mm, avq.e, 1.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, true);
                dsf.b(this.u, $$12, $$3);
                break;
            }
            case 3017: {
                dsf.b(this.u, $$12, $$3);
                break;
            }
            case 3015: {
                dqh $$28 = this.u.c_($$12);
                if (!($$28 instanceof dsk)) break;
                dsk $$31 = (dsk)$$28;
                dsk.a.a((dcw)this.u, $$31.aD_(), $$31.n(), $$31.c(), $$2 == 0 ? lm.aJ : lm.L);
                this.u.a($$12, avp.AA, avq.e, 1.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, true);
                break;
            }
            case 3016: {
                dsk.a.a((dcw)this.u, $$12, $$2 == 0 ? lm.aJ : lm.L);
                this.u.a($$12, avp.AE, avq.e, 1.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, true);
                break;
            }
            case 3018: {
                for (int $$32 = 0; $$32 < 10; ++$$32) {
                    double $$33 = $$3.k() * 0.02;
                    double $$34 = $$3.k() * 0.02;
                    double $$35 = $$3.k() * 0.02;
                    this.u.a(lm.ab, (double)$$12.u() + $$3.j(), (double)$$12.v() + $$3.j(), (double)$$12.w() + $$3.j(), $$33, $$34, $$35);
                }
                this.u.a($$12, avp.fk, avq.e, 1.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, true);
                break;
            }
            case 1505: {
                csq.a((dcx)this.u, $$12, $$2);
                this.u.a($$12, avp.cx, avq.e, 1.0f, 1.0f, false);
                break;
            }
            case 2011: {
                ays.a((dcx)this.u, $$12, $$2, (lk)lm.O);
                break;
            }
            case 2012: {
                ays.a((dcx)this.u, $$12, $$2, (lk)lm.O);
                break;
            }
            case 3009: {
                ays.a((dcw)this.u, $$12, lm.aW, bqc.a(3, 6));
                break;
            }
            case 3002: {
                if ($$2 >= 0 && $$2 < ji.a.d.length) {
                    ays.a(ji.a.d[$$2], this.u, $$12, 0.125, lm.aT, bqc.a(10, 19));
                    break;
                }
                ays.a((dcw)this.u, $$12, lm.aT, bqc.a(3, 5));
                break;
            }
            case 2013: {
                ays.a(this.u, $$12, $$2);
                break;
            }
            case 3006: {
                int $$36 = $$2 >> 6;
                if ($$36 > 0) {
                    if ($$3.i() < 0.3f + (float)$$36 * 0.1f) {
                        float $$37 = 0.15f + 0.02f * (float)$$36 * (float)$$36 * $$3.i();
                        float $$38 = 0.4f + 0.3f * (float)$$36 * $$3.i();
                        this.u.a($$12, avp.vU, avq.e, $$37, $$38, false);
                    }
                    byte $$39 = (byte)($$2 & 0x3F);
                    bqc $$40 = bqc.a(0, $$36);
                    float $$41 = 0.005f;
                    Supplier<exc> $$42 = () -> new exc(ayo.a($$3, (double)-0.005f, (double)0.005f), ayo.a($$3, (double)-0.005f, (double)0.005f), ayo.a($$3, (double)-0.005f, (double)0.005f));
                    if ($$39 == 0) {
                        for (ji $$43 : ji.values()) {
                            float $$44 = $$43 == ji.a ? (float)Math.PI : 0.0f;
                            double $$45 = $$43.o() == ji.a.b ? 0.65 : 0.57;
                            ays.a(this.u, $$12, new lo($$44), $$40, $$43, $$42, $$45);
                        }
                    } else {
                        for (ji $$46 : dky.a($$39)) {
                            float $$47 = $$46 == ji.b ? (float)Math.PI : 0.0f;
                            double $$48 = 0.35;
                            ays.a(this.u, $$12, new lo($$47), $$40, $$46, $$42, 0.35);
                        }
                    }
                } else {
                    this.u.a($$12, avp.vU, avq.e, 1.0f, 1.0f, false);
                    boolean $$49 = this.u.a_($$12).r(this.u, $$12);
                    int $$50 = $$49 ? 40 : 20;
                    float $$51 = $$49 ? 0.45f : 0.25f;
                    float $$52 = 0.07f;
                    for (int $$53 = 0; $$53 < $$50; ++$$53) {
                        float $$54 = 2.0f * $$3.i() - 1.0f;
                        float $$55 = 2.0f * $$3.i() - 1.0f;
                        float $$56 = 2.0f * $$3.i() - 1.0f;
                        this.u.a(lm.K, (double)$$12.u() + 0.5 + (double)($$54 * $$51), (double)$$12.v() + 0.5 + (double)($$55 * $$51), (double)$$12.w() + 0.5 + (double)($$56 * $$51), (double)($$54 * 0.07f), (double)($$55 * 0.07f), $$56 * 0.07f);
                    }
                }
                break;
            }
            case 3007: {
                boolean $$59;
                for (int $$57 = 0; $$57 < 10; ++$$57) {
                    this.u.a(new lp($$57 * 5), false, (double)$$12.u() + 0.5, (double)$$12.v() + dmt.f, (double)$$12.w() + 0.5, 0.0, 0.0, 0.0);
                }
                dtc $$58 = this.u.a_($$12);
                boolean bl2 = $$59 = $$58.b(dts.C) && $$58.c(dts.C) != false;
                if ($$59) break;
                this.u.a((double)$$12.u() + 0.5, (double)$$12.v() + dmt.f, (double)$$12.w() + 0.5, avp.wr, avq.e, 2.0f, 0.6f + this.u.z.i() * 0.4f, false);
                break;
            }
            case 3003: {
                ays.a((dcw)this.u, $$12, lm.aR, bqc.a(3, 5));
                this.u.a($$12, avp.mC, avq.e, 1.0f, 1.0f, false);
                break;
            }
            case 3004: {
                ays.a((dcw)this.u, $$12, lm.aS, bqc.a(3, 5));
                break;
            }
            case 3005: {
                ays.a((dcw)this.u, $$12, lm.aU, bqc.a(3, 5));
                break;
            }
            case 2008: {
                this.u.a(lm.w, (double)$$12.u() + 0.5, (double)$$12.v() + 0.5, (double)$$12.w() + 0.5, 0.0, 0.0, 0.0);
                break;
            }
            case 1500: {
                dhj.a((dcw)this.u, $$12, $$2 > 0);
                break;
            }
            case 1504: {
                dlq.a((dcw)this.u, $$12, this.u.a_($$12));
                break;
            }
            case 1501: {
                this.u.a($$12, avp.nQ, avq.e, 0.5f, 2.6f + ($$3.i() - $$3.i()) * 0.8f, false);
                for (int $$60 = 0; $$60 < 8; ++$$60) {
                    this.u.a(lm.X, (double)$$12.u() + $$3.j(), (double)$$12.v() + 1.2, (double)$$12.w() + $$3.j(), 0.0, 0.0, 0.0);
                }
                break;
            }
            case 1502: {
                this.u.a($$12, avp.vv, avq.e, 0.5f, 2.6f + ($$3.i() - $$3.i()) * 0.8f, false);
                for (int $$61 = 0; $$61 < 5; ++$$61) {
                    double $$62 = (double)$$12.u() + $$3.j() * 0.6 + 0.2;
                    double $$63 = (double)$$12.v() + $$3.j() * 0.6 + 0.2;
                    double $$64 = (double)$$12.w() + $$3.j() * 0.6 + 0.2;
                    this.u.a(lm.ae, $$62, $$63, $$64, 0.0, 0.0, 0.0);
                }
                break;
            }
            case 1503: {
                this.u.a($$12, avp.iv, avq.e, 1.0f, 1.0f, false);
                for (int $$65 = 0; $$65 < 16; ++$$65) {
                    double $$66 = (double)$$12.u() + (5.0 + $$3.j() * 6.0) / 16.0;
                    double $$67 = (double)$$12.v() + 0.8125;
                    double $$68 = (double)$$12.w() + (5.0 + $$3.j() * 6.0) / 16.0;
                    this.u.a(lm.ae, $$66, $$67, $$68, 0.0, 0.0, 0.0);
                }
                break;
            }
            case 2006: {
                for (int $$69 = 0; $$69 < 200; ++$$69) {
                    float $$70 = $$3.i() * 4.0f;
                    float $$71 = $$3.i() * ((float)Math.PI * 2);
                    double $$72 = ayo.b($$71) * $$70;
                    double $$73 = 0.01 + $$3.j() * 0.5;
                    double $$74 = ayo.a($$71) * $$70;
                    gcn $$75 = this.b(lm.h, false, (double)$$12.u() + $$72 * 0.1, (double)$$12.v() + 0.3, (double)$$12.w() + $$74 * 0.1, $$72, $$73, $$74);
                    if ($$75 == null) continue;
                    $$75.c($$70);
                }
                if ($$2 != 1) break;
                this.u.a($$12, avp.ic, avq.f, 1.0f, $$3.i() * 0.1f + 0.9f, false);
                break;
            }
            case 2009: {
                for (int $$76 = 0; $$76 < 8; ++$$76) {
                    this.u.a(lm.e, (double)$$12.u() + $$3.j(), (double)$$12.v() + 1.2, (double)$$12.w() + $$3.j(), 0.0, 0.0, 0.0);
                }
                break;
            }
            case 1009: {
                if ($$2 == 0) {
                    this.u.a($$12, avp.iU, avq.e, 0.5f, 2.6f + ($$3.i() - $$3.i()) * 0.8f, false);
                    break;
                }
                if ($$2 != 1) break;
                this.u.a($$12, avp.kf, avq.e, 0.7f, 1.6f + ($$3.i() - $$3.i()) * 0.4f, false);
                break;
            }
            case 1029: {
                this.u.a($$12, avp.V, avq.e, 1.0f, $$3.i() * 0.1f + 0.9f, false);
                break;
            }
            case 1030: {
                this.u.a($$12, avp.ab, avq.e, 1.0f, $$3.i() * 0.1f + 0.9f, false);
                break;
            }
            case 1044: {
                this.u.a($$12, avp.yj, avq.e, 1.0f, this.u.z.i() * 0.1f + 0.9f, false);
                break;
            }
            case 1031: {
                this.u.a($$12, avp.Y, avq.e, 0.3f, this.u.z.i() * 0.1f + 0.9f, false);
                break;
            }
            case 1039: {
                this.u.a($$12, avp.tv, avq.f, 0.3f, this.u.z.i() * 0.1f + 0.9f, false);
                break;
            }
            case 1010: {
                this.u.H_().d(lu.L).c($$2).ifPresent($$1 -> this.a((jm<cuv>)$$1, $$12));
                break;
            }
            case 1011: {
                this.a($$12);
                break;
            }
            case 1015: {
                this.u.a($$12, avp.kp, avq.f, 10.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1017: {
                this.u.a($$12, avp.ig, avq.f, 10.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1016: {
                this.u.a($$12, avp.ko, avq.f, 10.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1019: {
                this.u.a($$12, avp.Du, avq.f, 2.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1022: {
                this.u.a($$12, avp.Cz, avq.f, 2.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1021: {
                this.u.a($$12, avp.Dw, avq.f, 2.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1020: {
                this.u.a($$12, avp.Dv, avq.f, 2.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1018: {
                this.u.a($$12, avp.ck, avq.f, 2.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1024: {
                this.u.a($$12, avp.CC, avq.f, 2.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1026: {
                this.u.a($$12, avp.DE, avq.f, 2.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1027: {
                this.u.a($$12, avp.DL, avq.f, 2.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1040: {
                this.u.a($$12, avp.Dx, avq.f, 2.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1041: {
                this.u.a($$12, avp.na, avq.f, 2.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1025: {
                this.u.a($$12, avp.bJ, avq.g, 0.05f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
                break;
            }
            case 1042: {
                this.u.a($$12, avp.lo, avq.e, 1.0f, this.u.z.i() * 0.1f + 0.9f, false);
                break;
            }
            case 1043: {
                this.u.a($$12, avp.cy, avq.e, 1.0f, this.u.z.i() * 0.1f + 0.9f, false);
                break;
            }
            case 3000: {
                this.u.a(lm.v, true, (double)$$12.u() + 0.5, (double)$$12.v() + 0.5, (double)$$12.w() + 0.5, 0.0, 0.0, 0.0);
                this.u.a($$12, avp.iu, avq.e, 10.0f, (1.0f + (this.u.z.i() - this.u.z.i()) * 0.2f) * 0.7f, false);
                break;
            }
            case 3001: {
                this.u.a($$12, avp.ie, avq.f, 64.0f, 0.8f + this.u.z.i() * 0.3f, false);
                break;
            }
            case 1045: {
                this.u.a($$12, avp.hw, avq.e, 2.0f, this.u.z.i() * 0.1f + 0.9f, false);
                break;
            }
            case 1046: {
                this.u.a($$12, avp.hz, avq.e, 2.0f, this.u.z.i() * 0.1f + 0.9f, false);
                break;
            }
            case 1047: {
                this.u.a($$12, avp.hA, avq.e, 2.0f, this.u.z.i() * 0.1f + 0.9f, false);
                break;
            }
            case 1048: {
                this.u.a($$12, avp.xc, avq.f, 2.0f, ($$3.i() - $$3.i()) * 0.2f + 1.0f, false);
            }
        }
    }

    public void c(int $$02, jd $$1, int $$2) {
        if ($$2 < 0 || $$2 >= 10) {
            apx $$3 = (apx)this.G.remove($$02);
            if ($$3 != null) {
                this.a($$3);
            }
        } else {
            apx $$4 = (apx)this.G.get($$02);
            if ($$4 != null) {
                this.a($$4);
            }
            if ($$4 == null || $$4.b().u() != $$1.u() || $$4.b().v() != $$1.v() || $$4.b().w() != $$1.w()) {
                $$4 = new apx($$02, $$1);
                this.G.put($$02, (Object)$$4);
            }
            $$4.a($$2);
            $$4.b(this.F);
            ((SortedSet)this.H.computeIfAbsent($$4.b().a(), $$0 -> Sets.newTreeSet())).add($$4);
        }
    }

    public boolean q() {
        return this.ae.h();
    }

    public void a(dcd $$0) {
        this.v.a($$0);
    }

    public void r() {
        this.v.a();
        this.C = true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(Collection<dqh> $$0, Collection<dqh> $$1) {
        Set<dqh> set = this.x;
        synchronized (set) {
            this.x.removeAll($$0);
            this.x.addAll($$1);
        }
    }

    public static int a(dbz $$0, jd $$1) {
        return gex.a($$0, $$0.a_($$1), $$1);
    }

    public static int a(dbz $$0, dtc $$1, jd $$2) {
        int $$5;
        if ($$1.e($$0, $$2)) {
            return 0xF000F0;
        }
        int $$3 = $$0.a(ddf.a, $$2);
        int $$4 = $$0.a(ddf.b, $$2);
        if ($$4 < ($$5 = $$1.h())) {
            $$4 = $$5;
        }
        return $$3 << 20 | $$4 << 4;
    }

    public boolean b(jd $$0) {
        gia.b $$1 = this.y.a($$0);
        return $$1 != null && $$1.c.get() != gia.a.a;
    }

    @Nullable
    public ezv s() {
        return this.J;
    }

    @Nullable
    public ezv t() {
        return this.L;
    }

    @Nullable
    public ezv u() {
        return this.M;
    }

    @Nullable
    public ezv v() {
        return this.N;
    }

    @Nullable
    public ezv w() {
        return this.O;
    }

    @Nullable
    public ezv x() {
        return this.P;
    }

    private void a(int $$0, jd $$1, ayw $$2, lq $$3) {
        ji $$4 = ji.a($$0);
        int $$5 = $$4.j();
        int $$6 = $$4.k();
        int $$7 = $$4.l();
        double $$8 = (double)$$1.u() + (double)$$5 * 0.6 + 0.5;
        double $$9 = (double)$$1.v() + (double)$$6 * 0.6 + 0.5;
        double $$10 = (double)$$1.w() + (double)$$7 * 0.6 + 0.5;
        for (int $$11 = 0; $$11 < 10; ++$$11) {
            double $$12 = $$2.j() * 0.2 + 0.01;
            double $$13 = $$8 + (double)$$5 * 0.01 + ($$2.j() - 0.5) * (double)$$7 * 0.5;
            double $$14 = $$9 + (double)$$6 * 0.01 + ($$2.j() - 0.5) * (double)$$6 * 0.5;
            double $$15 = $$10 + (double)$$7 * 0.01 + ($$2.j() - 0.5) * (double)$$5 * 0.5;
            double $$16 = (double)$$5 * $$12 + $$2.k() * 0.01;
            double $$17 = (double)$$6 * $$12 + $$2.k() * 0.01;
            double $$18 = (double)$$7 * $$12 + $$2.k() * 0.01;
            this.a($$3, $$13, $$14, $$15, $$16, $$17, $$18);
        }
    }

    public static class a
    extends RuntimeException {
        public a(String $$0, Throwable $$1) {
            super($$0, $$1);
        }
    }
}

