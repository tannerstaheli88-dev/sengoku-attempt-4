/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public class an {
    public static final Codec<aq<?>> a = lt.an.r();
    public static final cf b = an.a("impossible", new cf());
    public static final da c = an.a("player_killed_entity", new da());
    public static final da d = an.a("entity_killed_player", new da());
    public static final br e = an.a("enter_block", new br());
    public static final cg f = an.a("inventory_changed", new cg());
    public static final dt g = an.a("recipe_unlocked", new dt());
    public static final dm h = an.a("player_hurt_entity", new dm());
    public static final bu i = an.a("entity_hurt_player", new bu());
    public static final bp j = an.a("enchanted_item", new bp());
    public static final ca k = an.a("filled_bucket", new ca());
    public static final ay l = an.a("brewed_potion", new ay());
    public static final be m = an.a("construct_beacon", new be());
    public static final eh n = an.a("used_ender_eye", new eh());
    public static final ec o = an.a("summoned_entity", new ec());
    public static final ax p = an.a("bred_animals", new ax());
    public static final dq q = an.a("location", new dq());
    public static final dq r = an.a("slept_in_bed", new dq());
    public static final bi s = an.a("cured_zombie_villager", new bi());
    public static final eg t = an.a("villager_trade", new eg());
    public static final cm u = an.a("item_durability_changed", new cm());
    public static final db v = an.a("levitation", new db());
    public static final az w = an.a("changed_dimension", new az());
    public static final dq x = an.a("tick", new dq());
    public static final ee y = an.a("tame_animal", new ee());
    public static final cw z = an.a("placed_block", new cw());
    public static final bf A = an.a("consume_item", new bf());
    public static final bo B = an.a("effects_changed", new bo());
    public static final ei C = an.a("used_totem", new ei());
    public static final bn D = an.a("nether_travel", new bn());
    public static final cc E = an.a("fishing_rod_hooked", new cc());
    public static final ba F = an.a("channeled_lightning", new ba());
    public static final du G = an.a("shot_crossbow", new du());
    public static final cz H = an.a("killed_by_crossbow", new cz());
    public static final dq I = an.a("hero_of_the_village", new dq());
    public static final dq J = an.a("voluntary_exile", new dq());
    public static final dx K = an.a("slide_down_block", new dx());
    public static final av L = an.a("bee_nest_destroyed", new av());
    public static final ef M = an.a("target_hit", new ef());
    public static final cw N = an.a("item_used_on_block", new cw());
    public static final bl O = an.a("default_block_use", new bl());
    public static final au P = an.a("any_block_use", new au());
    public static final dg Q = an.a("player_generates_container_loot", new dg());
    public static final dl R = an.a("thrown_item_picked_up_by_entity", new dl());
    public static final dl S = an.a("thrown_item_picked_up_by_player", new dl());
    public static final dn T = an.a("player_interacted_with_entity", new dn());
    public static final ea U = an.a("started_riding", new ea());
    public static final de V = an.a("lightning_strike", new de());
    public static final ej W = an.a("using_item", new ej());
    public static final bn X = an.a("fall_from_height", new bn());
    public static final bn Y = an.a("ride_entity_in_lava", new bn());
    public static final da Z = an.a("kill_mob_near_sculk_catalyst", new da());
    public static final cw aa = an.a("allay_drop_item_on_block", new cw());
    public static final dq ab = an.a("avoid_vibration", new dq());
    public static final ds ac = an.a("recipe_crafted", new ds());
    public static final ds ad = an.a("crafter_recipe_crafted", new ds());
    public static final bz ae = an.a("fall_after_explosion", new bz());

    private static <T extends aq<?>> T a(String $$0, T $$1) {
        return (T)jz.a(lt.an, $$0, $$1);
    }

    public static aq<?> a(jz<aq<?>> $$0) {
        return b;
    }
}

