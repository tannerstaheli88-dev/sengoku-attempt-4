/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableMap;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Map;
import org.slf4j.Logger;

public class gkk {
    private static final Logger a = LogUtils.getLogger();
    private static final Map<bsx<?>, gkj<?>> b = new Object2ObjectOpenHashMap();
    private static final Map<grl.a, gkj<gdy>> c = Map.of(grl.a.b, $$0 -> new gpo($$0, false), grl.a.a, $$0 -> new gpo($$0, true));

    private static <T extends bsr> void a(bsx<? extends T> $$0, gkj<T> $$1) {
        b.put($$0, $$1);
    }

    public static Map<bsx<?>, gki<?>> a(gkj.a $$0) {
        ImmutableMap.Builder $$1 = ImmutableMap.builder();
        b.forEach(($$2, $$3) -> {
            try {
                $$1.put($$2, $$3.create($$0));
            }
            catch (Exception $$4) {
                throw new IllegalArgumentException("Failed to create model for " + String.valueOf(lt.f.b((bsx<?>)$$2)), $$4);
            }
        });
        return $$1.build();
    }

    public static Map<grl.a, gki<? extends cmx>> b(gkj.a $$0) {
        ImmutableMap.Builder $$1 = ImmutableMap.builder();
        c.forEach(($$2, $$3) -> {
            try {
                $$1.put((Object)$$2, $$3.create($$0));
            }
            catch (Exception $$4) {
                throw new IllegalArgumentException("Failed to create player model for " + String.valueOf($$2), $$4);
            }
        });
        return $$1.build();
    }

    public static boolean a() {
        boolean $$0 = true;
        for (bsx bsx2 : lt.f) {
            if (bsx2 == bsx.by || b.containsKey(bsx2)) continue;
            a.warn("No renderer registered for {}", (Object)lt.f.b(bsx2));
            $$0 = false;
        }
        return !$$0;
    }

