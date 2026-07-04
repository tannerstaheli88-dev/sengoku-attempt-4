/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import javax.annotation.Nullable;

public class fol {
    private static final akr a = akr.b("advancements/title_box");
    private static final int b = 26;
    private static final int c = 0;
    private static final int d = 200;
    private static final int e = 26;
    private static final int f = 8;
    private static final int g = 5;
    private static final int h = 26;
    private static final int i = 3;
    private static final int j = 5;
    private static final int k = 32;
    private static final int l = 9;
    private static final int m = 163;
    private static final int[] n = new int[]{0, 10, -10, 25, -25};
    private final foj o;
    private final ah p;
    private final as q;
    private final aya r;
    private final int s;
    private final List<aya> t;
    private final fgo u;
    @Nullable
    private fol v;
    private final List<fol> w = Lists.newArrayList();
    @Nullable
    private ai x;
    private final int y;
    private final int z;

    public fol(foj $$0, fgo $$1, ah $$2, as $$3) {
        this.o = $$0;
        this.p = $$2;
        this.q = $$3;
        this.u = $$1;
        this.r = tw.a().a($$1.h.a($$3.a(), 163));
        this.y = ayo.d($$3.f() * 28.0f);
        this.z = ayo.d($$3.g() * 27.0f);
        int $$4 = this.e();
        int $$5 = 29 + $$1.h.a(this.r) + $$4;
        this.t = tw.a().a(this.a(xc.a($$3.b().f(), xw.a.a($$3.e().a())), $$5));
        for (aya $$6 : this.t) {
            $$5 = Math.max($$5, $$1.h.a($$6));
        }
        this.s = $$5 + 3 + 5;
    }

    private int e() {
        int $$0 = this.p.a().f().a();
        if ($$0 <= 1) {
            return 0;
        }
        int $$1 = 8;
        xn $$2 = wz.a("advancements.progress", $$0, $$0);
        return this.u.h.a($$2) + 8;
    }

    private static float a(fgz $$0, List<xe> $$1) {
        return (float)$$1.stream().mapToDouble($$0::a).max().orElse(0.0);
    }

    private List<xe> a(wz $$0, int $$1) {
        fgz $$2 = this.u.h.b();
        List<xe> $$3 = null;
        float $$4 = Float.MAX_VALUE;
        for (int $$5 : n) {
            List<xe> $$6 = $$2.b($$0, $$1 - $$5, xw.a);
            float $$7 = Math.abs(fol.a($$2, $$6) - (float)$$1);
            if ($$7 <= 10.0f) {
                return $$6;
            }
            if (!($$7 < $$4)) continue;
            $$4 = $$7;
            $$3 = $$6;
        }
        return $$3;
    }

    @Nullable
    private fol a(ah $$0) {
        while (($$0 = $$0.c()) != null && $$0.a().c().isEmpty()) {
        }
        if ($$0 == null || $$0.a().c().isEmpty()) {
            return null;
        }
        return this.o.a($$0.b());
    }

    public void a(fhz $$0, int $$1, int $$2, boolean $$3) {
        if (this.v != null) {
            int $$9;
            int $$4 = $$1 + this.v.y + 13;
            int $$5 = $$1 + this.v.y + 26 + 4;
            int $$6 = $$2 + this.v.z + 13;
            int $$7 = $$1 + this.y + 13;
            int $$8 = $$2 + this.z + 13;
            int n2 = $$9 = $$3 ? -16777216 : -1;
            if ($$3) {
                $$0.a($$5, $$4, $$6 - 1, $$9);
                $$0.a($$5 + 1, $$4, $$6, $$9);
                $$0.a($$5, $$4, $$6 + 1, $$9);
                $$0.a($$7, $$5 - 1, $$8 - 1, $$9);
                $$0.a($$7, $$5 - 1, $$8, $$9);
                $$0.a($$7, $$5 - 1, $$8 + 1, $$9);
                $$0.b($$5 - 1, $$8, $$6, $$9);
                $$0.b($$5 + 1, $$8, $$6, $$9);
            } else {
                $$0.a($$5, $$4, $$6, $$9);
                $$0.a($$7, $$5, $$8, $$9);
                $$0.b($$5, $$8, $$6, $$9);
            }
        }
        for (fol $$10 : this.w) {
            $$10.a($$0, $$1, $$2, $$3);
        }
    }

    public void a(fhz $$0, int $$1, int $$2) {
        if (!this.q.j() || this.x != null && this.x.a()) {
            fom $$5;
            float $$3;
            float f2 = $$3 = this.x == null ? 0.0f : this.x.c();
            if ($$3 >= 1.0f) {
                fom $$4 = fom.a;
            } else {
                $$5 = fom.b;
            }
            $$0.a($$5.a(this.q.e()), $$1 + this.y + 3, $$2 + this.z, 26, 26);
            $$0.b(this.q.c(), $$1 + this.y + 8, $$2 + this.z + 5);
        }
        for (fol $$6 : this.w) {
            $$6.a($$0, $$1, $$2);
        }
    }

