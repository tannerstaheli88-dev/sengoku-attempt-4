/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class foe
extends fod {
    private static final int a = 1024;
    private static final int b = 65535;
    private static final wz c = wz.c("selectWorld.allowCommands.new");
    private static final wz r = wz.c("selectWorld.gameMode");
    private static final wz s = wz.c("lanServer.otherPlayers");
    private static final wz u = wz.c("lanServer.port");
    private static final wz v = wz.a("lanServer.port.unavailable.new", 1024, 65535);
    private static final wz w = wz.a("lanServer.port.invalid.new", 1024, 65535);
    private static final int x = 0xFF5555;
    private final fod y;
    private dct z = dct.a;
    private boolean A;
    private int B = ayf.a();
    @Nullable
    private fiv C;

    public foe(fod $$0) {
        super(wz.c("lanServer.title"));
        this.y = $$0;
    }

    @Override
    protected void aT_() {
        guo $$02 = this.l.V();
        this.z = $$02.u_();
        this.A = $$02.bb().m();
        this.c(fit.a(dct::e).a((dct)new dct[]{dct.a, dct.d, dct.b, dct.c}).a(this.z).a(this.m / 2 - 155, 100, 150, 20, r, ($$0, $$1) -> {
            this.z = $$1;
        }));
        this.c(fit.b(this.A).a(this.m / 2 + 5, 100, 150, 20, c, ($$0, $$1) -> {
            this.A = $$1;
        }));
        fim $$12 = fim.a(wz.c("lanServer.start"), (fim $$1) -> {
            xn $$3;
            this.l.a((fod)null);
            if ($$02.a(this.z, this.A, this.B)) {
                xn $$2 = ans.a(this.B);
            } else {
                $$3 = wz.c("commands.publish.failed");
            }
            this.l.l.d().a($$3);
            this.l.d();
        }).a(this.m / 2 - 155, this.n - 28, 150, 20).a();
        this.C = new fiv(this.o, this.m / 2 - 75, 160, 150, 20, wz.c("lanServer.port"));
        this.C.b((String $$1) -> {
            wz $$2 = this.a((String)$$1);
            this.C.c(wz.b("" + this.B).a(n.i));
            if ($$2 == null) {
                this.C.g(0xE0E0E0);
                this.C.a((fjx)null);
                $$0.j = true;
            } else {
                this.C.g(0xFF5555);
                this.C.a(fjx.a($$2));
                $$0.j = false;
            }
        });
        this.C.c(wz.b("" + this.B).a(n.i));
        this.c(this.C);
        this.c($$12);
        this.c(fim.a(wy.e, (fim $$0) -> this.d()).a(this.m / 2 + 5, this.n - 28, 150, 20).a());
    }

    @Override
    public void d() {
        this.l.a(this.y);
    }

    @Nullable
    private wz a(String $$0) {
        if ($$0.isBlank()) {
            this.B = ayf.a();
            return null;
        }
        try {
            this.B = Integer.parseInt($$0);
            if (this.B < 1024 || this.B > 65535) {
                return w;
            }
            if (!ayf.a(this.B)) {
                return v;
            }
            return null;
        }
        catch (NumberFormatException $$1) {
            this.B = ayf.a();
            return w;
        }
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        $$0.a(this.o, this.k, this.m / 2, 50, 0xFFFFFF);
        $$0.a(this.o, s, this.m / 2, 82, 0xFFFFFF);
        $$0.a(this.o, u, this.m / 2, 142, 0xFFFFFF);
    }
}

