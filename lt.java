/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Lifecycle
 *  com.mojang.serialization.MapCodec
 *  org.apache.commons.lang3.Validate
 *  org.slf4j.Logger
 */
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.MapCodec;
import java.util.Map;
import java.util.function.Supplier;
import org.apache.commons.lang3.Validate;
import org.slf4j.Logger;

public class lt {
    private static final Logger aB = LogUtils.getLogger();
    private static final Map<akr, Supplier<?>> aC = Maps.newLinkedHashMap();
    private static final ki<ki<?>> aD = new ju(akq.a(lu.a), Lifecycle.stable());
    public static final jh<dxz> a = lt.a(lu.G, "step", dxz::a);
    public static final jz<avo> b = lt.a(lu.al, (jz<T> $$0) -> avp.nC);
    public static final jh<epd> c = lt.b(lu.D, "empty", $$0 -> epf.a);
    public static final jz<brx> d = lt.a(lu.W, bsb::a);
    public static final jh<dfy> e = lt.b(lu.f, "air", $$0 -> dga.a);
    public static final jh<bsx<?>> f = lt.b(lu.z, "pig", $$0 -> bsx.az);
    public static final jh<cul> g = lt.b(lu.K, "air", $$0 -> cut.a);
    public static final jz<cws> h = lt.a(lu.ad, cwv::a);
    public static final jz<ll<?>> i = lt.a(lu.Y, (jz<T> $$0) -> lm.b);
    public static final jz<dqj<?>> j = lt.b(lu.h, $$0 -> dqj.a);
    public static final jz<akr> k = lt.a(lu.r, (jz<T> $$0) -> avz.E);
    public static final jh<dvz> l = lt.a(lu.o, "empty", (jz<T> $$0) -> dvz.c);
    public static final jz<eno<?>> m = lt.a(lu.ah, (jz<T> $$0) -> eno.a);
    public static final jz<eoc<?>> n = lt.a(lu.ai, (jz<T> $$0) -> eoc.b);
    public static final jz<enh<?>> o = lt.a(lu.ac, (jz<T> $$0) -> enh.a);
    public static final jz<crc<?>> p = lt.a(lu.V, (jz<T> $$0) -> crc.i);
    public static final jz<czf<?>> q = lt.a(lu.af, (jz<T> $$0) -> czf.a);
    public static final jz<cze<?>> r = lt.a(lu.ae, (jz<T> $$0) -> cze.b);
    public static final jz<bur> s = lt.a(lu.c, buw::a);
    public static final jz<dye<?>> t = lt.a(lu.ab, (jz<T> $$0) -> dye.a);
    public static final jz<io<?, ?>> u = lt.a(lu.p, ip::a);
    public static final jz<avy<?>> v = lt.a(lu.am, (jz<T> $$0) -> avz.c);
    public static final jh<cmp> w = lt.a(lu.aw, "plains", (jz<T> $$0) -> cmp.c);
    public static final jh<cmn> x = lt.a(lu.av, "none", (jz<T> $$0) -> cmn.b);
    public static final jz<cev> y = lt.a(lu.aa, cew::a);
    public static final jh<ccs<?>> z = lt.a(lu.U, "dummy", (jz<T> $$0) -> ccs.a);
    public static final jh<cdz<?>> A = lt.a(lu.ak, "dummy", (jz<T> $$0) -> cdz.a);
    public static final jz<cop> B = lt.a(lu.aj, (jz<T> $$0) -> cop.c);
    public static final jz<com> C = lt.a(lu.b, (jz<T> $$0) -> com.b);
    public static final jz<esi> D = lt.a(lu.Q, (jz<T> $$0) -> esf.b);
    public static final jz<etg<?>> E = lt.a(lu.N, (jz<T> $$0) -> eth.e);
    public static final jz<evd> F = lt.a(lu.M, (jz<T> $$0) -> eve.a);
    public static final jz<evx> G = lt.a(lu.P, (jz<T> $$0) -> evz.b);
    public static final jz<evp> H = lt.a(lu.O, (jz<T> $$0) -> evr.c);
    public static final jz<ewg> I = lt.a(lu.R, (jz<T> $$0) -> ewi.c);
    public static final jz<bpv<?>> J = lt.a(lu.C, (jz<T> $$0) -> bpv.a);
    public static final jz<bpx<?>> K = lt.a(lu.J, (jz<T> $$0) -> bpx.a);
    public static final jz<ehy<?>> L = lt.a(lu.H, (jz<T> $$0) -> ehy.a);
    public static final jz<eag<?>> M = lt.a(lu.i, (jz<T> $$0) -> eag.k);
    public static final jz<ebe<?>> N = lt.a(lu.k, (jz<T> $$0) -> ebe.a);
    public static final jz<ece<?>> O = lt.a(lu.A, (jz<T> $$0) -> ece.I);
    public static final jz<ekp<?>> P = lt.a(lu.ao, (jz<T> $$0) -> ekp.a);
    public static final jz<eki> Q = lt.a(lu.an, (jz<T> $$0) -> eki.c);
    public static final jz<eka<?>> R = lt.a(lu.as, (jz<T> $$0) -> eka.f);
    public static final jz<eiz<?>> S = lt.a(lu.Z, (jz<T> $$0) -> eiz.f);
    public static final jz<egk<?>> T = lt.a(lu.j, (jz<T> $$0) -> egk.a);
    public static final jz<efv<?>> U = lt.a(lu.E, (jz<T> $$0) -> efv.a);
    public static final jz<ehn<?>> V = lt.a(lu.au, (jz<T> $$0) -> ehn.a);
    public static final jz<egh<?>> W = lt.a(lu.ag, (jz<T> $$0) -> egh.a);
    public static final jz<ehb<?>> X = lt.a(lu.at, (jz<T> $$0) -> ehb.b);
    public static final jz<efk<?>> Y = lt.a(lu.B, (jz<T> $$0) -> efk.a);
    public static final jz<MapCodec<? extends dea>> Z = lt.a(lu.e, deb::a);
    public static final jz<MapCodec<? extends duz>> aa = lt.a(lu.n, dvb::a);
    public static final jz<MapCodec<? extends dzp.f>> ab = lt.a(lu.S, dzp.f::a);
    public static final jz<MapCodec<? extends dzp.o>> ac = lt.a(lu.T, dzp.o::a);
    public static final jz<MapCodec<? extends dyr>> ad = lt.a(lu.t, dys::a);
    public static final jz<MapCodec<? extends dfy>> ae = lt.a(lu.g, dfz::a);
    public static final jz<ens<?>> af = lt.a(lu.ar, (jz<T> $$0) -> ens.e);
    public static final jz<ela<?>> ag = lt.a(lu.ap, (jz<T> $$0) -> ela.d);
    public static final jz<MapCodec<? extends eld>> ah = lt.a(lu.aq, ele::a);
    public static final jz<cfi> ai = lt.a(lu.l, cfi::a);
    public static final jz<cfp> aj = lt.a(lu.F, cfp::a);
    public static final jz<cui> ak = lt.a(lu.I, cuk::a);
    public static final jz<dqy> al = lt.a(lu.ax, dqz::a);
    public static final jz<cta> am = lt.a(lu.q, ctb::a);
    public static final jz<aq<?>> an = lt.a(lu.aV, an::a);
    public static final jz<yq<?>> ao = lt.a(lu.ay, yr::a);
    public static final jz<csg> ap = lt.a(lu.az, csh::a);
    public static final jz<kp<?>> aq = lt.a(lu.aA, kq::a);
    public static final jz<MapCodec<? extends bw>> ar = lt.a(lu.aB, bx::a);
    public static final jz<ct.a<?>> as = lt.a(lu.aC, cu::a);
    public static final jz<eqo> at = lt.a(lu.aD, eqp::a);
    public static final jz<kp<?>> au = lt.a(lu.aE, dad::a);
    public static final jz<MapCodec<? extends daj>> av = lt.a(lu.v, daj::a);
    public static final jz<MapCodec<? extends das>> aw = lt.a(lu.u, das::a);
    public static final jz<MapCodec<? extends dat>> ax = lt.a(lu.w, dat::b);
    public static final jz<MapCodec<? extends dau>> ay = lt.a(lu.y, dau::a);
    public static final jz<MapCodec<? extends dbj>> az = lt.a(lu.x, dbk::a);
    public static final jz<? extends jz<?>> aA = aD;

