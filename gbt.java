/*
 * Decompiled with CFR 0.152.
 */
public class gbt
extends gbf {
    private static final int a = 12235202;

    protected gbt(fzf $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6, float $$7, gdi $$8) {
        super($$0, $$1, $$2, $$3, 0.7f, 0.6f, 0.7f, $$4, $$5 + (double)0.15f, $$6, $$7, $$8, 0.5f, 7, 0.5f, false);
        float $$9 = (float)Math.random() * 0.2f;
        this.v = (float)axy.b.b(12235202) / 255.0f - $$9;
        this.w = (float)axy.b.c(12235202) / 255.0f - $$9;
        this.x = (float)axy.b.d(12235202) / 255.0f - $$9;
    }

    @Override
    public void a() {
        this.u = 0.88f * this.u;
        this.B = 0.92f * this.B;
        super.a();
    }

    public static class a
    implements gcq<lq> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gbt($$1, $$2, $$3, $$4, $$5, $$6, $$7, 1.0f, this.a);
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

