/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
import com.google.common.collect.ImmutableList;
import java.util.List;

public class qy {
    private static final akq<enr> N = qy.a("empty");
    public static final akq<enr> a = qy.a("zombie_plains");
    public static final akq<enr> b = qy.a("zombie_savanna");
    public static final akq<enr> c = qy.a("zombie_snowy");
    public static final akq<enr> d = qy.a("zombie_taiga");
    public static final akq<enr> e = qy.a("zombie_desert");
    public static final akq<enr> f = qy.a("mossify_10_percent");
    public static final akq<enr> g = qy.a("mossify_20_percent");
    public static final akq<enr> h = qy.a("mossify_70_percent");
    public static final akq<enr> i = qy.a("street_plains");
    public static final akq<enr> j = qy.a("street_savanna");
    public static final akq<enr> k = qy.a("street_snowy_or_taiga");
    public static final akq<enr> l = qy.a("farm_plains");
    public static final akq<enr> m = qy.a("farm_savanna");
    public static final akq<enr> n = qy.a("farm_snowy");
    public static final akq<enr> o = qy.a("farm_taiga");
    public static final akq<enr> p = qy.a("farm_desert");
    public static final akq<enr> q = qy.a("outpost_rot");
    public static final akq<enr> r = qy.a("bottom_rampart");
    public static final akq<enr> s = qy.a("treasure_rooms");
    public static final akq<enr> t = qy.a("housing");
    public static final akq<enr> u = qy.a("side_wall_degradation");
    public static final akq<enr> v = qy.a("stable_degradation");
    public static final akq<enr> w = qy.a("bastion_generic_degradation");
    public static final akq<enr> x = qy.a("rampart_degradation");
    public static final akq<enr> y = qy.a("entrance_replacement");
    public static final akq<enr> z = qy.a("bridge");
    public static final akq<enr> A = qy.a("roof");
    public static final akq<enr> B = qy.a("high_wall");
    public static final akq<enr> C = qy.a("high_rampart");
    public static final akq<enr> D = qy.a("fossil_rot");
    public static final akq<enr> E = qy.a("fossil_coal");
    public static final akq<enr> F = qy.a("fossil_diamonds");
    public static final akq<enr> G = qy.a("ancient_city_start_degradation");
    public static final akq<enr> H = qy.a("ancient_city_generic_degradation");
    public static final akq<enr> I = qy.a("ancient_city_walls_degradation");
    public static final akq<enr> J = qy.a("trail_ruins_houses_archaeology");
    public static final akq<enr> K = qy.a("trail_ruins_roads_archaeology");
    public static final akq<enr> L = qy.a("trail_ruins_tower_top_archaeology");
    public static final akq<enr> M = qy.a("trial_chambers_copper_bulb_degradation");

    private static akq<enr> a(String $$0) {
        return akq.a(lu.aS, akr.b($$0));
    }

    private static void a(qq<enr> $$0, akq<enr> $$1, List<enq> $$2) {
        $$0.a($$1, new enr($$2));
    }

