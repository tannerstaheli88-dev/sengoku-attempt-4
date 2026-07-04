/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class feg
extends gwq {
    private static final wz a = wz.c("mco.account.privacy.information");
    private static final int b = 15;
    private final fmd c = fmd.d();
    private final fod B;
    @Nullable
    private fjg C;

    public feg(fod $$0) {
        super(fgg.a);
        this.B = $$0;
    }

    @Override
    public void aT_() {
        this.c.a(15).c().b();
        this.C = new fjg(a, this.o).b(true);
        this.c.a(this.C);
        fmd $$02 = this.c.a(fmd.e().a(8));
        xn $$12 = wz.c("mco.account.privacy.info.button");
        $$02.a(fim.a($$12, fna.b((fod)this, axj.a)).a());
        $$02.a(fim.a(wy.k, (fim $$0) -> this.d()).a());
        this.c.a($$1 -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
        this.c();
    }

    @Override
    public void d() {
        this.l.a(this.B);
    }

    @Override
    protected void c() {
        if (this.C != null) {
            this.C.d(this.m - 15);
        }
        this.c.a();
        flx.a(this.c, this.H());
    }

    @Override
    public wz i() {
        return a;
    }
}

