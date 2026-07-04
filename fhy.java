/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Ordering
 *  javax.annotation.Nullable
 *  org.joml.Matrix4fStack
 *  org.joml.Matrix4fc
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Ordering;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import javax.annotation.Nullable;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;

public class fhy {
    private static final akr b = akr.b("hud/crosshair");
    private static final akr c = akr.b("hud/crosshair_attack_indicator_full");
    private static final akr d = akr.b("hud/crosshair_attack_indicator_background");
    private static final akr e = akr.b("hud/crosshair_attack_indicator_progress");
    private static final akr f = akr.b("hud/effect_background_ambient");
    private static final akr g = akr.b("hud/effect_background");
    private static final akr h = akr.b("hud/hotbar");
    private static final akr i = akr.b("hud/hotbar_selection");
    private static final akr j = akr.b("hud/hotbar_offhand_left");
    private static final akr k = akr.b("hud/hotbar_offhand_right");
    private static final akr l = akr.b("hud/hotbar_attack_indicator_background");
    private static final akr m = akr.b("hud/hotbar_attack_indicator_progress");
    private static final akr n = akr.b("hud/jump_bar_background");
    private static final akr o = akr.b("hud/jump_bar_cooldown");
    private static final akr p = akr.b("hud/jump_bar_progress");
    private static final akr q = akr.b("hud/experience_bar_background");
    private static final akr r = akr.b("hud/experience_bar_progress");
    private static final akr s = akr.b("hud/armor_empty");
    private static final akr t = akr.b("hud/armor_half");
    private static final akr u = akr.b("hud/armor_full");
    private static final akr v = akr.b("hud/food_empty_hunger");
    private static final akr w = akr.b("hud/food_half_hunger");
    private static final akr x = akr.b("hud/food_full_hunger");
    private static final akr y = akr.b("hud/food_empty");
    private static final akr z = akr.b("hud/food_half");
    private static final akr A = akr.b("hud/food_full");
    private static final akr B = akr.b("hud/air");
    private static final akr C = akr.b("hud/air_bursting");
    private static final akr D = akr.b("hud/heart/vehicle_container");
    private static final akr E = akr.b("hud/heart/vehicle_full");
    private static final akr F = akr.b("hud/heart/vehicle_half");
    private static final akr G = akr.b("textures/misc/vignette.png");
    private static final akr H = akr.b("textures/misc/pumpkinblur.png");
    private static final akr I = akr.b("textures/misc/spyglass_scope.png");
    private static final akr J = akr.b("textures/misc/powder_snow_outline.png");
    private static final Comparator<exz> K = Comparator.comparing(exz::d).reversed().thenComparing(exz::c, String.CASE_INSENSITIVE_ORDER);
    private static final wz L = wz.c("demo.demoExpired");
    private static final wz M = wz.c("menu.savingLevel");
    private static final float N = 5.0f;
    private static final int O = 10;
    private static final int P = 10;
    private static final String Q = ": ";
    private static final float R = 0.2f;
    private static final int S = 9;
    private static final int T = 8;
    private static final float U = 0.2f;
    private final ayw V = ayw.a();
    private final fgo W;
    private final fin X;
    private int Y;
    @Nullable
    private wz Z;
    private int aa;
    private boolean ab;
    private boolean ac;
    public float a = 1.0f;
    private int ad;
    private cuq ae = cuq.l;
    private final fiu af;
    private final fju ag;
    private final fkl ah;
    private final fjn ai;
    private final fil aj;
    private int ak;
    @Nullable
    private wz al;
    @Nullable
    private wz am;
    private int an;
    private int ao;
    private int ap;
    private int aq;
    private int ar;
    private long as;
    private long at;
    private float au;
    private float av;
    private final fib aw = new fib();
    private float ax;

    public fhy(fgo $$02) {
        this.W = $$02;
        this.af = new fiu($$02);
        this.ah = new fkl($$02);
        this.X = new fin($$02);
        this.ai = new fjn($$02, this);
        this.aj = new fil($$02);
        this.ag = new fju($$02);
        this.a();
        fib $$12 = new fib().a(this::c).a(this::j).a(this::l).a(this::n).a(this::k).a((fhz $$0, fgf $$1) -> this.aj.a($$0));
        fib $$2 = new fib().a(this::o).a((fhz $$0, fgf $$1) -> {
            if (this.af.d()) {
                this.af.a($$0);
            }
        }).a(this::h).a(this::e).a(this::f).a(this::g).a(this::i).a((fhz $$0, fgf $$1) -> this.ag.a($$0));
        this.aw.a($$12, () -> !$$0.m.Y).a(this::d).a($$2, () -> !$$0.m.Y);
    }

    public void a() {
        this.an = 10;
        this.ao = 70;
        this.ap = 20;
    }

    public void a(fhz $$0, fgf $$1) {
        RenderSystem.enableDepthTest();
        this.aw.a($$0, $$1);
        RenderSystem.disableDepthTest();
    }

    private void c(fhz $$0, fgf $$1) {
        float $$4;
        if (fgo.N()) {
            this.a($$0, this.W.an());
        }
        float $$2 = $$1.a();
        this.ax = ayo.i(0.5f * $$2, this.ax, 1.125f);
        if (this.W.m.aB().a()) {
            if (this.W.s.gw()) {
                this.a($$0, this.ax);
            } else {
                this.ax = 0.5f;
                cuq $$3 = this.W.s.fY().e(3);
                if ($$3.a(dga.ee.r())) {
                    this.a($$0, H, 1.0f);
                }
            }
        }
        if (this.W.s.cn() > 0) {
            this.a($$0, J, this.W.s.co());
        }
        if (($$4 = ayo.i($$1.a(false), this.W.s.cI, this.W.s.cH)) > 0.0f && !this.W.s.b(bsb.i)) {
            this.b($$0, $$4);
        }
    }

