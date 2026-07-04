/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Sets;
import java.util.Set;
import java.util.stream.Stream;

public class fyj {
    private static final String cr = "main";
    private static final Set<fyi> cs = Sets.newHashSet();
    public static final fyi a = fyj.a("allay");
    public static final fyi b = fyj.a("armadillo");
    public static final fyi c = fyj.a("armor_stand");
    public static final fyi d = fyj.b("armor_stand");
    public static final fyi e = fyj.c("armor_stand");
    public static final fyi f = fyj.a("axolotl");
    public static final fyi g = fyj.a("banner");
    public static final fyi h = fyj.a("bat");
    public static final fyi i = fyj.a("bed_foot");
    public static final fyi j = fyj.a("bed_head");
    public static final fyi k = fyj.a("bee");
    public static final fyi l = fyj.a("bell");
    public static final fyi m = fyj.a("blaze");
    public static final fyi n = fyj.a("bogged");
    public static final fyi o = fyj.b("bogged");
    public static final fyi p = fyj.c("bogged");
    public static final fyi q = fyj.a("bogged", "outer");
    public static final fyi r = fyj.a("book");
    public static final fyi s = fyj.a("breeze");
    public static final fyi t = fyj.a("breeze_wind");
    public static final fyi u = fyj.a("cat");
    public static final fyi v = fyj.a("cat", "collar");
    public static final fyi w = fyj.a("camel");
    public static final fyi x = fyj.a("cave_spider");
    public static final fyi y = fyj.a("chest");
    public static final fyi z = fyj.a("chest_minecart");
    public static final fyi A = fyj.a("chicken");
    public static final fyi B = fyj.a("cod");
    public static final fyi C = fyj.a("command_block_minecart");
    public static final fyi D = fyj.a("conduit", "cage");
    public static final fyi E = fyj.a("conduit", "eye");
    public static final fyi F = fyj.a("conduit", "shell");
    public static final fyi G = fyj.a("conduit", "wind");
    public static final fyi H = fyj.a("cow");
    public static final fyi I = fyj.a("creeper");
    public static final fyi J = fyj.a("creeper", "armor");
    public static final fyi K = fyj.a("creeper_head");
    public static final fyi L = fyj.a("decorated_pot_base");
    public static final fyi M = fyj.a("decorated_pot_sides");
    public static final fyi N = fyj.a("dolphin");
    public static final fyi O = fyj.a("donkey");
    public static final fyi P = fyj.a("double_chest_left");
    public static final fyi Q = fyj.a("double_chest_right");
    public static final fyi R = fyj.a("dragon_skull");
    public static final fyi S = fyj.a("drowned");
    public static final fyi T = fyj.b("drowned");
    public static final fyi U = fyj.c("drowned");
    public static final fyi V = fyj.a("drowned", "outer");
    public static final fyi W = fyj.a("elder_guardian");
    public static final fyi X = fyj.a("elytra");
    public static final fyi Y = fyj.a("enderman");
    public static final fyi Z = fyj.a("endermite");
    public static final fyi aa = fyj.a("ender_dragon");
    public static final fyi ab = fyj.a("end_crystal");
    public static final fyi ac = fyj.a("evoker");
    public static final fyi ad = fyj.a("evoker_fangs");
    public static final fyi ae = fyj.a("fox");
    public static final fyi af = fyj.a("frog");
    public static final fyi ag = fyj.a("furnace_minecart");
    public static final fyi ah = fyj.a("ghast");
    public static final fyi ai = fyj.a("giant");
    public static final fyi aj = fyj.b("giant");
    public static final fyi ak = fyj.c("giant");
    public static final fyi al = fyj.a("glow_squid");
    public static final fyi am = fyj.a("goat");
    public static final fyi an = fyj.a("guardian");
    public static final fyi ao = fyj.a("hoglin");
    public static final fyi ap = fyj.a("hopper_minecart");
    public static final fyi aq = fyj.a("horse");
    public static final fyi ar = fyj.a("horse_armor");
    public static final fyi as = fyj.a("husk");
    public static final fyi at = fyj.b("husk");
    public static final fyi au = fyj.c("husk");
    public static final fyi av = fyj.a("illusioner");
    public static final fyi aw = fyj.a("iron_golem");
    public static final fyi ax = fyj.a("leash_knot");
    public static final fyi ay = fyj.a("llama");
    public static final fyi az = fyj.a("llama", "decor");
    public static final fyi aA = fyj.a("llama_spit");
    public static final fyi aB = fyj.a("magma_cube");
    public static final fyi aC = fyj.a("minecart");
    public static final fyi aD = fyj.a("mooshroom");
    public static final fyi aE = fyj.a("mule");
    public static final fyi aF = fyj.a("ocelot");
    public static final fyi aG = fyj.a("panda");
    public static final fyi aH = fyj.a("parrot");
    public static final fyi aI = fyj.a("phantom");
    public static final fyi aJ = fyj.a("pig");
    public static final fyi aK = fyj.a("piglin");
    public static final fyi aL = fyj.a("piglin_brute");
    public static final fyi aM = fyj.b("piglin_brute");
    public static final fyi aN = fyj.c("piglin_brute");
    public static final fyi aO = fyj.a("piglin_head");
    public static final fyi aP = fyj.b("piglin");
    public static final fyi aQ = fyj.c("piglin");
    public static final fyi aR = fyj.a("pig", "saddle");
    public static final fyi aS = fyj.a("pillager");
    public static final fyi aT = fyj.a("player");
    public static final fyi aU = fyj.a("player_head");
    public static final fyi aV = fyj.b("player");
    public static final fyi aW = fyj.c("player");
    public static final fyi aX = fyj.a("player_slim");
    public static final fyi aY = fyj.b("player_slim");
    public static final fyi aZ = fyj.c("player_slim");
    public static final fyi ba = fyj.a("spin_attack");
    public static final fyi bb = fyj.a("polar_bear");
    public static final fyi bc = fyj.a("pufferfish_big");
    public static final fyi bd = fyj.a("pufferfish_medium");
    public static final fyi be = fyj.a("pufferfish_small");
    public static final fyi bf = fyj.a("rabbit");
    public static final fyi bg = fyj.a("ravager");
    public static final fyi bh = fyj.a("salmon");
    public static final fyi bi = fyj.a("sheep");
    public static final fyi bj = fyj.a("sheep", "fur");
    public static final fyi bk = fyj.a("shield");
    public static final fyi bl = fyj.a("shulker");
    public static final fyi bm = fyj.a("shulker_bullet");
    public static final fyi bn = fyj.a("silverfish");
    public static final fyi bo = fyj.a("skeleton");
    public static final fyi bp = fyj.a("skeleton_horse");
    public static final fyi bq = fyj.b("skeleton");
    public static final fyi br = fyj.c("skeleton");
    public static final fyi bs = fyj.a("skeleton_skull");
    public static final fyi bt = fyj.a("slime");
    public static final fyi bu = fyj.a("slime", "outer");
    public static final fyi bv = fyj.a("sniffer");
    public static final fyi bw = fyj.a("snow_golem");
    public static final fyi bx = fyj.a("spawner_minecart");
    public static final fyi by = fyj.a("spider");
    public static final fyi bz = fyj.a("squid");
    public static final fyi bA = fyj.a("stray");
    public static final fyi bB = fyj.b("stray");
    public static final fyi bC = fyj.c("stray");
    public static final fyi bD = fyj.a("stray", "outer");
    public static final fyi bE = fyj.a("strider");
    public static final fyi bF = fyj.a("strider", "saddle");
    public static final fyi bG = fyj.a("tadpole");
    public static final fyi bH = fyj.a("tnt_minecart");
    public static final fyi bI = fyj.a("trader_llama");
    public static final fyi bJ = fyj.a("trident");
    public static final fyi bK = fyj.a("tropical_fish_large");
    public static final fyi bL = fyj.a("tropical_fish_large", "pattern");
    public static final fyi bM = fyj.a("tropical_fish_small");
    public static final fyi bN = fyj.a("tropical_fish_small", "pattern");
    public static final fyi bO = fyj.a("turtle");
    public static final fyi bP = fyj.a("vex");
    public static final fyi bQ = fyj.a("villager");
    public static final fyi bR = fyj.a("vindicator");
    public static final fyi bS = fyj.a("warden");
    public static final fyi bT = fyj.a("wandering_trader");
    public static final fyi bU = fyj.a("wind_charge");
    public static final fyi bV = fyj.a("witch");
    public static final fyi bW = fyj.a("wither");
    public static final fyi bX = fyj.a("wither", "armor");
    public static final fyi bY = fyj.a("wither_skeleton");
    public static final fyi bZ = fyj.b("wither_skeleton");
    public static final fyi ca = fyj.c("wither_skeleton");
    public static final fyi cb = fyj.a("wither_skeleton_skull");
    public static final fyi cc = fyj.a("wither_skull");
    public static final fyi cd = fyj.a("wolf");
    public static final fyi ce = fyj.a("wolf_armor");
    public static final fyi cf = fyj.a("zoglin");
    public static final fyi cg = fyj.a("zombie");
    public static final fyi ch = fyj.a("zombie_head");
    public static final fyi ci = fyj.a("zombie_horse");
    public static final fyi cj = fyj.b("zombie");
    public static final fyi ck = fyj.c("zombie");
    public static final fyi cl = fyj.a("zombie_villager");
    public static final fyi cm = fyj.b("zombie_villager");
    public static final fyi cn = fyj.c("zombie_villager");
    public static final fyi co = fyj.a("zombified_piglin");
    public static final fyi cp = fyj.b("zombified_piglin");
    public static final fyi cq = fyj.c("zombified_piglin");

