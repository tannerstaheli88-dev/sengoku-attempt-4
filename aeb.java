/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class aeb
implements zg<abu> {
    public static final yx<vw, aeb> a = zg.a(aeb::a, aeb::new);
    private final double b;
    private final double c;
    private final double d;
    private final int e;
    private final ff.a f;
    private final ff.a g;
    private final boolean h;

    public aeb(ff.a $$0, double $$1, double $$2, double $$3) {
        this.f = $$0;
        this.b = $$1;
        this.c = $$2;
        this.d = $$3;
        this.e = 0;
        this.h = false;
        this.g = null;
    }

    public aeb(ff.a $$0, bsr $$1, ff.a $$2) {
        this.f = $$0;
        this.e = $$1.an();
        this.g = $$2;
        exc $$3 = $$2.a($$1);
        this.b = $$3.c;
        this.c = $$3.d;
        this.d = $$3.e;
        this.h = true;
    }

    private aeb(vw $$0) {
        this.f = $$0.b(ff.a.class);
        this.b = $$0.readDouble();
        this.c = $$0.readDouble();
        this.d = $$0.readDouble();
        this.h = $$0.readBoolean();
        if (this.h) {
            this.e = $$0.l();
            this.g = $$0.b(ff.a.class);
        } else {
            this.e = 0;
            this.g = null;
        }
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.f);
        $$0.a(this.b);
        $$0.a(this.c);
        $$0.a(this.d);
        $$0.a(this.h);
        if (this.h) {
            $$0.c(this.e);
            $$0.a(this.g);
        }
    }

    @Override
    public zi<aeb> a() {
        return agg.ag;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    public ff.a b() {
        return this.f;
    }

    @Nullable
    public exc a(dcw $$0) {
        if (this.h) {
            bsr $$1 = $$0.a(this.e);
            if ($$1 == null) {
                return new exc(this.b, this.c, this.d);
            }
            return this.g.a($$1);
        }
        return new exc(this.b, this.c, this.d);
    }
}

