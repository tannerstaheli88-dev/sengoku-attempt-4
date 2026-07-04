/*
 * Decompiled with CFR 0.152.
 */
public class gdt
extends gdn {
    private float a;

    gdt(fzf $$0, double $$1, double $$2, double $$3) {
        super($$0, $$1, $$2, $$3);
        this.t = (int)(Math.random() * 60.0) + 30;
        this.n = false;
        this.j = 0.0;
        this.k = -0.05;
        this.l = 0.0;
        this.b(0.02f, 0.02f);
        this.D *= this.r.i() * 0.6f + 0.2f;
        this.u = 0.002f;
    }

    @Override
    public gcr b() {
        return gcr.b;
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
        float $$0 = 0.6f;
        this.j += (double)(0.6f * ayo.b(this.a));
        this.l += (double)(0.6f * ayo.a(this.a));
        this.j *= 0.07;
        this.l *= 0.07;
        this.a(this.j, this.k, this.l);
        if (!this.c.b_(jd.a(this.g, this.h, this.i)).a(awk.a) || this.m) {
            this.k();
        }
        this.a += 0.08f;
    }

    public static class a
    implements gcq<lq> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            gdt $$8 = new gdt($$1, $$2, $$3, $$4);
            $$8.a(this.a);
            return $$8;
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