    private void d(fhz $$0, fgf $$1) {
        if (this.W.s.gc() <= 0) {
            return;
        }
        this.W.aH().a("sleep");
        float $$2 = this.W.s.gc();
        float $$3 = $$2 / 100.0f;
        if ($$3 > 1.0f) {
            $$3 = 1.0f - ($$2 - 100.0f) / 10.0f;
        }
        int $$4 = (int)(220.0f * $$3) << 24 | 0x101020;
        $$0.a(gfh.F(), 0, 0, $$0.a(), $$0.b(), $$4);
        this.W.aH().c();
    }

    private void e(fhz $$0, fgf $$1) {
        fhx $$2 = this.f();
        if (this.Z == null || this.aa <= 0) {
            return;
        }
        this.W.aH().a("overlayMessage");
        float $$3 = (float)this.aa - $$1.a(false);
        int $$4 = (int)($$3 * 255.0f / 20.0f);
        if ($$4 > 255) {
            $$4 = 255;
        }
        if ($$4 > 8) {
            int $$6;
            $$0.c().a();
            $$0.c().a($$0.a() / 2, $$0.b() - 68, 0.0f);
            if (this.ab) {
                int $$5 = ayo.a($$3 / 50.0f, 0.7f, 0.6f, $$4);
            } else {
                $$6 = axy.b.b($$4, -1);
            }
            int $$7 = $$2.a(this.Z);
            $$0.a($$2, this.Z, -$$7 / 2, -4, $$7, $$6);
            $$0.c().b();
        }
        this.W.aH().c();
    }

    private void f(fhz $$0, fgf $$1) {
        if (this.al == null || this.ak <= 0) {
            return;
        }
        fhx $$2 = this.f();
        this.W.aH().a("titleAndSubtitle");
        float $$3 = (float)this.ak - $$1.a(false);
        int $$4 = 255;
        if (this.ak > this.ap + this.ao) {
            float $$5 = (float)(this.an + this.ao + this.ap) - $$3;
            $$4 = (int)($$5 * 255.0f / (float)this.an);
        }
        if (this.ak <= this.ap) {
            $$4 = (int)($$3 * 255.0f / (float)this.ap);
        }
        if (($$4 = ayo.a($$4, 0, 255)) > 8) {
            $$0.c().a();
            $$0.c().a($$0.a() / 2, $$0.b() / 2, 0.0f);
            $$0.c().a();
            $$0.c().b(4.0f, 4.0f, 4.0f);
            int $$6 = $$2.a(this.al);
            int $$7 = axy.b.b($$4, -1);
            $$0.a($$2, this.al, -$$6 / 2, -10, $$6, $$7);
            $$0.c().b();
            if (this.am != null) {
                $$0.c().a();
                $$0.c().b(2.0f, 2.0f, 2.0f);
                int $$8 = $$2.a(this.am);
                $$0.a($$2, this.am, -$$8 / 2, 5, $$8, $$7);
                $$0.c().b();
            }
            $$0.c().b();
        }
        this.W.aH().c();
    }

    private void g(fhz $$0, fgf $$1) {
        if (!this.X.e()) {
            fam $$2 = this.W.aM();
            int $$3 = ayo.a(this.W.n.e() * (double)$$2.p() / (double)$$2.n());
            int $$4 = ayo.a(this.W.n.f() * (double)$$2.q() / (double)$$2.o());
            this.X.a($$0, this.Y, $$3, $$4, false);
        }
    }

    private void h(fhz $$0, fgf $$1) {
        exy $$6;
        exx $$5;
        eyg $$2 = this.W.r.M();
        exy $$3 = null;
        eyb $$4 = $$2.e(this.W.s.cB());
        if ($$4 != null && ($$5 = exx.a($$4.n())) != null) {
            $$3 = $$2.a($$5);
        }
        exy exy2 = $$6 = $$3 != null ? $$3 : $$2.a(exx.b);
        if ($$6 != null) {
            this.a($$0, $$6);
        }
    }

    private void i(fhz $$0, fgf $$1) {
        eyg $$2 = this.W.r.M();
        exy $$3 = $$2.a(exx.a);
        if (this.W.m.K.e() && (!this.W.T() || this.W.s.h.l().size() > 1 || $$3 != null)) {
            this.ai.a(true);
            this.ai.a($$0, $$0.a(), $$2, $$3);
        } else {
            this.ai.a(false);
        }
    }

    private void j(fhz $$0, fgf $$1) {
        fgs $$2 = this.W.m;
        if (!$$2.aB().a()) {
            return;
        }
        if (this.W.q.j() == dct.d && !this.a(this.W.v)) {
            return;
        }
        RenderSystem.enableBlend();
        if (this.af.d() && !this.W.s.go() && !$$2.V().c().booleanValue()) {
            ffy $$3 = this.W.j.l();
            Matrix4fStack $$4 = RenderSystem.getModelViewStack();
            $$4.pushMatrix();
            $$4.mul((Matrix4fc)$$0.c().c().a());
            $$4.translate((float)($$0.a() / 2), (float)($$0.b() / 2), 0.0f);
            $$4.rotateX(-$$3.d() * ((float)Math.PI / 180));
            $$4.rotateY($$3.e() * ((float)Math.PI / 180));
            $$4.scale(-1.0f, -1.0f, -1.0f);
            RenderSystem.applyModelViewMatrix();
            RenderSystem.renderCrosshair(10);
            $$4.popMatrix();
            RenderSystem.applyModelViewMatrix();
        } else {
            RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.ONE_MINUS_DST_COLOR, GlStateManager.DestFactor.ONE_MINUS_SRC_COLOR, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            int $$5 = 15;
            $$0.a(b, ($$0.a() - 15) / 2, ($$0.b() - 15) / 2, 15, 15);
            if (this.W.m.D().c() == ffx.b) {
                float $$6 = this.W.s.F(0.0f);
                boolean $$7 = false;
                if (this.W.u != null && this.W.u instanceof btn && $$6 >= 1.0f) {
                    $$7 = this.W.s.gr() > 5.0f;
                    $$7 &= this.W.u.bE();
                }
                int $$8 = $$0.b() / 2 - 7 + 16;
                int $$9 = $$0.a() / 2 - 8;
                if ($$7) {
                    $$0.a(c, $$9, $$8, 16, 16);
                } else if ($$6 < 1.0f) {
                    int $$10 = (int)($$6 * 17.0f);
                    $$0.a(d, $$9, $$8, 16, 4);
                    $$0.a(e, 16, 4, 0, 0, $$9, $$8, $$10, 4);
                }
            }
            RenderSystem.defaultBlendFunc();
        }
        RenderSystem.disableBlend();
    }

