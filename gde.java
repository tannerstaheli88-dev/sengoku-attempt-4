/*
 * Decompiled with CFR 0.152.
 */
public class gde
extends gcv {
    private final gdi b;
    protected boolean a;

    gde(fzf $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6, gdi $$7) {
        super($$0, $$1, $$2, $$3, $$4, $$5, $$6);
        this.b = $$7;
        this.d(1.5f);
        this.b($$7);
    }

    @Override
    public int a(float $$0) {
        if (this.a) {
            return 240;
        }
        return super.a($$0);
    }

    @Override
    public gcr b() {
        return gcr.c;
    }

    @Override
    public void a() {
        super.a();
        this.b(this.b);
    }

    public static class a
    implements gcq<lq> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            gde $$8 = new gde($$1, $$2, $$3, $$4, $$5, $$6, $$7, this.a);
            $$8.e(1.0f);
            $$8.a = true;
            return $$8;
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
            gde $$8 = new gde($$1, $$2, $$3, $$4, $$5, $$6, $$7, this.a);
            $$8.e(1.0f);
            return $$8;
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

