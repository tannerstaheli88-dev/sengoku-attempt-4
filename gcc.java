/*
 * Decompiled with CFR 0.152.
 */
public class gcc
extends gdn {
    private final gdi a;

    protected gcc(fzf $$0, double $$1, double $$2, double $$3, gdi $$4) {
        super($$0, $$1, $$2, $$3);
        this.a = $$4;
        this.b($$4);
        this.t = 12 + this.r.a(4);
        this.D = 1.0f;
        this.b(1.0f, 1.0f);
    }

    @Override
    public gcr b() {
        return gcr.d;
    }

    @Override
    public int a(float $$0) {
        return 0xF000F0;
    }

    @Override
    public void a() {
        if (this.s++ >= this.t) {
            this.k();
            return;
        }
        this.b(this.a);
    }

    public static class b
    implements gcq<lq> {
        private final gdi a;

        public b(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            gcc $$8 = new gcc($$1, $$2, $$3, $$4, this.a);
            ((gcn)$$8).d(0.15f);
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
            return new gcc($$1, $$2, $$3, $$4, this.a);
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

