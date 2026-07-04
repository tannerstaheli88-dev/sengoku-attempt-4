/*
 * Decompiled with CFR 0.152.
 */
public class gdc
extends gdn {
    private final gdi a;

    protected gdc(fzf $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6, gdi $$7) {
        super($$0, $$1, $$2, $$3);
        this.u = 0.225f;
        this.B = 1.0f;
        this.a = $$7;
        this.j = $$4 + (Math.random() * 2.0 - 1.0) * (double)0.05f;
        this.k = $$5 + (Math.random() * 2.0 - 1.0) * (double)0.05f;
        this.l = $$6 + (Math.random() * 2.0 - 1.0) * (double)0.05f;
        this.D = 0.1f * (this.r.i() * this.r.i() * 1.0f + 1.0f);
        this.t = (int)(16.0 / ((double)this.r.i() * 0.8 + 0.2)) + 2;
        this.b($$7);
    }

    @Override
    public gcr b() {
        return gcr.b;
    }

    @Override
    public void a() {
        super.a();
        this.b(this.a);
        this.j *= (double)0.95f;
        this.k *= (double)0.9f;
        this.l *= (double)0.95f;
    }

    public static class a
    implements gcq<lq> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            gdc $$8 = new gdc($$1, $$2, $$3, $$4, $$5, $$6, $$7, this.a);
            $$8.a(0.923f, 0.964f, 0.999f);
            return $$8;
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

