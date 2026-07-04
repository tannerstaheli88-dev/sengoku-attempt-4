/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class gdm
extends gdn {
    private final jd a;
    private final float b;
    private final float F;

    public gdm(fzf $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6, dtc $$7) {
        this($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7, jd.a($$1, $$2, $$3));
    }

    public gdm(fzf $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6, dtc $$7, jd $$8) {
        super($$0, $$1, $$2, $$3, $$4, $$5, $$6);
        this.a = $$8;
        this.a(fgo.Q().ao().a().a($$7));
        this.u = 1.0f;
        this.v = 0.6f;
        this.w = 0.6f;
        this.x = 0.6f;
        if (!$$7.a(dga.i)) {
            int $$9 = fgo.Q().au().a($$7, $$0, $$8, 0);
            this.v *= (float)($$9 >> 16 & 0xFF) / 255.0f;
            this.w *= (float)($$9 >> 8 & 0xFF) / 255.0f;
            this.x *= (float)($$9 & 0xFF) / 255.0f;
        }
        this.D /= 2.0f;
        this.b = this.r.i() * 3.0f;
        this.F = this.r.i() * 3.0f;
    }

    @Override
    public gcr b() {
        return gcr.a;
    }

    @Override
    protected float c() {
        return this.E.a((this.b + 1.0f) / 4.0f);
    }

    @Override
    protected float d() {
        return this.E.a(this.b / 4.0f);
    }

    @Override
    protected float e() {
        return this.E.c(this.F / 4.0f);
    }

    @Override
    protected float f() {
        return this.E.c((this.F + 1.0f) / 4.0f);
    }

    @Override
    public int a(float $$0) {
        int $$1 = super.a($$0);
        if ($$1 == 0 && this.c.B(this.a)) {
            return gex.a(this.c, this.a);
        }
        return $$1;
    }

    @Nullable
    static gdm a(le $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
        dtc $$8 = $$0.b();
        if ($$8.i() || $$8.a(dga.bQ) || !$$8.z()) {
            return null;
        }
        return new gdm($$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8);
    }

    public static class a
    implements gcq<le> {
        @Nullable
        public gcn a(le $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            gdm $$8 = gdm.a($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7);
            if ($$8 != null) {
                $$8.b($$1.z.k() / 30.0, $$6 + $$1.z.k() / 2.0, $$1.z.k() / 30.0);
                $$8.a($$1.z.a(20) + 20);
            }
            return $$8;
        }

        @Override
        @Nullable
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((le)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }

    public static class b
    implements gcq<le> {
        @Nullable
        public gcn a(le $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return gdm.a($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7);
        }

        @Override
        @Nullable
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((le)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

