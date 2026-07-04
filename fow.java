/*
 * Decompiled with CFR 0.152.
 */
public class fow
extends fpu<cpw> {
    private static final akr E = akr.b("container/anvil/text_field");
    private static final akr F = akr.b("container/anvil/text_field_disabled");
    private static final akr G = akr.b("container/anvil/error");
    private static final akr H = akr.b("textures/gui/container/anvil.png");
    private static final wz I = wz.c("container.repair.expensive");
    private fiv J;
    private final cmx K;

    public fow(cpw $$0, cmw $$1, wz $$2) {
        super($$0, $$1, $$2, H);
        this.K = $$1.l;
        this.s = 60;
    }

    @Override
    protected void E() {
        int $$0 = (this.m - this.c) / 2;
        int $$1 = (this.n - this.r) / 2;
        this.J = new fiv(this.o, $$0 + 62, $$1 + 24, 103, 12, wz.c("container.repair"));
        this.J.f(false);
        this.J.g(-1);
        this.J.h(-1);
        this.J.d(false);
        this.J.f(50);
        this.J.b(this::a);
        this.J.a("");
        this.d(this.J);
        this.J.e(((cpw)this.x).b(0).h());
    }

    @Override
    protected void aI_() {
        this.b(this.J);
    }

    @Override
    public void a(fgo $$0, int $$1, int $$2) {
        String $$3 = this.J.a();
        this.b($$0, $$1, $$2);
        this.J.a($$3);
    }

    @Override
    public boolean a(int $$0, int $$1, int $$2) {
        if ($$0 == 256) {
            this.l.s.s();
        }
        if (this.J.a($$0, $$1, $$2) || this.J.c()) {
            return true;
        }
        return super.a($$0, $$1, $$2);
    }

    private void a(String $$0) {
        crq $$1 = ((cpw)this.x).b(0);
        if (!$$1.h()) {
            return;
        }
        String $$2 = $$0;
        if (!$$1.g().b(kq.g) && $$2.equals($$1.g().w().getString())) {
            $$2 = "";
        }
        if (((cpw)this.x).a($$2)) {
            this.l.s.h.b(new ahr($$2));
        }
    }

    @Override
    protected void b(fhz $$0, int $$1, int $$2) {
        super.b($$0, $$1, $$2);
        int $$3 = ((cpw)this.x).n();
        if ($$3 > 0) {
            xn $$7;
            int $$4 = 8453920;
            if ($$3 >= 40 && !this.l.s.fZ().d) {
                wz $$5 = I;
                $$4 = 0xFF6060;
            } else if (!((cpw)this.x).b(2).h()) {
                Object $$6 = null;
            } else {
                $$7 = wz.a("container.repair.cost", $$3);
                if (!((cpw)this.x).b(2).a(this.K)) {
                    $$4 = 0xFF6060;
                }
            }
            if ($$7 != null) {
                int $$8 = this.c - 8 - this.o.a($$7) - 2;
                int $$9 = 69;
                $$0.a($$8 - 2, 67, this.c - 8, 79, 0x4F000000);
                $$0.b(this.o, $$7, $$8, 69, $$4);
            }
        }
    }

    @Override
    protected void a(fhz $$0, float $$1, int $$2, int $$3) {
        super.a($$0, $$1, $$2, $$3);
        $$0.a(((cpw)this.x).b(0).h() ? E : F, this.A + 59, this.B + 20, 110, 16);
    }

    @Override
    public void d(fhz $$0, int $$1, int $$2, float $$3) {
        this.J.a($$0, $$1, $$2, $$3);
    }

    @Override
    protected void c(fhz $$0, int $$1, int $$2) {
        if ((((cpw)this.x).b(0).h() || ((cpw)this.x).b(1).h()) && !((cpw)this.x).b(((cpw)this.x).o()).h()) {
            $$0.a(G, $$1 + 99, $$2 + 45, 28, 21);
        }
    }

    @Override
    public void a(cpu $$0, int $$1, cuq $$2) {
        if ($$1 == 0) {
            this.J.a($$2.e() ? "" : $$2.w().getString());
            this.J.e(!$$2.e());
            this.a(this.J);
        }
    }
}

