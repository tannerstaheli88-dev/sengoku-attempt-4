/*
 * Decompiled with CFR 0.152.
 */
public class feo
extends gwq {
    private static final int a = 212;
    private static final wz b = wz.c("mco.configure.world.name");
    private static final wz c = wz.c("mco.configure.world.description");
    private final fdx B;
    private final fcp C;
    private fiv D;
    private fiv E;

    public feo(fdx $$0, fcp $$1) {
        super(wz.c("mco.configure.world.settings.title"));
        this.B = $$0;
        this.C = $$1;
    }

    @Override
    public void aT_() {
        int $$03 = this.m / 2 - 106;
        String $$12 = this.C.e == fcp.c.b ? "mco.configure.world.buttons.close" : "mco.configure.world.buttons.open";
        fim $$2 = fim.a(wz.c($$12), (fim $$02) -> {
            if (this.C.e == fcp.c.b) {
                this.l.a(fej.a(this, wz.c("mco.configure.world.close.question.line1"), (fjo $$0) -> this.B.b()));
            } else {
                this.B.b(false);
            }
        }).a(this.m / 2 - 53, feo.g(0), 106, 20).a();
        this.c($$2);
        this.E = new fiv(this.l.h, $$03, feo.g(4), 212, 20, wz.c("mco.configure.world.name"));
        this.E.f(32);
        this.E.a(this.C.b());
        this.c(this.E);
        this.D = new fiv(this.l.h, $$03, feo.g(8), 212, 20, wz.c("mco.configure.world.description"));
        this.D.f(32);
        this.D.a(this.C.a());
        this.c(this.D);
        fim $$3 = this.c(fim.a(wz.c("mco.configure.world.buttons.done"), (fim $$0) -> this.g()).a($$03 - 2, feo.g(12), 106, 20).a());
        this.E.b((String $$1) -> {
            $$0.j = !azl.h($$1);
        });
        this.c(fim.a(wy.e, (fim $$0) -> this.d()).a(this.m / 2 + 2, feo.g(12), 106, 20).a());
    }

    @Override
    protected void aI_() {
        this.b(this.E);
    }

    @Override
    public void d() {
        this.l.a(this.B);
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        $$0.a(this.o, this.k, this.m / 2, 17, -1);
        $$0.a(this.o, b, this.m / 2 - 106, feo.g(3), -1, false);
        $$0.a(this.o, c, this.m / 2 - 106, feo.g(7), -1, false);
    }

    public void g() {
        this.B.a(this.E.a(), this.D.a());
    }
}

