/*
 * Decompiled with CFR 0.152.
 */
public class gdq
extends gdn {
    private final gdi a;
    private static final int b = 8;

    protected gdq(fzf $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6, float $$7, gdi $$8) {
        super($$0, $$1, $$2, $$3, 0.0, 0.0, 0.0);
        this.a = $$8;
        this.B = 0.96f;
        this.u = -0.1f;
        this.C = true;
        this.j *= 0.0;
        this.k *= 0.9;
        this.l *= 0.0;
        this.j += $$4;
        this.k += $$5;
        this.l += $$6;
        this.D *= 0.75f * $$7;
        this.t = (int)(8.0f / ayo.b(this.r, 0.5f, 1.0f) * $$7);
        this.t = Math.max(this.t, 1);
        this.b($$8);
        this.n = true;
    }

    @Override
    public gcr b() {
        return gcr.b;
    }

    @Override
    public int a(float $$0) {
        return 240;
    }

    @Override
    public gda.a p() {
        return gda.a.b;
    }

    @Override
    public void a() {
        super.a();
        this.b(this.a);
    }

    @Override
    public float b(float $$0) {
        return this.D * ayo.a(((float)this.s + $$0) / (float)this.t * 32.0f, 0.0f, 1.0f);
    }

    public static class a
    implements gcq<lq> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gdq($$1, $$2, $$3, $$4, $$5, $$6, $$7, 1.5f, this.a);
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

