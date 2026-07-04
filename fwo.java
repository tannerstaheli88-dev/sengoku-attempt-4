/*
 * Decompiled with CFR 0.152.
 */
public class fwo<T extends btp>
extends fwp<T> {
    public final fyk a;
    private final fyk A;
    private final fym B;
    private final fym C;
    private final fym D;
    private final fym E;

    public fwo(fyk $$0) {
        super($$0, false);
        this.a = this.k.b("right_ear");
        this.A = this.k.b("left_ear");
        this.B = this.m.a();
        this.C = this.k.a();
        this.D = this.o.a();
        this.E = this.n.a();
    }

    public static fys a(fyo $$0) {
        fys $$1 = fwp.a($$0, false);
        fyt $$2 = $$1.a();
        $$2.a("body", fyp.c().a(16, 16).a(-4.0f, 0.0f, -2.0f, 8.0f, 12.0f, 4.0f, $$0), fym.a);
        fwo.a($$0, $$1);
        $$2.a("hat", fyp.c(), fym.a);
        return $$1;
    }

    public static void a(fyo $$0, fys $$1) {
        fyt $$2 = $$1.a();
        fyt $$3 = $$2.a("head", fyp.c().a(0, 0).a(-5.0f, -8.0f, -4.0f, 10.0f, 8.0f, 8.0f, $$0).a(31, 1).a(-2.0f, -4.0f, -5.0f, 4.0f, 4.0f, 1.0f, $$0).a(2, 4).a(2.0f, -2.0f, -5.0f, 1.0f, 2.0f, 1.0f, $$0).a(2, 0).a(-3.0f, -2.0f, -5.0f, 1.0f, 2.0f, 1.0f, $$0), fym.a);
        $$3.a("left_ear", fyp.c().a(51, 6).a(0.0f, 0.0f, -2.0f, 1.0f, 5.0f, 4.0f, $$0), fym.a(4.5f, -6.0f, 0.0f, 0.0f, 0.0f, -0.5235988f));
        $$3.a("right_ear", fyp.c().a(39, 6).a(-1.0f, 0.0f, -2.0f, 1.0f, 5.0f, 4.0f, $$0), fym.a(-4.5f, -6.0f, 0.0f, 0.0f, 0.0f, 0.5235988f));
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.m.b(this.B);
        this.k.b(this.C);
        this.o.b(this.D);
        this.n.b(this.E);
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        float $$6 = 0.5235988f;
        float $$7 = $$3 * 0.1f + $$1 * 0.5f;
        float $$8 = 0.08f + $$2 * 0.4f;
        this.A.g = -0.5235988f - ayo.b($$7 * 1.2f) * $$8;
        this.a.g = 0.5235988f + ayo.b($$7) * $$8;
        if ($$0 instanceof clm) {
            clm $$9 = (clm)$$0;
            clp $$10 = $$9.gm();
            if ($$10 == clp.e) {
                float $$11 = $$3 / 60.0f;
                this.a.g = 0.5235988f + (float)Math.PI / 180 * ayo.a($$11 * 30.0f) * 10.0f;
                this.A.g = -0.5235988f - (float)Math.PI / 180 * ayo.b($$11 * 30.0f) * 10.0f;
                this.k.b = ayo.a($$11 * 10.0f);
                this.k.c = ayo.a($$11 * 40.0f) + 0.4f;
                this.n.g = (float)Math.PI / 180 * (70.0f + ayo.b($$11 * 40.0f) * 10.0f);
                this.o.g = this.n.g * -1.0f;
                this.n.c = ayo.a($$11 * 40.0f) * 0.5f + 1.5f;
                this.o.c = ayo.a($$11 * 40.0f) * 0.5f + 1.5f;
                this.m.c = ayo.a($$11 * 40.0f) * 0.35f;
            } else if ($$10 == clp.a && this.c == 0.0f) {
                this.a($$0);
            } else if ($$10 == clp.b) {
                fuh.a(this.n, this.o, this.k, !((btp)$$0).ga());
            } else if ($$10 == clp.c) {
                fuh.a(this.n, this.o, $$0, !((btp)$$0).ga());
            } else if ($$10 == clp.d) {
                this.k.e = 0.5f;
                this.k.f = 0.0f;
                if (((btp)$$0).ga()) {
                    this.n.f = -0.5f;
                    this.n.e = -0.9f;
                } else {
                    this.o.f = 0.5f;
                    this.o.e = -0.9f;
                }
            }
        } else if (((bsr)$$0).am() == bsx.bx) {
            fuh.a(this.o, this.n, ((btp)$$0).gb(), this.c, $$3);
        }
        this.x.a(this.q);
        this.y.a(this.p);
        this.b.a(this.o);
        this.w.a(this.n);
        this.z.a(this.m);
        this.l.a(this.k);
    }

    @Override
    protected void a(T $$0, float $$1) {
        if (this.c > 0.0f && $$0 instanceof cln && ((cln)$$0).gm() == clp.a) {
            fuh.a(this.n, this.o, $$0, this.c, $$1);
            return;
        }
        super.a($$0, $$1);
    }

    private void a(T $$0) {
        if (((btp)$$0).ga()) {
            this.o.e = -1.8f;
        } else {
            this.n.e = -1.8f;
        }
    }
}

