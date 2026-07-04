/*
 * Decompiled with CFR 0.152.
 */
import java.util.Optional;
import java.util.stream.IntStream;

public class oe {
    public static final od a = oe.a("cube", og.c, og.j, og.k, og.l, og.m, og.n, og.o);
    public static final od b = oe.a("cube_directional", og.c, og.j, og.k, og.l, og.m, og.n, og.o);
    public static final od c = oe.a("cube_all", og.a);
    public static final od d = oe.a("cube_all_inner_faces", og.a);
    public static final od e = oe.a("cube_mirrored_all", "_mirrored", og.a);
    public static final od f = oe.a("cube_north_west_mirrored_all", "_north_west_mirrored", og.a);
    public static final od g = oe.a("cube_column_uv_locked_x", "_x", og.d, og.i);
    public static final od h = oe.a("cube_column_uv_locked_y", "_y", og.d, og.i);
    public static final od i = oe.a("cube_column_uv_locked_z", "_z", og.d, og.i);
    public static final od j = oe.a("cube_column", og.d, og.i);
    public static final od k = oe.a("cube_column_horizontal", "_horizontal", og.d, og.i);
    public static final od l = oe.a("cube_column_mirrored", "_mirrored", og.d, og.i);
    public static final od m = oe.a("cube_top", og.f, og.i);
    public static final od n = oe.a("cube_bottom_top", og.f, og.e, og.i);
    public static final od o = oe.a("cube_bottom_top_inner_faces", og.f, og.e, og.i);
    public static final od p = oe.a("orientable", og.f, og.g, og.i);
    public static final od q = oe.a("orientable_with_bottom", og.f, og.e, og.i, og.g);
    public static final od r = oe.a("orientable_vertical", "_vertical", og.g, og.i);
    public static final od s = oe.a("button", og.b);
    public static final od t = oe.a("button_pressed", "_pressed", og.b);
    public static final od u = oe.a("button_inventory", "_inventory", og.b);
    public static final od v = oe.a("door_bottom_left", "_bottom_left", og.f, og.e);
    public static final od w = oe.a("door_bottom_left_open", "_bottom_left_open", og.f, og.e);
    public static final od x = oe.a("door_bottom_right", "_bottom_right", og.f, og.e);
    public static final od y = oe.a("door_bottom_right_open", "_bottom_right_open", og.f, og.e);
    public static final od z = oe.a("door_top_left", "_top_left", og.f, og.e);
    public static final od A = oe.a("door_top_left_open", "_top_left_open", og.f, og.e);
    public static final od B = oe.a("door_top_right", "_top_right", og.f, og.e);
    public static final od C = oe.a("door_top_right_open", "_top_right_open", og.f, og.e);
    public static final od D = oe.a("custom_fence_post", "_post", og.b, og.c);
    public static final od E = oe.a("custom_fence_side_north", "_side_north", og.b);
    public static final od F = oe.a("custom_fence_side_east", "_side_east", og.b);
    public static final od G = oe.a("custom_fence_side_south", "_side_south", og.b);
    public static final od H = oe.a("custom_fence_side_west", "_side_west", og.b);
    public static final od I = oe.a("custom_fence_inventory", "_inventory", og.b);
    public static final od J = oe.a("fence_post", "_post", og.b);
    public static final od K = oe.a("fence_side", "_side", og.b);
    public static final od L = oe.a("fence_inventory", "_inventory", og.b);
    public static final od M = oe.a("template_wall_post", "_post", og.r);
    public static final od N = oe.a("template_wall_side", "_side", og.r);
    public static final od O = oe.a("template_wall_side_tall", "_side_tall", og.r);
    public static final od P = oe.a("wall_inventory", "_inventory", og.r);
    public static final od Q = oe.a("template_custom_fence_gate", og.b, og.c);
    public static final od R = oe.a("template_custom_fence_gate_open", "_open", og.b, og.c);
    public static final od S = oe.a("template_custom_fence_gate_wall", "_wall", og.b, og.c);
    public static final od T = oe.a("template_custom_fence_gate_wall_open", "_wall_open", og.b, og.c);
    public static final od U = oe.a("template_fence_gate", og.b);
    public static final od V = oe.a("template_fence_gate_open", "_open", og.b);
    public static final od W = oe.a("template_fence_gate_wall", "_wall", og.b);
    public static final od X = oe.a("template_fence_gate_wall_open", "_wall_open", og.b);
    public static final od Y = oe.a("pressure_plate_up", og.b);
    public static final od Z = oe.a("pressure_plate_down", "_down", og.b);
    public static final od aa = oe.a(og.c);
    public static final od ab = oe.a("slab", og.e, og.f, og.i);
    public static final od ac = oe.a("slab_top", "_top", og.e, og.f, og.i);
    public static final od ad = oe.a("leaves", og.a);
    public static final od ae = oe.a("stairs", og.e, og.f, og.i);
    public static final od af = oe.a("inner_stairs", "_inner", og.e, og.f, og.i);
    public static final od ag = oe.a("outer_stairs", "_outer", og.e, og.f, og.i);
    public static final od ah = oe.a("template_trapdoor_top", "_top", og.b);
    public static final od ai = oe.a("template_trapdoor_bottom", "_bottom", og.b);
    public static final od aj = oe.a("template_trapdoor_open", "_open", og.b);
    public static final od ak = oe.a("template_orientable_trapdoor_top", "_top", og.b);
    public static final od al = oe.a("template_orientable_trapdoor_bottom", "_bottom", og.b);
    public static final od am = oe.a("template_orientable_trapdoor_open", "_open", og.b);
    public static final od an = oe.a("pointed_dripstone", og.p);
    public static final od ao = oe.a("cross", og.p);
    public static final od ap = oe.a("tinted_cross", og.p);
    public static final od aq = oe.a("flower_pot_cross", og.q);
    public static final od ar = oe.a("tinted_flower_pot_cross", og.q);
    public static final od as = oe.a("rail_flat", og.s);
    public static final od at = oe.a("rail_curved", "_corner", og.s);
    public static final od au = oe.a("template_rail_raised_ne", "_raised_ne", og.s);
    public static final od av = oe.a("template_rail_raised_sw", "_raised_sw", og.s);
    public static final od aw = oe.a("carpet", og.t);
    public static final od ax = oe.a("flowerbed_1", "_1", og.P, og.y);
    public static final od ay = oe.a("flowerbed_2", "_2", og.P, og.y);
    public static final od az = oe.a("flowerbed_3", "_3", og.P, og.y);
    public static final od aA = oe.a("flowerbed_4", "_4", og.P, og.y);
    public static final od aB = oe.a("coral_fan", og.x);
    public static final od aC = oe.a("coral_wall_fan", og.x);
    public static final od aD = oe.a("template_glazed_terracotta", og.u);
    public static final od aE = oe.a("template_chorus_flower", og.b);
    public static final od aF = oe.a("template_daylight_detector", og.f, og.i);
    public static final od aG = oe.a("template_glass_pane_noside", "_noside", og.v);
    public static final od aH = oe.a("template_glass_pane_noside_alt", "_noside_alt", og.v);
    public static final od aI = oe.a("template_glass_pane_post", "_post", og.v, og.w);
    public static final od aJ = oe.a("template_glass_pane_side", "_side", og.v, og.w);
    public static final od aK = oe.a("template_glass_pane_side_alt", "_side_alt", og.v, og.w);
    public static final od aL = oe.a("template_command_block", og.g, og.h, og.i);
    public static final od aM = oe.a("template_chiseled_bookshelf_slot_top_left", "_slot_top_left", og.b);
    public static final od aN = oe.a("template_chiseled_bookshelf_slot_top_mid", "_slot_top_mid", og.b);
    public static final od aO = oe.a("template_chiseled_bookshelf_slot_top_right", "_slot_top_right", og.b);
    public static final od aP = oe.a("template_chiseled_bookshelf_slot_bottom_left", "_slot_bottom_left", og.b);
    public static final od aQ = oe.a("template_chiseled_bookshelf_slot_bottom_mid", "_slot_bottom_mid", og.b);
    public static final od aR = oe.a("template_chiseled_bookshelf_slot_bottom_right", "_slot_bottom_right", og.b);
    public static final od aS = oe.a("template_anvil", og.f);
    public static final od[] aT = (od[])IntStream.range(0, 8).mapToObj($$0 -> oe.a("stem_growth" + $$0, "_stage" + $$0, og.y)).toArray(od[]::new);
    public static final od aU = oe.a("stem_fruit", og.y, og.z);
    public static final od aV = oe.a("crop", og.A);
    public static final od aW = oe.a("template_farmland", og.B, og.f);
    public static final od aX = oe.a("template_fire_floor", og.C);
    public static final od aY = oe.a("template_fire_side", og.C);
    public static final od aZ = oe.a("template_fire_side_alt", og.C);
    public static final od ba = oe.a("template_fire_up", og.C);
    public static final od bb = oe.a("template_fire_up_alt", og.C);
    public static final od bc = oe.a("template_campfire", og.C, og.K);
    public static final od bd = oe.a("template_lantern", og.D);
    public static final od be = oe.a("template_hanging_lantern", "_hanging", og.D);
    public static final od bf = oe.a("template_torch", og.G);
    public static final od bg = oe.a("template_torch_wall", og.G);
    public static final od bh = oe.a("template_piston", og.E, og.e, og.i);
    public static final od bi = oe.a("template_piston_head", og.E, og.i, og.F);
    public static final od bj = oe.a("template_piston_head_short", og.E, og.i, og.F);
    public static final od bk = oe.a("template_seagrass", og.b);
    public static final od bl = oe.a("template_turtle_egg", og.a);
    public static final od bm = oe.a("template_two_turtle_eggs", og.a);
    public static final od bn = oe.a("template_three_turtle_eggs", og.a);
    public static final od bo = oe.a("template_four_turtle_eggs", og.a);
    public static final od bp = oe.a("template_single_face", og.b);
    public static final od bq = oe.a("template_cauldron_level1", og.N, og.M, og.c, og.f, og.e, og.i);
    public static final od br = oe.a("template_cauldron_level2", og.N, og.M, og.c, og.f, og.e, og.i);
    public static final od bs = oe.a("template_cauldron_full", og.N, og.M, og.c, og.f, og.e, og.i);
    public static final od bt = oe.a("template_azalea", og.f, og.i);
    public static final od bu = oe.a("template_potted_azalea_bush", og.q, og.f, og.i);
    public static final od bv = oe.a("template_potted_azalea_bush", og.q, og.f, og.i);
    public static final od bw = oe.a("sniffer_egg", og.f, og.e, og.j, og.k, og.l, og.m);
    public static final od bx = oe.b("generated", og.H);
    public static final od by = oe.b("template_music_disc", og.H);
    public static final od bz = oe.b("handheld", og.H);
    public static final od bA = oe.b("handheld_rod", og.H);
    public static final od bB = oe.b("generated", og.H, og.I);
    public static final od bC = oe.b("generated", og.H, og.I, og.J);
    public static final od bD = oe.b("template_shulker_box", og.c);
    public static final od bE = oe.b("template_bed", og.c);
    public static final od bF = oe.b("template_banner", new og[0]);
    public static final od bG = oe.b("template_skull", new og[0]);
    public static final od bH = oe.a("template_candle", og.a, og.c);
    public static final od bI = oe.a("template_two_candles", og.a, og.c);
    public static final od bJ = oe.a("template_three_candles", og.a, og.c);
    public static final od bK = oe.a("template_four_candles", og.a, og.c);
    public static final od bL = oe.a("template_cake_with_candle", og.L, og.e, og.i, og.f, og.c);
    public static final od bM = oe.a("template_sculk_shrieker", og.e, og.i, og.f, og.c, og.O);
    public static final od bN = oe.a("template_vault", og.f, og.e, og.i, og.g);
    public static final od bO = oe.b("handheld_mace", og.H);

    private static od a(og ... $$0) {
        return new od(Optional.empty(), Optional.empty(), $$0);
    }

    private static od a(String $$0, og ... $$1) {
        return new od(Optional.of(akr.b("block/" + $$0)), Optional.empty(), $$1);
    }

    private static od b(String $$0, og ... $$1) {
        return new od(Optional.of(akr.b("item/" + $$0)), Optional.empty(), $$1);
    }

    private static od a(String $$0, String $$1, og ... $$2) {
        return new od(Optional.of(akr.b("block/" + $$0)), Optional.of($$1), $$2);
    }
}

