/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.joml.Matrix4f
 */
import com.mojang.blaze3d.systems.RenderSystem;
import javax.annotation.Nullable;
import org.joml.Matrix4f;

public class gfj {
    private static final akr a = akr.b("textures/misc/underwater.png");

    public static void a(fgo $$0, fbi $$1) {
        dtc $$3;
        geb $$2 = $$0.s;
        if (!$$2.ag && ($$3 = gfj.a($$2)) != null) {
            gfj.a($$0.ao().a().a($$3), $$1);
        }
        if (!$$0.s.R_()) {
            if (((bsr)$$0.s).a(awk.a)) {
                gfj.b($$0, $$1);
            }
            if ($$0.s.bR()) {
                gfj.c($$0, $$1);
            }
        }
    }

    @Nullable
    private static dtc a(cmx $$0) {
        jd.a $$1 = new jd.a();
        for (int $$2 = 0; $$2 < 8; ++$$2) {
            double $$3 = $$0.dt() + (double)(((float)(($$2 >> 0) % 2) - 0.5f) * $$0.dj() * 0.8f);
            double $$4 = $$0.dx() + (double)(((float)(($$2 >> 1) % 2) - 0.5f) * 0.1f * $$0.eb());
            double $$5 = $$0.dz() + (double)(((float)(($$2 >> 2) % 2) - 0.5f) * $$0.dj() * 0.8f);
            $$1.b($$3, $$4, $$5);
            dtc $$6 = $$0.dO().a_($$1);
            if ($$6.l() == dmf.a || !$$6.p($$0.dO(), $$1)) continue;
            return $$6;
        }
        return null;
    }

    private static void a(gql $$0, fbi $$1) {
        RenderSystem.setShaderTexture(0, $$0.i());
        RenderSystem.setShader(ges::r);
        float $$2 = 0.1f;
        float $$3 = -1.0f;
        float $$4 = 1.0f;
        float $$5 = -1.0f;
        float $$6 = 1.0f;
        float $$7 = -0.5f;
        float $$8 = $$0.c();
        float $$9 = $$0.d();
        float $$10 = $$0.g();
        float $$11 = $$0.h();
        Matrix4f $$12 = $$1.c().a();
        fbd $$13 = fbk.b().a(fbn.c.h, fbg.j);
        $$13.a($$12, -1.0f, -1.0f, -0.5f).a($$9, $$11).a(0.1f, 0.1f, 0.1f, 1.0f);
        $$13.a($$12, 1.0f, -1.0f, -0.5f).a($$8, $$11).a(0.1f, 0.1f, 0.1f, 1.0f);
        $$13.a($$12, 1.0f, 1.0f, -0.5f).a($$8, $$10).a(0.1f, 0.1f, 0.1f, 1.0f);
        $$13.a($$12, -1.0f, 1.0f, -0.5f).a($$9, $$10).a(0.1f, 0.1f, 0.1f, 1.0f);
        fbe.a($$13.b());
    }

    private static void b(fgo $$0, fbi $$1) {
        RenderSystem.setShader(ges::q);
        RenderSystem.setShaderTexture(0, a);
        jd $$2 = jd.a($$0.s.dt(), $$0.s.dx(), $$0.s.dz());
        float $$3 = gey.a($$0.s.dO().D_(), $$0.s.dO().A($$2));
        RenderSystem.enableBlend();
        RenderSystem.setShaderColor($$3, $$3, $$3, 0.1f);
        float $$4 = 4.0f;
        float $$5 = -1.0f;
        float $$6 = 1.0f;
        float $$7 = -1.0f;
        float $$8 = 1.0f;
        float $$9 = -0.5f;
        float $$10 = -$$0.s.dE() / 64.0f;
        float $$11 = $$0.s.dG() / 64.0f;
        Matrix4f $$12 = $$1.c().a();
        fbd $$13 = fbk.b().a(fbn.c.h, fbg.i);
        $$13.a($$12, -1.0f, -1.0f, -0.5f).a(4.0f + $$10, 4.0f + $$11);
        $$13.a($$12, 1.0f, -1.0f, -0.5f).a(0.0f + $$10, 4.0f + $$11);
        $$13.a($$12, 1.0f, 1.0f, -0.5f).a(0.0f + $$10, 0.0f + $$11);
        $$13.a($$12, -1.0f, 1.0f, -0.5f).a(4.0f + $$10, 0.0f + $$11);
        fbe.a($$13.b());
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        RenderSystem.disableBlend();
    }

    private static void c(fgo $$0, fbi $$1) {
        RenderSystem.setShader(ges::r);
        RenderSystem.depthFunc(519);
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        gql $$2 = gss.b.c();
        RenderSystem.setShaderTexture(0, $$2.i());
        float $$3 = $$2.c();
        float $$4 = $$2.d();
        float $$5 = ($$3 + $$4) / 2.0f;
        float $$6 = $$2.g();
        float $$7 = $$2.h();
        float $$8 = ($$6 + $$7) / 2.0f;
        float $$9 = $$2.k();
        float $$10 = ayo.i($$9, $$3, $$5);
        float $$11 = ayo.i($$9, $$4, $$5);
        float $$12 = ayo.i($$9, $$6, $$8);
        float $$13 = ayo.i($$9, $$7, $$8);
        float $$14 = 1.0f;
        for (int $$15 = 0; $$15 < 2; ++$$15) {
            $$1.a();
            float $$16 = -0.5f;
            float $$17 = 0.5f;
            float $$18 = -0.5f;
            float $$19 = 0.5f;
            float $$20 = -0.5f;
            $$1.a((float)(-($$15 * 2 - 1)) * 0.24f, -0.3f, 0.0f);
            $$1.a(a.d.rotationDegrees((float)($$15 * 2 - 1) * 10.0f));
            Matrix4f $$21 = $$1.c().a();
            fbd $$22 = fbk.b().a(fbn.c.h, fbg.j);
            $$22.a($$21, -0.5f, -0.5f, -0.5f).a($$11, $$13).a(1.0f, 1.0f, 1.0f, 0.9f);
            $$22.a($$21, 0.5f, -0.5f, -0.5f).a($$10, $$13).a(1.0f, 1.0f, 1.0f, 0.9f);
            $$22.a($$21, 0.5f, 0.5f, -0.5f).a($$10, $$12).a(1.0f, 1.0f, 1.0f, 0.9f);
            $$22.a($$21, -0.5f, 0.5f, -0.5f).a($$11, $$12).a(1.0f, 1.0f, 1.0f, 0.9f);
            fbe.a($$22.b());
            $$1.b();
        }
        RenderSystem.disableBlend();
        RenderSystem.depthMask(true);
        RenderSystem.depthFunc(515);
    }
}