    private boolean a(@Nullable exa $$0) {
        if ($$0 == null) {
            return false;
        }
        if ($$0.c() == exa.a.c) {
            return ((ewz)$$0).a() instanceof bqv;
        }
        if ($$0.c() == exa.a.b) {
            fzf $$2 = this.W.r;
            jd $$1 = ((ewy)$$0).a();
            return $$2.a_($$1).b($$2, $$1) != null;
        }
        return false;
    }

    private void k(fhz $$0, fgf $$1) {
        fpl $$3;
        fod fod2;
        Collection<brz> $$2 = this.W.s.et();
        if ($$2.isEmpty() || (fod2 = this.W.y) instanceof fpl && ($$3 = (fpl)fod2).G()) {
            return;
        }
        RenderSystem.enableBlend();
        int $$4 = 0;
        int $$5 = 0;
        grj $$6 = this.W.aE();
        ArrayList $$7 = Lists.newArrayListWithExpectedSize((int)$$2.size());
        for (brz $$8 : Ordering.natural().reverse().sortedCopy($$2)) {
            jm<brx> $$9 = $$8.c();
            if (!$$8.h()) continue;
            int $$10 = $$0.a();
            int $$11 = 1;
            if (this.W.K()) {
                $$11 += 15;
            }
            if ($$9.a().h()) {
                $$10 -= 25 * ++$$4;
            } else {
                $$10 -= 25 * ++$$5;
                $$11 += 26;
            }
            float $$12 = 1.0f;
            if ($$8.f()) {
                $$0.a(f, $$10, $$11, 24, 24);
            } else {
                $$0.a(g, $$10, $$11, 24, 24);
                if ($$8.a(200)) {
                    int $$13 = $$8.d();
                    int $$14 = 10 - $$13 / 20;
                    $$12 = ayo.a((float)$$13 / 10.0f / 5.0f * 0.5f, 0.0f, 0.5f) + ayo.b((float)$$13 * (float)Math.PI / 5.0f) * ayo.a((float)$$14 / 10.0f * 0.25f, 0.0f, 0.25f);
                }
            }
            gql $$15 = $$6.a($$9);
            int $$16 = $$10;
            int $$17 = $$11;
            float $$18 = $$12;
            $$7.add(() -> {
                $$0.a(1.0f, 1.0f, 1.0f, $$18);
                $$0.a($$16 + 3, $$17 + 3, 0, 18, 18, $$15);
                $$0.a(1.0f, 1.0f, 1.0f, 1.0f);
            });
        }
        $$7.forEach(Runnable::run);
        RenderSystem.disableBlend();
    }

    private void l(fhz $$0, fgf $$1) {
        if (this.W.q.j() == dct.d) {
            this.ah.a($$0);
        } else {
            this.m($$0, $$1);
        }
        int $$2 = $$0.a() / 2 - 91;
        bty $$3 = this.W.s.q();
        if ($$3 != null) {
            this.a($$3, $$0, $$2);
        } else if (this.m()) {
            this.a($$0, $$2);
        }
        if (this.W.q.a()) {
            this.b($$0);
        }
        this.c($$0);
        if (this.W.q.j() != dct.d) {
            this.a($$0);
        } else if (this.W.s.R_()) {
            this.ah.b($$0);
        }
    }

    private void m(fhz $$0, fgf $$1) {
        cmx $$2 = this.n();
        if ($$2 == null) {
            return;
        }
        cuq $$3 = $$2.eU();
        btg $$4 = $$2.fq().e();
        int $$5 = $$0.a() / 2;
        int $$6 = 182;
        int $$7 = 91;
        RenderSystem.enableBlend();
        $$0.c().a();
        $$0.c().a(0.0f, 0.0f, -90.0f);
        $$0.a(h, $$5 - 91, $$0.b() - 22, 182, 22);
        $$0.a(i, $$5 - 91 - 1 + $$2.fY().k * 20, $$0.b() - 22 - 1, 24, 23);
        if (!$$3.e()) {
            if ($$4 == btg.a) {
                $$0.a(j, $$5 - 91 - 29, $$0.b() - 23, 29, 24);
            } else {
                $$0.a(k, $$5 + 91, $$0.b() - 23, 29, 24);
            }
        }
        $$0.c().b();
        RenderSystem.disableBlend();
        int $$8 = 1;
        for (int $$9 = 0; $$9 < 9; ++$$9) {
            int $$10 = $$5 - 90 + $$9 * 20 + 2;
            int $$11 = $$0.b() - 16 - 3;
            this.a($$0, $$10, $$11, $$1, $$2, $$2.fY().h.get($$9), $$8++);
        }
        if (!$$3.e()) {
            int $$12 = $$0.b() - 16 - 3;
            if ($$4 == btg.a) {
                this.a($$0, $$5 - 91 - 26, $$12, $$1, $$2, $$3, $$8++);
            } else {
                this.a($$0, $$5 + 91 + 10, $$12, $$1, $$2, $$3, $$8++);
            }
        }
        if (this.W.m.D().c() == ffx.c) {
            RenderSystem.enableBlend();
            float $$13 = this.W.s.F(0.0f);
            if ($$13 < 1.0f) {
                int $$14 = $$0.b() - 20;
                int $$15 = $$5 + 91 + 6;
                if ($$4 == btg.b) {
                    $$15 = $$5 - 91 - 22;
                }
                int $$16 = (int)($$13 * 19.0f);
                $$0.a(l, $$15, $$14, 18, 18);
                $$0.a(m, 18, 18, 0, 18 - $$16, $$15, $$14 + 18 - $$16, 18, $$16);
            }
            RenderSystem.disableBlend();
        }
    }

