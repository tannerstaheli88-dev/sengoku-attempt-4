/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.mojang.serialization.Codec
 */
import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Codec;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public class ccs<U> {
    public static final ccs<Void> a = ccs.a("dummy");
    public static final ccs<jl> b = ccs.a("home", jl.b);
    public static final ccs<jl> c = ccs.a("job_site", jl.b);
    public static final ccs<jl> d = ccs.a("potential_job_site", jl.b);
    public static final ccs<jl> e = ccs.a("meeting_point", jl.b);
    public static final ccs<List<jl>> f = ccs.a("secondary_job_site");
    public static final ccs<List<btn>> g = ccs.a("mobs");
    public static final ccs<ccu> h = ccs.a("visible_mobs");
    public static final ccs<List<btn>> i = ccs.a("visible_villager_babies");
    public static final ccs<List<cmx>> j = ccs.a("nearest_players");
    public static final ccs<cmx> k = ccs.a("nearest_visible_player");
    public static final ccs<cmx> l = ccs.a("nearest_visible_targetable_player");
    public static final ccs<ccv> m = ccs.a("walk_target");
    public static final ccs<bwv> n = ccs.a("look_target");
    public static final ccs<btn> o = ccs.a("attack_target");
    public static final ccs<Boolean> p = ccs.a("attack_cooling_down");
    public static final ccs<btn> q = ccs.a("interaction_target");
    public static final ccs<bsl> r = ccs.a("breed_target");
    public static final ccs<bsr> s = ccs.a("ride_target");
    public static final ccs<eps> t = ccs.a("path");
    public static final ccs<List<jl>> u = ccs.a("interactable_doors");
    public static final ccs<Set<jl>> v = ccs.a("doors_to_close");
    public static final ccs<jd> w = ccs.a("nearest_bed");
    public static final ccs<brk> x = ccs.a("hurt_by");
    public static final ccs<btn> y = ccs.a("hurt_by_entity");
    public static final ccs<btn> z = ccs.a("avoid_target");
    public static final ccs<btn> A = ccs.a("nearest_hostile");
    public static final ccs<btn> B = ccs.a("nearest_attackable");
    public static final ccs<jl> C = ccs.a("hiding_place");
    public static final ccs<Long> D = ccs.a("heard_bell_time");
    public static final ccs<Long> E = ccs.a("cant_reach_walk_target_since");
    public static final ccs<Boolean> F = ccs.a("golem_detected_recently", Codec.BOOL);
    public static final ccs<Boolean> G = ccs.a("danger_detected_recently", Codec.BOOL);
    public static final ccs<Long> H = ccs.a("last_slept", Codec.LONG);
    public static final ccs<Long> I = ccs.a("last_woken", Codec.LONG);
    public static final ccs<Long> J = ccs.a("last_worked_at_poi", Codec.LONG);
    public static final ccs<bsl> K = ccs.a("nearest_visible_adult");
    public static final ccs<cjh> L = ccs.a("nearest_visible_wanted_item");
    public static final ccs<btp> M = ccs.a("nearest_visible_nemesis");
    public static final ccs<Integer> N = ccs.a("play_dead_ticks", Codec.INT);
    public static final ccs<cmx> O = ccs.a("tempting_player");
    public static final ccs<Integer> P = ccs.a("temptation_cooldown_ticks", Codec.INT);
    public static final ccs<Integer> Q = ccs.a("gaze_cooldown_ticks", Codec.INT);
    public static final ccs<Boolean> R = ccs.a("is_tempted", Codec.BOOL);
    public static final ccs<Integer> S = ccs.a("long_jump_cooling_down", Codec.INT);
    public static final ccs<Boolean> T = ccs.a("long_jump_mid_jump");
    public static final ccs<Boolean> U = ccs.a("has_hunting_cooldown", Codec.BOOL);
    public static final ccs<Integer> V = ccs.a("ram_cooldown_ticks", Codec.INT);
    public static final ccs<exc> W = ccs.a("ram_target");
    public static final ccs<azs> X = ccs.a("is_in_water", azs.b);
    public static final ccs<azs> Y = ccs.a("is_pregnant", azs.b);
    public static final ccs<Boolean> Z = ccs.a("is_panicking", Codec.BOOL);
    public static final ccs<List<UUID>> aa = ccs.a("unreachable_tongue_targets");
    public static final ccs<UUID> ab = ccs.a("angry_at", kg.a);
    public static final ccs<Boolean> ac = ccs.a("universal_anger", Codec.BOOL);
    public static final ccs<Boolean> ad = ccs.a("admiring_item", Codec.BOOL);
    public static final ccs<Integer> ae = ccs.a("time_trying_to_reach_admire_item");
    public static final ccs<Boolean> af = ccs.a("disable_walk_to_admire_item");
    public static final ccs<Boolean> ag = ccs.a("admiring_disabled", Codec.BOOL);
    public static final ccs<Boolean> ah = ccs.a("hunted_recently", Codec.BOOL);
    public static final ccs<jd> ai = ccs.a("celebrate_location");
    public static final ccs<Boolean> aj = ccs.a("dancing");
    public static final ccs<clh> ak = ccs.a("nearest_visible_huntable_hoglin");
    public static final ccs<clh> al = ccs.a("nearest_visible_baby_hoglin");
    public static final ccs<cmx> am = ccs.a("nearest_targetable_player_not_wearing_gold");
    public static final ccs<List<clm>> an = ccs.a("nearby_adult_piglins");
    public static final ccs<List<clm>> ao = ccs.a("nearest_visible_adult_piglins");
    public static final ccs<List<clh>> ap = ccs.a("nearest_visible_adult_hoglins");
    public static final ccs<clm> aq = ccs.a("nearest_visible_adult_piglin");
    public static final ccs<btn> ar = ccs.a("nearest_visible_zombified");
    public static final ccs<Integer> as = ccs.a("visible_adult_piglin_count");
    public static final ccs<Integer> at = ccs.a("visible_adult_hoglin_count");
    public static final ccs<cmx> au = ccs.a("nearest_player_holding_wanted_item");
    public static final ccs<Boolean> av = ccs.a("ate_recently");
    public static final ccs<jd> aw = ccs.a("nearest_repellent");
    public static final ccs<Boolean> ax = ccs.a("pacified");
    public static final ccs<btn> ay = ccs.a("roar_target");
    public static final ccs<jd> az = ccs.a("disturbance_location");
    public static final ccs<azs> aA = ccs.a("recent_projectile", azs.b);
    public static final ccs<azs> aB = ccs.a("is_sniffing", azs.b);
    public static final ccs<azs> aC = ccs.a("is_emerging", azs.b);
    public static final ccs<azs> aD = ccs.a("roar_sound_delay", azs.b);
    public static final ccs<azs> aE = ccs.a("dig_cooldown", azs.b);
    public static final ccs<azs> aF = ccs.a("roar_sound_cooldown", azs.b);
    public static final ccs<azs> aG = ccs.a("sniff_cooldown", azs.b);
    public static final ccs<azs> aH = ccs.a("touch_cooldown", azs.b);
    public static final ccs<azs> aI = ccs.a("vibration_cooldown", azs.b);
    public static final ccs<azs> aJ = ccs.a("sonic_boom_cooldown", azs.b);
    public static final ccs<azs> aK = ccs.a("sonic_boom_sound_cooldown", azs.b);
    public static final ccs<azs> aL = ccs.a("sonic_boom_sound_delay", azs.b);
    public static final ccs<UUID> aM = ccs.a("liked_player", kg.a);
    public static final ccs<jl> aN = ccs.a("liked_noteblock", jl.b);
    public static final ccs<Integer> aO = ccs.a("liked_noteblock_cooldown_ticks", Codec.INT);
    public static final ccs<Integer> aP = ccs.a("item_pickup_cooldown_ticks", Codec.INT);
    public static final ccs<List<jl>> aQ = ccs.a("sniffer_explored_positions", Codec.list(jl.b));
    public static final ccs<jd> aR = ccs.a("sniffer_sniffing_target");
    public static final ccs<Boolean> aS = ccs.a("sniffer_digging");
    public static final ccs<Boolean> aT = ccs.a("sniffer_happy");
    public static final ccs<azs> aU = ccs.a("breeze_jump_cooldown", azs.b);
    public static final ccs<azs> aV = ccs.a("breeze_shoot", azs.b);
    public static final ccs<azs> aW = ccs.a("breeze_shoot_charging", azs.b);
    public static final ccs<azs> aX = ccs.a("breeze_shoot_recover", azs.b);
    public static final ccs<azs> aY = ccs.a("breeze_shoot_cooldown", azs.b);
    public static final ccs<azs> aZ = ccs.a("breeze_jump_inhaling", azs.b);
    public static final ccs<jd> ba = ccs.a("breeze_jump_target", jd.a);
    public static final ccs<azs> bb = ccs.a("breeze_leaving_water", azs.b);
    private final Optional<Codec<ccr<U>>> bc;

    @VisibleForTesting
    public ccs(Optional<Codec<U>> $$0) {
        this.bc = $$0.map(ccr::a);
    }

    public String toString() {
        return lt.z.b(this).toString();
    }

    public Optional<Codec<ccr<U>>> a() {
        return this.bc;
    }

    private static <U> ccs<U> a(String $$0, Codec<U> $$1) {
        return jz.a(lt.z, akr.b($$0), new ccs<U>(Optional.of($$1)));
    }

    private static <U> ccs<U> a(String $$0) {
        return jz.a(lt.z, akr.b($$0), new ccs<U>(Optional.empty()));
    }
}

