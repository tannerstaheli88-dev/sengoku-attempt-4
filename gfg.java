/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  org.apache.commons.lang3.tuple.Triple
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fStack
 */
import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Supplier;
import org.apache.commons.lang3.tuple.Triple;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

public abstract class gfg {
    private static final float aQ = 0.99975586f;
    public static final double a = 8.0;
    protected final String b;
    private final Runnable aR;
    private final Runnable aS;
    protected static final p c = new p("no_transparency", () -> RenderSystem.disableBlend(), () -> {});
    protected static final p d = new p("additive_transparency", () -> {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE);
    }, () -> {
        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
    });
    protected static final p e = new p("lightning_transparency", () -> {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
    }, () -> {
        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
    });
    protected static final p f = new p("glint_transparency", () -> {
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_COLOR, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ZERO, GlStateManager.DestFactor.ONE);
    }, () -> {
        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
    });
    protected static final p g = new p("crumbling_transparency", () -> {
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.DST_COLOR, GlStateManager.DestFactor.SRC_COLOR, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
    }, () -> {
        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
    });
    protected static final p h = new p("translucent_transparency", () -> {
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
    }, () -> {
        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
    });
    protected static final m i = new m();
    protected static final m j = new m(ges::t);
    protected static final m k = new m(ges::o);
    protected static final m l = new m(ges::q);
    protected static final m m = new m(ges::u);
    protected static final m n = new m(ges::p);
    protected static final m o = new m(ges::v);
    protected static final m p = new m(ges::w);
    protected static final m q = new m(ges::x);
    protected static final m r = new m(ges::y);
    protected static final m s = new m(ges::z);
    protected static final m t = new m(ges::A);
    protected static final m u = new m(ges::B);
    protected static final m v = new m(ges::C);
    protected static final m w = new m(ges::D);
    protected static final m x = new m(ges::E);
    protected static final m y = new m(ges::F);
    protected static final m z = new m(ges::G);
    protected static final m A = new m(ges::H);
    protected static final m B = new m(ges::I);
    protected static final m C = new m(ges::J);
    protected static final m D = new m(ges::K);
    protected static final m E = new m(ges::L);
    protected static final m F = new m(ges::M);
    protected static final m G = new m(ges::N);
    protected static final m H = new m(ges::O);
    protected static final m I = new m(ges::P);
    protected static final m J = new m(ges::Q);
    protected static final m K = new m(ges::S);
    protected static final m L = new m(ges::T);
    protected static final m M = new m(ges::U);
    protected static final m N = new m(ges::W);
    protected static final m O = new m(ges::X);
    protected static final m P = new m(ges::Y);
    protected static final m Q = new m(ges::aa);
    protected static final m R = new m(ges::ab);
    protected static final m S = new m(ges::ao);
    protected static final m T = new m(ges::ac);
    protected static final m U = new m(ges::ad);
    protected static final m V = new m(ges::ae);
    protected static final m W = new m(ges::af);
    protected static final m X = new m(ges::ag);
    protected static final m Y = new m(ges::ah);
    protected static final m Z = new m(ges::ai);
    protected static final m aa = new m(ges::aj);
    protected static final m ab = new m(ges::ak);
    protected static final m ac = new m(ges::al);
    protected static final m ad = new m(ges::am);
    protected static final m ae = new m(ges::an);
    protected static final m af = new m(ges::ap);
    protected static final m ag = new m(ges::aq);
    protected static final m ah = new m(ges::ar);
    protected static final m ai = new m(ges::as);
    protected static final m aj = new m(ges::R);
    protected static final n ak = new n(gqk.e, false, true);
    protected static final n al = new n(gqk.e, false, false);
    protected static final e am = new e();
    protected static final o an = new o("default_texturing", () -> {}, () -> {});
    protected static final o ao = new o("glint_texturing", () -> gfg.a(8.0f), () -> RenderSystem.resetTextureMatrix());
    protected static final o ap = new o("entity_glint_texturing", () -> gfg.a(0.16f), () -> RenderSystem.resetTextureMatrix());
    protected static final g aq = new g(true);
    protected static final g ar = new g(false);
    protected static final l as = new l(true);
    protected static final l at = new l(false);
    protected static final c au = new c(true);
    protected static final c av = new c(false);
    protected static final d aw = new d("always", 519);
    protected static final d ax = new d("==", 514);
    protected static final d ay = new d("<=", 515);
    protected static final d az = new d(">", 516);
    protected static final q aA = new q(true, true);
    protected static final q aB = new q(true, false);
    protected static final q aC = new q(false, true);
    protected static final f aD = new f("no_layering", () -> {}, () -> {});
    protected static final f aE = new f("polygon_offset_layering", () -> {
        RenderSystem.polygonOffset(-1.0f, -10.0f);
        RenderSystem.enablePolygonOffset();
    }, () -> {
        RenderSystem.polygonOffset(0.0f, 0.0f);
        RenderSystem.disablePolygonOffset();
    });
    protected static final f aF = new f("view_offset_z_layering", () -> {
        Matrix4fStack $$0 = RenderSystem.getModelViewStack();
        $$0.pushMatrix();
        $$0.scale(0.99975586f, 0.99975586f, 0.99975586f);
        RenderSystem.applyModelViewMatrix();
    }, () -> {
        Matrix4fStack $$0 = RenderSystem.getModelViewStack();
        $$0.popMatrix();
        RenderSystem.applyModelViewMatrix();
    });
    protected static final k aG = new k("main_target", () -> {}, () -> {});
    protected static final k aH = new k("outline_target", () -> fgo.Q().f.s().a(false), () -> fgo.Q().h().a(false));
    protected static final k aI = new k("translucent_target", () -> {
        if (fgo.O()) {
            fgo.Q().f.t().a(false);
        }
    }, () -> {
        if (fgo.O()) {
            fgo.Q().h().a(false);
        }
    });
    protected static final k aJ = new k("particles_target", () -> {
        if (fgo.O()) {
            fgo.Q().f.v().a(false);
        }
    }, () -> {
        if (fgo.O()) {
            fgo.Q().h().a(false);
        }
    });
    protected static final k aK = new k("weather_target", () -> {
        if (fgo.O()) {
            fgo.Q().f.w().a(false);
        }
    }, () -> {
        if (fgo.O()) {
            fgo.Q().h().a(false);
        }
    });
    protected static final k aL = new k("clouds_target", () -> {
        if (fgo.O()) {
            fgo.Q().f.x().a(false);
        }
    }, () -> {
        if (fgo.O()) {
            fgo.Q().h().a(false);
        }
    });
    protected static final k aM = new k("item_entity_target", () -> {
        if (fgo.O()) {
            fgo.Q().f.u().a(false);
        }
    }, () -> {
        if (fgo.O()) {
            fgo.Q().h().a(false);
        }
    });
    protected static final h aN = new h(OptionalDouble.of(1.0));
    protected static final b aO = new b("no_color_logic", () -> RenderSystem.disableColorLogicOp(), () -> {});
    protected static final b aP = new b("or_reverse", () -> {
        RenderSystem.enableColorLogicOp();
        RenderSystem.logicOp(GlStateManager.g.n);
    }, () -> RenderSystem.disableColorLogicOp());

    public gfg(String $$0, Runnable $$1, Runnable $$2) {
        this.b = $$0;
        this.aR = $$1;
        this.aS = $$2;
    }

    public void a() {
        this.aR.run();
    }

    public void b() {
        this.aS.run();
    }

    public String toString() {
        return this.b;
    }

    private static void a(float $$0) {
        long $$1 = (long)((double)ad.c() * fgo.Q().m.am().c() * 8.0);
        float $$2 = (float)($$1 % 110000L) / 110000.0f;
        float $$3 = (float)($$1 % 30000L) / 30000.0f;
        Matrix4f $$4 = new Matrix4f().translation(-$$2, $$3, 0.0f);
        $$4.rotateZ(0.17453292f).scale($$0);
        RenderSystem.setTextureMatrix($$4);
    }

    protected static class p
    extends gfg {
        public p(String $$0, Runnable $$1, Runnable $$2) {
            super($$0, $$1, $$2);
        }
    }

    protected static class m
    extends gfg {
        private final Optional<Supplier<gfn>> aQ;

        public m(Supplier<gfn> $$0) {
            super("shader", () -> RenderSystem.setShader($$0), () -> {});
            this.aQ = Optional.of($$0);
        }

        public m() {
            super("shader", () -> RenderSystem.setShader(() -> null), () -> {});
            this.aQ = Optional.empty();
        }

        @Override
        public String toString() {
            return this.b + "[" + String.valueOf(this.aQ) + "]";
        }
    }

    protected static class n
    extends e {
        private final Optional<akr> aQ;
        private final boolean aR;
        private final boolean aS;

        public n(akr $$0, boolean $$1, boolean $$2) {
            super(() -> {
                gqm $$3 = fgo.Q().aa();
                $$3.b($$0).a($$1, $$2);
                RenderSystem.setShaderTexture(0, $$0);
            }, () -> {});
            this.aQ = Optional.of($$0);
            this.aR = $$1;
            this.aS = $$2;
        }

        @Override
        public String toString() {
            return this.b + "[" + String.valueOf(this.aQ) + "(blur=" + this.aR + ", mipmap=" + this.aS + ")]";
        }

        @Override
        protected Optional<akr> c() {
            return this.aQ;
        }
    }

    protected static class e
    extends gfg {
        public e(Runnable $$0, Runnable $$1) {
            super("texture", $$0, $$1);
        }

        e() {
            super("texture", () -> {}, () -> {});
        }

        protected Optional<akr> c() {
            return Optional.empty();
        }
    }

    protected static class o
    extends gfg {
        public o(String $$0, Runnable $$1, Runnable $$2) {
            super($$0, $$1, $$2);
        }
    }

    protected static class g
    extends a {
        public g(boolean $$0) {
            super("lightmap", () -> {
                if ($$0) {
                    fgo.Q().j.m().c();
                }
            }, () -> {
                if ($$0) {
                    fgo.Q().j.m().b();
                }
            }, $$0);
        }
    }

    protected static class l
    extends a {
        public l(boolean $$0) {
            super("overlay", () -> {
                if ($$0) {
                    fgo.Q().j.n().a();
                }
            }, () -> {
                if ($$0) {
                    fgo.Q().j.n().b();
                }
            }, $$0);
        }
    }

    protected static class c
    extends a {
        public c(boolean $$0) {
            super("cull", () -> {
                if (!$$0) {
                    RenderSystem.disableCull();
                }
            }, () -> {
                if (!$$0) {
                    RenderSystem.enableCull();
                }
            }, $$0);
        }
    }

    protected static class d
    extends gfg {
        private final String aQ;

        public d(String $$0, int $$1) {
            super("depth_test", () -> {
                if ($$1 != 519) {
                    RenderSystem.enableDepthTest();
                    RenderSystem.depthFunc($$1);
                }
            }, () -> {
                if ($$1 != 519) {
                    RenderSystem.disableDepthTest();
                    RenderSystem.depthFunc(515);
                }
            });
            this.aQ = $$0;
        }

        @Override
        public String toString() {
            return this.b + "[" + this.aQ + "]";
        }
    }

    protected static class q
    extends gfg {
        private final boolean aQ;
        private final boolean aR;

        public q(boolean $$0, boolean $$1) {
            super("write_mask_state", () -> {
                if (!$$1) {
                    RenderSystem.depthMask($$1);
                }
                if (!$$0) {
                    RenderSystem.colorMask($$0, $$0, $$0, $$0);
                }
            }, () -> {
                if (!$$1) {
                    RenderSystem.depthMask(true);
                }
                if (!$$0) {
                    RenderSystem.colorMask(true, true, true, true);
                }
            });
            this.aQ = $$0;
            this.aR = $$1;
        }

        @Override
        public String toString() {
            return this.b + "[writeColor=" + this.aQ + ", writeDepth=" + this.aR + "]";
        }
    }

    protected static class f
    extends gfg {
        public f(String $$0, Runnable $$1, Runnable $$2) {
            super($$0, $$1, $$2);
        }
    }

    protected static class k
    extends gfg {
        public k(String $$0, Runnable $$1, Runnable $$2) {
            super($$0, $$1, $$2);
        }
    }

    protected static class h
    extends gfg {
        private final OptionalDouble aQ;

        public h(OptionalDouble $$0) {
            super("line_width", () -> {
                if (!Objects.equals($$0, OptionalDouble.of(1.0))) {
                    if ($$0.isPresent()) {
                        RenderSystem.lineWidth((float)$$0.getAsDouble());
                    } else {
                        RenderSystem.lineWidth(Math.max(2.5f, (float)fgo.Q().aM().l() / 1920.0f * 2.5f));
                    }
                }
            }, () -> {
                if (!Objects.equals($$0, OptionalDouble.of(1.0))) {
                    RenderSystem.lineWidth(1.0f);
                }
            });
            this.aQ = $$0;
        }

        @Override
        public String toString() {
            return this.b + "[" + String.valueOf(this.aQ.isPresent() ? Double.valueOf(this.aQ.getAsDouble()) : "window_scale") + "]";
        }
    }

    protected static class b
    extends gfg {
        public b(String $$0, Runnable $$1, Runnable $$2) {
            super($$0, $$1, $$2);
        }
    }

    static class a
    extends gfg {
        private final boolean aQ;

        public a(String $$0, Runnable $$1, Runnable $$2, boolean $$3) {
            super($$0, $$1, $$2);
            this.aQ = $$3;
        }

        @Override
        public String toString() {
            return this.b + "[" + this.aQ + "]";
        }
    }

    protected static final class j
    extends o {
        public j(float $$0, float $$1) {
            super("offset_texturing", () -> RenderSystem.setTextureMatrix(new Matrix4f().translation($$0, $$1, 0.0f)), () -> RenderSystem.resetTextureMatrix());
        }
    }

    protected static class i
    extends e {
        private final Optional<akr> aQ;

        i(ImmutableList<Triple<akr, Boolean, Boolean>> $$0) {
            super(() -> {
                int $$1 = 0;
                for (Triple $$2 : $$0) {
                    gqm $$3 = fgo.Q().aa();
                    $$3.b((akr)$$2.getLeft()).a((Boolean)$$2.getMiddle(), (Boolean)$$2.getRight());
                    RenderSystem.setShaderTexture($$1++, (akr)$$2.getLeft());
                }
            }, () -> {});
            this.aQ = $$0.stream().findFirst().map(Triple::getLeft);
        }

        @Override
        protected Optional<akr> c() {
            return this.aQ;
        }

        public static a d() {
            return new a();
        }

        public static final class a {
            private final ImmutableList.Builder<Triple<akr, Boolean, Boolean>> a = new ImmutableList.Builder();

            public a a(akr $$0, boolean $$1, boolean $$2) {
                this.a.add((Object)Triple.of((Object)$$0, (Object)$$1, (Object)$$2));
                return this;
            }

            public i a() {
                return new i((ImmutableList<Triple<akr, Boolean, Boolean>>)this.a.build());
            }
        }
    }
}

