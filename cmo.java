/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.tuple.Pair
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import org.apache.commons.lang3.tuple.Pair;

public class cmo {
    private static final int e = 12;
    private static final int f = 16;
    private static final int g = 3;
    private static final int h = 1;
    private static final int i = 2;
    private static final int j = 5;
    private static final int k = 10;
    private static final int l = 10;
    private static final int m = 20;
    private static final int n = 15;
    private static final int o = 30;
    private static final int p = 30;
    private static final float q = 0.05f;
    private static final float r = 0.2f;
    public static final Map<cmn, Int2ObjectMap<g[]>> a = ad.a(Maps.newHashMap(), (? super T $$0) -> {
        $$0.put(cmn.g, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new b(cut.pw, 20, 16, 2), new b(cut.ug, 26, 16, 2), new b(cut.uf, 22, 16, 2), new b(cut.vk, 15, 16, 2), new i(cut.px, 1, 6, 16, 1)}, (Object)2, (Object)new g[]{new b(dga.eZ, 6, 12, 10), new i(cut.ut, 1, 4, 5), new i(cut.ou, 1, 4, 16, 5)}, (Object)3, (Object)new g[]{new i(cut.rS, 3, 18, 10), new b(dga.fa, 4, 12, 20)}, (Object)4, (Object)new g[]{new i(dga.eg, 1, 1, 12, 15), new j(bsb.p, 100, 15), new j(bsb.h, 160, 15), new j(bsb.r, 140, 15), new j(bsb.o, 120, 15), new j(bsb.s, 280, 15), new j(bsb.w, 7, 15)}, (Object)5, (Object)new g[]{new i(cut.uk, 3, 3, 30), new i(cut.st, 4, 3, 30)})));
        $$0.put(cmn.h, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new b(cut.ps, 20, 16, 2), new b(cut.ox, 10, 16, 2), new h((dcv)cut.qZ, 6, 1, cut.rd, 6, 16, 1, 0.05f), new i(cut.qH, 3, 1, 16, 1)}, (Object)2, (Object)new g[]{new b(cut.qZ, 15, 16, 10), new h((dcv)cut.ra, 6, 1, cut.re, 6, 16, 5, 0.05f), new i(cut.ww, 2, 1, 5)}, (Object)3, (Object)new g[]{new b(cut.ra, 13, 16, 20), new e(cut.qV, 3, 3, 10, 0.2f)}, (Object)4, (Object)new g[]{new b(cut.rb, 6, 12, 30)}, (Object)5, (Object)new g[]{new b(cut.rc, 4, 12, 30), new c(1, 12, 30, (Map<cmp, cul>)ImmutableMap.builder().put((Object)cmp.c, (Object)cut.nU).put((Object)cmp.g, (Object)cut.nW).put((Object)cmp.e, (Object)cut.nW).put((Object)cmp.a, (Object)cut.oa).put((Object)cmp.b, (Object)cut.oa).put((Object)cmp.d, (Object)cut.oc).put((Object)cmp.f, (Object)cut.og).build())})));
        $$0.put(cmn.n, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new b(dga.bA, 18, 16, 2), new b(dga.bM, 18, 16, 2), new b(dga.bP, 18, 16, 2), new b(dga.bH, 18, 16, 2), new i(cut.rV, 2, 1, 1)}, (Object)2, (Object)new g[]{new b(cut.ri, 12, 16, 10), new b(cut.rp, 12, 16, 10), new b(cut.rx, 12, 16, 10), new b(cut.rl, 12, 16, 10), new b(cut.rn, 12, 16, 10), new i(dga.bA, 1, 1, 16, 5), new i(dga.bB, 1, 1, 16, 5), new i(dga.bC, 1, 1, 16, 5), new i(dga.bD, 1, 1, 16, 5), new i(dga.bE, 1, 1, 16, 5), new i(dga.bF, 1, 1, 16, 5), new i(dga.bG, 1, 1, 16, 5), new i(dga.bH, 1, 1, 16, 5), new i(dga.bI, 1, 1, 16, 5), new i(dga.bJ, 1, 1, 16, 5), new i(dga.bK, 1, 1, 16, 5), new i(dga.bL, 1, 1, 16, 5), new i(dga.bM, 1, 1, 16, 5), new i(dga.bN, 1, 1, 16, 5), new i(dga.bO, 1, 1, 16, 5), new i(dga.bP, 1, 1, 16, 5), new i(dga.ik, 1, 4, 16, 5), new i(dga.il, 1, 4, 16, 5), new i(dga.im, 1, 4, 16, 5), new i(dga.in, 1, 4, 16, 5), new i(dga.io, 1, 4, 16, 5), new i(dga.ip, 1, 4, 16, 5), new i(dga.iq, 1, 4, 16, 5), new i(dga.ir, 1, 4, 16, 5), new i(dga.is, 1, 4, 16, 5), new i(dga.it, 1, 4, 16, 5), new i(dga.iu, 1, 4, 16, 5), new i(dga.iv, 1, 4, 16, 5), new i(dga.iw, 1, 4, 16, 5), new i(dga.ix, 1, 4, 16, 5), new i(dga.iy, 1, 4, 16, 5), new i(dga.iz, 1, 4, 16, 5)}, (Object)3, (Object)new g[]{new b(cut.rm, 12, 16, 20), new b(cut.rq, 12, 16, 20), new b(cut.rj, 12, 16, 20), new b(cut.rw, 12, 16, 20), new b(cut.ro, 12, 16, 20), new i(dga.aZ, 3, 1, 12, 10), new i(dga.bd, 3, 1, 12, 10), new i(dga.bn, 3, 1, 12, 10), new i(dga.bo, 3, 1, 12, 10), new i(dga.bk, 3, 1, 12, 10), new i(dga.bl, 3, 1, 12, 10), new i(dga.bi, 3, 1, 12, 10), new i(dga.bg, 3, 1, 12, 10), new i(dga.bm, 3, 1, 12, 10), new i(dga.bc, 3, 1, 12, 10), new i(dga.bh, 3, 1, 12, 10), new i(dga.be, 3, 1, 12, 10), new i(dga.bb, 3, 1, 12, 10), new i(dga.ba, 3, 1, 12, 10), new i(dga.bf, 3, 1, 12, 10), new i(dga.bj, 3, 1, 12, 10)}, (Object)4, (Object)new g[]{new b(cut.ru, 12, 16, 30), new b(cut.rs, 12, 16, 30), new b(cut.rt, 12, 16, 30), new b(cut.rv, 12, 16, 30), new b(cut.rk, 12, 16, 30), new b(cut.rr, 12, 16, 30), new i(cut.uP, 3, 1, 12, 15), new i(cut.va, 3, 1, 12, 15), new i(cut.uS, 3, 1, 12, 15), new i(cut.vd, 3, 1, 12, 15), new i(cut.uV, 3, 1, 12, 15), new i(cut.vc, 3, 1, 12, 15), new i(cut.uU, 3, 1, 12, 15), new i(cut.uW, 3, 1, 12, 15), new i(cut.ve, 3, 1, 12, 15), new i(cut.uZ, 3, 1, 12, 15), new i(cut.uR, 3, 1, 12, 15), new i(cut.uY, 3, 1, 12, 15), new i(cut.vb, 3, 1, 12, 15), new i(cut.uT, 3, 1, 12, 15), new i(cut.uQ, 3, 1, 12, 15), new i(cut.uX, 3, 1, 12, 15)}, (Object)5, (Object)new g[]{new i(cut.pZ, 2, 3, 30)})));
        $$0.put(cmn.i, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new b(cut.pq, 32, 16, 2), new i(cut.ow, 1, 16, 1), new h((dcv)dga.L, 10, 1, cut.pW, 10, 12, 1, 0.05f)}, (Object)2, (Object)new g[]{new b(cut.pW, 26, 12, 10), new i(cut.ov, 2, 1, 5)}, (Object)3, (Object)new g[]{new b(cut.ps, 14, 16, 20), new i(cut.vW, 3, 1, 10)}, (Object)4, (Object)new g[]{new b(cut.pt, 24, 16, 30), new e(cut.ov, 2, 3, 15)}, (Object)5, (Object)new g[]{new b(cut.mb, 8, 12, 30), new e(cut.vW, 3, 3, 15), new k(cut.ow, 5, cut.vq, 5, 2, 12, 30)})));
        $$0.put(cmn.k, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.builder().put((Object)1, (Object)new g[]{new b(cut.qO, 24, 16, 2), new d(1, awh.i), new i(dga.cl, 9, 1, 12, 1)}).put((Object)2, (Object)new g[]{new b(cut.qP, 4, 12, 10), new d(5, awh.i), new i(cut.ws, 1, 1, 5)}).put((Object)3, (Object)new g[]{new b(cut.rf, 5, 12, 20), new d(10, awh.i), new i(cut.cG, 1, 4, 10)}).put((Object)4, (Object)new g[]{new b(cut.tZ, 2, 12, 30), new d(15, awh.i), new i(cut.qW, 5, 1, 15), new i(cut.qS, 4, 1, 15)}).put((Object)5, (Object)new g[]{new i(cut.uL, 20, 1, 30)}).build()));
        $$0.put(cmn.e, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new b(cut.qO, 24, 16, 2), new i(cut.uj, 7, 1, 1)}, (Object)2, (Object)new g[]{new b(cut.fT, 11, 16, 10), new l(13, awq.d, "filled_map.monument", eqp.j, 12, 5)}, (Object)3, (Object)new g[]{new b(cut.qS, 1, 12, 20), new l(14, awq.c, "filled_map.mansion", eqp.i, 12, 10), new l(12, awq.m, "filled_map.trial_chambers", eqp.I, 12, 10)}, (Object)4, (Object)new g[]{new i(cut.uc, 7, 1, 15), new i(cut.uP, 3, 1, 15), new i(cut.va, 3, 1, 15), new i(cut.uS, 3, 1, 15), new i(cut.vd, 3, 1, 15), new i(cut.uV, 3, 1, 15), new i(cut.vc, 3, 1, 15), new i(cut.uU, 3, 1, 15), new i(cut.uW, 3, 1, 15), new i(cut.ve, 3, 1, 15), new i(cut.uZ, 3, 1, 15), new i(cut.uR, 3, 1, 15), new i(cut.uY, 3, 1, 15), new i(cut.vb, 3, 1, 15), new i(cut.uT, 3, 1, 15), new i(cut.uQ, 3, 1, 15), new i(cut.uX, 3, 1, 15)}, (Object)5, (Object)new g[]{new i(cut.wd, 8, 1, 30)})));
        $$0.put(cmn.f, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new b(cut.se, 32, 16, 2), new i(cut.lH, 1, 2, 1)}, (Object)2, (Object)new g[]{new b(cut.oJ, 3, 12, 10), new i(cut.oB, 1, 1, 5)}, (Object)3, (Object)new g[]{new b(cut.uD, 2, 12, 20), new i(dga.ec, 4, 1, 12, 10)}, (Object)4, (Object)new g[]{new b(cut.op, 4, 12, 30), new b(cut.sl, 9, 12, 30), new i(cut.sf, 5, 1, 15)}, (Object)5, (Object)new g[]{new b(cut.sj, 22, 12, 30), new i(cut.tW, 3, 1, 30)})));
        $$0.put(cmn.c, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new b(cut.ox, 15, 16, 2), new i(new cuq(cut.pI), 7, 1, 12, 1, 0.2f), new i(new cuq(cut.pJ), 4, 1, 12, 1, 0.2f), new i(new cuq(cut.pG), 5, 1, 12, 1, 0.2f), new i(new cuq(cut.pH), 9, 1, 12, 1, 0.2f)}, (Object)2, (Object)new g[]{new b(cut.oF, 4, 12, 10), new i(new cuq(cut.wr), 36, 1, 12, 5, 0.2f), new i(new cuq(cut.pF), 1, 1, 12, 5, 0.2f), new i(new cuq(cut.pE), 3, 1, 12, 5, 0.2f)}, (Object)3, (Object)new g[]{new b(cut.qA, 1, 12, 20), new b(cut.oz, 1, 12, 20), new i(new cuq(cut.pC), 1, 1, 12, 10, 0.2f), new i(new cuq(cut.pD), 4, 1, 12, 10, 0.2f), new i(new cuq(cut.vs), 5, 1, 12, 10, 0.2f)}, (Object)4, (Object)new g[]{new e(cut.pM, 14, 3, 15, 0.2f), new e(cut.pN, 8, 3, 15, 0.2f)}, (Object)5, (Object)new g[]{new e(cut.pK, 8, 3, 30, 0.2f), new e(cut.pL, 16, 3, 30, 0.2f)})));
        $$0.put(cmn.p, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new b(cut.ox, 15, 16, 2), new i(new cuq(cut.pe), 3, 1, 12, 1, 0.2f), new e(cut.pb, 2, 3, 1)}, (Object)2, (Object)new g[]{new b(cut.oF, 4, 12, 10), new i(new cuq(cut.wr), 36, 1, 12, 5, 0.2f)}, (Object)3, (Object)new g[]{new b(cut.pW, 24, 12, 20)}, (Object)4, (Object)new g[]{new b(cut.oz, 1, 12, 30), new e(cut.pj, 12, 3, 15, 0.2f)}, (Object)5, (Object)new g[]{new e(cut.pg, 8, 3, 30, 0.2f)})));
        $$0.put(cmn.o, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new b(cut.ox, 15, 16, 2), new i(new cuq(cut.oU), 1, 1, 12, 1, 0.2f), new i(new cuq(cut.oS), 1, 1, 12, 1, 0.2f), new i(new cuq(cut.oT), 1, 1, 12, 1, 0.2f), new i(new cuq(cut.oV), 1, 1, 12, 1, 0.2f)}, (Object)2, (Object)new g[]{new b(cut.oF, 4, 12, 10), new i(new cuq(cut.wr), 36, 1, 12, 5, 0.2f)}, (Object)3, (Object)new g[]{new b(cut.pW, 30, 12, 20), new e(cut.pe, 1, 3, 10, 0.2f), new e(cut.pc, 2, 3, 10, 0.2f), new e(cut.pd, 3, 3, 10, 0.2f), new i(new cuq(cut.pk), 4, 1, 3, 10, 0.2f)}, (Object)4, (Object)new g[]{new b(cut.oz, 1, 12, 30), new e(cut.pj, 12, 3, 15, 0.2f), new e(cut.ph, 5, 3, 15, 0.2f)}, (Object)5, (Object)new g[]{new e(cut.pi, 13, 3, 30, 0.2f)})));
        $$0.put(cmn.d, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new b(cut.sc, 14, 16, 2), new b(cut.pX, 7, 16, 2), new b(cut.uA, 4, 16, 2), new i(cut.uC, 1, 1, 1)}, (Object)2, (Object)new g[]{new b(cut.ox, 15, 16, 2), new i(cut.pY, 1, 5, 16, 5), new i(cut.sd, 1, 8, 16, 5)}, (Object)3, (Object)new g[]{new b(cut.uN, 7, 16, 20), new b(cut.sa, 10, 16, 20)}, (Object)4, (Object)new g[]{new b(cut.qN, 10, 12, 30)}, (Object)5, (Object)new g[]{new b(cut.wu, 10, 12, 30)})));
        $$0.put(cmn.j, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new b(cut.qD, 6, 16, 2), new a(cut.pA, 3), new a(cut.pz, 7)}, (Object)2, (Object)new g[]{new b(cut.pW, 26, 12, 10), new a(cut.py, 5, 12, 5), new a(cut.pB, 4, 12, 5)}, (Object)3, (Object)new g[]{new b(cut.uE, 9, 12, 20), new a(cut.pz, 7)}, (Object)4, (Object)new g[]{new b(cut.op, 4, 12, 30), new a(cut.uJ, 6, 12, 15)}, (Object)5, (Object)new g[]{new i(new cuq(cut.nL), 6, 1, 12, 30, 0.2f), new a(cut.py, 5, 12, 30)})));
        $$0.put(cmn.l, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new b(cut.qM, 10, 16, 2), new i(cut.qL, 1, 10, 16, 1)}, (Object)2, (Object)new g[]{new b(dga.b, 20, 16, 10), new i(dga.eK, 1, 4, 16, 5)}, (Object)3, (Object)new g[]{new b(dga.c, 16, 16, 20), new b(dga.g, 16, 16, 20), new b(dga.e, 16, 16, 20), new i(dga.su, 1, 4, 16, 10), new i(dga.h, 1, 4, 16, 10), new i(dga.f, 1, 4, 16, 10), new i(dga.d, 1, 4, 16, 10)}, (Object)4, (Object)new g[]{new b(cut.oC, 12, 12, 30), new i(dga.hk, 1, 1, 12, 15), new i(dga.hj, 1, 1, 12, 15), new i(dga.hu, 1, 1, 12, 15), new i(dga.hm, 1, 1, 12, 15), new i(dga.hq, 1, 1, 12, 15), new i(dga.hr, 1, 1, 12, 15), new i(dga.hy, 1, 1, 12, 15), new i(dga.hx, 1, 1, 12, 15), new i(dga.hp, 1, 1, 12, 15), new i(dga.hl, 1, 1, 12, 15), new i(dga.ho, 1, 1, 12, 15), new i(dga.hw, 1, 1, 12, 15), new i(dga.hs, 1, 1, 12, 15), new i(dga.ht, 1, 1, 12, 15), new i(dga.hn, 1, 1, 12, 15), new i(dga.hv, 1, 1, 12, 15), new i(dga.lh, 1, 1, 12, 15), new i(dga.lg, 1, 1, 12, 15), new i(dga.lr, 1, 1, 12, 15), new i(dga.lj, 1, 1, 12, 15), new i(dga.ln, 1, 1, 12, 15), new i(dga.lo, 1, 1, 12, 15), new i(dga.lv, 1, 1, 12, 15), new i(dga.lu, 1, 1, 12, 15), new i(dga.lm, 1, 1, 12, 15), new i(dga.li, 1, 1, 12, 15), new i(dga.ll, 1, 1, 12, 15), new i(dga.lt, 1, 1, 12, 15), new i(dga.lp, 1, 1, 12, 15), new i(dga.lq, 1, 1, 12, 15), new i(dga.lk, 1, 1, 12, 15), new i(dga.ls, 1, 1, 12, 15)}, (Object)5, (Object)new g[]{new i(dga.hf, 1, 1, 12, 30), new i(dga.hd, 1, 1, 12, 30)})));
    });
    public static final Int2ObjectMap<g[]> b = cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new i(cut.cT, 2, 1, 5, 1), new i(cut.qQ, 4, 1, 5, 1), new i(cut.fu, 2, 1, 5, 1), new i(cut.vU, 5, 1, 5, 1), new i(cut.cO, 1, 1, 12, 1), new i(cut.dJ, 1, 1, 8, 1), new i(cut.fk, 1, 1, 4, 1), new i(cut.dK, 3, 1, 12, 1), new i(cut.eW, 3, 1, 8, 1), new i(cut.dk, 1, 1, 12, 1), new i(cut.dl, 1, 1, 12, 1), new i(cut.dm, 1, 1, 8, 1), new i(cut.dn, 1, 1, 12, 1), new i(cut.do, 1, 1, 12, 1), new i(cut.dp, 1, 1, 12, 1), new i(cut.dq, 1, 1, 12, 1), new i(cut.dr, 1, 1, 12, 1), new i(cut.ds, 1, 1, 12, 1), new i(cut.dt, 1, 1, 12, 1), new i(cut.du, 1, 1, 12, 1), new i(cut.dv, 1, 1, 7, 1), new i(cut.pv, 1, 1, 12, 1), new i(cut.vl, 1, 1, 12, 1), new i(cut.rY, 1, 1, 12, 1), new i(cut.rZ, 1, 1, 12, 1), new i(cut.aa, 5, 1, 8, 1), new i(cut.Y, 5, 1, 8, 1), new i(cut.ac, 5, 1, 8, 1), new i(cut.Z, 5, 1, 8, 1), new i(cut.W, 5, 1, 8, 1), new i(cut.X, 5, 1, 8, 1), new i(cut.ab, 5, 1, 8, 1), new i(cut.ad, 5, 1, 8, 1), new i(cut.rw, 1, 3, 12, 1), new i(cut.ri, 1, 3, 12, 1), new i(cut.rt, 1, 3, 12, 1), new i(cut.ro, 1, 3, 12, 1), new i(cut.rx, 1, 3, 12, 1), new i(cut.rv, 1, 3, 12, 1), new i(cut.rq, 1, 3, 12, 1), new i(cut.rk, 1, 3, 12, 1), new i(cut.rm, 1, 3, 12, 1), new i(cut.rp, 1, 3, 12, 1), new i(cut.rs, 1, 3, 12, 1), new i(cut.rl, 1, 3, 12, 1), new i(cut.rn, 1, 3, 12, 1), new i(cut.rj, 1, 3, 12, 1), new i(cut.ru, 1, 3, 12, 1), new i(cut.rr, 1, 3, 12, 1), new i(cut.kx, 3, 1, 8, 1), new i(cut.ky, 3, 1, 8, 1), new i(cut.kz, 3, 1, 8, 1), new i(cut.kA, 3, 1, 8, 1), new i(cut.kw, 3, 1, 8, 1), new i(cut.fV, 1, 1, 12, 1), new i(cut.dA, 1, 1, 12, 1), new i(cut.dB, 1, 1, 12, 1), new i(cut.gb, 1, 2, 5, 1), new i(cut.dQ, 1, 2, 5, 1), new i(cut.af, 1, 8, 8, 1), new i(cut.ai, 1, 4, 6, 1), new i(cut.xo, 1, 2, 5, 1), new i(cut.F, 1, 2, 5, 1), new i(cut.dN, 1, 2, 5, 1)}, (Object)2, (Object)new g[]{new i(cut.qI, 5, 1, 4, 1), new i(cut.qF, 5, 1, 4, 1), new i(cut.hV, 3, 1, 6, 1), new i(cut.kV, 6, 1, 6, 1), new i(cut.pu, 1, 1, 8, 1), new i(cut.E, 3, 3, 6, 1)}));
    private static final l s = new l(8, awq.f, "filled_map.village_desert", eqp.B, 12, 5);
    private static final l t = new l(8, awq.e, "filled_map.village_savanna", eqp.D, 12, 5);
    private static final l u = new l(8, awq.g, "filled_map.village_plains", eqp.C, 12, 5);
    private static final l v = new l(8, awq.h, "filled_map.village_taiga", eqp.F, 12, 5);
    private static final l w = new l(8, awq.i, "filled_map.village_snowy", eqp.E, 12, 5);
    private static final l x = new l(8, awq.j, "filled_map.explorer_jungle", eqp.G, 12, 5);
    private static final l y = new l(8, awq.k, "filled_map.explorer_swamp", eqp.H, 12, 5);
    public static final Map<cmn, Int2ObjectMap<g[]>> c = Map.of(cmn.k, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.builder().put((Object)1, (Object)new g[]{new b(cut.qO, 24, 16, 2), cmo.a(1), new i(dga.cl, 9, 1, 12, 1)}).put((Object)2, (Object)new g[]{new b(cut.qP, 4, 12, 10), cmo.a(5), new i(cut.ws, 1, 1, 5)}).put((Object)3, (Object)new g[]{new b(cut.rf, 5, 12, 20), cmo.a(10), new i(cut.cG, 1, 4, 10)}).put((Object)4, (Object)new g[]{new b(cut.tZ, 2, 12, 30), new i(cut.qW, 5, 1, 15), new i(cut.qS, 4, 1, 15)}).put((Object)5, (Object)new g[]{cmo.a(), new i(cut.uL, 20, 1, 30)}).build()), cmn.c, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.builder().put((Object)1, (Object)new g[]{new b(cut.ox, 15, 12, 2), new b(cut.oF, 5, 12, 2)}).put((Object)2, (Object)new g[]{cmo$m.a((g)new i(cut.pJ, 4, 1, 12, 5, 0.05f), cmp.a, cmp.c, cmp.d, cmp.e, cmp.g), cmo$m.a((g)new i(cut.pF, 4, 1, 12, 5, 0.05f), cmp.b, cmp.f), cmo$m.a((g)new i(cut.pG, 5, 1, 12, 5, 0.05f), cmp.a, cmp.c, cmp.d, cmp.e, cmp.g), cmo$m.a((g)new i(cut.pC, 5, 1, 12, 5, 0.05f), cmp.b, cmp.f), cmo$m.a((g)new i(cut.pI, 7, 1, 12, 5, 0.05f), cmp.a, cmp.c, cmp.d, cmp.e, cmp.g), cmo$m.a((g)new i(cut.pE, 7, 1, 12, 5, 0.05f), cmp.b, cmp.f), cmo$m.a((g)new i(cut.pH, 9, 1, 12, 5, 0.05f), cmp.a, cmp.c, cmp.d, cmp.e, cmp.g), cmo$m.a((g)new i(cut.pD, 9, 1, 12, 5, 0.05f), cmp.b, cmp.f)}).put((Object)3, (Object)new g[]{new b(cut.qA, 1, 12, 20), new i(cut.vs, 5, 1, 12, 10, 0.05f), new i(cut.wr, 36, 1, 12, 10, 0.2f)}).put((Object)4, (Object)new g[]{cmo$m.a((g)new i(cut.pJ, 8, 1, 3, 15, 0.05f, dbo.a), new cmp[]{cmp.a}), cmo$m.a((g)new i(cut.pG, 9, 1, 3, 15, 0.05f, dbo.d), new cmp[]{cmp.a}), cmo$m.a((g)new i(cut.pI, 11, 1, 3, 15, 0.05f, dbo.b), new cmp[]{cmp.a}), cmo$m.a((g)new i(cut.pH, 13, 1, 3, 15, 0.05f, dbo.c), new cmp[]{cmp.a}), cmo$m.a((g)new i(cut.pJ, 8, 1, 3, 15, 0.05f, dbo.g), new cmp[]{cmp.c}), cmo$m.a((g)new i(cut.pG, 9, 1, 3, 15, 0.05f, dbo.j), new cmp[]{cmp.c}), cmo$m.a((g)new i(cut.pI, 11, 1, 3, 15, 0.05f, dbo.h), new cmp[]{cmp.c}), cmo$m.a((g)new i(cut.pH, 13, 1, 3, 15, 0.05f, dbo.i), new cmp[]{cmp.c}), cmo$m.a((g)new i(cut.pJ, 2, 1, 3, 15, 0.05f, dbo.m), new cmp[]{cmp.d}), cmo$m.a((g)new i(cut.pG, 3, 1, 3, 15, 0.05f, dbo.p), new cmp[]{cmp.d}), cmo$m.a((g)new i(cut.pI, 5, 1, 3, 15, 0.05f, dbo.n), new cmp[]{cmp.d}), cmo$m.a((g)new i(cut.pH, 7, 1, 3, 15, 0.05f, dbo.o), new cmp[]{cmp.d}), cmo$m.a((g)new i(cut.pJ, 8, 1, 3, 15, 0.05f, dbo.s), new cmp[]{cmp.e}), cmo$m.a((g)new i(cut.pG, 9, 1, 3, 15, 0.05f, dbo.t), new cmp[]{cmp.e}), cmo$m.a((g)new i(cut.pF, 8, 1, 3, 15, 0.05f, dbo.w), new cmp[]{cmp.b}), cmo$m.a((g)new i(cut.pC, 9, 1, 3, 15, 0.05f, dbo.z), new cmp[]{cmp.b}), cmo$m.a((g)new i(cut.pE, 11, 1, 3, 15, 0.05f, dbo.x), new cmp[]{cmp.b}), cmo$m.a((g)new i(cut.pD, 13, 1, 3, 15, 0.05f, dbo.y), new cmp[]{cmp.b}), cmo$m.a((g)new i(cut.pF, 8, 1, 3, 15, 0.05f, dbo.C), new cmp[]{cmp.f}), cmo$m.a((g)new i(cut.pC, 9, 1, 3, 15, 0.05f, dbo.F), new cmp[]{cmp.f}), cmo$m.a((g)new i(cut.pE, 11, 1, 3, 15, 0.05f, dbo.D), new cmp[]{cmp.f}), cmo$m.a((g)new i(cut.pD, 13, 1, 3, 15, 0.05f, dbo.E), new cmp[]{cmp.f}), cmo$m.a((g)new h((dcv)cut.pN, 1, 4, cut.pM, 1, 3, 15, 0.05f), new cmp[]{cmp.g}), cmo$m.a((g)new h((dcv)cut.pM, 1, 4, cut.pL, 1, 3, 15, 0.05f), new cmp[]{cmp.g}), cmo$m.a((g)new h((dcv)cut.pK, 1, 4, cut.pN, 1, 3, 15, 0.05f), new cmp[]{cmp.g}), cmo$m.a((g)new h((dcv)cut.pL, 1, 2, cut.pK, 1, 3, 15, 0.05f), new cmp[]{cmp.g})}).put((Object)5, (Object)new g[]{cmo$m.a((g)new h(cut.oz, 4, 16, cut.pL, 1, 3, 30, 0.05f, dbo.f), new cmp[]{cmp.a}), cmo$m.a((g)new h(cut.oz, 3, 16, cut.pM, 1, 3, 30, 0.05f, dbo.e), new cmp[]{cmp.a}), cmo$m.a((g)new h(cut.oz, 3, 16, cut.pM, 1, 3, 30, 0.05f, dbo.l), new cmp[]{cmp.c}), cmo$m.a((g)new h(cut.oz, 2, 12, cut.pN, 1, 3, 30, 0.05f, dbo.k), new cmp[]{cmp.c}), cmo$m.a((g)new h(cut.oz, 2, 6, cut.pK, 1, 3, 30, 0.05f, dbo.r), new cmp[]{cmp.d}), cmo$m.a((g)new h(cut.oz, 3, 8, cut.pL, 1, 3, 30, 0.05f, dbo.q), new cmp[]{cmp.d}), cmo$m.a((g)new h(cut.oz, 2, 12, cut.pN, 1, 3, 30, 0.05f, dbo.u), new cmp[]{cmp.e}), cmo$m.a((g)new h(cut.oz, 3, 12, cut.pK, 1, 3, 30, 0.05f, dbo.v), new cmp[]{cmp.e}), cmo$m.a((g)new i(cut.pC, 9, 1, 3, 30, 0.05f, dbo.B), new cmp[]{cmp.b}), cmo$m.a((g)new i(cut.pF, 8, 1, 3, 30, 0.05f, dbo.A), new cmp[]{cmp.b}), cmo$m.a((g)new i(cut.pC, 9, 1, 3, 30, 0.05f, dbo.H), new cmp[]{cmp.f}), cmo$m.a((g)new i(cut.pF, 8, 1, 3, 30, 0.05f, dbo.G), new cmp[]{cmp.f}), cmo$m.a((g)new h(cut.oz, 4, 18, cut.pL, 1, 3, 30, 0.05f, dbo.J), new cmp[]{cmp.g}), cmo$m.a((g)new h(cut.oz, 3, 18, cut.pM, 1, 3, 30, 0.05f, dbo.I), new cmp[]{cmp.g}), cmo$m.a((g)new b(cut.aN, 1, 12, 30, 42), new cmp[]{cmp.g}), cmo$m.a((g)new b(cut.aK, 1, 12, 30, 4), cmp.a, cmp.b, cmp.c, cmp.d, cmp.e, cmp.f)}).build()), cmn.e, cmo.a((ImmutableMap<Integer, g[]>)ImmutableMap.of((Object)1, (Object)new g[]{new b(cut.qO, 24, 16, 2), new i(cut.uj, 7, 1, 1)}, (Object)2, (Object)new g[]{new b(cut.fT, 11, 16, 10), new m((Map<cmp, g>)ImmutableMap.builder().put((Object)cmp.a, (Object)t).put((Object)cmp.d, (Object)u).put((Object)cmp.c, (Object)v).put((Object)cmp.g, (Object)w).put((Object)cmp.e, (Object)u).put((Object)cmp.b, (Object)t).put((Object)cmp.f, (Object)w).build()), new m((Map<cmp, g>)ImmutableMap.builder().put((Object)cmp.a, (Object)u).put((Object)cmp.d, (Object)s).put((Object)cmp.c, (Object)t).put((Object)cmp.g, (Object)u).put((Object)cmp.e, (Object)v).put((Object)cmp.b, (Object)s).put((Object)cmp.f, (Object)v).build()), new m((Map<cmp, g>)ImmutableMap.builder().put((Object)cmp.a, (Object)x).put((Object)cmp.d, (Object)x).put((Object)cmp.c, (Object)new f()).put((Object)cmp.g, (Object)y).put((Object)cmp.e, (Object)y).put((Object)cmp.b, (Object)y).put((Object)cmp.f, (Object)x).build())}, (Object)3, (Object)new g[]{new b(cut.qS, 1, 12, 20), new l(13, awq.d, "filled_map.monument", eqp.j, 12, 10), new l(12, awq.m, "filled_map.trial_chambers", eqp.I, 12, 10)}, (Object)4, (Object)new g[]{new i(cut.uc, 7, 1, 15), new i(cut.uP, 3, 1, 15), new i(cut.va, 3, 1, 15), new i(cut.uS, 3, 1, 15), new i(cut.vd, 3, 1, 15), new i(cut.uV, 3, 1, 15), new i(cut.vc, 3, 1, 15), new i(cut.uU, 3, 1, 15), new i(cut.uW, 3, 1, 15), new i(cut.ve, 3, 1, 15), new i(cut.uZ, 3, 1, 15), new i(cut.uR, 3, 1, 15), new i(cut.uY, 3, 1, 15), new i(cut.vb, 3, 1, 15), new i(cut.uT, 3, 1, 15), new i(cut.uQ, 3, 1, 15), new i(cut.uX, 3, 1, 15)}, (Object)5, (Object)new g[]{new i(cut.wd, 8, 1, 30), new l(14, awq.c, "filled_map.mansion", eqp.i, 1, 30)})));
    public static final List<Pair<g[], Integer>> d = ImmutableList.builder().add((Object)Pair.of((Object)new g[]{new b(cmo.a(cwv.a), 1, 1, 1), new b(cut.qz, 1, 1, 1, 2), new b(cut.qE, 1, 1, 1, 2), new b(cut.sn, 1, 1, 1, 3), new b(cut.uh, 4, 1, 1), new b(cut.hD, 1, 1, 1)}, (Object)2)).add((Object)Pair.of((Object)new g[]{new i(cut.hV, 1, 1, 6, 1), new i(cut.kV, 6, 1, 6, 1), new i(cut.pu, 1, 4, 2, 1), new i(cut.E, 3, 3, 6, 1), new i(dga.Y, 1, 8, 4, 1), new i(dga.W, 1, 8, 4, 1), new i(dga.aa, 1, 8, 4, 1), new i(dga.X, 1, 8, 4, 1), new i(dga.U, 1, 8, 4, 1), new i(dga.V, 1, 8, 4, 1), new i(dga.Z, 1, 8, 4, 1), new e(cut.pd, 1, 1, 1, 0.2f), new i(cmo.b(cwv.h), 5, 1, 1, 1)}, (Object)2)).add((Object)Pair.of((Object)new g[]{new i(cut.qI, 3, 1, 4, 1), new i(cut.qF, 3, 1, 4, 1), new i(cut.cT, 2, 1, 5, 1), new i(cut.qQ, 4, 1, 5, 1), new i(cut.fu, 2, 1, 5, 1), new i(cut.vU, 5, 1, 5, 1), new i(cut.cO, 1, 1, 12, 1), new i(cut.dJ, 1, 1, 8, 1), new i(cut.fk, 1, 1, 4, 1), new i(cut.dK, 3, 1, 12, 1), new i(cut.eW, 3, 1, 8, 1), new i(cut.dk, 1, 1, 12, 1), new i(cut.dl, 1, 1, 12, 1), new i(cut.dm, 1, 1, 8, 1), new i(cut.dn, 1, 1, 12, 1), new i(cut.do, 1, 1, 12, 1), new i(cut.dp, 1, 1, 12, 1), new i(cut.dq, 1, 1, 12, 1), new i(cut.dr, 1, 1, 12, 1), new i(cut.ds, 1, 1, 12, 1), new i(cut.dt, 1, 1, 12, 1), new i(cut.du, 1, 1, 12, 1), new i(cut.dv, 1, 1, 7, 1), new i(cut.pv, 1, 1, 12, 1), new i(cut.vl, 1, 1, 12, 1), new i(cut.rY, 1, 1, 12, 1), new i(cut.rZ, 1, 1, 12, 1), new i(cut.aa, 5, 1, 8, 1), new i(cut.Y, 5, 1, 8, 1), new i(cut.ac, 5, 1, 8, 1), new i(cut.Z, 5, 1, 8, 1), new i(cut.W, 5, 1, 8, 1), new i(cut.X, 5, 1, 8, 1), new i(cut.ab, 5, 1, 8, 1), new i(cut.ad, 5, 1, 8, 1), new i(cut.rw, 1, 3, 12, 1), new i(cut.ri, 1, 3, 12, 1), new i(cut.rt, 1, 3, 12, 1), new i(cut.ro, 1, 3, 12, 1), new i(cut.rx, 1, 3, 12, 1), new i(cut.rv, 1, 3, 12, 1), new i(cut.rq, 1, 3, 12, 1), new i(cut.rk, 1, 3, 12, 1), new i(cut.rm, 1, 3, 12, 1), new i(cut.rp, 1, 3, 12, 1), new i(cut.rs, 1, 3, 12, 1), new i(cut.rl, 1, 3, 12, 1), new i(cut.rn, 1, 3, 12, 1), new i(cut.rj, 1, 3, 12, 1), new i(cut.ru, 1, 3, 12, 1), new i(cut.rr, 1, 3, 12, 1), new i(cut.kx, 3, 1, 8, 1), new i(cut.ky, 3, 1, 8, 1), new i(cut.kz, 3, 1, 8, 1), new i(cut.kA, 3, 1, 8, 1), new i(cut.kw, 3, 1, 8, 1), new i(cut.fV, 1, 3, 4, 1), new i(cut.dA, 1, 3, 4, 1), new i(cut.dB, 1, 3, 4, 1), new i(cut.gb, 1, 5, 2, 1), new i(cut.dQ, 1, 2, 5, 1), new i(cut.af, 1, 8, 8, 1), new i(cut.ai, 1, 4, 6, 1), new i(cut.xo, 1, 2, 5, 1), new i(cut.F, 1, 2, 5, 1), new i(cut.dN, 1, 2, 5, 1)}, (Object)5)).build();

    private static g a(int $$0) {
        return new m((Map<cmp, g>)ImmutableMap.builder().put((Object)cmp.a, (Object)new d($$0, awh.w)).put((Object)cmp.b, (Object)new d($$0, awh.x)).put((Object)cmp.c, (Object)new d($$0, awh.y)).put((Object)cmp.d, (Object)new d($$0, awh.z)).put((Object)cmp.e, (Object)new d($$0, awh.A)).put((Object)cmp.f, (Object)new d($$0, awh.B)).put((Object)cmp.g, (Object)new d($$0, awh.C)).build());
    }

    private static g a() {
        return new m((Map<cmp, g>)ImmutableMap.builder().put((Object)cmp.a, (Object)new d(30, 3, 3, awh.D)).put((Object)cmp.b, (Object)new d(30, 2, 2, awh.E)).put((Object)cmp.c, (Object)new d(30, 3, 3, awh.F)).put((Object)cmp.d, (Object)new d(30, 3, 3, awh.G)).put((Object)cmp.e, (Object)new d(30, awh.H)).put((Object)cmp.f, (Object)new d(30, awh.I)).put((Object)cmp.g, (Object)new d(30, 2, 2, awh.J)).build());
    }

    private static Int2ObjectMap<g[]> a(ImmutableMap<Integer, g[]> $$0) {
        return new Int2ObjectOpenHashMap($$0);
    }

    private static dbs a(jm<cws> $$0) {
        return new dbs(cut.sk).a($$1 -> $$1.a(kq.G, new cwu($$0)));
    }

    private static cuq b(jm<cws> $$0) {
        return cwu.a(cut.sk, $$0);
    }

    record m(Map<cmp, g> a) implements g
    {
        public static m a(g $$02, cmp ... $$12) {
            return new m(Arrays.stream($$12).collect(Collectors.toMap($$0 -> $$0, $$1 -> $$02)));
        }

        @Override
        @Nullable
        public dbu a(bsr $$0, ayw $$1) {
            if ($$0 instanceof cmm) {
                cmm $$2 = (cmm)((Object)$$0);
                cmp $$3 = $$2.gv().a();
                g $$4 = this.a.get($$3);
                if ($$4 == null) {
                    return null;
                }
                return $$4.a($$0, $$1);
            }
            return null;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{m.class, "trades", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{m.class, "trades", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{m.class, "trades", "a"}, this, $$0);
        }
    }

    static class d
    implements g {
        private final int a;
        private final awu<dac> b;
        private final int c;
        private final int d;

        public d(int $$0, awu<dac> $$1) {
            this($$0, 0, Integer.MAX_VALUE, $$1);
        }

        public d(int $$0, int $$1, int $$2, awu<dac> $$3) {
            this.c = $$1;
            this.d = $$2;
            this.a = $$0;
            this.b = $$3;
        }

        @Override
        public dbu a(bsr $$0, ayw $$1) {
            cuq $$11;
            int $$10;
            Optional<jm<dac>> $$2 = $$0.dO().H_().d(lu.aL).a(this.b, $$1);
            if (!$$2.isEmpty()) {
                jm<dac> $$3 = $$2.get();
                dac $$4 = $$3.a();
                int $$5 = Math.max($$4.d(), this.c);
                int $$6 = Math.min($$4.e(), this.d);
                int $$7 = ayo.a($$1, $$5, $$6);
                cuq $$8 = cto.a(new daf($$3, $$7));
                int $$9 = 2 + $$1.a(5 + $$7 * 10) + 3 * $$7;
                if ($$3.a(awh.j)) {
                    $$9 *= 2;
                }
                if ($$9 > 64) {
                    $$9 = 64;
                }
            } else {
                $$10 = 1;
                $$11 = new cuq(cut.qP);
            }
            return new dbu(new dbs(cut.oA, $$10), Optional.of(new dbs(cut.qP)), $$11, 12, this.a, 0.2f);
        }
    }

    public static interface g {
        @Nullable
        public dbu a(bsr var1, ayw var2);
    }

    static class b
    implements g {
        private final dbs a;
        private final int b;
        private final int c;
        private final int d;
        private final float e;

        public b(dcv $$0, int $$1, int $$2, int $$3) {
            this($$0, $$1, $$2, $$3, 1);
        }

        public b(dcv $$0, int $$1, int $$2, int $$3, int $$4) {
            this(new dbs($$0.r(), $$1), $$2, $$3, $$4);
        }

        public b(dbs $$0, int $$1, int $$2, int $$3) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
            this.e = 0.05f;
        }

        @Override
        public dbu a(bsr $$0, ayw $$1) {
            return new dbu(this.a, new cuq(cut.oA, this.d), this.b, this.c, this.e);
        }
    }

    static class i
    implements g {
        private final cuq a;
        private final int b;
        private final int c;
        private final int d;
        private final float e;
        private final Optional<akq<dbj>> f;

        public i(dfy $$0, int $$1, int $$2, int $$3, int $$4) {
            this(new cuq($$0), $$1, $$2, $$3, $$4);
        }

        public i(cul $$0, int $$1, int $$2, int $$3) {
            this(new cuq($$0), $$1, $$2, 12, $$3);
        }

        public i(cul $$0, int $$1, int $$2, int $$3, int $$4) {
            this(new cuq($$0), $$1, $$2, $$3, $$4);
        }

        public i(cuq $$0, int $$1, int $$2, int $$3, int $$4) {
            this($$0, $$1, $$2, $$3, $$4, 0.05f);
        }

        public i(cul $$0, int $$1, int $$2, int $$3, int $$4, float $$5) {
            this(new cuq($$0), $$1, $$2, $$3, $$4, $$5);
        }

        public i(cul $$0, int $$1, int $$2, int $$3, int $$4, float $$5, akq<dbj> $$6) {
            this(new cuq($$0), $$1, $$2, $$3, $$4, $$5, Optional.of($$6));
        }

        public i(cuq $$0, int $$1, int $$2, int $$3, int $$4, float $$5) {
            this($$0, $$1, $$2, $$3, $$4, $$5, Optional.empty());
        }

        public i(cuq $$0, int $$1, int $$2, int $$3, int $$4, float $$5, Optional<akq<dbj>> $$6) {
            this.a = $$0;
            this.b = $$1;
            this.a.e($$2);
            this.c = $$3;
            this.d = $$4;
            this.e = $$5;
            this.f = $$6;
        }

        @Override
        public dbu a(bsr $$0, ayw $$1) {
            cuq $$2 = this.a.s();
            dcw $$3 = $$0.dO();
            this.f.ifPresent($$4 -> dae.a($$2, $$3.H_(), $$4, $$3.d_($$0.do()), $$1));
            return new dbu(new dbs(cut.oA, this.b), $$2, this.c, this.d, this.e);
        }
    }

    static class j
    implements g {
        private final cxw a;
        private final int b;
        private final float c;

        public j(jm<brx> $$0, int $$1, int $$2) {
            this(new cxw(List.of(new cxw.a($$0, $$1))), $$2, 0.05f);
        }

        public j(cxw $$0, int $$1, float $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        @Override
        @Nullable
        public dbu a(bsr $$0, ayw $$1) {
            cuq $$2 = new cuq(cut.vX, 1);
            $$2.b(kq.H, this.a);
            return new dbu(new dbs(cut.oA), $$2, 12, this.b, this.c);
        }
    }

    static class h
    implements g {
        private final dbs a;
        private final int b;
        private final cuq c;
        private final int d;
        private final int e;
        private final float f;
        private final Optional<akq<dbj>> g;

        public h(dcv $$0, int $$1, int $$2, cul $$3, int $$4, int $$5, int $$6, float $$7) {
            this($$0, $$1, $$2, new cuq($$3), $$4, $$5, $$6, $$7);
        }

        private h(dcv $$0, int $$1, int $$2, cuq $$3, int $$4, int $$5, int $$6, float $$7) {
            this(new dbs($$0, $$1), $$2, $$3.c($$4), $$5, $$6, $$7, Optional.empty());
        }

        h(dcv $$0, int $$1, int $$2, dcv $$3, int $$4, int $$5, int $$6, float $$7, akq<dbj> $$8) {
            this(new dbs($$0, $$1), $$2, new cuq($$3, $$4), $$5, $$6, $$7, Optional.of($$8));
        }

        public h(dbs $$0, int $$1, cuq $$2, int $$3, int $$4, float $$5, Optional<akq<dbj>> $$6) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
            this.e = $$4;
            this.f = $$5;
            this.g = $$6;
        }

        @Override
        @Nullable
        public dbu a(bsr $$0, ayw $$1) {
            cuq $$2 = this.c.s();
            dcw $$3 = $$0.dO();
            this.g.ifPresent($$4 -> dae.a($$2, $$3.H_(), $$4, $$3.d_($$0.do()), $$1));
            return new dbu(new dbs(cut.oA, this.b), Optional.of(this.a), $$2, 0, this.d, this.e, this.f);
        }
    }

    static class e
    implements g {
        private final cuq a;
        private final int b;
        private final int c;
        private final int d;
        private final float e;

        public e(cul $$0, int $$1, int $$2, int $$3) {
            this($$0, $$1, $$2, $$3, 0.05f);
        }

        public e(cul $$0, int $$1, int $$2, int $$3, float $$4) {
            this.a = new cuq($$0);
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
            this.e = $$4;
        }

        @Override
        public dbu a(bsr $$0, ayw $$1) {
            int $$2 = 5 + $$1.a(15);
            ka $$3 = $$0.dO().H_();
            Optional<jq.c<dac>> $$4 = $$3.d(lu.aL).b(awh.m);
            cuq $$5 = dae.a($$1, new cuq(this.a.g()), $$2, $$3, $$4);
            int $$6 = Math.min(this.b + $$2, 64);
            dbs $$7 = new dbs(cut.oA, $$6);
            return new dbu($$7, $$5, this.c, this.d, this.e);
        }
    }

    static class c
    implements g {
        private final Map<cmp, cul> a;
        private final int b;
        private final int c;
        private final int d;

        public c(int $$02, int $$12, int $$2, Map<cmp, cul> $$3) {
            lt.w.t().filter($$1 -> !$$3.containsKey($$1)).findAny().ifPresent($$0 -> {
                throw new IllegalStateException("Missing trade for villager type: " + String.valueOf(lt.w.b((cmp)$$0)));
            });
            this.a = $$3;
            this.b = $$02;
            this.c = $$12;
            this.d = $$2;
        }

        @Override
        @Nullable
        public dbu a(bsr $$0, ayw $$1) {
            if ($$0 instanceof cmm) {
                cmm $$2 = (cmm)((Object)$$0);
                dbs $$3 = new dbs(this.a.get($$2.gv().a()), this.b);
                return new dbu($$3, new cuq(cut.oA), this.c, this.d, 0.05f);
            }
            return null;
        }
    }

    static class k
    implements g {
        private final cuq a;
        private final int b;
        private final int c;
        private final int d;
        private final int e;
        private final cul f;
        private final int g;
        private final float h;

        public k(cul $$0, int $$1, cul $$2, int $$3, int $$4, int $$5, int $$6) {
            this.a = new cuq($$2);
            this.c = $$4;
            this.d = $$5;
            this.e = $$6;
            this.f = $$0;
            this.g = $$1;
            this.b = $$3;
            this.h = 0.05f;
        }

        @Override
        public dbu a(bsr $$0, ayw $$12) {
            dbs $$2 = new dbs(cut.oA, this.c);
            List $$3 = lt.h.i().filter($$1 -> !((cws)$$1.a()).a().isEmpty() && $$0.dO().K().a((jm<cws>)$$1)).collect(Collectors.toList());
            jm $$4 = (jm)ad.a($$3, $$12);
            cuq $$5 = new cuq(this.a.g(), this.b);
            $$5.b(kq.G, new cwu($$4));
            return new dbu($$2, Optional.of(new dbs(this.f, this.g)), $$5, this.d, this.e, this.h);
        }
    }

    static class l
    implements g {
        private final int a;
        private final awu<ejr> b;
        private final String c;
        private final jm<eqo> d;
        private final int e;
        private final int f;

        public l(int $$0, awu<ejr> $$1, String $$2, jm<eqo> $$3, int $$4, int $$5) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
            this.e = $$4;
            this.f = $$5;
        }

        @Override
        @Nullable
        public dbu a(bsr $$0, ayw $$1) {
            if (!($$0.dO() instanceof aqu)) {
                return null;
            }
            aqu $$2 = (aqu)$$0.dO();
            jd $$3 = $$2.a(this.b, $$0.do(), 100, true);
            if ($$3 != null) {
                cuq $$4 = cvc.a($$2, $$3.u(), $$3.w(), (byte)2, true, true);
                cvc.a($$2, $$4);
                eqt.a($$4, $$3, "+", this.d);
                $$4.b(kq.h, wz.c(this.c));
                return new dbu(new dbs(cut.oA, this.a), Optional.of(new dbs(cut.qS)), $$4, this.e, this.f, 0.2f);
            }
            return null;
        }
    }

    static class a
    implements g {
        private final cul a;
        private final int b;
        private final int c;
        private final int d;

        public a(cul $$0, int $$1) {
            this($$0, $$1, 12, 1);
        }

        public a(cul $$0, int $$1, int $$2, int $$3) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
        }

        @Override
        public dbu a(bsr $$0, ayw $$1) {
            dbs $$2 = new dbs(cut.oA, this.b);
            cuq $$3 = new cuq(this.a);
            if ($$3.a(awn.bx)) {
                ArrayList $$4 = Lists.newArrayList();
                $$4.add(cmo$a.a($$1));
                if ($$1.i() > 0.7f) {
                    $$4.add(cmo$a.a($$1));
                }
                if ($$1.i() > 0.8f) {
                    $$4.add(cmo$a.a($$1));
                }
                $$3 = cxk.a($$3, $$4);
            }
            return new dbu($$2, $$3, this.c, this.d, 0.2f);
        }

        private static ctj a(ayw $$0) {
            return ctj.a(cti.a($$0.a(16)));
        }
    }

    static class f
    implements g {
        f() {
        }

        @Override
        public dbu a(bsr $$0, ayw $$1) {
            return null;
        }
    }
}