    private void a(bty $$0, fhz $$1, int $$2) {
        this.W.aH().a("jumpBar");
        float $$3 = this.W.s.v();
        int $$4 = 182;
        int $$5 = (int)($$3 * 183.0f);
        int $$6 = $$1.b() - 32 + 3;
        RenderSystem.enableBlend();
        $$1.a(n, $$2, $$6, 182, 5);
        if ($$0.c() > 0) {
            $$1.a(o, $$2, $$6, 182, 5);
        } else if ($$5 > 0) {
            $$1.a(p, 182, 5, 0, 0, $$2, $$6, $$5, 5);
        }
        RenderSystem.disableBlend();
        this.W.aH().c();
    }

    private void a(fhz $$0, int $$1) {
        this.W.aH().a("expBar");
        int $$2 = this.W.s.gh();
        if ($$2 > 0) {
            int $$3 = 182;
            int $$4 = (int)(this.W.s.cs * 183.0f);
            int $$5 = $$0.b() - 32 + 3;
            RenderSystem.enableBlend();
            $$0.a(q, $$1, $$5, 182, 5);
            if ($$4 > 0) {
                $$0.a(r, 182, 5, 0, 0, $$1, $$5, $$4, 5);
            }
            RenderSystem.disableBlend();
        }
        this.W.aH().c();
    }

    private void n(fhz $$0, fgf $$1) {
        int $$2 = this.W.s.cq;
        if (this.m() && $$2 > 0) {
            this.W.aH().a("expLevel");
            String $$3 = "" + $$2;
            int $$4 = ($$0.a() - this.f().b($$3)) / 2;
            int $$5 = $$0.b() - 31 - 4;
            $$0.a(this.f(), $$3, $$4 + 1, $$5, 0, false);
            $$0.a(this.f(), $$3, $$4 - 1, $$5, 0, false);
            $$0.a(this.f(), $$3, $$4, $$5 + 1, 0, false);
            $$0.a(this.f(), $$3, $$4, $$5 - 1, 0, false);
            $$0.a(this.f(), $$3, $$4, $$5, 8453920, false);
            this.W.aH().c();
        }
    }

    private boolean m() {
        return this.W.s.q() == null && this.W.q.d();
    }

    private void a(fhz $$0) {
        this.W.aH().a("selectedItemName");
        if (this.ad > 0 && !this.ae.e()) {
            int $$5;
            xn $$1 = wz.i().b(this.ae.w()).a(this.ae.y().a());
            if (this.ae.b(kq.g)) {
                $$1.a(n.u);
            }
            int $$2 = this.f().a($$1);
            int $$3 = ($$0.a() - $$2) / 2;
            int $$4 = $$0.b() - 59;
            if (!this.W.q.a()) {
                $$4 += 14;
            }
            if (($$5 = (int)((float)this.ad * 256.0f / 10.0f)) > 255) {
                $$5 = 255;
            }
            if ($$5 > 0) {
                $$0.a(this.f(), (wz)$$1, $$3, $$4, $$2, axy.b.b($$5, -1));
            }
        }
        this.W.aH().c();
    }

    private void o(fhz $$0, fgf $$1) {
        xn $$3;
        if (!this.W.K()) {
            return;
        }
        this.W.aH().a("demo");
        if (this.W.r.Z() >= 120500L) {
            wz $$2 = L;
        } else {
            $$3 = wz.a("demo.remainingTime", new Object[]{azl.a((int)(120500L - this.W.r.Z()), this.W.r.s().f())});
        }
        int $$4 = this.f().a($$3);
        int $$5 = $$0.a() - $$4 - 10;
        int $$6 = 5;
        $$0.a(this.f(), (wz)$$3, $$5, 5, $$4, -1);
        this.W.aH().c();
    }

