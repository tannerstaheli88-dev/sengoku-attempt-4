/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;

public abstract class ece<FC extends eei> {
    public static final ece<eep> e = ece.a("no_op", new ecy(eep.a));
    public static final ece<efe> f = ece.a("tree", new edq(efe.a));
    public static final ece<eev> g = ece.a("flower", new edc(eev.a));
    public static final ece<eev> h = ece.a("no_bonemeal_flower", new edc(eev.a));
    public static final ece<eev> i = ece.a("random_patch", new edc(eev.a));
    public static final ece<eea> j = ece.a("block_pile", new ebm(eea.a));
    public static final ece<efd> k = ece.a("spring_feature", new edp(efd.a));
    public static final ece<eep> l = ece.a("chorus_plant", new ebp(eep.a));
    public static final ece<eew> m = ece.a("replace_single_block", new edf(eew.a));
    public static final ece<eep> n = ece.a("void_start_platform", new edv(eep.a));
    public static final ece<eep> o = ece.a("desert_well", new ebw(eep.a));
    public static final ece<ecj> p = ece.a("fossil", new eci(ecj.a));
    public static final ece<eek> q = ece.a("huge_red_mushroom", new ecp(eek.a));
    public static final ece<eek> r = ece.a("huge_brown_mushroom", new ecm(eek.a));
    public static final ece<eep> s = ece.a("ice_spike", new ecq(eep.a));
    public static final ece<eep> t = ece.a("glowstone_blob", new ecl(eep.a));
    public static final ece<eep> u = ece.a("freeze_top_layer", new edn(eep.a));
    public static final ece<eep> v = ece.a("vines", new edu(eep.a));
    public static final ece<edz> w = ece.a("block_column", new ebl(edz.a));
    public static final ece<efh> x = ece.a("vegetation_patch", new edt(efh.a));
    public static final ece<efh> y = ece.a("waterlogged_vegetation_patch", new edw(efh.a));
    public static final ece<eey> z = ece.a("root_system", new edg(eey.a));
    public static final ece<een> A = ece.a("multiface_growth", new ecw(een.a));
    public static final ece<efg> B = ece.a("underwater_magma", new eds(efg.a));
    public static final ece<eep> C = ece.a("monster_room", new ecv(eep.a));
    public static final ece<eep> D = ece.a("blue_ice", new ebn(eep.a));
    public static final ece<eeb> E = ece.a("iceberg", new ecr(eeb.a));
    public static final ece<eeb> F = ece.a("forest_rock", new ebk(eeb.a));
    public static final ece<eef> G = ece.a("disk", new ebx(eef.a));
    public static final ece<ect.a> H = ece.a("lake", new ect(ect.a.a));
    public static final ece<eeq> I = ece.a("ore", new ecz(eeq.a));
    public static final ece<eep> J = ece.a("end_platform", new ecc(eep.a));
    public static final ece<efc> K = ece.a("end_spike", new edo(efc.a));
    public static final ece<eep> L = ece.a("end_island", new ecb(eep.a));
    public static final ece<eeh> M = ece.a("end_gateway", new eca(eeh.a));
    public static final edk N = ece.a("seagrass", new edk(ees.k));
    public static final ece<eep> O = ece.a("kelp", new ecs(eep.a));
    public static final ece<eep> P = ece.a("coral_tree", new ebu(eep.a));
    public static final ece<eep> Q = ece.a("coral_mushroom", new ebt(eep.a));
    public static final ece<eep> R = ece.a("coral_claw", new ebr(eep.a));
    public static final ece<eed> S = ece.a("sea_pickle", new edj(eed.a));
    public static final ece<efa> T = ece.a("simple_block", new edl(efa.a));
    public static final ece<ees> U = ece.a("bamboo", new ebh(ees.k));
    public static final ece<ecn> V = ece.a("huge_fungus", new eco(ecn.a));
    public static final ece<eeo> W = ece.a("nether_forest_vegetation", new ecx(eeo.c));
    public static final ece<eep> X = ece.a("weeping_vines", new edx(eep.a));
    public static final ece<eff> Y = ece.a("twisting_vines", new edr(eff.a));
    public static final ece<eec> Z = ece.a("basalt_columns", new ebi(eec.a));
    public static final ece<eee> aa = ece.a("delta_feature", new ebv(eee.a));
    public static final ece<eex> ab = ece.a("netherrack_replace_blobs", new ede(eex.a));
    public static final ece<eem> ac = ece.a("fill_layer", new ech(eem.a));
    public static final ebo ad = ece.a("bonus_chest", new ebo(eep.a));
    public static final ece<eep> ae = ece.a("basalt_pillar", new ebj(eep.a));
    public static final ece<eeq> af = ece.a("scattered_ore", new edh(eeq.a));
    public static final ece<eeu> ag = ece.a("random_selector", new edd(eeu.a));
    public static final ece<efb> ah = ece.a("simple_random_selector", new edm(efb.a));
    public static final ece<eet> ai = ece.a("random_boolean_selector", new edb(eet.a));
    public static final ece<eej> aj = ece.a("geode", new eck(eej.b));
    public static final ece<eeg> ak = ece.a("dripstone_cluster", new eby(eeg.a));
    public static final ece<eel> al = ece.a("large_dripstone", new ecu(eel.a));
    public static final ece<eer> am = ece.a("pointed_dripstone", new eda(eer.a));
    public static final ece<eez> an = ece.a("sculk_patch", new edi(eez.a));
    private final MapCodec<ebq<FC, ece<FC>>> a;

