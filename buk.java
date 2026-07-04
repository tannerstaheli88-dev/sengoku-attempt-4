/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Maps;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import javax.annotation.Nullable;

public class buk {
    private static final Map<bsx<?>, a> a = Maps.newHashMap();

    private static <T extends btp> void a(bsx<T> $$0, bui $$1, dyy.a $$2, b<T> $$3) {
        a $$4 = a.put($$0, new a($$2, $$1, $$3));
        if ($$4 != null) {
            throw new IllegalStateException("Duplicate registration for type " + String.valueOf(lt.f.b($$0)));
        }
    }

    public static bui a(bsx<?> $$0) {
        a $$1 = a.get($$0);
        return $$1 == null ? buj.a : $$1.b;
    }

    public static boolean a(bsx<?> $$0, dcz $$1, jd $$2) {
        return buk.a($$0).isSpawnPositionOk($$1, $$2, $$0);
    }

    public static dyy.a b(@Nullable bsx<?> $$0) {
        a $$1 = a.get($$0);
        return $$1 == null ? dyy.a.f : $$1.a;
    }

    public static <T extends bsr> boolean a(bsx<T> $$0, ddl $$1, btr $$2, jd $$3, ayw $$4) {
        a $$5 = a.get($$0);
        return $$5 == null || $$5.c.test($$0, $$1, $$2, $$3, $$4);
    }

