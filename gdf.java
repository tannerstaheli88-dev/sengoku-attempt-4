/*
 * Decompiled with CFR 0.152.
 */
public class gdf
extends gdn {
    private static final ayw a = ayw.a();
    private final gdi b;
    private float F = 1.0f;

    gdf(fzf $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6, gdi $$7) {
        super($$0, $$1, $$2, $$3, 0.5 - a.j(), $$5, 0.5 - a.j());
        this.B = 0.96f;
        this.u = -0.1f;
        this.C = true;
        this.b = $$7;
        this.k *= (double)0.2f;
        if ($$4 == 0.0 && $$6 == 0.0) {
            this.j *= (double)0.1f;
            this.l *= (double)0.1f;
        }
        this.D *= 0.75f;
        this.t = (int)(8.0 / (Math.random() * 0.8 + 0.2));
        this.n = false;
        this.b($$7);
        if (this.g()) {
            this.e(0.0f);
        }
    }

    @Override
    public gcr b() {
        return gcr.c;
    }

    @Override
    public void a() {
        super.a();
        this.b(this.b);
        this.y = this.g() ? 0.0f : ayo.i(0.05f, this.y, this.F);
    }

    @Override
    protected void e(float $$0) {
        super.e($$0);
        this.F = $$0;
    }

    private boolean g() {
        fgo $$0 = fgo.Q();
        geb $$1 = $$0.s;
        return $$1 != null && $$1.by().c(this.g, this.h, this.i) <= 9.0 && $$0.m.aB().a() && $$1.gw();
    }

    public static class a
    implements gcq<lq> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gdf($$1, $$2, $$3, $$4, $$5, $$6, $$7, this.a);
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }

    public static class d
    implements gcq<lq> {
        private final gdi a;

        public d(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            gdf $$8 = new gdf($$1, $$2, $$3, $$4, $$5, $$6, $$7, this.a);
            float $$9 = $$1.z.i() * 0.5f + 0.35f;
            $$8.a(1.0f * $$9, 0.0f * $$9, 1.0f * $$9);
            return $$8;
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }

    public static class b
    implements gcq<lf> {
        private final gdi a;

        public b(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lf $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            gdf $$8 = new gdf($$1, $$2, $$3, $$4, $$5, $$6, $$7, this.a);
            $$8.a($$0.b(), $$0.c(), $$0.d());
            ((gcn)$$8).e($$0.e());
            return $$8;
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lf)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }

    public static class c
    implements gcq<lq> {
        private final gdi a;

        public c(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gdf($$1, $$2, $$3, $$4, $$5, $$6, $$7, this.a);
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

