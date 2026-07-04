/*
 * Decompiled with CFR 0.152.
 */
public class gcf
extends gdn {
    private final gdi a;

    protected gcf(fzf $$0, double $$1, double $$2, double $$3, double $$4, gdi $$5) {
        super($$0, $$1, $$2, $$3, 0.0, 0.0, 0.0);
        float $$6;
        this.t = 6 + this.r.a(4);
        this.v = $$6 = this.r.i() * 0.6f + 0.4f;
        this.w = $$6;
        this.x = $$6;
        this.D = 2.0f * (1.0f - (float)$$4 * 0.5f);
        this.a = $$5;
        this.b($$5);
    }

    @Override
    public int a(float $$0) {
        return 0xF000F0;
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
        this.b(this.a);
    }

    @Override
    public gcr b() {
        return gcr.d;
    }

    public static class a
    implements gcq<lq> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gcf($$1, $$2, $$3, $$4, $$5, this.a);
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

