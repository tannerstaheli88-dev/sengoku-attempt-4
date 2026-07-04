/*
 * Decompiled with CFR 0.152.
 */
public class eqp {
    private static final int J = 12741452;
    public static final jm<eqo> a = eqp.a("player", "player", false, true);
    public static final jm<eqo> b = eqp.a("frame", "frame", true, true);
    public static final jm<eqo> c = eqp.a("red_marker", "red_marker", false, true);
    public static final jm<eqo> d = eqp.a("blue_marker", "blue_marker", false, true);
    public static final jm<eqo> e = eqp.a("target_x", "target_x", true, false);
    public static final jm<eqo> f = eqp.a("target_point", "target_point", true, false);
    public static final jm<eqo> g = eqp.a("player_off_map", "player_off_map", false, true);
    public static final jm<eqo> h = eqp.a("player_off_limits", "player_off_limits", false, true);
    public static final jm<eqo> i = eqp.a("mansion", "woodland_mansion", true, 5393476, false, true);
    public static final jm<eqo> j = eqp.a("monument", "ocean_monument", true, 3830373, false, true);
    public static final jm<eqo> k = eqp.a("banner_white", "white_banner", true, true);
    public static final jm<eqo> l = eqp.a("banner_orange", "orange_banner", true, true);
    public static final jm<eqo> m = eqp.a("banner_magenta", "magenta_banner", true, true);
    public static final jm<eqo> n = eqp.a("banner_light_blue", "light_blue_banner", true, true);
    public static final jm<eqo> o = eqp.a("banner_yellow", "yellow_banner", true, true);
    public static final jm<eqo> p = eqp.a("banner_lime", "lime_banner", true, true);
    public static final jm<eqo> q = eqp.a("banner_pink", "pink_banner", true, true);
    public static final jm<eqo> r = eqp.a("banner_gray", "gray_banner", true, true);
    public static final jm<eqo> s = eqp.a("banner_light_gray", "light_gray_banner", true, true);
    public static final jm<eqo> t = eqp.a("banner_cyan", "cyan_banner", true, true);
    public static final jm<eqo> u = eqp.a("banner_purple", "purple_banner", true, true);
    public static final jm<eqo> v = eqp.a("banner_blue", "blue_banner", true, true);
    public static final jm<eqo> w = eqp.a("banner_brown", "brown_banner", true, true);
    public static final jm<eqo> x = eqp.a("banner_green", "green_banner", true, true);
    public static final jm<eqo> y = eqp.a("banner_red", "red_banner", true, true);
    public static final jm<eqo> z = eqp.a("banner_black", "black_banner", true, true);
    public static final jm<eqo> A = eqp.a("red_x", "red_x", true, false);
    public static final jm<eqo> B = eqp.a("village_desert", "desert_village", true, epi.w.ak, false, true);
    public static final jm<eqo> C = eqp.a("village_plains", "plains_village", true, epi.w.ak, false, true);
    public static final jm<eqo> D = eqp.a("village_savanna", "savanna_village", true, epi.w.ak, false, true);
    public static final jm<eqo> E = eqp.a("village_snowy", "snowy_village", true, epi.w.ak, false, true);
    public static final jm<eqo> F = eqp.a("village_taiga", "taiga_village", true, epi.w.ak, false, true);
    public static final jm<eqo> G = eqp.a("jungle_temple", "jungle_temple", true, epi.w.ak, false, true);
    public static final jm<eqo> H = eqp.a("swamp_hut", "swamp_hut", true, epi.w.ak, false, true);
    public static final jm<eqo> I = eqp.a("trial_chambers", "trial_chambers", true, 12741452, false, true);

    public static jm<eqo> a(jz<eqo> $$0) {
        return a;
    }

    private static jm<eqo> a(String $$0, String $$1, boolean $$2, boolean $$3) {
        return eqp.a($$0, $$1, $$2, -1, $$3, false);
    }

    private static jm<eqo> a(String $$0, String $$1, boolean $$2, int $$3, boolean $$4, boolean $$5) {
        akq<eqo> $$6 = akq.a(lu.aD, akr.b($$0));
        eqo $$7 = new eqo(akr.b($$1), $$2, $$3, $$5, $$4);
        return jz.b(lt.at, $$6, $$7);
    }
}

