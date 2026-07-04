/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.EnumSet;
import javax.annotation.Nullable;

public class cau
extends cam {
    public static final float a = 0.02f;
    protected final btp b;
    @Nullable
    protected bsr c;
    protected final float d;
    private int h;
    protected final float e;
    private final boolean i;
    protected final Class<? extends btn> f;
    protected final cef g;

    public cau(btp $$0, Class<? extends btn> $$1, float $$2) {
        this($$0, $$1, $$2, 0.02f);
    }

    public cau(btp $$0, Class<? extends btn> $$1, float $$2, float $$3) {
        this($$0, $$1, $$2, $$3, false);
    }

    public cau(btp $$0, Class<? extends btn> $$12, float $$2, float $$3, boolean $$4) {
        this.b = $$0;
        this.f = $$12;
        this.d = $$2;
        this.e = $$3;
        this.i = $$4;
        this.a(EnumSet.of(cam.a.b));
        this.g = $$12 == cmx.class ? cef.b().a($$2).a((btn $$1) -> bsw.b($$0).test((bsr)$$1)) : cef.b().a($$2);
    }

    @Override
    public boolean b() {
        if (this.b.dR().i() >= this.e) {
            return false;
        }
        if (this.b.p() != null) {
            this.c = this.b.p();
        }
        this.c = this.f == cmx.class ? this.b.dO().a(this.g, this.b, this.b.dt(), this.b.dx(), this.b.dz()) : this.b.dO().a(this.b.dO().a(this.f, this.b.cK().c(this.d, 3.0, this.d), $$0 -> true), this.g, this.b, this.b.dt(), this.b.dx(), this.b.dz());
        return this.c != null;
    }

    @Override
    public boolean c() {
        if (!this.c.bE()) {
            return false;
        }
        if (this.b.g(this.c) > (double)(this.d * this.d)) {
            return false;
        }
        return this.h > 0;
    }

    @Override
    public void d() {
        this.h = this.a(40 + this.b.dR().a(40));
    }

    @Override
    public void e() {
        this.c = null;
    }

    @Override
    public void a() {
        if (!this.c.bE()) {
            return;
        }
        double $$0 = this.i ? this.b.dx() : this.c.dx();
        this.b.I().a(this.c.dt(), $$0, this.c.dz());
        --this.h;
    }
}

