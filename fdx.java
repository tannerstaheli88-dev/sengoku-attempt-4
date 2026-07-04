/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import java.util.List;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class fdx
extends gwq {
    private static final akr a = akr.b("realm_status/expired");
    private static final akr b = akr.b("realm_status/expires_soon");
    private static final akr c = akr.b("realm_status/open");
    private static final akr B = akr.b("realm_status/closed");
    private static final Logger C = LogUtils.getLogger();
    private static final wz D = wz.c("mco.configure.worlds.title");
    private static final wz E = wz.c("mco.configure.world.title");
    private static final wz F = wz.c("mco.selectServer.expired");
    private static final wz G = wz.c("mco.selectServer.expires.soon");
    private static final wz H = wz.c("mco.selectServer.expires.day");
    private static final wz I = wz.c("mco.selectServer.open");
    private static final wz J = wz.c("mco.selectServer.closed");
    private static final int K = 80;
    private static final int L = 5;
    @Nullable
    private wz M;
    private final fbt N;
    @Nullable
    private fcp O;
    private final long P;
    private int Q;
    private int R;
    private fim S;
    private fim T;
    private fim U;
    private fim V;
    private fim W;
    private fim X;
    private fim Y;
    private boolean Z;
    private final List<fdp> aa = Lists.newArrayList();

    public fdx(fbt $$0, long $$1) {
        super(E);
        this.N = $$0;
        this.P = $$1;
    }

    @Override
    public void aT_() {
        if (this.O == null) {
            this.a(this.P);
        }
        this.Q = this.m / 2 - 187;
        this.R = this.m / 2 + 190;
        this.S = this.c(fim.a(wz.c("mco.configure.world.buttons.players"), (fim $$0) -> this.l.a(new fei(this, this.O))).a(this.a(0, 3), fdx.g(0), 100, 20).a());
        this.T = this.c(fim.a(wz.c("mco.configure.world.buttons.settings"), (fim $$0) -> this.l.a(new feo(this, this.O.g()))).a(this.a(1, 3), fdx.g(0), 100, 20).a());
        this.U = this.c(fim.a(wz.c("mco.configure.world.buttons.subscription"), (fim $$0) -> this.l.a(new feq(this, this.O.g(), this.N))).a(this.a(2, 3), fdx.g(0), 100, 20).a());
        this.aa.clear();
        for (int $$02 = 1; $$02 < 5; ++$$02) {
            this.aa.add(this.a($$02));
        }
        this.Y = this.c(fim.a(wz.c("mco.configure.world.buttons.switchminigame"), (fim $$0) -> this.l.a(new fen(wz.c("mco.template.title.minigame"), this::a, fcp.d.b))).a(this.b(0), fdx.g(13) - 5, 100, 20).a());
        this.V = this.c(fim.a(wz.c("mco.configure.world.buttons.options"), (fim $$0) -> this.l.a(new fep(this, this.O.i.get(this.O.n).d(), this.O.m, this.O.n))).a(this.b(0), fdx.g(13) - 5, 90, 20).a());
        this.W = this.c(fim.a(wz.c("mco.configure.world.backup"), (fim $$0) -> this.l.a(new fdu(this, this.O.g(), this.O.n))).a(this.b(1), fdx.g(13) - 5, 90, 20).a());
        this.X = this.c(fim.a(wz.c("mco.configure.world.buttons.resetworld"), (fim $$0) -> this.l.a(fel.a(this, this.O.g(), () -> this.l.execute(() -> this.l.a(this.g()))))).a(this.b(2), fdx.g(13) - 5, 90, 20).a());
        this.c(fim.a(wy.k, (fim $$0) -> this.d()).a(this.R - 80 + 8, fdx.g(13) - 5, 70, 20).a());
        this.W.j = true;
        if (this.O == null) {
            this.G();
            this.F();
            this.S.j = false;
            this.T.j = false;
            this.U.j = false;
        } else {
            this.C();
            if (this.E()) {
                this.F();
            } else {
                this.G();
            }
        }
    }

    private fdp a(int $$0) {
        int $$12 = this.h($$0);
        int $$2 = fdx.g(5) + 5;
        fdp $$3 = new fdp($$12, $$2, 80, 80, $$0, $$1 -> {
            fdp.b $$2 = ((fdp)$$1).a();
            if ($$2 != null) {
                switch ($$2.c) {
                    case a: {
                        break;
                    }
                    case c: {
                        this.a(this.O);
                        break;
                    }
                    case b: {
                        if ($$2.b) {
                            this.D();
                            break;
                        }
                        if ($$2.a) {
                            this.b($$0, this.O);
                            break;
                        }
                        this.a($$0, this.O);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("Unknown action " + String.valueOf((Object)$$2.c));
                    }
                }
            }
        });
        if (this.O != null) {
            $$3.a(this.O);
        }
        return this.c($$3);
    }

    private int b(int $$0) {
        return this.Q + $$0 * 95;
    }

    private int a(int $$0, int $$1) {
        return this.m / 2 - ($$1 * 105 - 5) / 2 + $$0 * 105;
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        String $$9;
        super.a($$0, $$1, $$2, $$3);
        this.M = null;
        $$0.a(this.o, D, this.m / 2, fdx.g(4), -1);
        if (this.O == null) {
            $$0.a(this.o, this.k, this.m / 2, 17, -1);
            return;
        }
        String $$4 = this.O.b();
        int $$5 = this.o.b($$4);
        int $$6 = this.O.e == fcp.c.a ? -6250336 : 0x7FFF7F;
        int $$7 = this.o.a(this.k);
        $$0.a(this.o, this.k, this.m / 2, 12, -1);
        $$0.a(this.o, $$4, this.m / 2, 24, $$6);
        int $$8 = Math.min(this.a(2, 3) + 80 - 11, this.m / 2 + $$5 / 2 + $$7 / 2 + 10);
        this.b($$0, $$8, 7, $$1, $$2);
        if (this.E() && ($$9 = this.O.c()) != null) {
            $$0.a(this.o, (wz)wz.a("mco.configure.world.minigame", new Object[]{$$9}), this.Q + 80 + 20 + 10, fdx.g(13), -1, false);
        }
    }

    private int h(int $$0) {
        return this.Q + ($$0 - 1) * 98;
    }

    @Override
    public void d() {
        this.l.a(this.N);
        if (this.Z) {
            this.N.h();
        }
    }

    private void a(long $$0) {
        new Thread(() -> {
            fby $$1 = fby.a();
            try {
                fcp $$2 = $$1.a($$0);
                this.l.execute(() -> {
                    this.O = $$2;
                    this.C();
                    if (this.E()) {
                        this.b(this.Y);
                    } else {
                        this.b(this.V);
                        this.b(this.W);
                        this.b(this.X);
                    }
                    for (fdp $$1 : this.aa) {
                        $$1.a($$2);
                    }
                });
            }
            catch (fdj $$3) {
                C.error("Couldn't get own world", (Throwable)$$3);
                this.l.execute(() -> this.l.a(new feb($$3, (fod)this.N)));
            }
        }).start();
    }

    private void C() {
        this.S.j = !this.O.j;
        this.T.j = !this.O.j;
        this.U.j = true;
        this.Y.j = !this.O.j;
        this.V.j = !this.O.j;
        this.X.j = !this.O.j;
    }

    private void a(fcp $$0) {
        if (this.O.e == fcp.c.b) {
            fbt.a($$0, this);
        } else {
            this.b(true);
        }
    }

    private void D() {
        fen $$0 = new fen(wz.c("mco.template.title.minigame"), this::a, fcp.d.b);
        $$0.a(wz.c("mco.minigame.world.info.line1"), wz.c("mco.minigame.world.info.line2"));
        this.l.a($$0);
    }

    private void a(int $$0, fcp $$1) {
        this.l.a(fej.a(this, wz.c("mco.configure.world.slot.switch.question.line1"), (fjo $$2) -> {
            this.f();
            this.l.a(new fed(this.N, new ffv($$0.a, $$0, () -> this.l.execute(() -> this.l.a(this.g())))));
        }));
    }

    private void b(int $$0, fcp $$1) {
        this.l.a(fej.a(this, wz.c("mco.configure.world.slot.switch.question.line1"), (fjo $$2) -> {
            this.f();
            fel $$3 = fel.a((fod)this, $$0, $$1, () -> this.l.execute(() -> this.l.a(this.g())));
            this.l.a($$3);
        }));
    }

    private void b(fhz $$0, int $$1, int $$2, int $$3, int $$4) {
        if (this.O.j) {
            this.a($$0, $$1, $$2, $$3, $$4, a, () -> F);
        } else if (this.O.e == fcp.c.a) {
            this.a($$0, $$1, $$2, $$3, $$4, B, () -> J);
        } else if (this.O.e == fcp.c.b) {
            if (this.O.l < 7) {
                this.a($$0, $$1, $$2, $$3, $$4, b, () -> {
                    if (this.O.l <= 0) {
                        return G;
                    }
                    if (this.O.l == 1) {
                        return H;
                    }
                    return wz.a("mco.selectServer.expires.days", this.O.l);
                });
            } else {
                this.a($$0, $$1, $$2, $$3, $$4, c, () -> I);
            }
        }
    }

    private void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, akr $$5, Supplier<wz> $$6) {
        $$0.a($$5, $$1, $$2, 10, 28);
        if ($$3 >= $$1 && $$3 <= $$1 + 9 && $$4 >= $$2 && $$4 <= $$2 + 27) {
            this.d($$6.get());
        }
    }

    private boolean E() {
        return this.O != null && this.O.i();
    }

    private void F() {
        this.a(this.V);
        this.a(this.W);
        this.a(this.X);
    }

    private void a(fim $$0) {
        $$0.k = false;
    }

    private void b(fim $$0) {
        $$0.k = true;
    }

    private void G() {
        this.a(this.Y);
    }

    public void a(fcu $$0) {
        fcu $$1 = this.O.i.get(this.O.n);
        $$0.l = $$1.l;
        $$0.m = $$1.m;
        fby $$2 = fby.a();
        try {
            $$2.a(this.O.a, this.O.n, $$0);
            this.O.i.put(this.O.n, $$0);
        }
        catch (fdj $$3) {
            C.error("Couldn't save slot settings", (Throwable)$$3);
            this.l.a(new feb($$3, (fod)this));
            return;
        }
        this.l.a(this);
    }

    public void a(String $$0, String $$1) {
        String $$2 = azl.h($$1) ? null : $$1;
        fby $$3 = fby.a();
        try {
            $$3.b(this.O.a, $$0, $$2);
            this.O.a($$0);
            this.O.b($$2);
            this.f();
        }
        catch (fdj $$4) {
            C.error("Couldn't save settings", (Throwable)$$4);
            this.l.a(new feb($$4, (fod)this));
            return;
        }
        this.l.a(this);
    }

    public void b(boolean $$0) {
        fdx $$1 = this.g();
        this.l.a(new fed($$1, new ffo(this.O, $$1, $$0, this.l)));
    }

    public void b() {
        fdx $$0 = this.g();
        this.l.a(new fed($$0, new ffi(this.O, $$0)));
    }

    public void f() {
        this.Z = true;
    }

    private void a(@Nullable fde $$0) {
        if ($$0 != null && fde.a.b == $$0.i) {
            this.f();
            this.l.a(new fed(this.N, new ffu(this.O.a, $$0, this.g())));
        } else {
            this.l.a(this);
        }
    }

    public fdx g() {
        fdx $$0 = new fdx(this.N, this.P);
        $$0.Z = this.Z;
        return $$0;
    }
}

