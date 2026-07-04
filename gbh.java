/*
 * Decompiled with CFR 0.152.
 */
public class gbh
extends gdn {
    private final float a;
    private final float b;

    gbh(fzf $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6, cuq $$7) {
        this($$0, $$1, $$2, $$3, $$7);
        this.j *= (double)0.1f;
        this.k *= (double)0.1f;
        this.l *= (double)0.1f;
        this.j += $$4;
        this.k += $$5;
        this.l += $$6;
    }

    @Override
    public gcr b() {
        return gcr.a;
    }

    protected gbh(fzf $$0, double $$1, double $$2, double $$3, cuq $$4) {
        super($$0, $$1, $$2, $$3, 0.0, 0.0, 0.0);
        this.a(fgo.Q().ar().a($$4, $$0, null, 0).e());
        this.u = 1.0f;
        this.D /= 2.0f;
        this.a = this.r.i() * 3.0f;
        this.b = this.r.i() * 3.0f;
    }

    @Override
    protected float c() {
        return this.E.a((this.a + 1.0f) / 4.0f);
    }

    @Override
    protected float d() {
        return this.E.a(this.a / 4.0f);
    }

    @Override
    protected float e() {
        return this.E.c(this.b / 4.0f);
    }

    @Override
    protected float f() {
        return this.E.c((this.b + 1.0f) / 4.0f);
    }

    public static class d
    implements gcq<lq> {
        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gbh($$1, $$2, $$3, $$4, new cuq(cut.qC));
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }

    public static class a
    implements gcq<lq> {
        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gbh($$1, $$2, $$3, $$4, new cuq(cut.cM));
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }

    public static class c
    implements gcq<lq> {
        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gbh($$1, $$2, $$3, $$4, new cuq(cut.qQ));
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }

    public static class b
    implements gcq<li> {
        public gcn a(li $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gbh($$1, $$2, $$3, $$4, $$5, $$6, $$7, $$0.b());
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((li)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

