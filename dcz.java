/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.stream.Stream;
import javax.annotation.Nullable;

public interface dcz
extends dbz,
dcg,
ddm,
ddy.a {
    @Nullable
    public duy a(int var1, int var2, dvz var3, boolean var4);

    @Deprecated
    public boolean b(int var1, int var2);

    public int a(dyy.a var1, int var2, int var3);

    public int B_();

    public ddy F_();

    default public jm<ddw> t(jd $$0) {
        return this.F_().a($$0);
    }

    default public Stream<dtc> c(ewx $$0) {
        int $$6;
        int $$1 = ayo.a($$0.a);
        int $$2 = ayo.a($$0.d);
        int $$3 = ayo.a($$0.b);
        int $$4 = ayo.a($$0.e);
        int $$5 = ayo.a($$0.c);
        if (this.a($$1, $$3, $$5, $$2, $$4, $$6 = ayo.a($$0.f))) {
            return this.a($$0);
        }
        return Stream.empty();
    }

    @Override
    default public int a(jd $$0, dch $$1) {
        return $$1.getColor(this.t($$0).a(), $$0.u(), $$0.w());
    }

    @Override
    default public jm<ddw> getNoiseBiome(int $$0, int $$1, int $$2) {
        duy $$3 = this.a(jx.e($$0), jx.e($$2), dvz.f, false);
        if ($$3 != null) {
            return $$3.getNoiseBiome($$0, $$1, $$2);
        }
        return this.a($$0, $$1, $$2);
    }

    public jm<ddw> a(int var1, int var2, int var3);

    public boolean x_();

    @Deprecated
    public int z_();

    public dwy D_();

    @Override
    default public int I_() {
        return this.D_().n();
    }

    @Override
    default public int J_() {
        return this.D_().o();
    }

    default public jd a(dyy.a $$0, jd $$1) {
        return new jd($$1.u(), this.a($$0, $$1.u(), $$1.w()), $$1.w());
    }

    default public boolean u(jd $$0) {
        return this.a_($$0).i();
    }

    default public boolean v(jd $$0) {
        if ($$0.v() >= this.z_()) {
            return this.h($$0);
        }
        jd $$1 = new jd($$0.u(), this.z_(), $$0.w());
        if (!this.h($$1)) {
            return false;
        }
        $$1 = $$1.e();
        while ($$1.v() > $$0.v()) {
            dtc $$2 = this.a_($$1);
            if ($$2.b(this, $$1) > 0 && !$$2.k()) {
                return false;
            }
            $$1 = $$1.e();
        }
        return true;
    }

    default public float w(jd $$0) {
        return this.x($$0) - 0.5f;
    }

    @Deprecated
    default public float x(jd $$0) {
        float $$1 = (float)this.A($$0) / 15.0f;
        float $$2 = $$1 / (4.0f - 3.0f * $$1);
        return ayo.i(this.D_().s(), $$2, 1.0f);
    }

    default public duy y(jd $$0) {
        return this.a(kf.a($$0.u()), kf.a($$0.w()));
    }

    default public duy a(int $$0, int $$1) {
        return this.a($$0, $$1, dvz.n, true);
    }

    default public duy a(int $$0, int $$1, dvz $$2) {
        return this.a($$0, $$1, $$2, true);
    }

    @Override
    @Nullable
    default public dcc c(int $$0, int $$1) {
        return this.a($$0, $$1, dvz.c, false);
    }

    default public boolean z(jd $$0) {
        return this.b_($$0).a(awk.a);
    }

    default public boolean d(ewx $$0) {
        int $$1 = ayo.a($$0.a);
        int $$2 = ayo.c($$0.d);
        int $$3 = ayo.a($$0.b);
        int $$4 = ayo.c($$0.e);
        int $$5 = ayo.a($$0.c);
        int $$6 = ayo.c($$0.f);
        jd.a $$7 = new jd.a();
        for (int $$8 = $$1; $$8 < $$2; ++$$8) {
            for (int $$9 = $$3; $$9 < $$4; ++$$9) {
                for (int $$10 = $$5; $$10 < $$6; ++$$10) {
                    dtc $$11 = this.a_($$7.d($$8, $$9, $$10));
                    if ($$11.u().c()) continue;
                    return true;
                }
            }
        }
        return false;
    }

    default public int A(jd $$0) {
        return this.c($$0, this.B_());
    }

    default public int c(jd $$0, int $$1) {
        if ($$0.u() < -30000000 || $$0.w() < -30000000 || $$0.u() >= 30000000 || $$0.w() >= 30000000) {
            return 15;
        }
        return this.b($$0, $$1);
    }

    @Deprecated
    default public boolean f(int $$0, int $$1) {
        return this.b(kf.a($$0), kf.a($$1));
    }

    @Deprecated
    default public boolean B(jd $$0) {
        return this.f($$0.u(), $$0.w());
    }

    @Deprecated
    default public boolean a(jd $$0, jd $$1) {
        return this.a($$0.u(), $$0.v(), $$0.w(), $$1.u(), $$1.v(), $$1.w());
    }

    @Deprecated
    default public boolean a(int $$0, int $$1, int $$2, int $$3, int $$4, int $$5) {
        if ($$4 < this.I_() || $$1 >= this.am()) {
            return false;
        }
        return this.b($$0, $$2, $$3, $$5);
    }

    @Deprecated
    default public boolean b(int $$0, int $$1, int $$2, int $$3) {
        int $$4 = kf.a($$0);
        int $$5 = kf.a($$2);
        int $$6 = kf.a($$1);
        int $$7 = kf.a($$3);
        for (int $$8 = $$4; $$8 <= $$5; ++$$8) {
            for (int $$9 = $$6; $$9 <= $$7; ++$$9) {
                if (this.b($$8, $$9)) continue;
                return false;
            }
        }
        return true;
    }

    public ka H_();

    public cpl J();

    default public <T> jo<T> a(akq<? extends jz<? extends T>> $$0) {
        jz $$1 = this.H_().d($$0);
        return $$1.q().a(this.J());
    }
}

