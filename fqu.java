/*
 * Decompiled with CFR 0.152.
 */
public class fqu
extends fqy {
    private static final wz b = wz.c("multiplayerWarning.header").a(n.r);
    private static final wz c = wz.c("multiplayerWarning.message");
    private static final wz r = wz.c("multiplayerWarning.check");
    private static final wz s = b.f().f("\n").b(c);
    private final fod u;

    public fqu(fod $$0) {
        super(b, c, r, s);
        this.u = $$0;
    }

    @Override
    protected fma m() {
        fmd $$02 = fmd.e().a(8);
        $$02.a(fim.a(wy.i, (fim $$0) -> {
            if (this.a.a()) {
                this.l.m.v = true;
                this.l.m.aw();
            }
            this.l.a(new fqt(this.u));
        }).a());
        $$02.a(fim.a(wy.k, (fim $$0) -> this.d()).a());
        return $$02;
    }

    @Override
    public void d() {
        this.l.a(this.u);
    }
}

