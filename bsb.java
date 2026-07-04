/*
 * Decompiled with CFR 0.152.
 */
public class bsb {
    private static final int N = 22;
    public static final jm<brx> a = bsb.a("speed", new brx(bry.a, 3402751).a(buw.v, akr.b("effect.speed"), 0.2f, buu.a.c));
    public static final jm<brx> b = bsb.a("slowness", new brx(bry.b, 9154528).a(buw.v, akr.b("effect.slowness"), -0.15f, buu.a.c));
    public static final jm<brx> c = bsb.a("haste", new brx(bry.a, 14270531).a(buw.e, akr.b("effect.haste"), 0.1f, buu.a.c));
    public static final jm<brx> d = bsb.a("mining_fatigue", new brx(bry.b, 4866583).a(buw.e, akr.b("effect.mining_fatigue"), -0.1f, buu.a.c));
    public static final jm<brx> e = bsb.a("strength", new brx(bry.a, 16762624).a(buw.c, akr.b("effect.strength"), 3.0, buu.a.a));
    public static final jm<brx> f = bsb.a("instant_health", new brt(bry.a, 16262179, false));
    public static final jm<brx> g = bsb.a("instant_damage", new brt(bry.b, 11101546, true));
    public static final jm<brx> h = bsb.a("jump_boost", new brx(bry.a, 16646020).a(buw.x, akr.b("effect.jump_boost"), 1.0, buu.a.a));
    public static final jm<brx> i = bsb.a("nausea", new brx(bry.b, 5578058));
    public static final jm<brx> j = bsb.a("regeneration", new bsf(bry.a, 13458603));
    public static final jm<brx> k = bsb.a("resistance", new brx(bry.a, 9520880));
    public static final jm<brx> l = bsb.a("fire_resistance", new brx(bry.a, 0xFF9900));
    public static final jm<brx> m = bsb.a("water_breathing", new brx(bry.a, 10017472));
    public static final jm<brx> n = bsb.a("invisibility", new brx(bry.a, 0xF6F6F6));
    public static final jm<brx> o = bsb.a("blindness", new brx(bry.b, 2039587));
    public static final jm<brx> p = bsb.a("night_vision", new brx(bry.a, 12779366));
    public static final jm<brx> q = bsb.a("hunger", new bru(bry.b, 5797459));
    public static final jm<brx> r = bsb.a("weakness", new brx(bry.b, 0x484D48).a(buw.c, akr.b("effect.weakness"), -4.0, buu.a.a));
    public static final jm<brx> s = bsb.a("poison", new bsd(bry.b, 8889187));
    public static final jm<brx> t = bsb.a("wither", new bsj(bry.b, 7561558));
    public static final jm<brx> u = bsb.a("health_boost", new brx(bry.a, 16284963).a(buw.s, akr.b("effect.health_boost"), 4.0, buu.a.a));
    public static final jm<brx> v = bsb.a("absorption", new brr(bry.a, 0x2552A5).a(buw.r, akr.b("effect.absorption"), 4.0, buu.a.a));
    public static final jm<brx> w = bsb.a("saturation", new bsg(bry.a, 16262179));
    public static final jm<brx> x = bsb.a("glowing", new brx(bry.c, 9740385));
    public static final jm<brx> y = bsb.a("levitation", new brx(bry.b, 0xCEFFFF));
    public static final jm<brx> z = bsb.a("luck", new brx(bry.a, 5882118).a(buw.q, akr.b("effect.luck"), 1.0, buu.a.a));
    public static final jm<brx> A = bsb.a("unluck", new brx(bry.b, 12624973).a(buw.q, akr.b("effect.unluck"), -1.0, buu.a.a));
    public static final jm<brx> B = bsb.a("slow_falling", new brx(bry.a, 15978425));
    public static final jm<brx> C = bsb.a("conduit_power", new brx(bry.a, 1950417));
    public static final jm<brx> D = bsb.a("dolphins_grace", new brx(bry.a, 8954814));
    public static final jm<brx> E = bsb.a("bad_omen", new brs(bry.c, 745784).a(avp.DQ));
    public static final jm<brx> F = bsb.a("hero_of_the_village", new brx(bry.a, 0x44FF44));
    public static final jm<brx> G = bsb.a("darkness", new brx(bry.b, 2696993).a(22));
    public static final jm<brx> H = bsb.a("trial_omen", new brx(bry.c, 0x16A6A6, lm.be).a(avp.DR));
    public static final jm<brx> I = bsb.a("raid_omen", new bse(bry.c, 14565464, lm.bd).a(avp.DS));
    public static final jm<brx> J = bsb.a("wind_charged", new bsi(bry.b, 12438015));
    public static final jm<brx> K = bsb.a("weaving", new bsh(bry.b, 7891290, $$0 -> ayo.b($$0, 2, 3)));
    public static final jm<brx> L = bsb.a("oozing", new bsc(bry.b, 10092451, $$0 -> 2));
    public static final jm<brx> M = bsb.a("infested", new brv(bry.b, 9214860, 0.1f, $$0 -> ayo.b($$0, 1, 2)));

    private static jm<brx> a(String $$0, brx $$1) {
        return jz.b(lt.d, akr.b($$0), $$1);
    }

    public static jm<brx> a(jz<brx> $$0) {
        return a;
    }
}