    static {
        gkk.a(bsx.a, gjf::new);
        gkk.a(bsx.b, glr::new);
        gkk.a(bsx.c, gjg::new);
        gkk.a(bsx.d, gjh::new);
        gkk.a(bsx.e, gmx::new);
        gkk.a(bsx.f, gjj::new);
        gkk.a(bsx.g, gjk::new);
        gkk.a(bsx.h, gjl::new);
        gkk.a(bsx.i, gjm::new);
        gkk.a(bsx.j, gjy.a::new);
        gkk.a(bsx.k, $$0 -> new gjn($$0, false));
        gkk.a(bsx.l, gjo::new);
        gkk.a(bsx.m, gjp::new);
        gkk.a(bsx.n, gni::new);
        gkk.a(bsx.p, gjr::new);
        gkk.a(bsx.o, $$0 -> new gjq($$0, fyj.w));
        gkk.a(bsx.q, gjs::new);
        gkk.a(bsx.r, $$0 -> new gjn($$0, true));
        gkk.a(bsx.s, $$0 -> new glo($$0, fyj.z));
        gkk.a(bsx.t, gju::new);
        gkk.a(bsx.u, gjv::new);
        gkk.a(bsx.v, $$0 -> new glo($$0, fyj.C));
        gkk.a(bsx.w, gjw::new);
        gkk.a(bsx.x, gjx::new);
        gkk.a(bsx.y, gjz::new);
        gkk.a(bsx.z, $$0 -> new gjt($$0, 0.87f, fyj.O));
        gkk.a(bsx.A, gka::new);
        gkk.a(bsx.B, gkb::new);
        gkk.a(bsx.C, gmv::new);
        gkk.a(bsx.D, gkc::new);
        gkk.a(bsx.H, gkf::new);
        gkk.a(bsx.I, gkg::new);
        gkk.a(bsx.F, gke::new);
        gkk.a(bsx.G, gmv::new);
        gkk.a(bsx.E, gkd::new);
        gkk.a(bsx.J, gkm::new);
        gkk.a(bsx.K, gkl::new);
        gkk.a(bsx.L, gmv::new);
        gkk.a(bsx.M, gkn::new);
        gkk.a(bsx.N, $$0 -> new gmv($$0, 1.0f, true));
        gkk.a(bsx.O, gko::new);
        gkk.a(bsx.ak, $$0 -> new gmv($$0, 3.0f, true));
        gkk.a(bsx.P, gkp::new);
        gkk.a(bsx.bz, gkq::new);
        gkk.a(bsx.Q, gkr::new);
        gkk.a(bsx.R, gks::new);
        gkk.a(bsx.S, $$0 -> new glo($$0, fyj.ag));
        gkk.a(bsx.T, gkt::new);
        gkk.a(bsx.U, $$0 -> new gku($$0, 6.0f));
        gkk.a(bsx.V, glg::new);
        gkk.a(bsx.W, $$0 -> new gkv($$0, new fxm<bte>($$0.a(fyj.al))));
        gkk.a(bsx.X, gkw::new);
        gkk.a(bsx.Y, gkx::new);
        gkk.a(bsx.Z, gky::new);
        gkk.a(bsx.aa, $$0 -> new glo($$0, fyj.ap));
        gkk.a(bsx.ab, gkz::new);
        gkk.a(bsx.ac, glb::new);
        gkk.a(bsx.ad, gld::new);
        gkk.a(bsx.ae, glr::new);
        gkk.a(bsx.af, gle::new);
        gkk.a(bsx.ag, glf::new);
        gkk.a(bsx.ah, gjy.b::new);
        gkk.a(bsx.ai, glg::new);
        gkk.a(bsx.aj, glt::new);
        gkk.a(bsx.al, gli::new);
        gkk.a(bsx.am, glj::new);
        gkk.a(bsx.an, $$0 -> new gll($$0, fyj.ay));
        gkk.a(bsx.ao, glm::new);
        gkk.a(bsx.ap, gln::new);
        gkk.a(bsx.aq, glr::new);
        gkk.a(bsx.ar, $$0 -> new glo($$0, fyj.aC));
        gkk.a(bsx.as, glq::new);
        gkk.a(bsx.at, $$0 -> new gjt($$0, 0.92f, fyj.aE));
        gkk.a(bsx.au, gls::new);
        gkk.a(bsx.av, glu::new);
        gkk.a(bsx.aw, glv::new);
        gkk.a(bsx.ax, glw::new);
        gkk.a(bsx.ay, glx::new);
        gkk.a(bsx.az, gly::new);
        gkk.a(bsx.aA, $$0 -> new glz($$0, fyj.aK, fyj.aP, fyj.aQ, false));
        gkk.a(bsx.aB, $$0 -> new glz($$0, fyj.aL, fyj.aM, fyj.aN, false));
        gkk.a(bsx.aC, gma::new);
        gkk.a(bsx.aD, gmb::new);
        gkk.a(bsx.aE, gmv::new);
        gkk.a(bsx.aF, gmc::new);
        gkk.a(bsx.aG, gmd::new);
        gkk.a(bsx.aH, gme::new);
        gkk.a(bsx.aI, gmg::new);
        gkk.a(bsx.aJ, gmh::new);
        gkk.a(bsx.aK, gmj::new);
        gkk.a(bsx.aL, gmi::new);
        gkk.a(bsx.aM, gmk::new);
        gkk.a(bsx.aN, gml::new);
        gkk.a(bsx.aO, $$0 -> new gnc($$0, fyj.bp));
        gkk.a(bsx.aP, gmm::new);
        gkk.a(bsx.aQ, $$0 -> new gmv($$0, 0.75f, true));
        gkk.a(bsx.aR, gmn::new);
        gkk.a(bsx.aT, gmv::new);
        gkk.a(bsx.aS, gmo::new);
        gkk.a(bsx.aU, $$0 -> new glo($$0, fyj.bx));
        gkk.a(bsx.aV, gmp::new);
        gkk.a(bsx.aW, gmq::new);
        gkk.a(bsx.aX, $$0 -> new gmr($$0, new fxm($$0.a(fyj.bz))));
        gkk.a(bsx.aY, gms::new);
        gkk.a(bsx.aZ, gmt::new);
        gkk.a(bsx.ba, gmu::new);
        gkk.a(bsx.bb, gjy.c::new);
        gkk.a(bsx.bc, gmz::new);
        gkk.a(bsx.bd, gmy::new);
        gkk.a(bsx.be, $$0 -> new gll($$0, fyj.bI));
        gkk.a(bsx.bf, gmw::new);
        gkk.a(bsx.bg, gna::new);
        gkk.a(bsx.bh, gnb::new);
        gkk.a(bsx.bi, gnd::new);
        gkk.a(bsx.bj, gne::new);
        gkk.a(bsx.bk, gnf::new);
        gkk.a(bsx.bm, gnh::new);
        gkk.a(bsx.bl, gng::new);
        gkk.a(bsx.bn, gni::new);
        gkk.a(bsx.bo, gnj::new);
        gkk.a(bsx.bp, gnk::new);
        gkk.a(bsx.bq, gnl::new);
        gkk.a(bsx.br, gnm::new);
        gkk.a(bsx.bs, gnn::new);
        gkk.a(bsx.bt, gno::new);
        gkk.a(bsx.bu, gnp::new);
        gkk.a(bsx.bv, $$0 -> new gnc($$0, fyj.ci));
        gkk.a(bsx.bw, gnq::new);
        gkk.a(bsx.bx, $$0 -> new glz($$0, fyj.co, fyj.cp, fyj.cq, true));
    }
}