    private static fyi a(String $$0) {
        return fyj.a($$0, cr);
    }

    private static fyi a(String $$0, String $$1) {
        fyi $$2 = fyj.b($$0, $$1);
        if (!cs.add($$2)) {
            throw new IllegalStateException("Duplicate registration for " + String.valueOf($$2));
        }
        return $$2;
    }

    private static fyi b(String $$0, String $$1) {
        return new fyi(akr.b($$0), $$1);
    }

    private static fyi b(String $$0) {
        return fyj.a($$0, "inner_armor");
    }

    private static fyi c(String $$0) {
        return fyj.a($$0, "outer_armor");
    }

    public static fyi a(cov.b $$0) {
        return fyj.b("raft/" + $$0.a(), cr);
    }

    public static fyi b(cov.b $$0) {
        return fyj.b("chest_raft/" + $$0.a(), cr);
    }

    public static fyi c(cov.b $$0) {
        return fyj.b("boat/" + $$0.a(), cr);
    }

    public static fyi d(cov.b $$0) {
        return fyj.b("chest_boat/" + $$0.a(), cr);
    }

    public static fyi a(dup $$0) {
        return fyj.b("sign/" + $$0.b(), cr);
    }

    public static fyi b(dup $$0) {
        return fyj.b("hanging_sign/" + $$0.b(), cr);
    }

    public static Stream<fyi> a() {
        return cs.stream();
    }
}

