/*
 * Decompiled with CFR 0.152.
 */
public class gbg
extends gdn {
    gbg(fzf $$0, double $$1, double $$2, double $$3, dtc $$4) {
        super($$0, $$1, $$2, $$3);
        this.a(fgo.Q().ao().a().a($$4));
        this.u = 0.0f;
        this.t = 80;
        this.n = false;
    }

    @Override
    public gcr b() {
        return gcr.a;
    }

    @Override
    public float b(float $$0) {
        return 0.5f;
    }

    public static class a
    implements gcq<le> {
        public gcn a(le $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gbg($$1, $$2, $$3, $$4, $$0.b());
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((le)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

