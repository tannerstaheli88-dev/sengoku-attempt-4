/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.function.Function;

public class lm {
    public static final lq a = lm.a("angry_villager", false);
    public static final ll<le> b = lm.a("block", false, le::a, le::b);
    public static final ll<le> c = lm.a("block_marker", true, le::a, le::b);
    public static final lq d = lm.a("bubble", false);
    public static final lq e = lm.a("cloud", false);
    public static final lq f = lm.a("crit", false);
    public static final lq g = lm.a("damage_indicator", true);
    public static final lq h = lm.a("dragon_breath", false);
    public static final lq i = lm.a("dripping_lava", false);
    public static final lq j = lm.a("falling_lava", false);
    public static final lq k = lm.a("landing_lava", false);
    public static final lq l = lm.a("dripping_water", false);
    public static final lq m = lm.a("falling_water", false);
    public static final ll<lh> n = lm.a("dust", false, $$0 -> lh.c, $$0 -> lh.d);
    public static final ll<lg> o = lm.a("dust_color_transition", false, $$0 -> lg.c, $$0 -> lg.d);
    public static final lq p = lm.a("effect", false);
    public static final lq q = lm.a("elder_guardian", true);
    public static final lq r = lm.a("enchanted_hit", false);
    public static final lq s = lm.a("enchant", false);
    public static final lq t = lm.a("end_rod", false);
    public static final ll<lf> u = lm.a("entity_effect", false, lf::a, lf::b);
    public static final lq v = lm.a("explosion_emitter", true);
    public static final lq w = lm.a("explosion", true);
    public static final lq x = lm.a("gust", true);
    public static final lq y = lm.a("small_gust", false);
    public static final lq z = lm.a("gust_emitter_large", true);
    public static final lq A = lm.a("gust_emitter_small", true);
    public static final lq B = lm.a("sonic_boom", true);
    public static final ll<le> C = lm.a("falling_dust", false, le::a, le::b);
    public static final lq D = lm.a("firework", false);
    public static final lq E = lm.a("fishing", false);
    public static final lq F = lm.a("flame", false);
    public static final lq G = lm.a("infested", false);
    public static final lq H = lm.a("cherry_leaves", false);
    public static final lq I = lm.a("sculk_soul", false);
    public static final ll<lo> J = lm.a("sculk_charge", true, $$0 -> lo.a, $$0 -> lo.b);
    public static final lq K = lm.a("sculk_charge_pop", true);
    public static final lq L = lm.a("soul_fire_flame", false);
    public static final lq M = lm.a("soul", false);
    public static final lq N = lm.a("flash", false);
    public static final lq O = lm.a("happy_villager", false);
    public static final lq P = lm.a("composter", false);
    public static final lq Q = lm.a("heart", false);
    public static final lq R = lm.a("instant_effect", false);
    public static final ll<li> S = lm.a("item", false, li::a, li::b);
    public static final ll<lr> T = lm.a("vibration", true, $$0 -> lr.a, $$0 -> lr.b);
    public static final lq U = lm.a("item_slime", false);
    public static final lq V = lm.a("item_cobweb", false);
    public static final lq W = lm.a("item_snowball", false);
    public static final lq X = lm.a("large_smoke", false);
    public static final lq Y = lm.a("lava", false);
    public static final lq Z = lm.a("mycelium", false);
    public static final lq aa = lm.a("note", false);
    public static final lq ab = lm.a("poof", true);
    public static final lq ac = lm.a("portal", false);
    public static final lq ad = lm.a("rain", false);
    public static final lq ae = lm.a("smoke", false);
    public static final lq af = lm.a("white_smoke", false);
    public static final lq ag = lm.a("sneeze", false);
    public static final lq ah = lm.a("spit", true);
    public static final lq ai = lm.a("squid_ink", true);
    public static final lq aj = lm.a("sweep_attack", true);
    public static final lq ak = lm.a("totem_of_undying", false);
    public static final lq al = lm.a("underwater", false);
    public static final lq am = lm.a("splash", false);
    public static final lq an = lm.a("witch", false);
    public static final lq ao = lm.a("bubble_pop", false);
    public static final lq ap = lm.a("current_down", false);
    public static final lq aq = lm.a("bubble_column_up", false);
    public static final lq ar = lm.a("nautilus", false);
    public static final lq as = lm.a("dolphin", false);
    public static final lq at = lm.a("campfire_cosy_smoke", true);
    public static final lq au = lm.a("campfire_signal_smoke", true);
    public static final lq av = lm.a("dripping_honey", false);
    public static final lq aw = lm.a("falling_honey", false);
    public static final lq ax = lm.a("landing_honey", false);
    public static final lq ay = lm.a("falling_nectar", false);
    public static final lq az = lm.a("falling_spore_blossom", false);
    public static final lq aA = lm.a("ash", false);
    public static final lq aB = lm.a("crimson_spore", false);
    public static final lq aC = lm.a("warped_spore", false);
    public static final lq aD = lm.a("spore_blossom_air", false);
    public static final lq aE = lm.a("dripping_obsidian_tear", false);
    public static final lq aF = lm.a("falling_obsidian_tear", false);
    public static final lq aG = lm.a("landing_obsidian_tear", false);
    public static final lq aH = lm.a("reverse_portal", false);
    public static final lq aI = lm.a("white_ash", false);
    public static final lq aJ = lm.a("small_flame", false);
    public static final lq aK = lm.a("snowflake", false);
    public static final lq aL = lm.a("dripping_dripstone_lava", false);
    public static final lq aM = lm.a("falling_dripstone_lava", false);
    public static final lq aN = lm.a("dripping_dripstone_water", false);
    public static final lq aO = lm.a("falling_dripstone_water", false);
    public static final lq aP = lm.a("glow_squid_ink", true);
    public static final lq aQ = lm.a("glow", true);
    public static final lq aR = lm.a("wax_on", true);
    public static final lq aS = lm.a("wax_off", true);
    public static final lq aT = lm.a("electric_spark", true);
    public static final lq aU = lm.a("scrape", true);
    public static final ll<lp> aV = lm.a("shriek", false, $$0 -> lp.a, $$0 -> lp.b);
    public static final lq aW = lm.a("egg_crack", false);
    public static final lq aX = lm.a("dust_plume", false);
    public static final lq aY = lm.a("trial_spawner_detection", true);
    public static final lq aZ = lm.a("trial_spawner_detection_ominous", true);
    public static final lq ba = lm.a("vault_connection", true);
    public static final ll<le> bb = lm.a("dust_pillar", false, le::a, le::b);
    public static final lq bc = lm.a("ominous_spawning", true);
    public static final lq bd = lm.a("raid_omen", false);
    public static final lq be = lm.a("trial_omen", false);
    public static final Codec<lk> bf = lt.i.r().dispatch("type", lk::a, ll::c);
    public static final yx<wk, lk> bg = yv.a(lu.Y).b(lk::a, ll::d);

    private static lq a(String $$0, boolean $$1) {
        return jz.a(lt.i, $$0, new lq($$1));
    }

    private static <T extends lk> ll<T> a(String $$0, boolean $$1, final Function<ll<T>, MapCodec<T>> $$2, final Function<ll<T>, yx<? super wk, T>> $$3) {
        return jz.a(lt.i, $$0, new ll<T>($$1){

            @Override
            public MapCodec<T> c() {
                return (MapCodec)$$2.apply(this);
            }

            @Override
            public yx<? super wk, T> d() {
                return (yx)$$3.apply(this);
            }
        });
    }
}

