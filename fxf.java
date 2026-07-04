/*
 * Decompiled with CFR 0.152.
 */
public class fxf<T extends btp>
extends fvx<T> {
    public fxf(fyk $$0) {
        super($$0);
    }

    public static fyq e() {
        fys $$0 = fvx.a(fyo.a, 0.0f);
        fyt $$1 = $$0.a();
        fxf.a($$1);
        return fyq.a($$0, 64, 32);
    }

    protected static void a(fyt $$0) {
        $$0.a("right_arm", fyp.c().a(40, 16).a(-1.0f, -2.0f, -1.0f, 2.0f, 12.0f, 2.0f), fym.a(-5.0f, 2.0f, 0.0f));
        $$0.a("left_arm", fyp.c().a(40, 16).a().a(-1.0f, -2.0f, -1.0f, 2.0f, 12.0f, 2.0f), fym.a(5.0f, 2.0f, 0.0f));
        $$0.a("right_leg", fyp.c().a(0, 16).a(-1.0f, 0.0f, -1.0f, 2.0f, 12.0f, 2.0f), fym.a(-2.0f, 12.0f, 0.0f));
        $$0.a("left_leg", fyp.c().a(0, 16).a().a(-1.0f, 0.0f, -1.0f, 2.0f, 12.0f, 2.0f), fym.a(2.0f, 12.0f, 0.0f));
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3) {
        this.s = fvx.a.a;
        this.r = fvx.a.a;
        cuq $$4 = ((btn)$$0).b(bqq.a);
        if ($$4.a(cut.ov) && ((btp)$$0).gb()) {
            if (((btp)$$0).fq() == btg.b) {
                this.s = fvx.a.d;
            } else {
                this.r = fvx.a.d;
            }
        }
        super.a($$0, $$1, $$2, $$3);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        cuq $$6 = ((btn)$$0).eT();
        if (((btp)$$0).gb() && ($$6.e() || !$$6.a(cut.ov))) {
            float $$7 = ayo.a(this.c * (float)Math.PI);
            float $$8 = ayo.a((1.0f - (1.0f - this.c) * (1.0f - this.c)) * (float)Math.PI);
            this.n.g = 0.0f;
            this.o.g = 0.0f;
            this.n.f = -(0.1f - $$7 * 0.6f);
            this.o.f = 0.1f - $$7 * 0.6f;
            this.n.e = -1.5707964f;
            this.o.e = -1.5707964f;
            this.n.e -= $$7 * 1.2f - $$8 * 0.4f;
            this.o.e -= $$7 * 1.2f - $$8 * 0.4f;
            fuh.a(this.n, this.o, $$3);
        }
    }

    @Override
    public void a(btg $$0, fbi $$1) {
        float $$2 = $$0 == btg.b ? 1.0f : -1.0f;
        fyk $$3 = this.a($$0);
        $$3.b += $$2;
        $$3.a($$1);
        $$3.b -= $$2;
    }
}

