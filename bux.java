/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableMap;
import com.mojang.logging.LogUtils;
import java.util.Map;
import org.slf4j.Logger;

public class bux {
    private static final Logger a = LogUtils.getLogger();
    private static final Map<bsx<? extends btn>, buv> b = ImmutableMap.builder().put(bsx.a, (Object)cgk.s().a()).put(bsx.c, (Object)cgn.s().a()).put(bsx.d, (Object)ciw.s().a()).put(bsx.f, (Object)cgq.gm().a()).put(bsx.g, (Object)cez.s().a()).put(bsx.h, (Object)cff.gw().a()).put(bsx.i, (Object)cjm.s().a()).put(bsx.l, (Object)cjn.gn().a()).put(bsx.p, (Object)cfh.gz().a()).put(bsx.o, (Object)cgv.s().a()).put(bsx.q, (Object)cjo.s().a()).put(bsx.t, (Object)cfj.s().a()).put(bsx.u, (Object)cfb.s().a()).put(bsx.w, (Object)cfl.s().a()).put(bsx.x, (Object)cjp.s().a()).put(bsx.y, (Object)cfm.gk().a()).put(bsx.z, (Object)chh.s().a()).put(bsx.B, (Object)cjr.s().a()).put(bsx.D, (Object)cjs.s().a()).put(bsx.H, (Object)cjt.s().a()).put(bsx.I, (Object)cju.s().a()).put(bsx.F, (Object)cia.t().a()).put(bsx.J, (Object)cjw.t().a()).put(bsx.m, (Object)ckz.s().a()).put(bsx.Q, (Object)cfo.s().a()).put(bsx.R, (Object)cgy.gk().a()).put(bsx.T, (Object)cjx.x().a()).put(bsx.U, (Object)cjy.s().a()).put(bsx.W, (Object)bte.gk().a()).put(bsx.X, (Object)che.t().a()).put(bsx.Y, (Object)cjz.gk().a()).put(bsx.Z, (Object)clh.s().a()).put(bsx.ab, (Object)chi.gK().a()).put(bsx.ac, (Object)ckw.go().a()).put(bsx.ad, (Object)ckb.t().a()).put(bsx.af, (Object)cfq.s().a()).put(bsx.an, (Object)chl.gu().a()).put(bsx.ap, (Object)ckc.s().a()).put(bsx.as, (Object)cfl.s().a()).put(bsx.at, (Object)chh.s().a()).put(bsx.au, (Object)cfs.s().a()).put(bsx.aw, (Object)cft.gv().a()).put(bsx.ax, (Object)cfu.gu().a()).put(bsx.ay, (Object)ckd.gq().a()).put(bsx.az, (Object)cfv.s().a()).put(bsx.aA, (Object)cln.gr().a()).put(bsx.aB, (Object)clq.x().a()).put(bsx.aC, (Object)ckg.t().a()).put(bsx.by, (Object)cmx.fM().a()).put(bsx.aD, (Object)cfw.s().a()).put(bsx.aF, (Object)cfb.s().a()).put(bsx.aG, (Object)cfy.t().a()).put(bsx.aH, (Object)cki.s().a()).put(bsx.aI, (Object)cfb.s().a()).put(bsx.aJ, (Object)cga.s().a()).put(bsx.aK, (Object)ckj.s().a()).put(bsx.aM, (Object)ckk.s().a()).put(bsx.aN, (Object)cjl.s().a()).put(bsx.aO, (Object)cho.s().a()).put(bsx.aP, (Object)ckd.gq().a()).put(bsx.aR, (Object)chv.s().a()).put(bsx.aS, (Object)cgc.s().a()).put(bsx.aW, (Object)cko.t().a()).put(bsx.aX, (Object)cgd.gk().a()).put(bsx.aY, (Object)cjl.s().a()).put(bsx.aZ, (Object)ckq.t().a()).put(bsx.ba, (Object)chb.gm().a()).put(bsx.be, (Object)chl.gu().a()).put(bsx.bg, (Object)cfb.s().a()).put(bsx.bh, (Object)cgf.x().a()).put(bsx.bi, (Object)ckr.t().a()).put(bsx.bj, (Object)cmk.gt().a()).put(bsx.bk, (Object)cks.t().a()).put(bsx.bm, (Object)cmb.s().a()).put(bsx.bl, (Object)btp.C().a()).put(bsx.bo, (Object)ckt.t().a()).put(bsx.bp, (Object)ciu.t().a()).put(bsx.bq, (Object)cjl.s().a()).put(bsx.bs, (Object)cgh.gw().a()).put(bsx.bt, (Object)ckv.s().a()).put(bsx.bu, (Object)ckw.go().a()).put(bsx.bv, (Object)chs.s().a()).put(bsx.bw, (Object)ckw.go().a()).put(bsx.bx, (Object)cky.gu().a()).build();

    public static buv a(bsx<? extends btn> $$0) {
        return b.get($$0);
    }

    public static boolean b(bsx<?> $$0) {
        return b.containsKey($$0);
    }

    public static void a() {
        lt.f.t().filter($$0 -> $$0.f() != btq.h).filter($$0 -> !bux.b($$0)).map(lt.f::b).forEach($$0 -> ad.b("Entity " + String.valueOf($$0) + " has no attributes"));
    }
}