    private static <T> jz<T> a(akq<? extends jz<T>> $$0, a<T> $$1) {
        return lt.a($$0, new ju($$0, Lifecycle.stable(), false), $$1);
    }

    private static <T> jz<T> b(akq<? extends jz<T>> $$0, a<T> $$1) {
        return lt.a($$0, new ju($$0, Lifecycle.stable(), true), $$1);
    }

    private static <T> jh<T> a(akq<? extends jz<T>> $$0, String $$1, a<T> $$2) {
        return lt.a($$0, new jg($$1, $$0, Lifecycle.stable(), false), $$2);
    }

    private static <T> jh<T> b(akq<? extends jz<T>> $$0, String $$1, a<T> $$2) {
        return lt.a($$0, new jg($$1, $$0, Lifecycle.stable(), true), $$2);
    }

    private static <T, R extends ki<T>> R a(akq<? extends jz<T>> $$0, R $$1, a<T> $$2) {
        akt.a(() -> "registry " + String.valueOf($$0));
        akr $$3 = $$0.a();
        aC.put($$3, () -> $$2.run($$1));
        aD.a($$0, $$1, jy.a);
        return $$1;
    }

    public static void a() {
        lt.b();
        lt.c();
        lt.a(aA);
    }

    private static void b() {
        aC.forEach(($$0, $$1) -> {
            if ($$1.get() == null) {
                aB.error("Unable to bootstrap registry '{}'", $$0);
            }
        });
    }

    private static void c() {
        aA.m();
        for (jz jz2 : aA) {
            jz2.m();
        }
    }

    private static <T extends jz<?>> void a(jz<T> $$0) {
        $$0.forEach($$1 -> {
            if ($$1.f().isEmpty()) {
                ad.b("Registry '" + String.valueOf($$0.b($$1)) + "' was empty after loading");
            }
            if ($$1 instanceof jh) {
                akr $$2 = ((jh)$$1).b();
                Validate.notNull($$1.a($$2), (String)("Missing default of DefaultedMappedRegistry: " + String.valueOf($$2)), (Object[])new Object[0]);
            }
        });
    }

    @FunctionalInterface
    static interface a<T> {
        public Object run(jz<T> var1);
    }
}

