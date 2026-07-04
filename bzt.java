/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.EnumSet;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class bzt<T extends btn>
extends cam {
    protected final btw a;
    private final double i;
    private final double j;
    @Nullable
    protected T b;
    protected final float c;
    @Nullable
    protected eps d;
    protected final cda e;
    protected final Class<T> f;
    protected final Predicate<btn> g;
    protected final Predicate<btn> h;
    private final cef k;

    public bzt(btw $$02, Class<T> $$1, float $$2, double $$3, double $$4) {
        this($$02, $$1, $$0 -> true, $$2, $$3, $$4, bsw.e::test);
    }

    public bzt(btw $$0, Class<T> $$1, Predicate<btn> $$2, float $$3, double $$4, double $$5, Predicate<btn> $$6) {
        this.a = $$0;
        this.f = $$1;
        this.g = $$2;
        this.c = $$3;
        this.i = $$4;
        this.j = $$5;
        this.h = $$6;
        this.e = $$0.N();
        this.a(EnumSet.of(cam.a.a));
        this.k = cef.a().a($$3).a($$6.and($$2));
    }

    public bzt(btw $$02, Class<T> $$1, float $$2, double $$3, double $$4, Predicate<btn> $$5) {
        this($$02, $$1, $$0 -> true, $$2, $$3, $$4, $$5);
    }

    @Override
    public boolean b() {
        this.b = this.a.dO().a(this.a.dO().a(this.f, this.a.cK().c(this.c, 3.0, this.c), $$0 -> true), this.k, this.a, this.a.dt(), this.a.dv(), this.a.dz());
        if (this.b == null) {
            return false;
        }
        exc $$02 = cej.a(this.a, 16, 7, ((bsr)this.b).dm());
        if ($$02 == null) {
            return false;
        }
        if (((bsr)this.b).i($$02.c, $$02.d, $$02.e) < ((bsr)this.b).g(this.a)) {
            return false;
        }
        this.d = this.e.a($$02.c, $$02.d, $$02.e, 0);
        return this.d != null;
    }

    @Override
    public boolean c() {
        return !this.e.l();
    }

    @Override
    public void d() {
        this.e.a(this.d, this.i);
    }

    @Override
    public void e() {
        this.b = null;
    }

    @Override
    public void a() {
        if (this.a.g((bsr)this.b) < 49.0) {
            this.a.N().a(this.j);
        } else {
            this.a.N().a(this.i);
        }
    }
}

