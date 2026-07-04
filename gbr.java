/*
 * Decompiled with CFR 0.152.
 */
public class gbr
extends gbs<lh> {
    protected gbr(fzf $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6, lh $$7, gdi $$8) {
        super($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8);
        float $$9 = this.r.i() * 0.4f + 0.6f;
        this.v = this.a($$7.b().x(), $$9);
        this.w = this.a($$7.b().y(), $$9);
        this.x = this.a($$7.b().z(), $$9);
    }

    public static class a
    implements gcq<lh> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lh $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gbr($$1, $$2, $$3, $$4, $$5, $$6, $$7, $$0, this.a);
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lh)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