    private void a(fhz $$02, exy $$1) {
        int $$6;
        eyg $$22 = $$1.a();
        yp $$3 = $$1.a(ys.c);
        final class A
        extends Record {
            final wz a;
            final wz b;
            final int c;

            A(wz $$0, wz $$1, int $$2) {
                this.a = $$0;
                this.b = $$1;
                this.c = $$2;
            }

            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{A.class, "name;score;scoreWidth", "a", "b", "c"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{A.class, "name;score;scoreWidth", "a", "b", "c"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{A.class, "name;score;scoreWidth", "a", "b", "c"}, this, $$0);
            }

            public wz a() {
                return this.a;
            }

            public wz b() {
                return this.b;
            }

            public int c() {
                return this.c;
            }
        }
        A[] $$4 = (A[])$$22.i($$1).stream().filter($$0 -> !$$0.a()).sorted(K).limit(15L).map($$2 -> {
            eyb $$3 = $$22.e($$2.c());
            wz $$4 = $$2.b();
            xn $$5 = eyb.a($$3, $$4);
            xn $$6 = $$2.a($$3);
            int $$7 = this.f().a($$6);
            return new A($$5, $$6, $$7);
        }).toArray($$0 -> new A[$$0]);
        wz $$5 = $$1.d();
        int $$7 = $$6 = this.f().a($$5);
        int $$8 = this.f().b(Q);
        for (A $$9 : $$4) {
            $$7 = Math.max($$7, this.f().a($$9.a) + ($$9.c > 0 ? $$8 + $$9.c : 0));
        }
        int $$10 = $$7;
        $$02.a(() -> {
            int $$5 = $$4.length;
            int $$6 = $$5 * this.f().b;
            int $$7 = $$02.b() / 2 + $$6 / 3;
            int $$8 = 3;
            int $$9 = $$02.a() - $$10 - 3;
            int $$10 = $$02.a() - 3 + 2;
            int $$11 = this.W.m.b(0.3f);
            int $$12 = this.W.m.b(0.4f);
            int $$13 = $$7 - $$5 * this.f().b;
            $$02.a($$9 - 2, $$13 - this.f().b - 1, $$10, $$13 - 1, $$12);
            $$02.a($$9 - 2, $$13 - 1, $$10, $$7, $$11);
            $$02.a(this.f(), $$5, $$9 + $$10 / 2 - $$6 / 2, $$13 - this.f().b, -1, false);
            for (int $$14 = 0; $$14 < $$5; ++$$14) {
                A $$15 = $$4[$$14];
                int $$16 = $$7 - ($$5 - $$14) * this.f().b;
                $$02.a(this.f(), $$15.a, $$9, $$16, -1, false);
                $$02.a(this.f(), $$15.b, $$10 - $$15.c, $$16, -1, false);
            }
        });
    }

    @Nullable
    private cmx n() {
        cmx $$0;
        bsr bsr2 = this.W.an();
        return bsr2 instanceof cmx ? ($$0 = (cmx)bsr2) : null;
    }

    @Nullable
    private btn o() {
        cmx $$0 = this.n();
        if ($$0 != null) {
            bsr $$1 = $$0.dc();
            if ($$1 == null) {
                return null;
            }
            if ($$1 instanceof btn) {
                return (btn)$$1;
            }
        }
        return null;
    }

    private int a(@Nullable btn $$0) {
        if ($$0 == null || !$$0.bH()) {
            return 0;
        }
        float $$1 = $$0.eN();
        int $$2 = (int)($$1 + 0.5f) / 2;
        if ($$2 > 30) {
            $$2 = 30;
        }
        return $$2;
    }

    private int a(int $$0) {
        return (int)Math.ceil((double)$$0 / 10.0);
    }

    private void b(fhz $$0) {
        cmx $$1 = this.n();
        if ($$1 == null) {
            return;
        }
        int $$2 = ayo.f($$1.ew());
        boolean $$3 = this.at > (long)this.Y && (this.at - (long)this.Y) / 3L % 2L == 1L;
        long $$4 = ad.c();
        if ($$2 < this.aq && $$1.am > 0) {
            this.as = $$4;
            this.at = this.Y + 20;
        } else if ($$2 > this.aq && $$1.am > 0) {
            this.as = $$4;
            this.at = this.Y + 10;
        }
        if ($$4 - this.as > 1000L) {
            this.aq = $$2;
            this.ar = $$2;
            this.as = $$4;
        }
        this.aq = $$2;
        int $$5 = this.ar;
        this.V.b((long)(this.Y * 312871));
        int $$6 = $$0.a() / 2 - 91;
        int $$7 = $$0.a() / 2 + 91;
        int $$8 = $$0.b() - 39;
        float $$9 = Math.max((float)$$1.g(buw.s), (float)Math.max($$5, $$2));
        int $$10 = ayo.f($$1.fo());
        int $$11 = ayo.f(($$9 + (float)$$10) / 2.0f / 10.0f);
        int $$12 = Math.max(10 - ($$11 - 2), 3);
        int $$13 = $$8 - 10;
        int $$14 = -1;
        if ($$1.b(bsb.j)) {
            $$14 = this.Y % ayo.f($$9 + 5.0f);
        }
        this.W.aH().a("armor");
        fhy.a($$0, $$1, $$8, $$11, $$12, $$6);
        this.W.aH().b("health");
        this.a($$0, $$1, $$6, $$8, $$12, $$14, $$9, $$2, $$5, $$10, $$3);
        btn $$15 = this.o();
        int $$16 = this.a($$15);
        if ($$16 == 0) {
            this.W.aH().b("food");
            this.a($$0, $$1, $$8, $$7);
            $$13 -= 10;
        }
        this.W.aH().b("air");
        int $$17 = $$1.cl();
        int $$18 = Math.min($$1.cm(), $$17);
        if (((bsr)$$1).a(awk.a) || $$18 < $$17) {
            int $$19 = this.a($$16) - 1;
            $$13 -= $$19 * 10;
            int $$20 = ayo.c((double)($$18 - 2) * 10.0 / (double)$$17);
            int $$21 = ayo.c((double)$$18 * 10.0 / (double)$$17) - $$20;
            RenderSystem.enableBlend();
            for (int $$22 = 0; $$22 < $$20 + $$21; ++$$22) {
                if ($$22 < $$20) {
                    $$0.a(B, $$7 - $$22 * 8 - 9, $$13, 9, 9);
                    continue;
                }
                $$0.a(C, $$7 - $$22 * 8 - 9, $$13, 9, 9);
            }
            RenderSystem.disableBlend();
        }
        this.W.aH().c();
    }