    private static <C extends eei, F extends ece<C>> F a(String $$0, F $$1) {
        return (F)jz.a(lt.O, $$0, $$1);
    }

    public ece(Codec<FC> $$02) {
        this.a = $$02.fieldOf("config").xmap($$0 -> new ebq<eei, ece>(this, (eei)$$0), ebq::c);
    }

    public MapCodec<ebq<FC, ece<FC>>> a() {
        return this.a;
    }

    protected void a(dde $$0, jd $$1, dtc $$2) {
        $$0.a($$1, $$2, 3);
    }

    public static Predicate<dtc> a(awu<dfy> $$0) {
        return $$1 -> !$$1.a($$0);
    }

    protected void a(dds $$0, jd $$1, dtc $$2, Predicate<dtc> $$3) {
        if ($$3.test($$0.a_($$1))) {
            $$0.a($$1, $$2, 2);
        }
    }

    public abstract boolean a(ecg<FC> var1);

    public boolean a(FC $$0, dds $$1, duz $$2, ayw $$3, jd $$4) {
        if ($$1.f_($$4)) {
            return this.a(new ecg<FC>(Optional.empty(), $$1, $$2, $$3, $$4, $$0));
        }
        return false;
    }

    protected static boolean a(dtc $$0) {
        return $$0.a(awe.bf);
    }

    public static boolean b(dtc $$0) {
        return $$0.a(awe.ag);
    }

    public static boolean a(ddc $$0, jd $$1) {
        return $$0.a($$1, ece::b);
    }

    public static boolean a(Function<jd, dtc> $$0, jd $$1, Predicate<dtc> $$2) {
        jd.a $$3 = new jd.a();
        for (ji $$4 : ji.values()) {
            $$3.a((kh)$$1, $$4);
            if (!$$2.test($$0.apply($$3))) continue;
            return true;
        }
        return false;
    }

    public static boolean a(Function<jd, dtc> $$0, jd $$1) {
        return ece.a($$0, $$1, dtb.a::i);
    }

    protected void a(dds $$0, jd $$1) {
        jd.a $$2 = $$1.k();
        for (int $$3 = 0; $$3 < 2; ++$$3) {
            $$2.c(ji.b);
            if ($$0.a_($$2).i()) {
                return;
            }
            $$0.y($$2).e($$2);
        }
    }
}