    public int a() {
        return this.s;
    }

    public void a(ai $$0) {
        this.x = $$0;
    }

    public void a(fol $$0) {
        this.w.add($$0);
    }

    public void a(fhz $$0, int $$1, int $$2, float $$3, int $$4, int $$5) {
        int $$27;
        fom $$23;
        fom $$22;
        fom $$21;
        boolean $$6 = $$4 + $$1 + this.y + this.s + 26 >= this.o.f().m;
        wz $$7 = this.x == null ? null : this.x.d();
        int $$8 = $$7 == null ? 0 : this.u.h.a($$7);
        boolean $$9 = 113 - $$2 - this.z - 26 <= 6 + this.t.size() * this.u.h.b;
        float $$10 = this.x == null ? 0.0f : this.x.c();
        int $$11 = ayo.d($$10 * (float)this.s);
        if ($$10 >= 1.0f) {
            $$11 = this.s / 2;
            fom $$12 = fom.a;
            fom $$13 = fom.a;
            fom $$14 = fom.a;
        } else if ($$11 < 2) {
            $$11 = this.s / 2;
            fom $$15 = fom.b;
            fom $$16 = fom.b;
            fom $$17 = fom.b;
        } else if ($$11 > this.s - 2) {
            $$11 = this.s / 2;
            fom $$18 = fom.a;
            fom $$19 = fom.a;
            fom $$20 = fom.b;
        } else {
            $$21 = fom.a;
            $$22 = fom.b;
            $$23 = fom.b;
        }
        int $$24 = this.s - $$11;
        RenderSystem.enableBlend();
        int $$25 = $$2 + this.z;
        if ($$6) {
            int $$26 = $$1 + this.y - this.s + 26 + 6;
        } else {
            $$27 = $$1 + this.y;
        }
        int $$28 = 32 + this.t.size() * this.u.h.b;
        if (!this.t.isEmpty()) {
            if ($$9) {
                $$0.a(a, $$27, $$25 + 26 - $$28, this.s, $$28);
            } else {
                $$0.a(a, $$27, $$25, this.s, $$28);
            }
        }
        $$0.a($$21.a(), 200, 26, 0, 0, $$27, $$25, $$11, 26);
        $$0.a($$22.a(), 200, 26, 200 - $$24, 0, $$27 + $$11, $$25, $$24, 26);
        $$0.a($$23.a(this.q.e()), $$1 + this.y + 3, $$2 + this.z, 26, 26);
        if ($$6) {
            $$0.b(this.u.h, this.r, $$27 + 5, $$2 + this.z + 9, -1);
            if ($$7 != null) {
                $$0.b(this.u.h, $$7, $$1 + this.y - $$8, $$2 + this.z + 9, -1);
            }
        } else {
            $$0.b(this.u.h, this.r, $$1 + this.y + 32, $$2 + this.z + 9, -1);
            if ($$7 != null) {
                $$0.b(this.u.h, $$7, $$1 + this.y + this.s - $$8 - 5, $$2 + this.z + 9, -1);
            }
        }
        if ($$9) {
            for (int $$29 = 0; $$29 < this.t.size(); ++$$29) {
                $$0.a(this.u.h, this.t.get($$29), $$27 + 5, $$25 + 26 - $$28 + 7 + $$29 * this.u.h.b, -5592406, false);
            }
        } else {
            for (int $$30 = 0; $$30 < this.t.size(); ++$$30) {
                $$0.a(this.u.h, this.t.get($$30), $$27 + 5, $$2 + this.z + 9 + 17 + $$30 * this.u.h.b, -5592406, false);
            }
        }
        $$0.b(this.q.c(), $$1 + this.y + 8, $$2 + this.z + 5);
    }

    public boolean a(int $$0, int $$1, int $$2, int $$3) {
        if (this.q.j() && (this.x == null || !this.x.a())) {
            return false;
        }
        int $$4 = $$0 + this.y;
        int $$5 = $$4 + 26;
        int $$6 = $$1 + this.z;
        int $$7 = $$6 + 26;
        return $$2 >= $$4 && $$2 <= $$5 && $$3 >= $$6 && $$3 <= $$7;
    }

    public void b() {
        if (this.v == null && this.p.c() != null) {
            this.v = this.a(this.p);
            if (this.v != null) {
                this.v.a(this);
            }
        }
    }

    public int c() {
        return this.z;
    }

    public int d() {
        return this.y;
    }
}

