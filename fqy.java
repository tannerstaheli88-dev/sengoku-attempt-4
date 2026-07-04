/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public abstract class fqy
extends fod {
    private static final int b = 100;
    private final wz c;
    @Nullable
    private final wz r;
    private final wz s;
    @Nullable
    protected fio a;
    @Nullable
    private fix u;
    private final flx v;

    protected fqy(wz $$0, wz $$1, wz $$2) {
        this($$0, $$1, null, $$2);
    }

    protected fqy(wz $$0, wz $$1, @Nullable wz $$2, wz $$3) {
        super($$0);
        this.c = $$1;
        this.r = $$2;
        this.s = $$3;
        this.v = new flx(0, 0, this.m, this.n);
    }

    protected abstract fma m();

    @Override
    protected void aT_() {
        fmd $$02 = this.v.a(fmd.d().a(8));
        $$02.c().b();
        $$02.a(new fjt(this.n(), this.o));
        this.u = $$02.a(new fix(this.m - 100, this.c, this.o, 12), $$0 -> $$0.a(12));
        this.u.b(false);
        fmd $$12 = $$02.a(fmd.d().a(8));
        $$12.c().b();
        if (this.r != null) {
            this.a = $$12.a(fio.a(this.r, this.o).a());
        }
        $$12.a(this.m());
        this.v.a($$1 -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
        this.c();
    }

    @Override
    protected void c() {
        if (this.u != null) {
            this.u.d(this.m - 100);
        }
        this.v.a();
        flx.a(this.v, this.H());
    }

    @Override
    public wz i() {
        return this.s;
    }
}

