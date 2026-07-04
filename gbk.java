/*
 * Decompiled with CFR 0.152.
 */
public class gbk
extends gdn {
    private final gdi a;

    gbk(fzf $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6, gdi $$7) {
        super($$0, $$1, $$2, $$3);
        this.a = $$7;
        this.t = 4;
        this.u = 0.008f;
        this.j = $$4;
        this.k = $$5;
        this.l = $$6;
        this.b($$7);
    }

    @Override
    public void a() {
        this.d = this.g;
        this.e = this.h;
        this.f = this.i;
        if (this.s++ >= this.t) {
            this.k();
            return;
        }
        this.k -= (double)this.u;
        this.a(this.j, this.k, this.l);
        this.b(this.a);
    }

    @Override
    public gcr b() {
        return gcr.b;
    }

    public static class a
    implements gcq<lq> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gbk($$1, $$2, $$3, $$4, $$5, $$6, $$7, this.a);
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