    private static void a(fhz $$0, cmx $$1, int $$2, int $$3, int $$4, int $$5) {
        int $$6 = $$1.eK();
        if ($$6 <= 0) {
            return;
        }
        RenderSystem.enableBlend();
        int $$7 = $$2 - ($$3 - 1) * $$4 - 10;
        for (int $$8 = 0; $$8 < 10; ++$$8) {
            int $$9 = $$5 + $$8 * 8;
            if ($$8 * 2 + 1 < $$6) {
                $$0.a(u, $$9, $$7, 9, 9);
            }
            if ($$8 * 2 + 1 == $$6) {
                $$0.a(t, $$9, $$7, 9, 9);
            }
            if ($$8 * 2 + 1 <= $$6) continue;
            $$0.a(s, $$9, $$7, 9, 9);
        }
        RenderSystem.disableBlend();
    }

    private void a(fhz $$0, cmx $$1, int $$2, int $$3, int $$4, int $$5, float $$6, int $$7, int $$8, int $$9, boolean $$10) {
        b $$11 = fhy$b.a($$1);
        boolean $$12 = $$1.dO().A_().l();
        int $$13 = ayo.c((double)$$6 / 2.0);
        int $$14 = ayo.c((double)$$9 / 2.0);
        int $$15 = $$13 * 2;
        for (int $$16 = $$13 + $$14 - 1; $$16 >= 0; --$$16) {
            int $$23;
            boolean $$22;
            int $$17 = $$16 / 10;
            int $$18 = $$16 % 10;
            int $$19 = $$2 + $$18 * 8;
            int $$20 = $$3 - $$17 * $$4;
            if ($$7 + $$9 <= 4) {
                $$20 += this.V.a(2);
            }
            if ($$16 < $$13 && $$16 == $$5) {
                $$20 -= 2;
            }
            this.a($$0, fhy$b.a, $$19, $$20, $$12, $$10, false);
            int $$21 = $$16 * 2;
            boolean bl2 = $$22 = $$16 >= $$13;
            if ($$22 && ($$23 = $$21 - $$15) < $$9) {
                boolean $$24 = $$23 + 1 == $$9;
                this.a($$0, $$11 == fhy$b.d ? $$11 : fhy$b.e, $$19, $$20, $$12, false, $$24);
            }
            if ($$10 && $$21 < $$8) {
                boolean $$25 = $$21 + 1 == $$8;
                this.a($$0, $$11, $$19, $$20, $$12, true, $$25);
            }
            if ($$21 >= $$7) continue;
            boolean $$26 = $$21 + 1 == $$7;
            this.a($$0, $$11, $$19, $$20, $$12, false, $$26);
        }
    }

    private void a(fhz $$0, b $$1, int $$2, int $$3, boolean $$4, boolean $$5, boolean $$6) {
        RenderSystem.enableBlend();
        $$0.a($$1.a($$4, $$6, $$5), $$2, $$3, 9, 9);
        RenderSystem.disableBlend();
    }

    private void a(fhz $$0, cmx $$1, int $$2, int $$3) {
        cpq $$4 = $$1.gi();
        int $$5 = $$4.a();
        RenderSystem.enableBlend();
        for (int $$6 = 0; $$6 < 10; ++$$6) {
            akr $$13;
            akr $$12;
            akr $$11;
            int $$7 = $$2;
            if ($$1.b(bsb.q)) {
                akr $$8 = v;
                akr $$9 = w;
                akr $$10 = x;
            } else {
                $$11 = y;
                $$12 = z;
                $$13 = A;
            }
            if ($$1.gi().e() <= 0.0f && this.Y % ($$5 * 3 + 1) == 0) {
                $$7 += this.V.a(3) - 1;
            }
            int $$14 = $$3 - $$6 * 8 - 9;
            $$0.a($$11, $$14, $$7, 9, 9);
            if ($$6 * 2 + 1 < $$5) {
                $$0.a($$13, $$14, $$7, 9, 9);
            }
            if ($$6 * 2 + 1 != $$5) continue;
            $$0.a($$12, $$14, $$7, 9, 9);
        }
        RenderSystem.disableBlend();
    }

    private void c(fhz $$0) {
        btn $$1 = this.o();
        if ($$1 == null) {
            return;
        }
        int $$2 = this.a($$1);
        if ($$2 == 0) {
            return;
        }
        int $$3 = (int)Math.ceil($$1.ew());
        this.W.aH().b("mountHealth");
        int $$4 = $$0.b() - 39;
        int $$5 = $$0.a() / 2 + 91;
        int $$6 = $$4;
        int $$7 = 0;
        RenderSystem.enableBlend();
        while ($$2 > 0) {
            int $$8 = Math.min($$2, 10);
            $$2 -= $$8;
            for (int $$9 = 0; $$9 < $$8; ++$$9) {
                int $$10 = $$5 - $$9 * 8 - 9;
                $$0.a(D, $$10, $$6, 9, 9);
                if ($$9 * 2 + 1 + $$7 < $$3) {
                    $$0.a(E, $$10, $$6, 9, 9);
                }
                if ($$9 * 2 + 1 + $$7 != $$3) continue;
                $$0.a(F, $$10, $$6, 9, 9);
            }
            $$6 -= 10;
            $$7 += 20;
        }
        RenderSystem.disableBlend();
    }

