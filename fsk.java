/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.report.AbuseReportLimits
 *  com.mojang.datafixers.util.Unit
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.mojang.authlib.minecraft.report.AbuseReportLimits;
import com.mojang.datafixers.util.Unit;
import com.mojang.logging.LogUtils;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import org.slf4j.Logger;

public abstract class fsk<B extends gak.a<?>>
extends fod {
    private static final wz C = wz.c("gui.abuseReport.report_sent_msg");
    private static final wz D = wz.c("gui.abuseReport.sending.title").a(n.r);
    private static final wz E = wz.c("gui.abuseReport.sent.title").a(n.r);
    private static final wz F = wz.c("gui.abuseReport.error.title").a(n.r);
    private static final wz G = wz.c("gui.abuseReport.send.generic_error");
    protected static final wz a = wz.c("gui.abuseReport.send");
    protected static final wz b = wz.c("gui.abuseReport.observed_what");
    protected static final wz c = wz.c("gui.abuseReport.select_reason");
    private static final wz H = wz.c("gui.abuseReport.describe");
    protected static final wz r = wz.c("gui.abuseReport.more_comments");
    private static final wz I = wz.c("gui.abuseReport.comments");
    private static final wz J = wz.c("gui.abuseReport.attestation");
    protected static final int s = 120;
    protected static final int u = 20;
    protected static final int v = 280;
    protected static final int w = 8;
    private static final Logger K = LogUtils.getLogger();
    protected final fod x;
    protected final gao y;
    protected final fmd z = fmd.d().a(8);
    protected B A;
    private fio L;
    protected fim B;

    protected fsk(wz $$0, fod $$1, gao $$2, B $$3) {
        super($$0);
        this.x = $$1;
        this.y = $$2;
        this.A = $$3;
    }

    protected fje a(int $$0, int $$1, Consumer<String> $$2) {
        AbuseReportLimits $$3 = this.y.a().b();
        fje $$4 = new fje(this.o, 0, 0, $$0, $$1, H, I);
        $$4.a(((gak.a)this.A).g());
        $$4.a($$3.maxOpinionCommentsLength());
        $$4.b($$2);
        return $$4;
    }

    @Override
    protected void aT_() {
        this.z.c().b();
        this.m();
        this.C();
        this.D();
        this.E();
        this.z.a($$1 -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
        this.c();
    }

    protected void m() {
        this.z.a(new fjt(this.k, this.o));
    }

    protected abstract void C();

    protected void D() {
        this.L = this.z.a(fio.a(J, this.o).a(((gak.a)this.A).h()).a(280).a((fio $$0, boolean $$1) -> {
            ((gak.a)this.A).a($$1);
            this.E();
        }).a());
        fmd $$02 = this.z.a(fmd.e().a(8));
        $$02.a(fim.a(wy.k, (fim $$0) -> this.d()).a(120).a());
        this.B = $$02.a(fim.a(a, (fim $$0) -> this.F()).a(120).a());
    }

    protected void E() {
        gak.b $$0 = ((gak.a)this.A).c();
        this.B.j = $$0 == null && this.L.a();
        this.B.a(x.a($$0, gak.b::a));
    }

    @Override
    protected void c() {
        this.z.a();
        flx.a(this.z, this.H());
    }

    protected void F() {
        ((gak.a)this.A).a(this.y).ifLeft($$02 -> {
            CompletableFuture<Unit> $$12 = this.y.a().a($$02.a(), $$02.b(), $$02.c());
            this.l.a(fnp.a(D, wy.e, () -> {
                this.l.a(this);
                $$12.cancel(true);
            }));
            $$12.handleAsync(($$0, $$1) -> {
                if ($$1 == null) {
                    this.G();
                } else {
                    if ($$1 instanceof CancellationException) {
                        return null;
                    }
                    this.a((Throwable)$$1);
                }
                return null;
            }, (Executor)this.l);
        }).ifRight($$0 -> this.a($$0.b()));
    }

    private void G() {
        this.K();
        this.l.a(fnp.a(E, C, wy.d, () -> this.l.a((fod)null)));
    }

    private void a(Throwable $$0) {
        wz $$3;
        K.error("Encountered error while sending abuse report", $$0);
        Throwable throwable = $$0.getCause();
        if (throwable instanceof xz) {
            xz $$1 = (xz)throwable;
            wz $$2 = $$1.a();
        } else {
            $$3 = G;
        }
        this.a($$3);
    }

    private void a(wz $$0) {
        xn $$1 = $$0.f().a(n.m);
        this.l.a(fnp.a(F, $$1, wy.k, () -> this.l.a(this)));
    }

    void J() {
        if (((gak.a)this.A).b()) {
            this.y.a(((gak)((gak.a)this.A).e()).b());
        }
    }

    void K() {
        this.y.a((gak)null);
    }

    @Override
    public void d() {
        if (((gak.a)this.A).b()) {
            this.l.a(new a());
        } else {
            this.l.a(this.x);
        }
    }

    @Override
    public void j() {
        this.J();
        super.j();
    }

    class a
    extends fqy {
        private static final wz c = wz.c("gui.abuseReport.discard.title").a(n.r);
        private static final wz r = wz.c("gui.abuseReport.discard.content");
        private static final wz s = wz.c("gui.abuseReport.discard.return");
        private static final wz u = wz.c("gui.abuseReport.discard.draft");
        private static final wz v = wz.c("gui.abuseReport.discard.discard");

        protected a() {
            super(c, r, r);
        }

        @Override
        protected fma m() {
            fmd $$02 = fmd.d().a(8);
            $$02.c().b();
            fmd $$1 = $$02.a(fmd.e().a(8));
            $$1.a(fim.a(s, (fim $$0) -> this.d()).a());
            $$1.a(fim.a(u, (fim $$0) -> {
                fsk.this.J();
                this.l.a(fsk.this.x);
            }).a());
            $$02.a(fim.a(v, (fim $$0) -> {
                fsk.this.K();
                this.l.a(fsk.this.x);
            }).a());
            return $$02;
        }

        @Override
        public void d() {
            this.l.a(fsk.this);
        }

        @Override
        public boolean aJ_() {
            return false;
        }
    }
}

