/*
 * Decompiled with CFR 0.152.
 */
public class gdj
extends gcz {
    gdj(fzf $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6, int $$7, gdi $$8) {
        super($$0, $$1, $$2, $$3, $$8, 0.0f);
        this.B = 0.92f;
        this.D = 0.5f;
        this.e(1.0f);
        this.a(axy.b.b($$7), axy.b.c($$7), (float)axy.b.d($$7));
        this.t = (int)((double)(this.D * 12.0f) / (Math.random() * (double)0.8f + (double)0.2f));
        this.b($$8);
        this.n = false;
        this.j = $$4;
        this.k = $$5;
        this.l = $$6;
    }

    @Override
    public void a() {
        super.a();
        if (!this.o) {
            this.b(this.a);
            if (this.s > this.t / 2) {
                this.e(1.0f - ((float)this.s - (float)(this.t / 2)) / (float)this.t);
            }
            if (this.c.a_(jd.a(this.g, this.h, this.i)).i()) {
                this.k -= (double)0.0074f;
            }
        }
    }

    public static class a
    implements gcq<lq> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gdj($$1, $$2, $$3, $$4, $$5, $$6, $$7, axy.b.a(255, 204, 31, 102), this.a);
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }

    public static class b
    implements gcq<lq> {
        private final gdi a;

        public b(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gdj($$1, $$2, $$3, $$4, $$5, $$6, $$7, axy.b.a(255, 255, 255, 255), this.a);
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