    private void a(fhz $$0, akr $$1, float $$2) {
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        $$0.a(1.0f, 1.0f, 1.0f, $$2);
        $$0.a($$1, 0, 0, -90, 0.0f, 0.0f, $$0.a(), $$0.b(), $$0.a(), $$0.b());
        RenderSystem.disableBlend();
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        $$0.a(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void a(fhz $$0, float $$1) {
        float $$2;
        float $$3 = $$2 = (float)Math.min($$0.a(), $$0.b());
        float $$4 = Math.min((float)$$0.a() / $$2, (float)$$0.b() / $$3) * $$1;
        int $$5 = ayo.d($$2 * $$4);
        int $$6 = ayo.d($$3 * $$4);
        int $$7 = ($$0.a() - $$5) / 2;
        int $$8 = ($$0.b() - $$6) / 2;
        int $$9 = $$7 + $$5;
        int $$10 = $$8 + $$6;
        RenderSystem.enableBlend();
        $$0.a(I, $$7, $$8, -90, 0.0f, 0.0f, $$5, $$6, $$5, $$6);
        RenderSystem.disableBlend();
        $$0.a(gfh.F(), 0, $$10, $$0.a(), $$0.b(), -90, -16777216);
        $$0.a(gfh.F(), 0, 0, $$0.a(), $$8, -90, -16777216);
        $$0.a(gfh.F(), 0, $$8, $$7, $$10, -90, -16777216);
        $$0.a(gfh.F(), $$9, $$8, $$0.a(), $$10, -90, -16777216);
    }

    private void a(bsr $$0) {
        jd $$1 = jd.a($$0.dt(), $$0.dx(), $$0.dz());
        float $$2 = gey.a($$0.dO().D_(), $$0.dO().A($$1));
        float $$3 = ayo.a(1.0f - $$2, 0.0f, 1.0f);
        this.a += ($$3 - this.a) * 0.01f;
    }

    private void a(fhz $$0, @Nullable bsr $$1) {
        dut $$2 = this.W.r.C_();
        float $$3 = 0.0f;
        if ($$1 != null) {
            float $$4 = (float)$$2.a($$1);
            double $$5 = Math.min($$2.p() * (double)$$2.q() * 1000.0, Math.abs($$2.k() - $$2.i()));
            double $$6 = Math.max((double)$$2.r(), $$5);
            if ((double)$$4 < $$6) {
                $$3 = 1.0f - (float)((double)$$4 / $$6);
            }
        }
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.ZERO, GlStateManager.DestFactor.ONE_MINUS_SRC_COLOR, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        if ($$3 > 0.0f) {
            $$3 = ayo.a($$3, 0.0f, 1.0f);
            $$0.a(0.0f, $$3, $$3, 1.0f);
        } else {
            float $$7 = this.a;
            $$7 = ayo.a($$7, 0.0f, 1.0f);
            $$0.a($$7, $$7, $$7, 1.0f);
        }
        $$0.a(G, 0, 0, -90, 0.0f, 0.0f, $$0.a(), $$0.b(), $$0.a(), $$0.b());
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        $$0.a(1.0f, 1.0f, 1.0f, 1.0f);
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
    }

    private void b(fhz $$0, float $$1) {
        if ($$1 < 1.0f) {
            $$1 *= $$1;
            $$1 *= $$1;
            $$1 = $$1 * 0.8f + 0.2f;
        }
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        $$0.a(1.0f, 1.0f, 1.0f, $$1);
        gql $$2 = this.W.ao().a().a(dga.ed.o());
        $$0.a(0, 0, -90, $$0.a(), $$0.b(), $$2);
        RenderSystem.disableBlend();
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        $$0.a(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void a(fhz $$0, int $$1, int $$2, fgf $$3, cmx $$4, cuq $$5, int $$6) {
        if ($$5.e()) {
            return;
        }
        float $$7 = (float)$$5.G() - $$3.a(false);
        if ($$7 > 0.0f) {
            float $$8 = 1.0f + $$7 / 5.0f;
            $$0.c().a();
            $$0.c().a($$1 + 8, $$2 + 12, 0.0f);
            $$0.c().b(1.0f / $$8, ($$8 + 1.0f) / 2.0f, 1.0f);
            $$0.c().a(-($$1 + 8), -($$2 + 12), 0.0f);
        }
        $$0.a($$4, $$5, $$1, $$2, $$6);
        if ($$7 > 0.0f) {
            $$0.c().b();
        }
        $$0.a(this.W.h, $$5, $$1, $$2);
    }

    public void a(boolean $$0) {
        this.q();
        if (!$$0) {
            this.p();
        }
    }

    private void p() {
        if (this.aa > 0) {
            --this.aa;
        }
        if (this.ak > 0) {
            --this.ak;
            if (this.ak <= 0) {
                this.al = null;
                this.am = null;
            }
        }
        ++this.Y;
        bsr $$0 = this.W.an();
        if ($$0 != null) {
            this.a($$0);
        }
        if (this.W.s != null) {
            cuq $$1 = this.W.s.fY().f();
            if ($$1.e()) {
                this.ad = 0;
            } else if (this.ae.e() || !$$1.a(this.ae.g()) || !$$1.w().equals(this.ae.w())) {
                this.ad = (int)(40.0 * this.W.m.B().c());
            } else if (this.ad > 0) {
                --this.ad;
            }
            this.ae = $$1;
        }
        this.X.a();
    }

    private void q() {
        guo $$0 = this.W.V();
        boolean $$1 = $$0 != null && $$0.bh();
        this.av = this.au;
        this.au = ayo.i(0.2f, this.au, $$1 ? 1.0f : 0.0f);
    }

    public void a(wz $$0) {
        xn $$1 = wz.a("record.nowPlaying", $$0);
        this.a($$1, true);
        this.W.aV().c($$1);
    }

    public void a(wz $$0, boolean $$1) {
        this.b(false);
        this.Z = $$0;
        this.aa = 60;
        this.ab = $$1;
    }

    public void b(boolean $$0) {
        this.ac = $$0;
    }

    public boolean b() {
        return this.ac && this.aa > 0;
    }

    public void a(int $$0, int $$1, int $$2) {
        if ($$0 >= 0) {
            this.an = $$0;
        }
        if ($$1 >= 0) {
            this.ao = $$1;
        }
        if ($$2 >= 0) {
            this.ap = $$2;
        }
        if (this.ak > 0) {
            this.ak = this.an + this.ao + this.ap;
        }
    }

    public void b(wz $$0) {
        this.am = $$0;
    }

    public void c(wz $$0) {
        this.al = $$0;
        this.ak = this.an + this.ao + this.ap;
    }

    public void c() {
        this.al = null;
        this.am = null;
        this.ak = 0;
    }

    public fin d() {
        return this.X;
    }

    public int e() {
        return this.Y;
    }

    public fhx f() {
        return this.W.h;
    }

    public fkl g() {
        return this.ah;
    }

    public fjn h() {
        return this.ai;
    }

    public void i() {
        this.ai.a();
        this.aj.a();
        this.W.aw().a();
        this.af.o();
        this.X.a(true);
    }

    public fil j() {
        return this.aj;
    }

    public fiu k() {
        return this.af;
    }

    public void l() {
        this.af.a();
    }

    public void b(fhz $$0, fgf $$1) {
        int $$2;
        if (this.W.m.af().c().booleanValue() && (this.au > 0.0f || this.av > 0.0f) && ($$2 = ayo.d(255.0f * ayo.a(ayo.i($$1.b(), this.av, this.au), 0.0f, 1.0f))) > 8) {
            fhx $$3 = this.f();
            int $$4 = $$3.a(M);
            int $$5 = axy.b.b($$2, -1);
            int $$6 = $$0.a() - $$4 - 2;
            int $$7 = $$0.b() - 35;
            $$0.a($$3, M, $$6, $$7, $$4, $$5);
        }
    }

    static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b(akr.b("hud/heart/container"), akr.b("hud/heart/container_blinking"), akr.b("hud/heart/container"), akr.b("hud/heart/container_blinking"), akr.b("hud/heart/container_hardcore"), akr.b("hud/heart/container_hardcore_blinking"), akr.b("hud/heart/container_hardcore"), akr.b("hud/heart/container_hardcore_blinking"));
        public static final /* enum */ b b = new b(akr.b("hud/heart/full"), akr.b("hud/heart/full_blinking"), akr.b("hud/heart/half"), akr.b("hud/heart/half_blinking"), akr.b("hud/heart/hardcore_full"), akr.b("hud/heart/hardcore_full_blinking"), akr.b("hud/heart/hardcore_half"), akr.b("hud/heart/hardcore_half_blinking"));
        public static final /* enum */ b c = new b(akr.b("hud/heart/poisoned_full"), akr.b("hud/heart/poisoned_full_blinking"), akr.b("hud/heart/poisoned_half"), akr.b("hud/heart/poisoned_half_blinking"), akr.b("hud/heart/poisoned_hardcore_full"), akr.b("hud/heart/poisoned_hardcore_full_blinking"), akr.b("hud/heart/poisoned_hardcore_half"), akr.b("hud/heart/poisoned_hardcore_half_blinking"));
        public static final /* enum */ b d = new b(akr.b("hud/heart/withered_full"), akr.b("hud/heart/withered_full_blinking"), akr.b("hud/heart/withered_half"), akr.b("hud/heart/withered_half_blinking"), akr.b("hud/heart/withered_hardcore_full"), akr.b("hud/heart/withered_hardcore_full_blinking"), akr.b("hud/heart/withered_hardcore_half"), akr.b("hud/heart/withered_hardcore_half_blinking"));
        public static final /* enum */ b e = new b(akr.b("hud/heart/absorbing_full"), akr.b("hud/heart/absorbing_full_blinking"), akr.b("hud/heart/absorbing_half"), akr.b("hud/heart/absorbing_half_blinking"), akr.b("hud/heart/absorbing_hardcore_full"), akr.b("hud/heart/absorbing_hardcore_full_blinking"), akr.b("hud/heart/absorbing_hardcore_half"), akr.b("hud/heart/absorbing_hardcore_half_blinking"));
        public static final /* enum */ b f = new b(akr.b("hud/heart/frozen_full"), akr.b("hud/heart/frozen_full_blinking"), akr.b("hud/heart/frozen_half"), akr.b("hud/heart/frozen_half_blinking"), akr.b("hud/heart/frozen_hardcore_full"), akr.b("hud/heart/frozen_hardcore_full_blinking"), akr.b("hud/heart/frozen_hardcore_half"), akr.b("hud/heart/frozen_hardcore_half_blinking"));
        private final akr g;
        private final akr h;
        private final akr i;
        private final akr j;
        private final akr k;
        private final akr l;
        private final akr m;
        private final akr n;
        private static final /* synthetic */ b[] o;

        public static b[] values() {
            return (b[])o.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(akr $$0, akr $$1, akr $$2, akr $$3, akr $$4, akr $$5, akr $$6, akr $$7) {
            this.g = $$0;
            this.h = $$1;
            this.i = $$2;
            this.j = $$3;
            this.k = $$4;
            this.l = $$5;
            this.m = $$6;
            this.n = $$7;
        }

        public akr a(boolean $$0, boolean $$1, boolean $$2) {
            if (!$$0) {
                if ($$1) {
                    return $$2 ? this.j : this.i;
                }
                return $$2 ? this.h : this.g;
            }
            if ($$1) {
                return $$2 ? this.n : this.m;
            }
            return $$2 ? this.l : this.k;
        }

        static b a(cmx $$0) {
            b $$4;
            if ($$0.b(bsb.s)) {
                b $$1 = c;
            } else if ($$0.b(bsb.t)) {
                b $$2 = d;
            } else if ($$0.cp()) {
                b $$3 = f;
            } else {
                $$4 = b;
            }
            return $$4;
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c, d, e, f};
        }

        static {
            o = fhy$b.a();
        }
    }
}

