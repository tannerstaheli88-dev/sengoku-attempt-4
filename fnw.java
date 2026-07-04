/*
 * Decompiled with CFR 0.152.
 */
public class fnw
extends fod {
    private static final wz a = wz.c("outOfMemory.title");
    private static final wz b = wz.c("outOfMemory.message");
    private static final int c = 300;
    private final flz r = new flz(this);

    public fnw() {
        super(a);
    }

    @Override
    protected void aT_() {
        this.r.a(a, this.o);
        this.r.c(new fix(300, b, this.o));
        fmd $$02 = this.r.b(fmd.e().a(8));
        $$02.a(fim.a(wy.l, (fim $$0) -> this.l.a(new fof())).a());
        $$02.a(fim.a(wz.c("menu.quit"), (fim $$0) -> this.l.q()).a());
        this.r.a(this::c);
        this.c();
    }

    @Override
    protected void c() {
        this.r.a();
    }

    @Override
    public boolean aJ_() {
        return false;
    }
}