    static {
        buk.a(bsx.f, buj.b, dyy.a.f, cgq::a);
        buk.a(bsx.u, buj.b, dyy.a.f, cgg::c);
        buk.a(bsx.y, buj.b, dyy.a.f, cgg::c);
        buk.a(bsx.B, buj.b, dyy.a.f, cjr::a);
        buk.a(bsx.Y, buj.b, dyy.a.f, cjz::b);
        buk.a(bsx.aF, buj.b, dyy.a.f, cgg::c);
        buk.a(bsx.aI, buj.b, dyy.a.f, cgg::c);
        buk.a(bsx.aX, buj.b, dyy.a.f, cgg::c);
        buk.a(bsx.bg, buj.b, dyy.a.f, cge::b);
        buk.a(bsx.c, buj.d, dyy.a.f, cgn::c);
        buk.a(bsx.g, buj.d, dyy.a.f, cez::b);
        buk.a(bsx.i, buj.d, dyy.a.f, ckd::c);
        buk.a(bsx.l, buj.d, dyy.a.f, ckd::b);
        buk.a(bsx.q, buj.d, dyy.a.f, ckd::b);
        buk.a(bsx.t, buj.d, dyy.a.f, cfe::b);
        buk.a(bsx.w, buj.d, dyy.a.f, cfe::b);
        buk.a(bsx.x, buj.d, dyy.a.f, ckd::b);
        buk.a(bsx.z, buj.d, dyy.a.f, cfe::b);
        buk.a(bsx.H, buj.d, dyy.a.f, ckd::b);
        buk.a(bsx.I, buj.d, dyy.a.f, cju::b);
        buk.a(bsx.F, buj.d, dyy.a.f, btp::a);
        buk.a(bsx.R, buj.d, dyy.a.f, cgy::c);
        buk.a(bsx.T, buj.d, dyy.a.f, cjx::b);
        buk.a(bsx.U, buj.d, dyy.a.f, ckd::b);
        buk.a(bsx.W, buj.b, dyy.a.f, bte::a);
        buk.a(bsx.X, buj.d, dyy.a.f, che::c);
        buk.a(bsx.ab, buj.d, dyy.a.f, cfe::b);
        buk.a(bsx.ac, buj.d, dyy.a.f, cka::a);
        buk.a(bsx.af, buj.d, dyy.a.f, btp::a);
        buk.a(bsx.an, buj.d, dyy.a.f, cfe::b);
        buk.a(bsx.ap, buj.d, dyy.a.f, ckc::b);
        buk.a(bsx.as, buj.d, dyy.a.f, cfr::c);
        buk.a(bsx.at, buj.d, dyy.a.f, cfe::b);
        buk.a(bsx.au, buj.d, dyy.a.e, cfs::c);
        buk.a(bsx.ax, buj.d, dyy.a.e, cfu::c);
        buk.a(bsx.az, buj.d, dyy.a.f, cfe::b);
        buk.a(bsx.Z, buj.d, dyy.a.f, clh::c);
        buk.a(bsx.aA, buj.d, dyy.a.f, cln::b);
        buk.a(bsx.aC, buj.d, dyy.a.f, cke::b);
        buk.a(bsx.aD, buj.d, dyy.a.f, cfw::c);
        buk.a(bsx.aG, buj.d, dyy.a.f, cfy::c);
        buk.a(bsx.aJ, buj.d, dyy.a.f, cfe::b);
        buk.a(bsx.aM, buj.d, dyy.a.f, ckk::b);
        buk.a(bsx.aN, buj.d, dyy.a.f, ckd::b);
        buk.a(bsx.aO, buj.d, dyy.a.f, cho::c);
        buk.a(bsx.aP, buj.d, dyy.a.f, ckm::c);
        buk.a(bsx.aS, buj.d, dyy.a.f, btp::a);
        buk.a(bsx.aW, buj.d, dyy.a.f, ckd::b);
        buk.a(bsx.aY, buj.d, dyy.a.f, ckp::a);
        buk.a(bsx.aZ, buj.c, dyy.a.f, ckq::c);
        buk.a(bsx.bh, buj.d, dyy.a.f, cgf::c);
        buk.a(bsx.bj, buj.d, dyy.a.f, btp::a);
        buk.a(bsx.bo, buj.d, dyy.a.f, ckd::b);
        buk.a(bsx.bp, buj.d, dyy.a.f, ckd::b);
        buk.a(bsx.bq, buj.d, dyy.a.f, ckd::b);
        buk.a(bsx.bs, buj.d, dyy.a.f, cgh::c);
        buk.a(bsx.bu, buj.d, dyy.a.f, ckd::b);
        buk.a(bsx.bv, buj.d, dyy.a.f, chs::c);
        buk.a(bsx.bx, buj.d, dyy.a.f, cky::b);
        buk.a(bsx.bw, buj.d, dyy.a.f, ckd::b);
        buk.a(bsx.p, buj.d, dyy.a.f, cfe::b);
        buk.a(bsx.D, buj.b, dyy.a.f, cjz::b);
        buk.a(bsx.J, buj.a, dyy.a.f, ckd::b);
        buk.a(bsx.Q, buj.a, dyy.a.f, cfo::c);
        buk.a(bsx.ad, buj.a, dyy.a.f, ckd::b);
        buk.a(bsx.aw, buj.a, dyy.a.f, cfe::b);
        buk.a(bsx.ay, buj.a, dyy.a.f, btp::a);
        buk.a(bsx.aH, buj.d, dyy.a.f, ckd::b);
        buk.a(bsx.aK, buj.a, dyy.a.f, btp::a);
        buk.a(bsx.be, buj.a, dyy.a.f, cfe::b);
        buk.a(bsx.bi, buj.a, dyy.a.f, ckd::b);
        buk.a(bsx.bk, buj.a, dyy.a.f, ckd::b);
        buk.a(bsx.bl, buj.d, dyy.a.f, btp::a);
        buk.a(bsx.bm, buj.a, dyy.a.f, btp::a);
    }

    static final class a
    extends Record {
        final dyy.a a;
        final bui b;
        final b<?> c;

        a(dyy.a $$0, bui $$1, b<?> $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "heightMap;placement;predicate", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "heightMap;placement;predicate", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "heightMap;placement;predicate", "a", "b", "c"}, this, $$0);
        }

        public dyy.a a() {
            return this.a;
        }

        public bui b() {
            return this.b;
        }

        public b<?> c() {
            return this.c;
        }
    }

    @FunctionalInterface
    public static interface b<T extends bsr> {
        public boolean test(bsx<T> var1, ddl var2, btr var3, jd var4, ayw var5);
    }
}

