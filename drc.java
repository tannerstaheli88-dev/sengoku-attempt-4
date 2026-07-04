/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class drc
extends dqh
implements bqw {
    public int a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    private static final ayw k = ayw.a();
    @Nullable
    private wz l;

    public drc(jd $$0, dtc $$1) {
        super(dqj.m, $$0, $$1);
    }

    @Override
    protected void b(ub $$0, jo.a $$1) {
        super.b($$0, $$1);
        if (this.ai()) {
            $$0.a("CustomName", wz.a.a(this.l, $$1));
        }
    }

    @Override
    protected void a(ub $$0, jo.a $$1) {
        super.a($$0, $$1);
        if ($$0.b("CustomName", 8)) {
            this.l = drc.a($$0.l("CustomName"), $$1);
        }
    }

    public static void a(dcw $$0, jd $$1, dtc $$2, drc $$3) {
        float $$8;
        $$3.g = $$3.f;
        $$3.i = $$3.h;
        cmx $$4 = $$0.a((double)$$1.u() + 0.5, (double)$$1.v() + 0.5, (double)$$1.w() + 0.5, 3.0, false);
        if ($$4 != null) {
            double $$5 = $$4.dt() - ((double)$$1.u() + 0.5);
            double $$6 = $$4.dz() - ((double)$$1.w() + 0.5);
            $$3.j = (float)ayo.d($$6, $$5);
            $$3.f += 0.1f;
            if ($$3.f < 0.5f || k.a(40) == 0) {
                float $$7 = $$3.d;
                do {
                    $$3.d += (float)(k.a(4) - k.a(4));
                } while ($$7 == $$3.d);
            }
        } else {
            $$3.j += 0.02f;
            $$3.f -= 0.1f;
        }
        while ($$3.h >= (float)Math.PI) {
            $$3.h -= (float)Math.PI * 2;
        }
        while ($$3.h < (float)(-Math.PI)) {
            $$3.h += (float)Math.PI * 2;
        }
        while ($$3.j >= (float)Math.PI) {
            $$3.j -= (float)Math.PI * 2;
        }
        while ($$3.j < (float)(-Math.PI)) {
            $$3.j += (float)Math.PI * 2;
        }
        for ($$8 = $$3.j - $$3.h; $$8 >= (float)Math.PI; $$8 -= (float)Math.PI * 2) {
        }
        while ($$8 < (float)(-Math.PI)) {
            $$8 += (float)Math.PI * 2;
        }
        $$3.h += $$8 * 0.4f;
        $$3.f = ayo.a($$3.f, 0.0f, 1.0f);
        ++$$3.a;
        $$3.c = $$3.b;
        float $$9 = ($$3.d - $$3.b) * 0.4f;
        float $$10 = 0.2f;
        $$9 = ayo.a($$9, -0.2f, 0.2f);
        $$3.e += ($$9 - $$3.e) * 0.9f;
        $$3.b += $$3.e;
    }

    @Override
    public wz ah() {
        if (this.l != null) {
            return this.l;
        }
        return wz.c("container.enchant");
    }

    public void a(@Nullable wz $$0) {
        this.l = $$0;
    }

    @Override
    @Nullable
    public wz aj() {
        return this.l;
    }

    @Override
    protected void a(dqh.b $$0) {
        super.a($$0);
        this.l = $$0.a(kq.g);
    }

    @Override
    protected void a(km.a $$0) {
        super.a($$0);
        $$0.a(kq.g, this.l);
    }

    @Override
    public void a(ub $$0) {
        $$0.r("CustomName");
    }
}

