/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.util.List;
import java.util.function.UnaryOperator;

public class kq {
    static final axu a = new axu(512);
    public static final kp<cxh> b = kq.a("custom_data", $$0 -> $$0.a(cxh.b));
    public static final kp<Integer> c = kq.a("max_stack_size", $$0 -> $$0.a(axw.a(1, 99)).a(yv.g));
    public static final kp<Integer> d = kq.a("max_damage", $$0 -> $$0.a(axw.l).a(yv.g));
    public static final kp<Integer> e = kq.a("damage", $$0 -> $$0.a(axw.k).a(yv.g));
    public static final kp<cxz> f = kq.a("unbreakable", $$0 -> $$0.a(cxz.a).a(cxz.b));
    public static final kp<wz> g = kq.a("custom_name", $$0 -> $$0.a(xb.g).a(xb.b).a());
    public static final kp<wz> h = kq.a("item_name", $$0 -> $$0.a(xb.g).a(xb.b).a());
    public static final kp<cxp> i = kq.a("lore", $$0 -> $$0.a(cxp.c).a(cxp.d).a());
    public static final kp<cvo> j = kq.a("rarity", $$0 -> $$0.a(cvo.e).a(cvo.g));
    public static final kp<dai> k = kq.a("enchantments", $$0 -> $$0.a(dai.b).a(dai.c).a());
    public static final kp<csc> l = kq.a("can_place_on", $$0 -> $$0.a(csc.a).a(csc.b).a());
    public static final kp<csc> m = kq.a("can_break", $$0 -> $$0.a(csc.a).a(csc.b).a());
    public static final kp<cxn> n = kq.a("attribute_modifiers", $$0 -> $$0.a(cxn.b).a(cxn.c).a());
    public static final kp<cxi> o = kq.a("custom_model_data", $$0 -> $$0.a(cxi.b).a(cxi.c));
    public static final kp<azs> p = kq.a("hide_additional_tooltip", $$0 -> $$0.a(azs.b).a(yx.a(azs.a)));
    public static final kp<azs> q = kq.a("hide_tooltip", $$0 -> $$0.a(Codec.unit((Object)((Object)azs.a))).a(yx.a(azs.a)));
    public static final kp<Integer> r = kq.a("repair_cost", $$0 -> $$0.a(axw.k).a(yv.g));
    public static final kp<azs> s = kq.a("creative_slot_lock", $$0 -> $$0.a(yx.a(azs.a)));
    public static final kp<Boolean> t = kq.a("enchantment_glint_override", $$0 -> $$0.a(Codec.BOOL).a(yv.b));
    public static final kp<azs> u = kq.a("intangible_projectile", $$0 -> $$0.a(azs.b));
    public static final kp<cpr> v = kq.a("food", $$0 -> $$0.a(cpr.a).a(cpr.b).a());
    public static final kp<azs> w = kq.a("fire_resistant", $$0 -> $$0.a(azs.b).a(yx.a(azs.a)));
    public static final kp<cxx> x = kq.a("tool", $$0 -> $$0.a(cxx.a).a(cxx.b).a());
    public static final kp<dai> y = kq.a("stored_enchantments", $$0 -> $$0.a(dai.b).a(dai.c).a());
    public static final kp<cxk> z = kq.a("dyed_color", $$0 -> $$0.a(cxk.a).a(cxk.b));
    public static final kp<cxs> A = kq.a("map_color", $$0 -> $$0.a(cxs.a).a(cxs.b));
    public static final kp<eqr> B = kq.a("map_id", $$0 -> $$0.a(eqr.a).a(eqr.b));
    public static final kp<cxr> C = kq.a("map_decorations", $$0 -> $$0.a(cxr.b).a());
    public static final kp<cxt> D = kq.a("map_post_processing", $$0 -> $$0.a(cxt.d));
    public static final kp<cxg> E = kq.a("charged_projectiles", $$0 -> $$0.a(cxg.b).a(cxg.c).a());
    public static final kp<cxf> F = kq.a("bundle_contents", $$0 -> $$0.a(cxf.b).a(cxf.c).a());
    public static final kp<cwu> G = kq.a("potion_contents", $$0 -> $$0.a(cwu.b).a(cwu.c).a());
    public static final kp<cxw> H = kq.a("suspicious_stew_effects", $$0 -> $$0.a(cxw.b).a(cxw.c).a());
    public static final kp<cya> I = kq.a("writable_book_content", $$0 -> $$0.a(cya.e).a(cya.f).a());
    public static final kp<cyb> J = kq.a("written_book_content", $$0 -> $$0.a(cyb.i).a(cyb.j).a());
    public static final kp<cwx> K = kq.a("trim", $$0 -> $$0.a(cwx.a).a(cwx.b).a());
    public static final kp<cxj> L = kq.a("debug_stick_state", $$0 -> $$0.a(cxj.b).a());
    public static final kp<cxh> M = kq.a("entity_data", $$0 -> $$0.a(cxh.c).a(cxh.d));
    public static final kp<cxh> N = kq.a("bucket_entity_data", $$0 -> $$0.a(cxh.b).a(cxh.d));
    public static final kp<cxh> O = kq.a("block_entity_data", $$0 -> $$0.a(cxh.c).a(cxh.d));
    public static final kp<jm<cui>> P = kq.a("instrument", $$0 -> $$0.a(cui.c).a(cui.d).a());
    public static final kp<Integer> Q = kq.a("ominous_bottle_amplifier", $$0 -> $$0.a(axw.a(0, 4)).a(yv.g));
    public static final kp<cuu> R = kq.a("jukebox_playable", $$0 -> $$0.a(cuu.a).a(cuu.b));
    public static final kp<List<akr>> S = kq.a("recipes", $$0 -> $$0.a(akr.a.listOf()).a());
    public static final kp<cxq> T = kq.a("lodestone_tracker", $$0 -> $$0.a(cxq.a).a(cxq.b).a());
    public static final kp<cxl> U = kq.a("firework_explosion", $$0 -> $$0.a(cxl.c).a(cxl.d).a());
    public static final kp<cxm> V = kq.a("fireworks", $$0 -> $$0.a(cxm.b).a(cxm.c).a());
    public static final kp<cxu> W = kq.a("profile", $$0 -> $$0.a(cxu.a).a(cxu.b).a());
    public static final kp<akr> X = kq.a("note_block_sound", $$0 -> $$0.a(akr.a).a(akr.b));
    public static final kp<dpy> Y = kq.a("banner_patterns", $$0 -> $$0.a(dpy.b).a(dpy.c).a());
    public static final kp<cti> Z = kq.a("base_color", $$0 -> $$0.a(cti.q).a(cti.r));
    public static final kp<drm> aa = kq.a("pot_decorations", $$0 -> $$0.a(drm.b).a(drm.c).a());
    public static final kp<cxo> ab = kq.a("container", $$0 -> $$0.a(cxo.b).a(cxo.c).a());
    public static final kp<cxd> ac = kq.a("block_state", $$0 -> $$0.a(cxd.b).a(cxd.c).a());
    public static final kp<List<dqe.c>> ad = kq.a("bees", $$0 -> $$0.a(dqe.c.b).a(dqe.c.c.a(yv.a())).a());
    public static final kp<bqu> ae = kq.a("lock", $$0 -> $$0.a(bqu.b));
    public static final kp<cxv> af = kq.a("container_loot", $$0 -> $$0.a(cxv.a));
    public static final km ag = km.a().a(c, 64).a(i, cxp.a).a(k, dai.a).a(r, 0).a(n, cxn.a).a(j, cvo.a).a();

    public static kp<?> a(jz<kp<?>> $$0) {
        return b;
    }

    private static <T> kp<T> a(String $$0, UnaryOperator<kp.a<T>> $$1) {
        return jz.a(lt.aq, $$0, ((kp.a)$$1.apply(kp.a())).b());
    }
}

