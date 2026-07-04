/*
 * Decompiled with CFR 0.152.
 */
import com.mojang.blaze3d.systems.RenderSystem;

public abstract class fid
extends fik {
    protected static final int e = 2;
    private static final fjz a = new fjz(akr.b("widget/button"), akr.b("widget/button_disabled"), akr.b("widget/button_highlighted"));

    public fid(int $$0, int $$1, int $$2, int $$3, wz $$4) {
        super($$0, $$1, $$2, $$3, $$4);
    }

    public abstract void b();

    @Override
    protected void b(fhz $$0, int $$1, int $$2, float $$3) {
        fgo $$4 = fgo.Q();
        $$0.a(1.0f, 1.0f, 1.0f, this.l);
        RenderSystem.enableBlend();
        RenderSystem.enableDepthTest();
        $$0.a(a.a(this.j, this.B()), this.D(), this.E(), this.y(), this.w());
        $$0.a(1.0f, 1.0f, 1.0f, 1.0f);
        int $$5 = this.j ? 0xFFFFFF : 0xA0A0A0;
        this.a($$0, $$4.h, $$5 | ayo.f(this.l * 255.0f) << 24);
    }

    public void a(fhz $$0, fhx $$1, int $$2) {
        this.a($$0, $$1, 2, $$2);
    }

    @Override
    public void a(double $$0, double $$1) {
        this.b();
    }

    @Override
    public boolean a(int $$0, int $$1, int $$2) {
        if (!this.j || !this.k) {
            return false;
        }
        if (fmn.a($$0)) {
            this.a(fgo.Q().aj());
            this.b();
            return true;
        }
        return false;
    }
}

