/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.Supplier;
import javax.annotation.Nullable;

public class frg
extends fod {
    private static final wz a = wz.c("options.title");
    private static final wz b = wz.c("options.skinCustomisation");
    private static final wz c = wz.c("options.sounds");
    private static final wz r = wz.c("options.video");
    private static final wz s = wz.c("options.controls");
    private static final wz u = wz.c("options.language");
    private static final wz v = wz.c("options.chat");
    private static final wz w = wz.c("options.resourcepack");
    private static final wz x = wz.c("options.accessibility");
    private static final wz y = wz.c("options.telemetry");
    private static final fjx z = fjx.a(wz.c("options.telemetry.disabled"));
    private static final wz A = wz.c("options.credits_and_attribution");
    private static final int B = 2;
    private final flz C = new flz(this, 61, 33);
    private final fod D;
    private final fgs E;
    @Nullable
    private fit<bqo> F;
    @Nullable
    private fjc G;

    public frg(fod $$0, fgs $$1) {
        super(a);
        this.D = $$0;
        this.E = $$1;
    }

    @Override
    protected void aT_() {
        fmd $$02 = this.C.a(fmd.d().a(8));
        $$02.a(new fjt(a, this.o), fmc::b);
        fmd $$12 = $$02.a(fmd.e()).a(8);
        $$12.a(this.E.ah().a(this.l.m));
        $$12.a(this.m());
        fly $$2 = new fly();
        $$2.c().f(4).e(4).b();
        fly.b $$3 = $$2.d(2);
        $$3.a(this.a(b, () -> new fri(this, this.E)));
        $$3.a(this.a(c, () -> new frj(this, this.E)));
        $$3.a(this.a(r, () -> new frl((fod)this, this.l, this.E)));
        $$3.a(this.a(s, () -> new frm(this, this.E)));
        $$3.a(this.a(u, () -> new frd((fod)this, this.E, this.l.ag())));
        $$3.a(this.a(v, () -> new frb(this, this.E)));
        $$3.a(this.a(w, () -> new frt(this.l.ac(), this::a, this.l.af(), wz.c("resourcePack.title"))));
        $$3.a(this.a(x, () -> new fra(this, this.E)));
        fim $$4 = $$3.a(this.a(y, () -> new fsz(this, this.E)));
        if (!this.l.E()) {
            $$4.j = false;
            $$4.a(z);
        }
        $$3.a(this.a(A, () -> new fnf(this)));
        this.C.c($$2);
        this.C.b(fim.a(wy.d, (fim $$0) -> this.d()).a(200).a());
        this.C.a($$1 -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
        this.c();
    }

    @Override
    protected void c() {
        this.C.a();
    }

    @Override
    public void d() {
        this.l.a(this.D);
    }

    private void a(atp $$0) {
        this.E.a($$0);
        this.l.a(this);
    }

    private fmb m() {
        if (this.l.r != null && this.l.U()) {
            this.F = frg.a(0, 0, "options.difficulty", this.l);
            if (!this.l.r.k().l()) {
                this.G = new fjc(0, 0, $$0 -> this.l.a(new fnb(this::c, wz.c("difficulty.lock.title"), wz.a("difficulty.lock.question", this.l.r.k().q().b()))));
                this.F.k(this.F.y() - this.G.y());
                this.G.b(this.l.r.k().r());
                this.G.j = !this.G.a();
                this.F.j = !this.G.a();
                flw $$02 = new flw(150, 0, flw.b.a);
                $$02.a(this.F);
                $$02.a(this.G);
                return $$02;
            }
            this.F.j = false;
            return this.F;
        }
        return fim.a(wz.c("options.online"), (fim $$0) -> this.l.a(new frf(this, this.E))).a(this.m / 2 + 5, this.n / 6 - 12 + 24, 150, 20).a();
    }

    public static fit<bqo> a(int $$0, int $$12, String $$22, fgo $$3) {
        return fit.a(bqo::b).a((bqo)bqo.values()).a($$3.r.al()).a($$0, $$12, 150, 20, wz.c($$22), ($$1, $$2) -> $$3.L().b(new agm((bqo)$$2)));
    }

    private void c(boolean $$0) {
        this.l.a(this);
        if ($$0 && this.l.r != null && this.G != null && this.F != null) {
            this.l.L().b(new ahf(true));
            this.G.b(true);
            this.G.j = false;
            this.F.j = false;
        }
    }

    @Override
    public void j() {
        this.E.aw();
    }

    private fim a(wz $$0, Supplier<fod> $$12) {
        return fim.a($$0, (fim $$1) -> this.l.a((fod)$$12.get())).a();
    }
}

