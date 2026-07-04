/*
 * Decompiled with CFR 0.152.
 */
public class fxt
extends fvt<ckr>
implements fuj {
    private final fyk a;
    private final fyk b;
    private final fyk f;
    private final fyk g;
    private final fyk h;
    private final fyk i;
    private final fyk j;

    public fxt(fyk $$0) {
        super(gfh::i);
        this.a = $$0.b("root");
        this.b = this.a.b("body");
        this.f = this.b.b("right_arm");
        this.g = this.b.b("left_arm");
        this.h = this.b.b("right_wing");
        this.i = this.b.b("left_wing");
        this.j = this.a.b("head");
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fyt $$2 = $$1.a("root", fyp.c(), fym.a(0.0f, -2.5f, 0.0f));
        $$2.a("head", fyp.c().a(0, 0).a(-2.5f, -5.0f, -2.5f, 5.0f, 5.0f, 5.0f, new fyo(0.0f)), fym.a(0.0f, 20.0f, 0.0f));
        fyt $$3 = $$2.a("body", fyp.c().a(0, 10).a(-1.5f, 0.0f, -1.0f, 3.0f, 4.0f, 2.0f, new fyo(0.0f)).a(0, 16).a(-1.5f, 1.0f, -1.0f, 3.0f, 5.0f, 2.0f, new fyo(-0.2f)), fym.a(0.0f, 20.0f, 0.0f));
        $$3.a("right_arm", fyp.c().a(23, 0).a(-1.25f, -0.5f, -1.0f, 2.0f, 4.0f, 2.0f, new fyo(-0.1f)), fym.a(-1.75f, 0.25f, 0.0f));
        $$3.a("left_arm", fyp.c().a(23, 6).a(-0.75f, -0.5f, -1.0f, 2.0f, 4.0f, 2.0f, new fyo(-0.1f)), fym.a(1.75f, 0.25f, 0.0f));
        $$3.a("left_wing", fyp.c().a(16, 14).a().a(0.0f, 0.0f, 0.0f, 0.0f, 5.0f, 8.0f, new fyo(0.0f)).a(false), fym.a(0.5f, 1.0f, 1.0f));
        $$3.a("right_wing", fyp.c().a(16, 14).a(0.0f, 0.0f, 0.0f, 0.0f, 5.0f, 8.0f, new fyo(0.0f)), fym.a(-0.5f, 1.0f, 1.0f));
        return fyq.a($$0, 32, 32);
    }

    @Override
    public void a(ckr $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.a().e().forEach(fyk::c);
        this.j.f = $$4 * ((float)Math.PI / 180);
        this.j.e = $$5 * ((float)Math.PI / 180);
        float $$6 = ayo.b($$3 * 5.5f * ((float)Math.PI / 180)) * 0.1f;
        this.f.g = 0.62831855f + $$6;
        this.g.g = -(0.62831855f + $$6);
        if ($$0.gl()) {
            this.b.e = 0.0f;
            this.a($$0.eT(), $$0.eU(), $$6);
        } else {
            this.b.e = 0.15707964f;
        }
        this.i.f = 1.0995574f + ayo.b($$3 * 45.836624f * ((float)Math.PI / 180)) * ((float)Math.PI / 180) * 16.2f;
        this.h.f = -this.i.f;
        this.i.e = 0.47123888f;
        this.i.g = -0.47123888f;
        this.h.e = 0.47123888f;
        this.h.g = 0.47123888f;
    }

    private void a(cuq $$0, cuq $$1, float $$2) {
        if ($$0.e() && $$1.e()) {
            this.f.e = -1.2217305f;
            this.f.f = 0.2617994f;
            this.f.g = -0.47123888f - $$2;
            this.g.e = -1.2217305f;
            this.g.f = -0.2617994f;
            this.g.g = 0.47123888f + $$2;
            return;
        }
        if (!$$0.e()) {
            this.f.e = 3.6651914f;
            this.f.f = 0.2617994f;
            this.f.g = -0.47123888f - $$2;
        }
        if (!$$1.e()) {
            this.g.e = 3.6651914f;
            this.g.f = -0.2617994f;
            this.g.g = 0.47123888f + $$2;
        }
    }

    @Override
    public fyk a() {
        return this.a;
    }

    @Override
    public void a(btg $$0, fbi $$1) {
        boolean $$2 = $$0 == btg.b;
        fyk $$3 = $$2 ? this.f : this.g;
        this.a.a($$1);
        this.b.a($$1);
        $$3.a($$1);
        $$1.b(0.55f, 0.55f, 0.55f);
        this.a($$1, $$2);
    }

    private void a(fbi $$0, boolean $$1) {
        if ($$1) {
            $$0.a(0.046875, -0.15625, 0.078125);
        } else {
            $$0.a(-0.046875, -0.15625, 0.078125);
        }
    }
}

