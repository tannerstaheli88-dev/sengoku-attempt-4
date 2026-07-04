/*
 * Decompiled with CFR 0.152.
 */
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;

public class fsc
extends fjs {
    private static final fjz c = new fjz(akr.b("recipe_book/tab"), akr.b("recipe_book/tab_selected"));
    private final fgw d;
    private static final float e = 15.0f;
    private float f;

    public fsc(fgw $$0) {
        super(0, 0, 35, 27, false);
        this.d = $$0;
        this.a(c);
    }

    public void a(fgo $$0) {
        fga $$1 = $$0.s.m();
        List<fse> $$2 = $$1.a(this.d);
        if (!($$0.s.cd instanceof cri)) {
            return;
        }
        for (fse $$3 : $$2) {
            for (czb<?> $$4 : $$3.a($$1.a((cri)$$0.s.cd))) {
                if (!$$1.d($$4)) continue;
                this.f = 15.0f;
                return;
            }
        }
    }

    @Override
    public void b(fhz $$0, int $$1, int $$2, float $$3) {
        if (this.a == null) {
            return;
        }
        if (this.f > 0.0f) {
            float $$4 = 1.0f + 0.1f * (float)Math.sin(this.f / 15.0f * (float)Math.PI);
            $$0.c().a();
            $$0.c().a(this.D() + 8, this.E() + 12, 0.0f);
            $$0.c().b(1.0f, $$4, 1.0f);
            $$0.c().a(-(this.D() + 8), -(this.E() + 12), 0.0f);
        }
        fgo $$5 = fgo.Q();
        RenderSystem.disableDepthTest();
        akr $$6 = this.a.a(true, this.b);
        int $$7 = this.D();
        if (this.b) {
            $$7 -= 2;
        }
        $$0.a($$6, $$7, this.E(), this.g, this.h);
        RenderSystem.enableDepthTest();
        this.a($$0, $$5.ar());
        if (this.f > 0.0f) {
            $$0.c().b();
            this.f -= $$3;
        }
    }

    private void a(fhz $$0, glh $$1) {
        int $$3;
        List<cuq> $$2 = this.d.a();
        int n2 = $$3 = this.b ? -2 : 0;
        if ($$2.size() == 1) {
            $$0.b($$2.get(0), this.D() + 9 + $$3, this.E() + 5);
        } else if ($$2.size() == 2) {
            $$0.b($$2.get(0), this.D() + 3 + $$3, this.E() + 5);
            $$0.b($$2.get(1), this.D() + 14 + $$3, this.E() + 5);
        }
    }

    public fgw b() {
        return this.d;
    }

    public boolean a(fga $$0) {
        List<fse> $$1 = $$0.a(this.d);
        this.k = false;
        if ($$1 != null) {
            for (fse $$2 : $$1) {
                if (!$$2.b() || !$$2.d()) continue;
                this.k = true;
                break;
            }
        }
        return this.k;
    }
}

