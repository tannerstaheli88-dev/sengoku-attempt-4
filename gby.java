/*
 * Decompiled with CFR 0.152.
 */
public class gby
extends gcv {
    gby(fzf $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6) {
        super($$0, $$1, $$2, $$3, $$4, $$5, $$6);
    }

    @Override
    public gcr b() {
        return gcr.b;
    }

    @Override
    public void a(double $$0, double $$1, double $$2) {
        this.a(this.n().d($$0, $$1, $$2));
        this.l();
    }

    @Override
    public float b(float $$0) {
        float $$1 = ((float)this.s + $$0) / (float)this.t;
        return this.D * (1.0f - $$1 * $$1 * 0.5f);
    }

    @Override
    public int a(float $$0) {
        float $$1 = ((float)this.s + $$0) / (float)this.t;
        $$1 = ayo.a($$1, 0.0f, 1.0f);
        int $$2 = super.a($$0);
        int $$3 = $$2 & 0xFF;
        int $$4 = $$2 >> 16 & 0xFF;
        if (($$3 += (int)($$1 * 15.0f * 16.0f)) > 240) {
            $$3 = 240;
        }
        return $$3 | $$4 << 16;
    }

    public static class b
    implements gcq<lq> {
        private final gdi a;

        public b(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            gby $$8 = new gby($$1, $$2, $$3, $$4, $$5, $$6, $$7);
            $$8.a(this.a);
            $$8.d(0.5f);
            return $$8;
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }

    public static class a
    implements gcq<lq> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            gby $$8 = new gby($$1, $$2, $$3, $$4, $$5, $$6, $$7);
            $$8.a(this.a);
            return $$8;
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

