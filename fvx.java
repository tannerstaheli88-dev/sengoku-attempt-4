/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
import com.google.common.collect.ImmutableList;
import java.util.function.Function;

public class fvx<T extends btn>
extends fuf<T>
implements fuj,
fvs {
    public static final float f = 0.25f;
    public static final float g = 0.5f;
    public static final float h = -0.1f;
    private static final float a = 0.005f;
    private static final float b = 0.2617994f;
    private static final float w = 1.9198622f;
    private static final float x = 0.2617994f;
    private static final float y = -1.3962634f;
    private static final float z = 0.43633232f;
    private static final float A = 0.5235988f;
    public static final float i = 1.4835298f;
    public static final float j = 0.5235988f;
    public final fyk k;
    public final fyk l;
    public final fyk m;
    public final fyk n;
    public final fyk o;
    public final fyk p;
    public final fyk q;
    public a r = fvx$a.a;
    public a s = fvx$a.a;
    public boolean t;
    public float u;

    public fvx(fyk $$0) {
        this($$0, gfh::e);
    }

    public fvx(fyk $$0, Function<akr, gfh> $$1) {
        super($$1, true, 16.0f, 0.0f, 2.0f, 2.0f, 24.0f);
        this.k = $$0.b("head");
        this.l = $$0.b("hat");
        this.m = $$0.b("body");
        this.n = $$0.b("right_arm");
        this.o = $$0.b("left_arm");
        this.p = $$0.b("right_leg");
        this.q = $$0.b("left_leg");
    }

    public static fys a(fyo $$0, float $$1) {
        fys $$2 = new fys();
        fyt $$3 = $$2.a();
        $$3.a("head", fyp.c().a(0, 0).a(-4.0f, -8.0f, -4.0f, 8.0f, 8.0f, 8.0f, $$0), fym.a(0.0f, 0.0f + $$1, 0.0f));
        $$3.a("hat", fyp.c().a(32, 0).a(-4.0f, -8.0f, -4.0f, 8.0f, 8.0f, 8.0f, $$0.a(0.5f)), fym.a(0.0f, 0.0f + $$1, 0.0f));
        $$3.a("body", fyp.c().a(16, 16).a(-4.0f, 0.0f, -2.0f, 8.0f, 12.0f, 4.0f, $$0), fym.a(0.0f, 0.0f + $$1, 0.0f));
        $$3.a("right_arm", fyp.c().a(40, 16).a(-3.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, $$0), fym.a(-5.0f, 2.0f + $$1, 0.0f));
        $$3.a("left_arm", fyp.c().a(40, 16).a().a(-1.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, $$0), fym.a(5.0f, 2.0f + $$1, 0.0f));
        $$3.a("right_leg", fyp.c().a(0, 16).a(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f, $$0), fym.a(-1.9f, 12.0f + $$1, 0.0f));
        $$3.a("left_leg", fyp.c().a(0, 16).a().a(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f, $$0), fym.a(1.9f, 12.0f + $$1, 0.0f));
        return $$2;
    }

    @Override
    protected Iterable<fyk> a() {
        return ImmutableList.of((Object)this.k);
    }

    @Override
    protected Iterable<fyk> b() {
        return ImmutableList.of((Object)this.m, (Object)this.n, (Object)this.o, (Object)this.p, (Object)this.q, (Object)this.l);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3) {
        this.u = ((btn)$$0).a($$3);
        super.a($$0, $$1, $$2, $$3);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        boolean $$9;
        boolean $$6 = ((btn)$$0).fB() > 4;
        boolean $$7 = ((btn)$$0).ce();
        this.k.f = $$4 * ((float)Math.PI / 180);
        this.k.e = $$6 ? -0.7853982f : (this.u > 0.0f ? ($$7 ? this.a(this.u, this.k.e, -0.7853982f) : this.a(this.u, this.k.e, $$5 * ((float)Math.PI / 180))) : $$5 * ((float)Math.PI / 180));
        this.m.f = 0.0f;
        this.n.d = 0.0f;
        this.n.b = -5.0f;
        this.o.d = 0.0f;
        this.o.b = 5.0f;
        float $$8 = 1.0f;
        if ($$6) {
            $$8 = (float)((bsr)$$0).dr().g();
            $$8 /= 0.2f;
            $$8 *= $$8 * $$8;
        }
        if ($$8 < 1.0f) {
            $$8 = 1.0f;
        }
        this.n.e = ayo.b($$1 * 0.6662f + (float)Math.PI) * 2.0f * $$2 * 0.5f / $$8;
        this.o.e = ayo.b($$1 * 0.6662f) * 2.0f * $$2 * 0.5f / $$8;
        this.n.g = 0.0f;
        this.o.g = 0.0f;
        this.p.e = ayo.b($$1 * 0.6662f) * 1.4f * $$2 / $$8;
        this.q.e = ayo.b($$1 * 0.6662f + (float)Math.PI) * 1.4f * $$2 / $$8;
        this.p.f = 0.005f;
        this.q.f = -0.005f;
        this.p.g = 0.005f;
        this.q.g = -0.005f;
        if (this.d) {
            this.n.e += -0.62831855f;
            this.o.e += -0.62831855f;
            this.p.e = -1.4137167f;
            this.p.f = 0.31415927f;
            this.p.g = 0.07853982f;
            this.q.e = -1.4137167f;
            this.q.f = -0.31415927f;
            this.q.g = -0.07853982f;
        }
        this.n.f = 0.0f;
        this.o.f = 0.0f;
        boolean bl2 = $$9 = ((btn)$$0).fq() == btg.b;
        if (((btn)$$0).fr()) {
            boolean $$10;
            boolean bl3 = $$10 = ((btn)$$0).fs() == bqq.a;
            if ($$10 == $$9) {
                this.a($$0);
            } else {
                this.b($$0);
            }
        } else {
            boolean $$11;
            boolean bl4 = $$11 = $$9 ? this.r.a() : this.s.a();
            if ($$9 != $$11) {
                this.b($$0);
                this.a($$0);
            } else {
                this.a($$0);
                this.b($$0);
            }
        }
        this.a($$0, $$3);
        if (this.t) {
            this.m.e = 0.5f;
            this.n.e += 0.4f;
            this.o.e += 0.4f;
            this.p.d = 4.0f;
            this.q.d = 4.0f;
            this.p.c = 12.2f;
            this.q.c = 12.2f;
            this.k.c = 4.2f;
            this.m.c = 3.2f;
            this.o.c = 5.2f;
            this.n.c = 5.2f;
        } else {
            this.m.e = 0.0f;
            this.p.d = 0.0f;
            this.q.d = 0.0f;
            this.p.c = 12.0f;
            this.q.c = 12.0f;
            this.k.c = 0.0f;
            this.m.c = 0.0f;
            this.o.c = 2.0f;
            this.n.c = 2.0f;
        }
        if (this.s != fvx$a.h) {
            fuh.a(this.n, $$3, 1.0f);
        }
        if (this.r != fvx$a.h) {
            fuh.a(this.o, $$3, -1.0f);
        }
        if (this.u > 0.0f) {
            float $$15;
            float $$12 = $$1 % 26.0f;
            btg $$13 = this.c($$0);
            float $$14 = $$13 == btg.b && this.c > 0.0f ? 0.0f : this.u;
            float f2 = $$15 = $$13 == btg.a && this.c > 0.0f ? 0.0f : this.u;
            if (!((btn)$$0).fr()) {
                if ($$12 < 14.0f) {
                    this.o.e = this.a($$15, this.o.e, 0.0f);
                    this.n.e = ayo.i($$14, this.n.e, 0.0f);
                    this.o.f = this.a($$15, this.o.f, (float)Math.PI);
                    this.n.f = ayo.i($$14, this.n.f, (float)Math.PI);
                    this.o.g = this.a($$15, this.o.g, (float)Math.PI + 1.8707964f * this.a($$12) / this.a(14.0f));
                    this.n.g = ayo.i($$14, this.n.g, (float)Math.PI - 1.8707964f * this.a($$12) / this.a(14.0f));
                } else if ($$12 >= 14.0f && $$12 < 22.0f) {
                    float $$16 = ($$12 - 14.0f) / 8.0f;
                    this.o.e = this.a($$15, this.o.e, 1.5707964f * $$16);
                    this.n.e = ayo.i($$14, this.n.e, 1.5707964f * $$16);
                    this.o.f = this.a($$15, this.o.f, (float)Math.PI);
                    this.n.f = ayo.i($$14, this.n.f, (float)Math.PI);
                    this.o.g = this.a($$15, this.o.g, 5.012389f - 1.8707964f * $$16);
                    this.n.g = ayo.i($$14, this.n.g, 1.2707963f + 1.8707964f * $$16);
                } else if ($$12 >= 22.0f && $$12 < 26.0f) {
                    float $$17 = ($$12 - 22.0f) / 4.0f;
                    this.o.e = this.a($$15, this.o.e, 1.5707964f - 1.5707964f * $$17);
                    this.n.e = ayo.i($$14, this.n.e, 1.5707964f - 1.5707964f * $$17);
                    this.o.f = this.a($$15, this.o.f, (float)Math.PI);
                    this.n.f = ayo.i($$14, this.n.f, (float)Math.PI);
                    this.o.g = this.a($$15, this.o.g, (float)Math.PI);
                    this.n.g = ayo.i($$14, this.n.g, (float)Math.PI);
                }
            }
            float $$18 = 0.3f;
            float $$19 = 0.33333334f;
            this.q.e = ayo.i(this.u, this.q.e, 0.3f * ayo.b($$1 * 0.33333334f + (float)Math.PI));
            this.p.e = ayo.i(this.u, this.p.e, 0.3f * ayo.b($$1 * 0.33333334f));
        }
        this.l.a(this.k);
    }

    private void a(T $$0) {
        switch (this.s.ordinal()) {
            case 0: {
                this.n.f = 0.0f;
                break;
            }
            case 2: {
                this.a(this.n, true);
                break;
            }
            case 1: {
                this.n.e = this.n.e * 0.5f - 0.31415927f;
                this.n.f = 0.0f;
                break;
            }
            case 4: {
                this.n.e = this.n.e * 0.5f - (float)Math.PI;
                this.n.f = 0.0f;
                break;
            }
            case 3: {
                this.n.f = -0.1f + this.k.f;
                this.o.f = 0.1f + this.k.f + 0.4f;
                this.n.e = -1.5707964f + this.k.e;
                this.o.e = -1.5707964f + this.k.e;
                break;
            }
            case 5: {
                fuh.a(this.n, this.o, $$0, true);
                break;
            }
            case 6: {
                fuh.a(this.n, this.o, this.k, true);
                break;
            }
            case 9: {
                this.n.e = this.n.e * 0.5f - 0.62831855f;
                this.n.f = 0.0f;
                break;
            }
            case 7: {
                this.n.e = ayo.a(this.k.e - 1.9198622f - (((bsr)$$0).cb() ? 0.2617994f : 0.0f), -2.4f, 3.3f);
                this.n.f = this.k.f - 0.2617994f;
                break;
            }
            case 8: {
                this.n.e = ayo.a(this.k.e, -1.2f, 1.2f) - 1.4835298f;
                this.n.f = this.k.f - 0.5235988f;
            }
        }
    }

    private void b(T $$0) {
        switch (this.r.ordinal()) {
            case 0: {
                this.o.f = 0.0f;
                break;
            }
            case 2: {
                this.a(this.o, false);
                break;
            }
            case 1: {
                this.o.e = this.o.e * 0.5f - 0.31415927f;
                this.o.f = 0.0f;
                break;
            }
            case 4: {
                this.o.e = this.o.e * 0.5f - (float)Math.PI;
                this.o.f = 0.0f;
                break;
            }
            case 3: {
                this.n.f = -0.1f + this.k.f - 0.4f;
                this.o.f = 0.1f + this.k.f;
                this.n.e = -1.5707964f + this.k.e;
                this.o.e = -1.5707964f + this.k.e;
                break;
            }
            case 5: {
                fuh.a(this.n, this.o, $$0, false);
                break;
            }
            case 6: {
                fuh.a(this.n, this.o, this.k, false);
                break;
            }
            case 9: {
                this.o.e = this.o.e * 0.5f - 0.62831855f;
                this.o.f = 0.0f;
                break;
            }
            case 7: {
                this.o.e = ayo.a(this.k.e - 1.9198622f - (((bsr)$$0).cb() ? 0.2617994f : 0.0f), -2.4f, 3.3f);
                this.o.f = this.k.f + 0.2617994f;
                break;
            }
            case 8: {
                this.o.e = ayo.a(this.k.e, -1.2f, 1.2f) - 1.4835298f;
                this.o.f = this.k.f + 0.5235988f;
            }
        }
    }

    private void a(fyk $$0, boolean $$1) {
        $$0.e = $$0.e * 0.5f - 0.9424779f + ayo.a(this.k.e, -1.3962634f, 0.43633232f);
        $$0.f = ($$1 ? -30.0f : 30.0f) * ((float)Math.PI / 180) + ayo.a(this.k.f, -0.5235988f, 0.5235988f);
    }

    protected void a(T $$0, float $$1) {
        if (this.c <= 0.0f) {
            return;
        }
        btg $$2 = this.c($$0);
        fyk $$3 = this.a($$2);
        float $$4 = this.c;
        this.m.f = ayo.a(ayo.c($$4) * ((float)Math.PI * 2)) * 0.2f;
        if ($$2 == btg.a) {
            this.m.f *= -1.0f;
        }
        this.n.d = ayo.a(this.m.f) * 5.0f;
        this.n.b = -ayo.b(this.m.f) * 5.0f;
        this.o.d = -ayo.a(this.m.f) * 5.0f;
        this.o.b = ayo.b(this.m.f) * 5.0f;
        this.n.f += this.m.f;
        this.o.f += this.m.f;
        this.o.e += this.m.f;
        $$4 = 1.0f - this.c;
        $$4 *= $$4;
        $$4 *= $$4;
        $$4 = 1.0f - $$4;
        float $$5 = ayo.a($$4 * (float)Math.PI);
        float $$6 = ayo.a(this.c * (float)Math.PI) * -(this.k.e - 0.7f) * 0.75f;
        $$3.e -= $$5 * 1.2f + $$6;
        $$3.f += this.m.f * 2.0f;
        $$3.g += ayo.a(this.c * (float)Math.PI) * -0.4f;
    }

    protected float a(float $$0, float $$1, float $$2) {
        float $$3 = ($$2 - $$1) % ((float)Math.PI * 2);
        if ($$3 < (float)(-Math.PI)) {
            $$3 += (float)Math.PI * 2;
        }
        if ($$3 >= (float)Math.PI) {
            $$3 -= (float)Math.PI * 2;
        }
        return $$1 + $$0 * $$3;
    }

    private float a(float $$0) {
        return -65.0f * $$0 + $$0 * $$0;
    }

    @Override
    public void a(fvx<T> $$0) {
        super.a($$0);
        $$0.r = this.r;
        $$0.s = this.s;
        $$0.t = this.t;
        $$0.k.a(this.k);
        $$0.l.a(this.l);
        $$0.m.a(this.m);
        $$0.n.a(this.n);
        $$0.o.a(this.o);
        $$0.p.a(this.p);
        $$0.q.a(this.q);
    }

    public void c_(boolean $$0) {
        this.k.k = $$0;
        this.l.k = $$0;
        this.m.k = $$0;
        this.n.k = $$0;
        this.o.k = $$0;
        this.p.k = $$0;
        this.q.k = $$0;
    }

    @Override
    public void a(btg $$0, fbi $$1) {
        this.a($$0).a($$1);
    }

    protected fyk a(btg $$0) {
        if ($$0 == btg.a) {
            return this.o;
        }
        return this.n;
    }

    @Override
    public fyk d() {
        return this.k;
    }

    private btg c(T $$0) {
        btg $$1 = ((btn)$$0).fq();
        return ((btn)$$0).aK == bqq.a ? $$1 : $$1.e();
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(false);
        public static final /* enum */ a b = new a(false);
        public static final /* enum */ a c = new a(false);
        public static final /* enum */ a d = new a(true);
        public static final /* enum */ a e = new a(false);
        public static final /* enum */ a f = new a(true);
        public static final /* enum */ a g = new a(true);
        public static final /* enum */ a h = new a(false);
        public static final /* enum */ a i = new a(false);
        public static final /* enum */ a j = new a(false);
        private final boolean k;
        private static final /* synthetic */ a[] l;

        public static a[] values() {
            return (a[])l.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(boolean $$0) {
            this.k = $$0;
        }

        public boolean a() {
            return this.k;
        }

        private static /* synthetic */ a[] b() {
            return new a[]{a, b, c, d, e, f, g, h, i, j};
        }

        static {
            l = fvx$a.b();
        }
    }
}

