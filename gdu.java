/*
 * Decompiled with CFR 0.152.
 */
public class gdu
extends gdn {
    protected gdu(fzf $$0, double $$1, double $$2, double $$3) {
        super($$0, $$1, $$2, $$3, 0.0, 0.0, 0.0);
        this.j *= (double)0.3f;
        this.k = Math.random() * (double)0.2f + (double)0.1f;
        this.l *= (double)0.3f;
        this.b(0.01f, 0.01f);
        this.u = 0.06f;
        this.t = (int)(8.0 / (Math.random() * 0.8 + 0.2));
    }

    @Override
    public gcr b() {
        return gcr.b;
    }

    @Override
    public void a() {
        jd $$0;
        double $$1;
        this.d = this.g;
        this.e = this.h;
        this.f = this.i;
        if (this.t-- <= 0) {
            this.k();
            return;
        }
        this.k -= (double)this.u;
        this.a(this.j, this.k, this.l);
        this.j *= (double)0.98f;
        this.k *= (double)0.98f;
        this.l *= (double)0.98f;
        if (this.m) {
            if (Math.random() < 0.5) {
                this.k();
            }
            this.j *= (double)0.7f;
            this.l *= (double)0.7f;
        }
        if (($$1 = Math.max(this.c.a_($$0 = jd.a(this.g, this.h, this.i)).k(this.c, $$0).b(ji.a.b, this.g - (double)$$0.u(), this.i - (double)$$0.w()), (double)this.c.b_($$0).a((dcc)this.c, $$0))) > 0.0 && this.h < (double)$$0.v() + $$1) {
            this.k();
        }
    }

    public static class a
    implements gcq<lq> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            gdu $$8 = new gdu($$1, $$2, $$3, $$4);
            $$8.a(this.a);
            return $$8;
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