    public static void a(qq<enr> $$0) {
        jn<dfy> $$1 = $$0.a(lu.f);
        eni $$2 = new eni(new enk(dga.pr, 0.01f), emq.b, dga.pC.o());
        eni $$3 = new eni(new enk(dga.pC, 0.5f), emq.b, dga.pr.o());
        qy.a($$0, N, (List<enq>)ImmutableList.of());
        qy.a($$0, a, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.m, 0.8f), emq.b, dga.cn.o()), (Object)new eni(new env(awe.q), emq.b, dga.a.o()), (Object)new eni(new emv(dga.cp), emq.b, dga.a.o()), (Object)new eni(new emv(dga.cq), emq.b, dga.a.o()), (Object)new eni(new enk(dga.m, 0.07f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.cn, 0.07f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.hj, 0.07f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.U, 0.05f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.n, 0.1f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.cu, 0.1f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.al, 0.02f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.eY, 0.5f), emq.b, dga.bs.o()), (Object[])new eni[]{new eni(new emx((dtc)((dtc)dga.eY.o().a(djz.a, true)).a(djz.c, true)), emq.b, (dtc)((dtc)dga.hL.o().a(djz.a, true)).a(djz.c, true)), new eni(new emx((dtc)((dtc)dga.eY.o().a(djz.b, true)).a(djz.d, true)), emq.b, (dtc)((dtc)dga.hL.o().a(djz.b, true)).a(djz.d, true)), new eni(new enk(dga.cB, 0.3f), emq.b, dga.gt.o()), new eni(new enk(dga.cB, 0.2f), emq.b, dga.gu.o()), new eni(new enk(dga.cB, 0.1f), emq.b, dga.kD.o())}))));
        qy.a($$0, b, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new env(awe.q), emq.b, dga.a.o()), (Object)new eni(new emv(dga.cp), emq.b, dga.a.o()), (Object)new eni(new emv(dga.cq), emq.b, dga.a.o()), (Object)new eni(new enk(dga.r, 0.2f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.hP, 0.2f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.Y, 0.05f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.as, 0.05f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.hk, 0.05f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.hn, 0.05f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.hx, 0.05f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.eY, 0.5f), emq.b, dga.bs.o()), (Object)new eni(new emx((dtc)((dtc)dga.eY.o().a(djz.a, true)).a(djz.c, true)), emq.b, (dtc)((dtc)dga.hL.o().a(djz.a, true)).a(djz.c, true)), (Object[])new eni[]{new eni(new emx((dtc)((dtc)dga.eY.o().a(djz.b, true)).a(djz.d, true)), emq.b, (dtc)((dtc)dga.hL.o().a(djz.b, true)).a(djz.d, true)), new eni(new enk(dga.cB, 0.1f), emq.b, dga.fe.o())}))));
        qy.a($$0, c, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new env(awe.q), emq.b, dga.a.o()), (Object)new eni(new emv(dga.cp), emq.b, dga.a.o()), (Object)new eni(new emv(dga.cq), emq.b, dga.a.o()), (Object)new eni(new emv(dga.oe), emq.b, dga.a.o()), (Object)new eni(new enk(dga.o, 0.2f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.ju, 0.4f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.af, 0.05f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.ax, 0.05f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.eY, 0.5f), emq.b, dga.bs.o()), (Object)new eni(new emx((dtc)((dtc)dga.eY.o().a(djz.a, true)).a(djz.c, true)), emq.b, (dtc)((dtc)dga.hL.o().a(djz.a, true)).a(djz.c, true)), (Object)new eni(new emx((dtc)((dtc)dga.eY.o().a(djz.b, true)).a(djz.d, true)), emq.b, (dtc)((dtc)dga.hL.o().a(djz.b, true)).a(djz.d, true)), (Object)new eni(new enk(dga.cB, 0.1f), emq.b, dga.gt.o()), (Object[])new eni[]{new eni(new enk(dga.cB, 0.8f), emq.b, dga.gu.o())}))));
        qy.a($$0, d, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.m, 0.8f), emq.b, dga.cn.o()), (Object)new eni(new env(awe.q), emq.b, dga.a.o()), (Object)new eni(new emv(dga.cp), emq.b, dga.a.o()), (Object)new eni(new emv(dga.cq), emq.b, dga.a.o()), (Object)new eni(new emv(dga.og), emq.b, (dtc)dga.og.o().a(dgm.c, false)), (Object)new eni(new enk(dga.m, 0.08f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.V, 0.08f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.eY, 0.5f), emq.b, dga.bs.o()), (Object)new eni(new emx((dtc)((dtc)dga.eY.o().a(djz.a, true)).a(djz.c, true)), emq.b, (dtc)((dtc)dga.hL.o().a(djz.a, true)).a(djz.c, true)), (Object)new eni(new emx((dtc)((dtc)dga.eY.o().a(djz.b, true)).a(djz.d, true)), emq.b, (dtc)((dtc)dga.hL.o().a(djz.b, true)).a(djz.d, true)), (Object)new eni(new enk(dga.cB, 0.3f), emq.b, dga.fd.o()), (Object)new eni(new enk(dga.cB, 0.2f), emq.b, dga.gu.o()), (Object[])new eni[0]))));
        qy.a($$0, e, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new env(awe.q), emq.b, dga.a.o()), (Object)new eni(new emv(dga.cp), emq.b, dga.a.o()), (Object)new eni(new emv(dga.cq), emq.b, dga.a.o()), (Object)new eni(new enk(dga.jS, 0.08f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.aX, 0.1f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.iA, 0.08f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.nl, 0.08f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.ny, 0.08f), emq.b, dga.bs.o()), (Object)new eni(new enk(dga.cB, 0.2f), emq.b, dga.kD.o()), (Object)new eni(new enk(dga.cB, 0.1f), emq.b, dga.fe.o())))));
        qy.a($$0, f, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.m, 0.1f), emq.b, dga.cn.o())))));
        qy.a($$0, g, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.m, 0.2f), emq.b, dga.cn.o())))));
        qy.a($$0, h, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.m, 0.7f), emq.b, dga.cn.o())))));
        qy.a($$0, i, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new emv(dga.kE), new emv(dga.G), dga.n.o()), (Object)new eni(new enk(dga.kE, 0.1f), emq.b, dga.i.o()), (Object)new eni(new emv(dga.i), new emv(dga.G), dga.G.o()), (Object)new eni(new emv(dga.j), new emv(dga.G), dga.G.o())))));
        qy.a($$0, j, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new emv(dga.kE), new emv(dga.G), dga.r.o()), (Object)new eni(new enk(dga.kE, 0.2f), emq.b, dga.i.o()), (Object)new eni(new emv(dga.i), new emv(dga.G), dga.G.o()), (Object)new eni(new emv(dga.j), new emv(dga.G), dga.G.o())))));
        qy.a($$0, k, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new emv(dga.kE), new emv(dga.G), dga.o.o()), (Object)new eni(new emv(dga.kE), new emv(dga.dO), dga.o.o()), (Object)new eni(new enk(dga.kE, 0.2f), emq.b, dga.i.o()), (Object)new eni(new emv(dga.i), new emv(dga.G), dga.G.o()), (Object)new eni(new emv(dga.j), new emv(dga.G), dga.G.o())))));
        qy.a($$0, l, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.cB, 0.3f), emq.b, dga.gt.o()), (Object)new eni(new enk(dga.cB, 0.2f), emq.b, dga.gu.o()), (Object)new eni(new enk(dga.cB, 0.1f), emq.b, dga.kD.o())))));
        qy.a($$0, m, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.cB, 0.1f), emq.b, dga.fe.o())))));
        qy.a($$0, n, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.cB, 0.1f), emq.b, dga.gt.o()), (Object)new eni(new enk(dga.cB, 0.8f), emq.b, dga.gu.o())))));
        qy.a($$0, o, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.cB, 0.3f), emq.b, dga.fd.o()), (Object)new eni(new enk(dga.cB, 0.2f), emq.b, dga.gu.o())))));
        qy.a($$0, p, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.cB, 0.2f), emq.b, dga.kD.o()), (Object)new eni(new enk(dga.cB, 0.1f), emq.b, dga.fe.o())))));
        qy.a($$0, q, (List<enq>)ImmutableList.of((Object)new emw(0.05f)));
        qy.a($$0, r, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.kJ, 0.75f), emq.b, dga.px.o()), (Object)new eni(new enk(dga.px, 0.15f), emq.b, dga.pw.o()), (Object)$$3, (Object)$$2))));
        qy.a($$0, s, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.pw, 0.35f), emq.b, dga.px.o()), (Object)new eni(new enk(dga.py, 0.1f), emq.b, dga.px.o()), (Object)$$3, (Object)$$2))));
        qy.a($$0, t, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.pw, 0.3f), emq.b, dga.px.o()), (Object)new eni(new enk(dga.pr, 1.0E-4f), emq.b, dga.a.o()), (Object)$$3, (Object)$$2))));
        qy.a($$0, u, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.py, 0.5f), emq.b, dga.a.o()), (Object)new eni(new enk(dga.ch, 0.1f), emq.b, dga.px.o()), (Object)$$3, (Object)$$2))));
        qy.a($$0, v, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.pw, 0.1f), emq.b, dga.px.o()), (Object)new eni(new enk(dga.pr, 1.0E-4f), emq.b, dga.a.o()), (Object)$$3, (Object)$$2))));
        qy.a($$0, w, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.pw, 0.3f), emq.b, dga.px.o()), (Object)new eni(new enk(dga.pr, 1.0E-4f), emq.b, dga.a.o()), (Object)new eni(new enk(dga.ch, 0.3f), emq.b, dga.px.o()), (Object)$$3, (Object)$$2))));
        qy.a($$0, x, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.pw, 0.4f), emq.b, dga.px.o()), (Object)new eni(new enk(dga.pr, 0.01f), emq.b, dga.px.o()), (Object)new eni(new enk(dga.pw, 1.0E-4f), emq.b, dga.a.o()), (Object)new eni(new enk(dga.pr, 1.0E-4f), emq.b, dga.a.o()), (Object)new eni(new enk(dga.ch, 0.3f), emq.b, dga.px.o()), (Object)$$3, (Object)$$2))));
        qy.a($$0, y, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.py, 0.5f), emq.b, dga.a.o()), (Object)new eni(new enk(dga.ch, 0.6f), emq.b, dga.px.o()), (Object)$$3, (Object)$$2))));
        qy.a($$0, z, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.pw, 0.3f), emq.b, dga.px.o()), (Object)new eni(new enk(dga.pr, 1.0E-4f), emq.b, dga.a.o())))));
        qy.a($$0, A, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.pw, 0.3f), emq.b, dga.px.o()), (Object)new eni(new enk(dga.pw, 0.15f), emq.b, dga.a.o()), (Object)new eni(new enk(dga.pw, 0.3f), emq.b, dga.pr.o())))));
        qy.a($$0, B, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.pw, 0.01f), emq.b, dga.a.o()), (Object)new eni(new enk(dga.pw, 0.5f), emq.b, dga.px.o()), (Object)new eni(new enk(dga.pw, 0.3f), emq.b, dga.pr.o()), (Object)$$3))));
        qy.a($$0, C, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.ch, 0.3f), emq.b, dga.px.o()), (Object)new eni(emq.b, emq.b, new emr(0.0f, 0.05f, 0, 100, ji.a.b), dga.a.o()), (Object)$$3))));
        qy.a($$0, D, (List<enq>)ImmutableList.of((Object)new emw(0.9f), (Object)new enj(awe.bP)));
        qy.a($$0, E, (List<enq>)ImmutableList.of((Object)new emw(0.1f), (Object)new enj(awe.bP)));
        qy.a($$0, F, (List<enq>)ImmutableList.of((Object)new emw(0.1f), (Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new emv(dga.R), emq.b, dga.cy.o()))), (Object)new enj(awe.bP)));
        qy.a($$0, G, (List<enq>)ImmutableList.of((Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.sW, 0.3f), emq.b, dga.tb.o()), (Object)new eni(new enk(dga.sS, 0.3f), emq.b, dga.tc.o()), (Object)new eni(new enk(dga.of, 0.05f), emq.b, dga.a.o()))), (Object)new enj(awe.bP)));
        qy.a($$0, H, (List<enq>)ImmutableList.of((Object)new emw($$1.b(awe.bV), 0.95f), (Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.sW, 0.3f), emq.b, dga.tb.o()), (Object)new eni(new enk(dga.sS, 0.3f), emq.b, dga.tc.o()), (Object)new eni(new enk(dga.of, 0.05f), emq.b, dga.a.o()))), (Object)new enj(awe.bP)));
        qy.a($$0, I, (List<enq>)ImmutableList.of((Object)new emw($$1.b(awe.bV), 0.95f), (Object)new enm((List<? extends eni>)ImmutableList.of((Object)new eni(new enk(dga.sW, 0.3f), emq.b, dga.tb.o()), (Object)new eni(new enk(dga.sS, 0.3f), emq.b, dga.tc.o()), (Object)new eni(new enk(dga.sU, 0.3f), emq.b, dga.a.o()), (Object)new eni(new enk(dga.of, 0.05f), emq.b, dga.a.o()))), (Object)new enj(awe.bP)));
        qy.a($$0, J, List.of(new enm(List.of(new eni(new enk(dga.L, 0.2f), emq.b, dga.j.o()), new eni(new enk(dga.L, 0.1f), emq.b, dga.k.o()), new eni(new enk(dga.eM, 0.1f), emq.b, dga.eL.o()))), qy.a(ern.bf, 6), qy.a(ern.bg, 3)));
        qy.a($$0, K, List.of(new enm(List.of(new eni(new enk(dga.L, 0.2f), emq.b, dga.j.o()), new eni(new enk(dga.L, 0.1f), emq.b, dga.k.o()), new eni(new enk(dga.eM, 0.1f), emq.b, dga.eL.o()))), qy.a(ern.bf, 2)));
        qy.a($$0, L, List.of(qy.a(ern.bf, 2)));
        qy.a($$0, M, List.of(new enm(List.of(new eni(new enk(dga.so, 0.1f), emq.b, (dtc)dga.sr.o().a(dhm.c, true)), new eni(new enk(dga.so, 0.33333334f), emq.b, (dtc)dga.sq.o().a(dhm.c, true)), new eni(new enk(dga.so, 0.5f), emq.b, (dtc)dga.sp.o().a(dhm.c, true)))), new enj(awe.bP)));
    }

    private static emy a(akq<erw> $$0, int $$1) {
        return new emy(new enm(List.of(new eni(new env(awe.cu), emq.b, enf.b, dga.M.o(), new enx($$0)))), bpt.a($$1));
    }
}

