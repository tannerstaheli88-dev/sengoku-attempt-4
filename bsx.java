/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.logging.LogUtils;
import java.util.List;
import java.util.Optional;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;

public class bsx<T extends bsr>
implements cpi,
dxn<bsr, T> {
    private static final Logger bB = LogUtils.getLogger();
    private final jm.c<bsx<?>> bC = lt.f.f(this);
    private static final float bD = 1.3964844f;
    private static final int bE = 10;
    public static final bsx<cgk> a = bsx.a("allay", bsx$a.a(cgk::new, btq.b).a(0.35f, 0.6f).b(0.36f).c(0.04f).a(8).b(2));
    public static final bsx<bsn> b = bsx.a("area_effect_cloud", bsx$a.a(bsn::new, btq.h).c().a(6.0f, 0.5f).a(10).b(Integer.MAX_VALUE));
    public static final bsx<cgn> c = bsx.a("armadillo", bsx$a.a(cgn::new, btq.b).a(0.7f, 0.65f).b(0.26f).a(10));
    public static final bsx<ciw> d = bsx.a("armor_stand", bsx$a.a(ciw::new, btq.h).a(0.5f, 1.975f).b(1.7775f).a(10));
    public static final bsx<cnf> e = bsx.a("arrow", bsx$a.a(cnf::new, btq.h).a(0.5f, 0.5f).b(0.13f).a(4).b(20));
    public static final bsx<cgq> f = bsx.a("axolotl", bsx$a.a(cgq::new, btq.d).a(0.75f, 0.42f).b(0.2751f).a(10));
    public static final bsx<cez> g = bsx.a("bat", bsx$a.a(cez::new, btq.c).a(0.5f, 0.9f).b(0.45f).a(5));
    public static final bsx<cff> h = bsx.a("bee", bsx$a.a(cff::new, btq.b).a(0.7f, 0.6f).b(0.3f).a(8));
    public static final bsx<cjm> i = bsx.a("blaze", bsx$a.a(cjm::new, btq.a).c().a(0.6f, 1.8f).a(8));
    public static final bsx<bsq.b> j = bsx.a("block_display", bsx$a.a(bsq.b::new, btq.h).a(0.0f, 0.0f).a(10).b(1));
    public static final bsx<cov> k = bsx.a("boat", bsx$a.a(cov::new, btq.h).a(1.375f, 0.5625f).b(0.5625f).a(10));
    public static final bsx<cjn> l = bsx.a("bogged", bsx$a.a(cjn::new, btq.a).a(0.6f, 1.99f).b(1.74f).c(-0.7f).a(8));
    public static final bsx<ckz> m = bsx.a("breeze", bsx$a.a(ckz::new, btq.a).a(0.6f, 1.77f).b(1.3452f).a(10));
    public static final bsx<cog> n = bsx.a("breeze_wind_charge", bsx$a.a(cog::new, btq.h).a(0.3125f, 0.3125f).b(0.0f).a(4).b(10));
    public static final bsx<cgv> o = bsx.a("camel", bsx$a.a(cgv::new, btq.b).a(1.7f, 2.375f).b(2.275f).a(10));
    public static final bsx<cfh> p = bsx.a("cat", bsx$a.a(cfh::new, btq.b).a(0.6f, 0.7f).b(0.35f).a(new float[]{0.5125f}).a(8));
    public static final bsx<cjo> q = bsx.a("cave_spider", bsx$a.a(cjo::new, btq.a).a(0.7f, 0.5f).b(0.45f).a(8));
    public static final bsx<cow> r = bsx.a("chest_boat", bsx$a.a(cow::new, btq.h).a(1.375f, 0.5625f).b(0.5625f).a(10));
    public static final bsx<cpa> s = bsx.a("chest_minecart", bsx$a.a(cpa::new, btq.h).a(0.98f, 0.7f).a(new float[]{0.1875f}).a(8));
    public static final bsx<cfj> t = bsx.a("chicken", bsx$a.a(cfj::new, btq.b).a(0.4f, 0.7f).b(0.644f).a(new exc[]{new exc(0.0, 0.7, -0.1)}).a(10));
    public static final bsx<cfk> u = bsx.a("cod", bsx$a.a(cfk::new, btq.g).a(0.5f, 0.3f).b(0.195f).a(4));
    public static final bsx<cpb> v = bsx.a("command_block_minecart", bsx$a.a(cpb::new, btq.h).a(0.98f, 0.7f).a(new float[]{0.1875f}).a(8));
    public static final bsx<cfl> w = bsx.a("cow", bsx$a.a(cfl::new, btq.b).a(0.9f, 1.4f).b(1.3f).a(new float[]{1.36875f}).a(10));
    public static final bsx<cjp> x = bsx.a("creeper", bsx$a.a(cjp::new, btq.a).a(0.6f, 1.7f).a(8));
    public static final bsx<cfm> y = bsx.a("dolphin", bsx$a.a(cfm::new, btq.f).a(0.9f, 0.6f).b(0.3f));
    public static final bsx<chj> z = bsx.a("donkey", bsx$a.a(chj::new, btq.b).a(1.3964844f, 1.5f).b(1.425f).a(new float[]{1.1125f}).a(10));
    public static final bsx<cng> A = bsx.a("dragon_fireball", bsx$a.a(cng::new, btq.h).a(1.0f, 1.0f).a(4).b(10));
    public static final bsx<cjr> B = bsx.a("drowned", bsx$a.a(cjr::new, btq.a).a(0.6f, 1.95f).b(1.74f).a(new float[]{2.0125f}).c(-0.7f).a(8));
    public static final bsx<cny> C = bsx.a("egg", bsx$a.a(cny::new, btq.h).a(0.25f, 0.25f).a(4).b(10));
    public static final bsx<cjs> D = bsx.a("elder_guardian", bsx$a.a(cjs::new, btq.a).a(1.9975f, 1.9975f).b(0.99875f).a(new float[]{2.350625f}).a(10));
    public static final bsx<chz> E = bsx.a("end_crystal", bsx$a.a(chz::new, btq.h).c().a(2.0f, 2.0f).a(16).b(Integer.MAX_VALUE));
    public static final bsx<cia> F = bsx.a("ender_dragon", bsx$a.a(cia::new, btq.a).c().a(16.0f, 8.0f).a(new float[]{3.0f}).a(10));
    public static final bsx<cnz> G = bsx.a("ender_pearl", bsx$a.a(cnz::new, btq.h).a(0.25f, 0.25f).a(4).b(10));
    public static final bsx<cjt> H = bsx.a("enderman", bsx$a.a(cjt::new, btq.a).a(0.6f, 2.9f).b(2.55f).a(new float[]{2.80625f}).a(8));
    public static final bsx<cju> I = bsx.a("endermite", bsx$a.a(cju::new, btq.a).a(0.4f, 0.3f).b(0.13f).a(new float[]{0.2375f}).a(8));
    public static final bsx<cjw> J = bsx.a("evoker", bsx$a.a(cjw::new, btq.a).a(0.6f, 1.95f).a(new float[]{2.0f}).c(-0.6f).a(8));
    public static final bsx<cnh> K = bsx.a("evoker_fangs", bsx$a.a(cnh::new, btq.h).a(0.5f, 0.8f).a(6).b(2));
    public static final bsx<coa> L = bsx.a("experience_bottle", bsx$a.a(coa::new, btq.h).a(0.25f, 0.25f).a(4).b(10));
    public static final bsx<btc> M = bsx.a("experience_orb", bsx$a.a(btc::new, btq.h).a(0.5f, 0.5f).a(6).b(20));
    public static final bsx<cni> N = bsx.a("eye_of_ender", bsx$a.a(cni::new, btq.h).a(0.25f, 0.25f).a(4).b(4));
    public static final bsx<cjg> O = bsx.a("falling_block", bsx$a.a(cjg::new, btq.h).a(0.98f, 0.98f).a(10).b(20));
    public static final bsx<cnk> P = bsx.a("firework_rocket", bsx$a.a(cnk::new, btq.h).a(0.25f, 0.25f).a(4).b(10));
    public static final bsx<cfo> Q = bsx.a("fox", bsx$a.a(cfo::new, btq.b).a(0.6f, 0.7f).b(0.4f).a(new exc[]{new exc(0.0, 0.6375, -0.25)}).a(8).a(dga.oi));
    public static final bsx<cgy> R = bsx.a("frog", bsx$a.a(cgy::new, btq.b).a(0.5f, 0.5f).a(new exc[]{new exc(0.0, 0.375, -0.25)}).a(10));
    public static final bsx<cpc> S = bsx.a("furnace_minecart", bsx$a.a(cpc::new, btq.h).a(0.98f, 0.7f).a(new float[]{0.1875f}).a(8));
    public static final bsx<cjx> T = bsx.a("ghast", bsx$a.a(cjx::new, btq.a).c().a(4.0f, 4.0f).b(2.6f).a(new float[]{4.0625f}).c(0.5f).a(10));
    public static final bsx<cjy> U = bsx.a("giant", bsx$a.a(cjy::new, btq.a).a(3.6f, 12.0f).b(10.44f).c(-3.75f).a(10));
    public static final bsx<ciy> V = bsx.a("glow_item_frame", bsx$a.a(ciy::new, btq.h).a(0.5f, 0.5f).b(0.0f).a(10).b(Integer.MAX_VALUE));
    public static final bsx<bte> W = bsx.a("glow_squid", bsx$a.a(bte::new, btq.e).a(0.8f, 0.8f).b(0.4f).a(10));
    public static final bsx<che> X = bsx.a("goat", bsx$a.a(che::new, btq.b).a(0.9f, 1.3f).a(new float[]{1.1125f}).a(10));
    public static final bsx<cjz> Y = bsx.a("guardian", bsx$a.a(cjz::new, btq.a).a(0.85f, 0.85f).b(0.425f).a(new float[]{0.975f}).a(8));
    public static final bsx<clh> Z = bsx.a("hoglin", bsx$a.a(clh::new, btq.a).a(1.3964844f, 1.4f).a(new float[]{1.49375f}).a(8));
    public static final bsx<cpd> aa = bsx.a("hopper_minecart", bsx$a.a(cpd::new, btq.h).a(0.98f, 0.7f).a(new float[]{0.1875f}).a(8));
    public static final bsx<chk> ab = bsx.a("horse", bsx$a.a(chk::new, btq.b).a(1.3964844f, 1.6f).b(1.52f).a(new float[]{1.44375f}).a(10));
    public static final bsx<cka> ac = bsx.a("husk", bsx$a.a(cka::new, btq.a).a(0.6f, 1.95f).b(1.74f).a(new float[]{2.075f}).c(-0.7f).a(8));
    public static final bsx<ckb> ad = bsx.a("illusioner", bsx$a.a(ckb::new, btq.a).a(0.6f, 1.95f).a(new float[]{2.0f}).c(-0.6f).a(8));
    public static final bsx<bth> ae = bsx.a("interaction", bsx$a.a(bth::new, btq.h).a(0.0f, 0.0f).a(10));
    public static final bsx<cfq> af = bsx.a("iron_golem", bsx$a.a(cfq::new, btq.h).a(1.4f, 2.7f).a(10));
    public static final bsx<cjh> ag = bsx.a("item", bsx$a.a(cjh::new, btq.h).a(0.25f, 0.25f).b(0.2125f).a(6).b(20));
    public static final bsx<bsq.g> ah = bsx.a("item_display", bsx$a.a(bsq.g::new, btq.h).a(0.0f, 0.0f).a(10).b(1));
    public static final bsx<cja> ai = bsx.a("item_frame", bsx$a.a(cja::new, btq.h).a(0.5f, 0.5f).b(0.0f).a(10).b(Integer.MAX_VALUE));
    public static final bsx<btu> aj = bsx.a("ominous_item_spawner", bsx$a.a(btu::new, btq.h).a(0.25f, 0.25f).a(8));
    public static final bsx<cnn> ak = bsx.a("fireball", bsx$a.a(cnn::new, btq.h).a(1.0f, 1.0f).a(4).b(10));
    public static final bsx<cjb> al = bsx.a("leash_knot", bsx$a.a(cjb::new, btq.h).b().a(0.375f, 0.5f).b(0.0625f).a(10).b(Integer.MAX_VALUE));
    public static final bsx<btm> am = bsx.a("lightning_bolt", bsx$a.a(btm::new, btq.h).b().a(0.0f, 0.0f).a(16).b(Integer.MAX_VALUE));
    public static final bsx<chl> an = bsx.a("llama", bsx$a.a(chl::new, btq.b).a(0.9f, 1.87f).b(1.7765f).a(new exc[]{new exc(0.0, 1.37, -0.3)}).a(10));
    public static final bsx<cno> ao = bsx.a("llama_spit", bsx$a.a(cno::new, btq.h).a(0.25f, 0.25f).a(4).b(10));
    public static final bsx<ckc> ap = bsx.a("magma_cube", bsx$a.a(ckc::new, btq.a).c().a(0.52f, 0.52f).b(0.325f).a(4.0f).a(8));
    public static final bsx<bto> aq = bsx.a("marker", bsx$a.a(bto::new, btq.h).a(0.0f, 0.0f).a(0));
    public static final bsx<coz> ar = bsx.a("minecart", bsx$a.a(coz::new, btq.h).a(0.98f, 0.7f).a(new float[]{0.1875f}).a(8));
    public static final bsx<cfr> as = bsx.a("mooshroom", bsx$a.a(cfr::new, btq.b).a(0.9f, 1.4f).b(1.3f).a(new float[]{1.36875f}).a(10));
    public static final bsx<chn> at = bsx.a("mule", bsx$a.a(chn::new, btq.b).a(1.3964844f, 1.6f).b(1.52f).a(new float[]{1.2125f}).a(8));
    public static final bsx<cfs> au = bsx.a("ocelot", bsx$a.a(cfs::new, btq.b).a(0.6f, 0.7f).a(new float[]{0.6375f}).a(10));
    public static final bsx<cjc> av = bsx.a("painting", bsx$a.a(cjc::new, btq.h).a(0.5f, 0.5f).a(10).b(Integer.MAX_VALUE));
    public static final bsx<cft> aw = bsx.a("panda", bsx$a.a(cft::new, btq.b).a(1.3f, 1.25f).a(10));
    public static final bsx<cfu> ax = bsx.a("parrot", bsx$a.a(cfu::new, btq.b).a(0.5f, 0.9f).b(0.54f).a(new float[]{0.4625f}).a(8));
    public static final bsx<ckf> ay = bsx.a("phantom", bsx$a.a(ckf::new, btq.a).a(0.9f, 0.5f).b(0.175f).a(new float[]{0.3375f}).c(-0.125f).a(8));
    public static final bsx<cfv> az = bsx.a("pig", bsx$a.a(cfv::new, btq.b).a(0.9f, 0.9f).a(new float[]{0.86875f}).a(10));
    public static final bsx<cln> aA = bsx.a("piglin", bsx$a.a(cln::new, btq.a).a(0.6f, 1.95f).b(1.79f).a(new float[]{2.0125f}).c(-0.7f).a(8));
    public static final bsx<clq> aB = bsx.a("piglin_brute", bsx$a.a(clq::new, btq.a).a(0.6f, 1.95f).b(1.79f).a(new float[]{2.0125f}).c(-0.7f).a(8));
    public static final bsx<ckg> aC = bsx.a("pillager", bsx$a.a(ckg::new, btq.a).d().a(0.6f, 1.95f).a(new float[]{2.0f}).c(-0.6f).a(8));
    public static final bsx<cfw> aD = bsx.a("polar_bear", bsx$a.a(cfw::new, btq.b).a(dga.qP).a(1.4f, 1.4f).a(10));
    public static final bsx<cob> aE = bsx.a("potion", bsx$a.a(cob::new, btq.h).a(0.25f, 0.25f).a(4).b(10));
    public static final bsx<cfx> aF = bsx.a("pufferfish", bsx$a.a(cfx::new, btq.g).a(0.7f, 0.7f).b(0.455f).a(4));
    public static final bsx<cfy> aG = bsx.a("rabbit", bsx$a.a(cfy::new, btq.b).a(0.4f, 0.5f).a(8));
    public static final bsx<cki> aH = bsx.a("ravager", bsx$a.a(cki::new, btq.a).a(1.95f, 2.2f).a(new exc[]{new exc(0.0, 2.2625, -0.0625)}).a(10));
    public static final bsx<cfz> aI = bsx.a("salmon", bsx$a.a(cfz::new, btq.g).a(0.7f, 0.4f).b(0.26f).a(4));
    public static final bsx<cga> aJ = bsx.a("sheep", bsx$a.a(cga::new, btq.b).a(0.9f, 1.3f).b(1.235f).a(new float[]{1.2375f}).a(10));
    public static final bsx<ckj> aK = bsx.a("shulker", bsx$a.a(ckj::new, btq.a).c().d().a(1.0f, 1.0f).b(0.5f).a(10));
    public static final bsx<cns> aL = bsx.a("shulker_bullet", bsx$a.a(cns::new, btq.h).a(0.3125f, 0.3125f).a(8));
    public static final bsx<ckk> aM = bsx.a("silverfish", bsx$a.a(ckk::new, btq.a).a(0.4f, 0.3f).b(0.13f).a(new float[]{0.2375f}).a(8));
    public static final bsx<ckl> aN = bsx.a("skeleton", bsx$a.a(ckl::new, btq.a).a(0.6f, 1.99f).b(1.74f).c(-0.7f).a(8));
    public static final bsx<cho> aO = bsx.a("skeleton_horse", bsx$a.a(cho::new, btq.b).a(1.3964844f, 1.6f).b(1.52f).a(new float[]{1.31875f}).a(10));
    public static final bsx<ckm> aP = bsx.a("slime", bsx$a.a(ckm::new, btq.a).a(0.52f, 0.52f).b(0.325f).a(4.0f).a(10));
    public static final bsx<cnt> aQ = bsx.a("small_fireball", bsx$a.a(cnt::new, btq.h).a(0.3125f, 0.3125f).a(4).b(10));
    public static final bsx<chv> aR = bsx.a("sniffer", bsx$a.a(chv::new, btq.b).a(1.9f, 1.75f).b(1.05f).a(new float[]{2.09375f}).d(2.05f).a(10));
    public static final bsx<cgc> aS = bsx.a("snow_golem", bsx$a.a(cgc::new, btq.h).a(dga.qP).a(0.7f, 1.9f).b(1.7f).a(8));
    public static final bsx<cnu> aT = bsx.a("snowball", bsx$a.a(cnu::new, btq.h).a(0.25f, 0.25f).a(4).b(10));
    public static final bsx<cpe> aU = bsx.a("spawner_minecart", bsx$a.a(cpe::new, btq.h).a(0.98f, 0.7f).a(new float[]{0.1875f}).a(8));
    public static final bsx<cnv> aV = bsx.a("spectral_arrow", bsx$a.a(cnv::new, btq.h).a(0.5f, 0.5f).b(0.13f).a(4).b(20));
    public static final bsx<cko> aW = bsx.a("spider", bsx$a.a(cko::new, btq.a).a(1.4f, 0.9f).b(0.65f).a(new float[]{0.765f}).a(8));
    public static final bsx<cgd> aX = bsx.a("squid", bsx$a.a(cgd::new, btq.f).a(0.8f, 0.8f).b(0.4f).a(8));
    public static final bsx<ckp> aY = bsx.a("stray", bsx$a.a(ckp::new, btq.a).a(0.6f, 1.99f).b(1.74f).c(-0.7f).a(dga.qP).a(8));
    public static final bsx<ckq> aZ = bsx.a("strider", bsx$a.a(ckq::new, btq.b).c().a(0.9f, 1.7f).a(10));
    public static final bsx<chb> ba = bsx.a("tadpole", bsx$a.a(chb::new, btq.b).a(0.4f, 0.3f).b(0.19500001f).a(10));
    public static final bsx<bsq.l> bb = bsx.a("text_display", bsx$a.a(bsq.l::new, btq.h).a(0.0f, 0.0f).a(10).b(1));
    public static final bsx<cji> bc = bsx.a("tnt", bsx$a.a(cji::new, btq.h).c().a(0.98f, 0.98f).b(0.15f).a(10).b(10));
    public static final bsx<cpf> bd = bsx.a("tnt_minecart", bsx$a.a(cpf::new, btq.h).a(0.98f, 0.7f).a(new float[]{0.1875f}).a(8));
    public static final bsx<chq> be = bsx.a("trader_llama", bsx$a.a(chq::new, btq.b).a(0.9f, 1.87f).b(1.7765f).a(new exc[]{new exc(0.0, 1.37, -0.3)}).a(10));
    public static final bsx<coc> bf = bsx.a("trident", bsx$a.a(coc::new, btq.h).a(0.5f, 0.5f).b(0.13f).a(4).b(20));
    public static final bsx<cge> bg = bsx.a("tropical_fish", bsx$a.a(cge::new, btq.g).a(0.5f, 0.4f).b(0.26f).a(4));
    public static final bsx<cgf> bh = bsx.a("turtle", bsx$a.a(cgf::new, btq.b).a(1.2f, 0.4f).a(new exc[]{new exc(0.0, 0.55625, -0.25)}).a(10));
    public static final bsx<ckr> bi = bsx.a("vex", bsx$a.a(ckr::new, btq.a).c().a(0.4f, 0.8f).b(0.51875f).a(new float[]{0.7375f}).c(0.04f).a(8));
    public static final bsx<cmk> bj = bsx.a("villager", bsx$a.a(cmk::new, btq.h).a(0.6f, 1.95f).b(1.62f).a(10));
    public static final bsx<cks> bk = bsx.a("vindicator", bsx$a.a(cks::new, btq.a).a(0.6f, 1.95f).a(new float[]{2.0f}).c(-0.6f).a(8));
    public static final bsx<cmq> bl = bsx.a("wandering_trader", bsx$a.a(cmq::new, btq.b).a(0.6f, 1.95f).b(1.62f).a(10));
    public static final bsx<cmb> bm = bsx.a("warden", bsx$a.a(cmb::new, btq.a).a(0.9f, 2.9f).a(new float[]{3.15f}).a(bss.d, 0.0f, 1.6f, 0.0f).a(16).c());
    public static final bsx<coh> bn = bsx.a("wind_charge", bsx$a.a(coh::new, btq.h).a(0.3125f, 0.3125f).b(0.0f).a(4).b(10));
    public static final bsx<ckt> bo = bsx.a("witch", bsx$a.a(ckt::new, btq.a).a(0.6f, 1.95f).b(1.62f).a(new float[]{2.2625f}).a(8));
    public static final bsx<ciu> bp = bsx.a("wither", bsx$a.a(ciu::new, btq.a).c().a(dga.cd).a(0.9f, 3.5f).a(10));
    public static final bsx<cku> bq = bsx.a("wither_skeleton", bsx$a.a(cku::new, btq.a).c().a(dga.cd).a(0.7f, 2.4f).b(2.1f).c(-0.875f).a(8));
    public static final bsx<cod> br = bsx.a("wither_skull", bsx$a.a(cod::new, btq.h).a(0.3125f, 0.3125f).a(4).b(10));
    public static final bsx<cgh> bs = bsx.a("wolf", bsx$a.a(cgh::new, btq.b).a(0.6f, 0.85f).b(0.68f).a(new exc[]{new exc(0.0, 0.81875, -0.0625)}).a(10));
    public static final bsx<ckv> bt = bsx.a("zoglin", bsx$a.a(ckv::new, btq.a).c().a(1.3964844f, 1.4f).a(new float[]{1.49375f}).a(8));
    public static final bsx<ckw> bu = bsx.a("zombie", bsx$a.a(ckw::new, btq.a).a(0.6f, 1.95f).b(1.74f).a(new float[]{2.0125f}).c(-0.7f).a(8));
    public static final bsx<chs> bv = bsx.a("zombie_horse", bsx$a.a(chs::new, btq.b).a(1.3964844f, 1.6f).b(1.52f).a(new float[]{1.31875f}).a(10));
    public static final bsx<ckx> bw = bsx.a("zombie_villager", bsx$a.a(ckx::new, btq.a).a(0.6f, 1.95f).a(new float[]{2.125f}).c(-0.7f).b(1.74f).a(8));
    public static final bsx<cky> bx = bsx.a("zombified_piglin", bsx$a.a(cky::new, btq.a).c().a(0.6f, 1.95f).b(1.79f).a(new float[]{2.0f}).c(-0.7f).a(8));
    public static final bsx<cmx> by = bsx.a("player", bsx$a.a(btq.h).b().a().a(0.6f, 1.8f).b(1.62f).a(cmx.bV).a(32).b(2));
    public static final bsx<cnl> bz = bsx.a("fishing_bobber", bsx$a.a(cnl::new, btq.h).b().a().a(0.25f, 0.25f).a(4).b(5));
    private final b<T> bF;
    private final btq bG;
    private final ImmutableSet<dfy> bH;
    private final boolean bI;
    private final boolean bJ;
    private final boolean bK;
    private final boolean bL;
    private final int bM;
    private final int bN;
    @Nullable
    private String bO;
    @Nullable
    private wz bP;
    @Nullable
    private akq<erw> bQ;
    private final bsu bR;
    private final float bS;
    private final cpl bT;

    private static <T extends bsr> bsx<T> a(String $$0, a<T> $$1) {
        return jz.a(lt.f, $$0, $$1.a($$0));
    }

    public static akr a(bsx<?> $$0) {
        return lt.f.b($$0);
    }

    public static Optional<bsx<?>> a(String $$0) {
        return lt.f.b(akr.c($$0));
    }

    public bsx(b<T> $$0, btq $$1, boolean $$2, boolean $$3, boolean $$4, boolean $$5, ImmutableSet<dfy> $$6, bsu $$7, float $$8, int $$9, int $$10, cpl $$11) {
        this.bF = $$0;
        this.bG = $$1;
        this.bL = $$5;
        this.bI = $$2;
        this.bJ = $$3;
        this.bK = $$4;
        this.bH = $$6;
        this.bR = $$7;
        this.bS = $$8;
        this.bM = $$9;
        this.bN = $$10;
        this.bT = $$11;
    }

    @Nullable
    public T a(aqu $$02, @Nullable cuq $$1, @Nullable cmx $$2, jd $$3, btr $$4, boolean $$5, boolean $$6) {
        Consumer<bsr> $$8;
        if ($$1 != null) {
            Consumer<T> $$7 = bsx.a($$02, $$1, $$2);
        } else {
            $$8 = $$0 -> {};
        }
        return (T)this.a($$02, $$8, $$3, $$4, $$5, $$6);
    }

    public static <T extends bsr> Consumer<T> a(aqu $$02, cuq $$1, @Nullable cmx $$2) {
        return bsx.a((T $$0) -> {}, $$02, $$1, $$2);
    }

    public static <T extends bsr> Consumer<T> a(Consumer<T> $$0, aqu $$1, cuq $$2, @Nullable cmx $$3) {
        return bsx.b(bsx.a($$0, $$2), $$1, $$2, $$3);
    }

    public static <T extends bsr> Consumer<T> a(Consumer<T> $$0, cuq $$12) {
        wz $$2 = $$12.a(kq.g);
        if ($$2 != null) {
            return $$0.andThen($$1 -> $$1.b($$2));
        }
        return $$0;
    }

    public static <T extends bsr> Consumer<T> b(Consumer<T> $$0, aqu $$1, cuq $$2, @Nullable cmx $$32) {
        cxh $$4 = $$2.a(kq.M, cxh.a);
        if (!$$4.b()) {
            return $$0.andThen($$3 -> bsx.a((dcw)$$1, $$32, $$3, $$4));
        }
        return $$0;
    }

    @Nullable
    public T a(aqu $$0, jd $$1, btr $$2) {
        return this.a($$0, null, $$1, $$2, false, false);
    }

    @Nullable
    public T a(aqu $$0, @Nullable Consumer<T> $$1, jd $$2, btr $$3, boolean $$4, boolean $$5) {
        T $$6 = this.b($$0, $$1, $$2, $$3, $$4, $$5);
        if ($$6 != null) {
            $$0.a_((bsr)$$6);
        }
        return $$6;
    }

    @Nullable
    public T b(aqu $$0, @Nullable Consumer<T> $$1, jd $$2, btr $$3, boolean $$4, boolean $$5) {
        double $$8;
        T $$6 = this.a($$0);
        if ($$6 == null) {
            return null;
        }
        if ($$4) {
            ((bsr)$$6).a_((double)$$2.u() + 0.5, $$2.v() + 1, (double)$$2.w() + 0.5);
            double $$7 = bsx.a((dcz)$$0, $$2, $$5, ((bsr)$$6).cK());
        } else {
            $$8 = 0.0;
        }
        ((bsr)$$6).b((double)$$2.u() + 0.5, (double)$$2.v() + $$8, (double)$$2.w() + 0.5, ayo.g($$0.z.i() * 360.0f), 0.0f);
        if ($$6 instanceof btp) {
            btp $$9 = (btp)$$6;
            $$9.ba = $$9.dE();
            $$9.aY = $$9.dE();
            $$9.a((ddl)$$0, $$0.d_($$9.do()), $$3, null);
            $$9.S();
        }
        if ($$1 != null) {
            $$1.accept($$6);
        }
        return $$6;
    }

    protected static double a(dcz $$0, jd $$1, boolean $$2, ewx $$3) {
        ewx $$4 = new ewx($$1);
        if ($$2) {
            $$4 = $$4.b(0.0, -1.0, 0.0);
        }
        Iterable<exv> $$5 = $$0.d(null, $$4);
        return 1.0 + exs.a(ji.a.b, $$3, $$5, $$2 ? -2.0 : -1.0);
    }

    public static void a(dcw $$0, @Nullable cmx $$1, @Nullable bsr $$2, cxh $$3) {
        MinecraftServer $$4 = $$0.o();
        if ($$4 == null || $$2 == null) {
            return;
        }
        if (!($$0.B || !$$2.cP() || $$1 != null && $$4.ah().f($$1.fX()))) {
            return;
        }
        $$3.a($$2);
    }

    public boolean b() {
        return this.bI;
    }

    public boolean c() {
        return this.bJ;
    }

    public boolean d() {
        return this.bK;
    }

    public boolean e() {
        return this.bL;
    }

    public btq f() {
        return this.bG;
    }

    public String g() {
        if (this.bO == null) {
            this.bO = ad.a("entity", lt.f.b(this));
        }
        return this.bO;
    }

    public wz h() {
        if (this.bP == null) {
            this.bP = wz.c(this.g());
        }
        return this.bP;
    }

    public String toString() {
        return this.g();
    }

    public String j() {
        int $$0 = this.g().lastIndexOf(46);
        return $$0 == -1 ? this.g() : this.g().substring($$0 + 1);
    }

    public akq<erw> k() {
        if (this.bQ == null) {
            akr $$0 = lt.f.b(this);
            this.bQ = akq.a(lu.bc, $$0.f("entities/"));
        }
        return this.bQ;
    }

    public float l() {
        return this.bR.a();
    }

    public float m() {
        return this.bR.b();
    }

    @Override
    public cpl i() {
        return this.bT;
    }

    @Override
    @Nullable
    public T a(dcw $$0) {
        if (!this.a($$0.J())) {
            return null;
        }
        return this.bF.create(this, $$0);
    }

    public static Optional<bsr> a(ub $$0, dcw $$12) {
        return ad.a(bsx.a($$0).map($$1 -> $$1.a($$12)), (T $$1) -> $$1.g($$0), () -> bB.warn("Skipping Entity with id {}", (Object)$$0.l("id")));
    }

    public ewx a(double $$0, double $$1, double $$2) {
        float $$3 = this.bS * this.l() / 2.0f;
        float $$4 = this.bS * this.m();
        return new ewx($$0 - (double)$$3, $$1, $$2 - (double)$$3, $$0 + (double)$$3, $$1 + (double)$$4, $$2 + (double)$$3);
    }

    @Override
    public boolean a(dtc $$0) {
        if (this.bH.contains((Object)$$0.b())) {
            return false;
        }
        if (!this.bK && epr.a($$0)) {
            return true;
        }
        return $$0.a(dga.cd) || $$0.a(dga.oi) || $$0.a(dga.dQ) || $$0.a(dga.qP);
    }

    public bsu n() {
        return this.bR;
    }

    public static Optional<bsx<?>> a(ub $$0) {
        return lt.f.b(akr.a($$0.l("id")));
    }

    @Nullable
    public static bsr a(ub $$0, dcw $$1, Function<bsr, bsr> $$2) {
        return bsx.b($$0, $$1).map($$2).map($$3 -> {
            if ($$0.b("Passengers", 9)) {
                uh $$4 = $$0.c("Passengers", 10);
                for (int $$5 = 0; $$5 < $$4.size(); ++$$5) {
                    bsr $$6 = bsx.a($$4.a($$5), $$1, $$2);
                    if ($$6 == null) continue;
                    $$6.a((bsr)$$3, true);
                }
            }
            return $$3;
        }).orElse(null);
    }

    public static Stream<bsr> a(final List<? extends uy> $$0, final dcw $$1) {
        final Spliterator<? extends uy> $$2 = $$0.spliterator();
        return StreamSupport.stream(new Spliterator<bsr>(){

            @Override
            public boolean tryAdvance(Consumer<? super bsr> $$02) {
                return $$2.tryAdvance((? super T $$2) -> bsx.a((ub)$$2, $$1, (bsr $$1) -> {
                    $$02.accept((bsr)$$1);
                    return $$1;
                }));
            }

            @Override
            public Spliterator<bsr> trySplit() {
                return null;
            }

            @Override
            public long estimateSize() {
                return $$0.size();
            }

            @Override
            public int characteristics() {
                return 1297;
            }
        }, false);
    }

    private static Optional<bsr> b(ub $$0, dcw $$1) {
        try {
            return bsx.a($$0, $$1);
        }
        catch (RuntimeException $$2) {
            bB.warn("Exception loading entity: ", (Throwable)$$2);
            return Optional.empty();
        }
    }

    public int o() {
        return this.bM;
    }

    public int p() {
        return this.bN;
    }

    public boolean q() {
        return this != by && this != ao && this != bp && this != g && this != ai && this != V && this != al && this != av && this != E && this != K;
    }

    @Override
    public boolean a(awu<bsx<?>> $$0) {
        return this.bC.a($$0);
    }

    @Override
    public boolean a(jq<bsx<?>> $$0) {
        return $$0.a(this.bC);
    }

    @Override
    @Nullable
    public T a(bsr $$0) {
        return (T)($$0.am() == this ? $$0 : null);
    }

    @Override
    public Class<? extends bsr> a() {
        return bsr.class;
    }

    @Deprecated
    public jm.c<bsx<?>> r() {
        return this.bC;
    }

    public static class a<T extends bsr> {
        private final b<T> a;
        private final btq b;
        private ImmutableSet<dfy> c = ImmutableSet.of();
        private boolean d = true;
        private boolean e = true;
        private boolean f;
        private boolean g;
        private int h = 5;
        private int i = 3;
        private bsu j = bsu.b(0.6f, 1.8f);
        private float k = 1.0f;
        private bst.a l = bst.a();
        private cpl m = cpn.f;

        private a(b<T> $$0, btq $$1) {
            this.a = $$0;
            this.b = $$1;
            this.g = $$1 == btq.b || $$1 == btq.h;
        }

        public static <T extends bsr> a<T> a(b<T> $$0, btq $$1) {
            return new a<T>($$0, $$1);
        }

        public static <T extends bsr> a<T> a(btq $$02) {
            return new a<bsr>(($$0, $$1) -> null, $$02);
        }

        public a<T> a(float $$0, float $$1) {
            this.j = bsu.b($$0, $$1);
            return this;
        }

        public a<T> a(float $$0) {
            this.k = $$0;
            return this;
        }

        public a<T> b(float $$0) {
            this.j = this.j.b($$0);
            return this;
        }

        public a<T> a(float ... $$0) {
            for (float $$1 : $$0) {
                this.l = this.l.a(bss.a, 0.0f, $$1, 0.0f);
            }
            return this;
        }

        public a<T> a(exc ... $$0) {
            for (exc $$1 : $$0) {
                this.l = this.l.a(bss.a, $$1);
            }
            return this;
        }

        public a<T> a(exc $$0) {
            return this.a(bss.b, $$0);
        }

        public a<T> c(float $$0) {
            return this.a(bss.b, 0.0f, -$$0, 0.0f);
        }

        public a<T> d(float $$0) {
            return this.a(bss.c, 0.0f, $$0, 0.0f);
        }

        public a<T> a(bss $$0, float $$1, float $$2, float $$3) {
            this.l = this.l.a($$0, $$1, $$2, $$3);
            return this;
        }

        public a<T> a(bss $$0, exc $$1) {
            this.l = this.l.a($$0, $$1);
            return this;
        }

        public a<T> a() {
            this.e = false;
            return this;
        }

        public a<T> b() {
            this.d = false;
            return this;
        }

        public a<T> c() {
            this.f = true;
            return this;
        }

        public a<T> a(dfy ... $$0) {
            this.c = ImmutableSet.copyOf((Object[])$$0);
            return this;
        }

        public a<T> d() {
            this.g = true;
            return this;
        }

        public a<T> a(int $$0) {
            this.h = $$0;
            return this;
        }

        public a<T> b(int $$0) {
            this.i = $$0;
            return this;
        }

        public a<T> a(cpj ... $$0) {
            this.m = cpn.d.a($$0);
            return this;
        }

        public bsx<T> a(String $$0) {
            if (this.d) {
                ad.a(bgr.A, $$0);
            }
            return new bsx<T>(this.a, this.b, this.d, this.e, this.f, this.g, this.c, this.j.a(this.l), this.k, this.h, this.i, this.m);
        }
    }

    public static interface b<T extends bsr> {
        public T create(bsx<T> var1, dcw var2);
    }
}

