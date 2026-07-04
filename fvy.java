/*
 * Decompiled with CFR 0.152.
 */
public class fvy<T extends cjk>
extends fvt<T>
implements fuj,
fvs {
    private final fyk a;
    private final fyk b;
    private final fyk f;
    private final fyk g;
    private final fyk h;
    private final fyk i;
    private final fyk j;
    private final fyk k;

    public fvy(fyk $$0) {
        this.a = $$0;
        this.b = $$0.b("head");
        this.f = this.b.b("hat");
        this.f.k = false;
        this.g = $$0.b("arms");
        this.h = $$0.b("left_leg");
        this.i = $$0.b("right_leg");
        this.k = $$0.b("left_arm");
        this.j = $$0.b("right_arm");
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fyt $$2 = $$1.a("head", fyp.c().a(0, 0).a(-4.0f, -10.0f, -4.0f, 8.0f, 10.0f, 8.0f), fym.a(0.0f, 0.0f, 0.0f));
        $$2.a("hat", fyp.c().a(32, 0).a(-4.0f, -10.0f, -4.0f, 8.0f, 12.0f, 8.0f, new fyo(0.45f)), fym.a);
        $$2.a("nose", fyp.c().a(24, 0).a(-1.0f, -1.0f, -6.0f, 2.0f, 4.0f, 2.0f), fym.a(0.0f, -2.0f, 0.0f));
        $$1.a("body", fyp.c().a(16, 20).a(-4.0f, 0.0f, -3.0f, 8.0f, 12.0f, 6.0f).a(0, 38).a(-4.0f, 0.0f, -3.0f, 8.0f, 20.0f, 6.0f, new fyo(0.5f)), fym.a(0.0f, 0.0f, 0.0f));
        fyt $$3 = $$1.a("arms", fyp.c().a(44, 22).a(-8.0f, -2.0f, -2.0f, 4.0f, 8.0f, 4.0f).a(40, 38).a(-4.0f, 2.0f, -2.0f, 8.0f, 4.0f, 4.0f), fym.a(0.0f, 3.0f, -1.0f, -0.75f, 0.0f, 0.0f));
        $$3.a("left_shoulder", fyp.c().a(44, 22).a().a(4.0f, -2.0f, -2.0f, 4.0f, 8.0f, 4.0f), fym.a);
        $$1.a("right_leg", fyp.c().a(0, 22).a(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f), fym.a(-2.0f, 12.0f, 0.0f));
        $$1.a("left_leg", fyp.c().a(0, 22).a().a(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f), fym.a(2.0f, 12.0f, 0.0f));
        $$1.a("right_arm", fyp.c().a(40, 46).a(-3.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f), fym.a(-5.0f, 2.0f, 0.0f));
        $$1.a("left_arm", fyp.c().a(40, 46).a().a(-1.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f), fym.a(5.0f, 2.0f, 0.0f));
        return fyq.a($$0, 64, 64);
    }

    @Override
    public fyk a() {
        return this.a;
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        boolean $$7;
        this.b.f = $$4 * ((float)Math.PI / 180);
        this.b.e = $$5 * ((float)Math.PI / 180);
        if (this.d) {
            this.j.e = -0.62831855f;
            this.j.f = 0.0f;
            this.j.g = 0.0f;
            this.k.e = -0.62831855f;
            this.k.f = 0.0f;
            this.k.g = 0.0f;
            this.i.e = -1.4137167f;
            this.i.f = 0.31415927f;
            this.i.g = 0.07853982f;
            this.h.e = -1.4137167f;
            this.h.f = -0.31415927f;
            this.h.g = -0.07853982f;
        } else {
            this.j.e = ayo.b($$1 * 0.6662f + (float)Math.PI) * 2.0f * $$2 * 0.5f;
            this.j.f = 0.0f;
            this.j.g = 0.0f;
            this.k.e = ayo.b($$1 * 0.6662f) * 2.0f * $$2 * 0.5f;
            this.k.f = 0.0f;
            this.k.g = 0.0f;
            this.i.e = ayo.b($$1 * 0.6662f) * 1.4f * $$2 * 0.5f;
            this.i.f = 0.0f;
            this.i.g = 0.0f;
            this.h.e = ayo.b($$1 * 0.6662f + (float)Math.PI) * 1.4f * $$2 * 0.5f;
            this.h.f = 0.0f;
            this.h.g = 0.0f;
        }
        cjk.a $$6 = ((cjk)$$0).s();
        if ($$6 == cjk.a.b) {
            if (((btn)$$0).eT().e()) {
                fuh.a(this.k, this.j, true, this.c, $$3);
            } else {
                fuh.a(this.j, this.k, $$0, this.c, $$3);
            }
        } else if ($$6 == cjk.a.c) {
            this.j.d = 0.0f;
            this.j.b = -5.0f;
            this.k.d = 0.0f;
            this.k.b = 5.0f;
            this.j.e = ayo.b($$3 * 0.6662f) * 0.25f;
            this.k.e = ayo.b($$3 * 0.6662f) * 0.25f;
            this.j.g = 2.3561945f;
            this.k.g = -2.3561945f;
            this.j.f = 0.0f;
            this.k.f = 0.0f;
        } else if ($$6 == cjk.a.d) {
            this.j.f = -0.1f + this.b.f;
            this.j.e = -1.5707964f + this.b.e;
            this.k.e = -0.9424779f + this.b.e;
            this.k.f = this.b.f - 0.4f;
            this.k.g = 1.5707964f;
        } else if ($$6 == cjk.a.e) {
            fuh.a(this.j, this.k, this.b, true);
        } else if ($$6 == cjk.a.f) {
            fuh.a(this.j, this.k, $$0, true);
        } else if ($$6 == cjk.a.g) {
            this.j.d = 0.0f;
            this.j.b = -5.0f;
            this.j.e = ayo.b($$3 * 0.6662f) * 0.05f;
            this.j.g = 2.670354f;
            this.j.f = 0.0f;
            this.k.d = 0.0f;
            this.k.b = 5.0f;
            this.k.e = ayo.b($$3 * 0.6662f) * 0.05f;
            this.k.g = -2.3561945f;
            this.k.f = 0.0f;
        }
        this.g.k = $$7 = $$6 == cjk.a.a;
        this.k.k = !$$7;
        this.j.k = !$$7;
    }

    private fyk a(btg $$0) {
        if ($$0 == btg.a) {
            return this.k;
        }
        return this.j;
    }

    public fyk c() {
        return this.f;
    }

    @Override
    public fyk d() {
        return this.b;
    }

    @Override
    public void a(btg $$0, fbi $$1) {
        this.a($$0).a($$1);
    }
}

