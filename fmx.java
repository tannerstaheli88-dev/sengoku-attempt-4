/*
 * Decompiled with CFR 0.152.
 */
public class fmx
extends fod {
    private final Runnable c;
    protected final a a;
    private final wz r;
    private final boolean s;
    private fjf u = fjf.a;
    protected int b;
    private fio v;

    public fmx(Runnable $$0, a $$1, wz $$2, wz $$3, boolean $$4) {
        super($$2);
        this.c = $$0;
        this.a = $$1;
        this.r = $$3;
        this.s = $$4;
    }

    @Override
    protected void aT_() {
        super.aT_();
        this.u = fjf.a(this.o, this.r, this.m - 50);
        int $$02 = (this.u.a() + 1) * this.o.b;
        this.c(fim.a(wz.c("selectWorld.backupJoinConfirmButton"), (fim $$0) -> this.a.proceed(true, this.v.a())).a(this.m / 2 - 155, 100 + $$02, 150, 20).a());
        this.c(fim.a(wz.c("selectWorld.backupJoinSkipButton"), (fim $$0) -> this.a.proceed(false, this.v.a())).a(this.m / 2 - 155 + 160, 100 + $$02, 150, 20).a());
        this.c(fim.a(wy.e, (fim $$0) -> this.c.run()).a(this.m / 2 - 155 + 80, 124 + $$02, 150, 20).a());
        this.v = fio.a(wz.c("selectWorld.backupEraseCache"), this.o).a(this.m / 2 - 155 + 80, 76 + $$02).a();
        if (this.s) {
            this.c(this.v);
        }
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        $$0.a(this.o, this.k, this.m / 2, 50, 0xFFFFFF);
        this.u.a($$0, this.m / 2, 70);
    }

    @Override
    public boolean aJ_() {
        return false;
    }

    @Override
    public boolean a(int $$0, int $$1, int $$2) {
        if ($$0 == 256) {
            this.c.run();
            return true;
        }
        return super.a($$0, $$1, $$2);
    }

    public static interface a {
        public void proceed(boolean var1, boolean var2);
    }
}

