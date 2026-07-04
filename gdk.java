/*
 * Decompiled with CFR 0.152.
 */
import java.util.Optional;

public class gdk
extends gdn {
    gdk(fzf $$0, gdi $$1, double $$2, double $$3, double $$4) {
        super($$0, $$2, $$3 - 0.125, $$4);
        this.b(0.01f, 0.01f);
        this.a($$1);
        this.D *= this.r.i() * 0.6f + 0.2f;
        this.t = (int)(16.0 / (Math.random() * 0.8 + 0.2));
        this.n = false;
        this.B = 1.0f;
        this.u = 0.0f;
    }

    gdk(fzf $$0, gdi $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
        super($$0, $$2, $$3 - 0.125, $$4, $$5, $$6, $$7);
        this.b(0.01f, 0.01f);
        this.a($$1);
        this.D *= this.r.i() * 0.6f + 0.6f;
        this.t = (int)(16.0 / (Math.random() * 0.8 + 0.2));
        this.n = false;
        this.B = 1.0f;
        this.u = 0.0f;
    }

    @Override
    public gcr b() {
        return gcr.b;
    }

    public static class d
    implements gcq<lq> {
        private final gdi a;

        public d(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            double $$8 = (double)$$1.z.i() * -1.9 * (double)$$1.z.i() * 0.1;
            gdk $$9 = new gdk($$1, this.a, $$2, $$3, $$4, 0.0, $$8, 0.0);
            $$9.a(0.1f, 0.1f, 0.3f);
            $$9.b(0.001f, 0.001f);
            return $$9;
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
            ayw $$8 = $$1.z;
            double $$9 = $$8.k() * (double)1.0E-6f;
            double $$10 = $$8.k() * (double)1.0E-4f;
            double $$11 = $$8.k() * (double)1.0E-6f;
            gdk $$12 = new gdk($$1, this.a, $$2, $$3, $$4, $$9, $$10, $$11);
            $$12.a(0.9f, 0.4f, 0.5f);
            return $$12;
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
            gdk $$8 = new gdk(this, $$1, this.a, $$2, $$3, $$4, 0.0, -0.8f, 0.0){

                @Override
                public Optional<lj> o() {
                    return Optional.of(lj.a);
                }
            };
            $$8.t = ayo.b($$1.z, 500, 1000);
            $$8.u = 0.01f;
            $$8.a(0.32f, 0.5f, 0.22f);
            return $$8;
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }

    public static class c
    implements gcq<lq> {
        private final gdi a;

        public c(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            gdk $$8 = new gdk($$1, this.a, $$2, $$3, $$4);
            $$8.a(0.4f, 0.4f, 0.7f);
            return $$8;
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

