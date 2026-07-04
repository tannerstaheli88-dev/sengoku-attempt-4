/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 */
import org.joml.Quaternionf;

public class gcy
extends gdn {
    private static final float a = 1.0472f;
    private int b;

    gcy(fzf $$0, double $$1, double $$2, double $$3, int $$4) {
        super($$0, $$1, $$2, $$3, 0.0, 0.0, 0.0);
        this.D = 0.85f;
        this.b = $$4;
        this.t = 30;
        this.u = 0.0f;
        this.j = 0.0;
        this.k = 0.1;
        this.l = 0.0;
    }

    @Override
    public float b(float $$0) {
        return this.D * ayo.a(((float)this.s + $$0) / (float)this.t * 0.75f, 0.0f, 1.0f);
    }

    @Override
    public void a(fbm $$0, ffy $$1, float $$2) {
        if (this.b > 0) {
            return;
        }
        this.y = 1.0f - ayo.a(((float)this.s + $$2) / (float)this.t, 0.0f, 1.0f);
        Quaternionf $$3 = new Quaternionf();
        $$3.rotationX(-1.0472f);
        this.a($$0, $$1, $$3, $$2);
        $$3.rotationYXZ((float)(-Math.PI), 1.0472f, 0.0f);
        this.a($$0, $$1, $$3, $$2);
    }

    @Override
    public int a(float $$0) {
        return 240;
    }

    @Override
    public gcr b() {
        return gcr.c;
    }

    @Override
    public void a() {
        if (this.b > 0) {
            --this.b;
            return;
        }
        super.a();
    }

    public static class a
    implements gcq<lp> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lp $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            gcy $$8 = new gcy($$1, $$2, $$3, $$4, $$0.b());
            $$8.a(this.a);
            $$8.e(1.0f);
            return $$8;
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lp)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

