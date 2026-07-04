/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.DSL
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.datafixers.types.Type
 *  com.mojang.datafixers.types.templates.Hook$HookFunction
 *  com.mojang.datafixers.types.templates.TypeTemplate
 *  com.mojang.datafixers.util.Pair
 */
import com.google.common.collect.Maps;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.Hook;
import com.mojang.datafixers.types.templates.TypeTemplate;
import com.mojang.datafixers.util.Pair;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class bit
extends bid {
    public bit(int $$0, Schema $$1) {
        super($$0, $$1);
    }

    protected static void a(Schema $$0, Map<String, Supplier<TypeTemplate>> $$1, String $$2) {
        $$0.register($$1, $$2, () -> bie.a($$0));
    }

    protected static void b(Schema $$0, Map<String, Supplier<TypeTemplate>> $$1, String $$2) {
        $$0.register($$1, $$2, () -> DSL.optionalFields((String)"Items", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0))));
    }

    public Map<String, Supplier<TypeTemplate>> registerEntities(Schema $$0) {
        HashMap $$12 = Maps.newHashMap();
        $$0.register((Map)$$12, "minecraft:area_effect_cloud", $$1 -> DSL.optionalFields((String)"Particle", (TypeTemplate)bgr.y.in($$0)));
        bit.a($$0, $$12, "minecraft:armor_stand");
        $$0.register((Map)$$12, "minecraft:arrow", $$1 -> DSL.optionalFields((String)"inBlockState", (TypeTemplate)bgr.u.in($$0)));
        bit.a($$0, $$12, "minecraft:bat");
        bit.a($$0, $$12, "minecraft:blaze");
        $$0.registerSimple((Map)$$12, "minecraft:boat");
        bit.a($$0, $$12, "minecraft:cave_spider");
        $$0.register((Map)$$12, "minecraft:chest_minecart", $$1 -> DSL.optionalFields((String)"DisplayState", (TypeTemplate)bgr.u.in($$0), (String)"Items", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0))));
        bit.a($$0, $$12, "minecraft:chicken");
        $$0.register((Map)$$12, "minecraft:commandblock_minecart", $$1 -> DSL.optionalFields((String)"DisplayState", (TypeTemplate)bgr.u.in($$0)));
        bit.a($$0, $$12, "minecraft:cow");
        bit.a($$0, $$12, "minecraft:creeper");
        $$0.register((Map)$$12, "minecraft:donkey", $$1 -> DSL.optionalFields((String)"Items", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0)), (String)"SaddleItem", (TypeTemplate)bgr.t.in($$0), (TypeTemplate)bie.a($$0)));
        $$0.registerSimple((Map)$$12, "minecraft:dragon_fireball");
        $$0.registerSimple((Map)$$12, "minecraft:egg");
        bit.a($$0, $$12, "minecraft:elder_guardian");
        $$0.registerSimple((Map)$$12, "minecraft:ender_crystal");
        bit.a($$0, $$12, "minecraft:ender_dragon");
        $$0.register((Map)$$12, "minecraft:enderman", $$1 -> DSL.optionalFields((String)"carriedBlockState", (TypeTemplate)bgr.u.in($$0), (TypeTemplate)bie.a($$0)));
        bit.a($$0, $$12, "minecraft:endermite");
        $$0.registerSimple((Map)$$12, "minecraft:ender_pearl");
        $$0.registerSimple((Map)$$12, "minecraft:evocation_fangs");
        bit.a($$0, $$12, "minecraft:evocation_illager");
        $$0.registerSimple((Map)$$12, "minecraft:eye_of_ender_signal");
        $$0.register((Map)$$12, "minecraft:falling_block", $$1 -> DSL.optionalFields((String)"BlockState", (TypeTemplate)bgr.u.in($$0), (String)"TileEntityData", (TypeTemplate)bgr.s.in($$0)));
        $$0.registerSimple((Map)$$12, "minecraft:fireball");
        $$0.register((Map)$$12, "minecraft:fireworks_rocket", $$1 -> DSL.optionalFields((String)"FireworksItem", (TypeTemplate)bgr.t.in($$0)));
        $$0.register((Map)$$12, "minecraft:furnace_minecart", $$1 -> DSL.optionalFields((String)"DisplayState", (TypeTemplate)bgr.u.in($$0)));
        bit.a($$0, $$12, "minecraft:ghast");
        bit.a($$0, $$12, "minecraft:giant");
        bit.a($$0, $$12, "minecraft:guardian");
        $$0.register((Map)$$12, "minecraft:hopper_minecart", $$1 -> DSL.optionalFields((String)"DisplayState", (TypeTemplate)bgr.u.in($$0), (String)"Items", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0))));
        $$0.register((Map)$$12, "minecraft:horse", $$1 -> DSL.optionalFields((String)"ArmorItem", (TypeTemplate)bgr.t.in($$0), (String)"SaddleItem", (TypeTemplate)bgr.t.in($$0), (TypeTemplate)bie.a($$0)));
        bit.a($$0, $$12, "minecraft:husk");
        $$0.registerSimple((Map)$$12, "minecraft:illusion_illager");
        $$0.register((Map)$$12, "minecraft:item", $$1 -> DSL.optionalFields((String)"Item", (TypeTemplate)bgr.t.in($$0)));
        $$0.register((Map)$$12, "minecraft:item_frame", $$1 -> DSL.optionalFields((String)"Item", (TypeTemplate)bgr.t.in($$0)));
        $$0.registerSimple((Map)$$12, "minecraft:leash_knot");
        $$0.register((Map)$$12, "minecraft:llama", $$1 -> DSL.optionalFields((String)"Items", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0)), (String)"SaddleItem", (TypeTemplate)bgr.t.in($$0), (String)"DecorItem", (TypeTemplate)bgr.t.in($$0), (TypeTemplate)bie.a($$0)));
        $$0.registerSimple((Map)$$12, "minecraft:llama_spit");
        bit.a($$0, $$12, "minecraft:magma_cube");
        $$0.register((Map)$$12, "minecraft:minecart", $$1 -> DSL.optionalFields((String)"DisplayState", (TypeTemplate)bgr.u.in($$0)));
        bit.a($$0, $$12, "minecraft:mooshroom");
        $$0.register((Map)$$12, "minecraft:mule", $$1 -> DSL.optionalFields((String)"Items", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0)), (String)"SaddleItem", (TypeTemplate)bgr.t.in($$0), (TypeTemplate)bie.a($$0)));
        bit.a($$0, $$12, "minecraft:ocelot");
        $$0.registerSimple((Map)$$12, "minecraft:painting");
        $$0.registerSimple((Map)$$12, "minecraft:parrot");
        bit.a($$0, $$12, "minecraft:pig");
        bit.a($$0, $$12, "minecraft:polar_bear");
        $$0.register((Map)$$12, "minecraft:potion", $$1 -> DSL.optionalFields((String)"Potion", (TypeTemplate)bgr.t.in($$0)));
        bit.a($$0, $$12, "minecraft:rabbit");
        bit.a($$0, $$12, "minecraft:sheep");
        bit.a($$0, $$12, "minecraft:shulker");
        $$0.registerSimple((Map)$$12, "minecraft:shulker_bullet");
        bit.a($$0, $$12, "minecraft:silverfish");
        bit.a($$0, $$12, "minecraft:skeleton");
        $$0.register((Map)$$12, "minecraft:skeleton_horse", $$1 -> DSL.optionalFields((String)"SaddleItem", (TypeTemplate)bgr.t.in($$0), (TypeTemplate)bie.a($$0)));
        bit.a($$0, $$12, "minecraft:slime");
        $$0.registerSimple((Map)$$12, "minecraft:small_fireball");
        $$0.registerSimple((Map)$$12, "minecraft:snowball");
        bit.a($$0, $$12, "minecraft:snowman");
        $$0.register((Map)$$12, "minecraft:spawner_minecart", $$1 -> DSL.optionalFields((String)"DisplayState", (TypeTemplate)bgr.u.in($$0), (TypeTemplate)bgr.F.in($$0)));
        $$0.register((Map)$$12, "minecraft:spectral_arrow", $$1 -> DSL.optionalFields((String)"inBlockState", (TypeTemplate)bgr.u.in($$0)));
        bit.a($$0, $$12, "minecraft:spider");
        bit.a($$0, $$12, "minecraft:squid");
        bit.a($$0, $$12, "minecraft:stray");
        $$0.registerSimple((Map)$$12, "minecraft:tnt");
        $$0.register((Map)$$12, "minecraft:tnt_minecart", $$1 -> DSL.optionalFields((String)"DisplayState", (TypeTemplate)bgr.u.in($$0)));
        bit.a($$0, $$12, "minecraft:vex");
        $$0.register((Map)$$12, "minecraft:villager", $$1 -> DSL.optionalFields((String)"Inventory", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0)), (String)"Offers", (TypeTemplate)DSL.optionalFields((String)"Recipes", (TypeTemplate)DSL.list((TypeTemplate)bgr.x.in($$0))), (TypeTemplate)bie.a($$0)));
        bit.a($$0, $$12, "minecraft:villager_golem");
        bit.a($$0, $$12, "minecraft:vindication_illager");
        bit.a($$0, $$12, "minecraft:witch");
        bit.a($$0, $$12, "minecraft:wither");
        bit.a($$0, $$12, "minecraft:wither_skeleton");
        $$0.registerSimple((Map)$$12, "minecraft:wither_skull");
        bit.a($$0, $$12, "minecraft:wolf");
        $$0.registerSimple((Map)$$12, "minecraft:xp_bottle");
        $$0.registerSimple((Map)$$12, "minecraft:xp_orb");
        bit.a($$0, $$12, "minecraft:zombie");
        $$0.register((Map)$$12, "minecraft:zombie_horse", $$1 -> DSL.optionalFields((String)"SaddleItem", (TypeTemplate)bgr.t.in($$0), (TypeTemplate)bie.a($$0)));
        bit.a($$0, $$12, "minecraft:zombie_pigman");
        $$0.register((Map)$$12, "minecraft:zombie_villager", $$1 -> DSL.optionalFields((String)"Offers", (TypeTemplate)DSL.optionalFields((String)"Recipes", (TypeTemplate)DSL.list((TypeTemplate)bgr.x.in($$0))), (TypeTemplate)bie.a($$0)));
        return $$12;
    }

    public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema $$0) {
        HashMap $$12 = Maps.newHashMap();
        bit.b($$0, $$12, "minecraft:furnace");
        bit.b($$0, $$12, "minecraft:chest");
        bit.b($$0, $$12, "minecraft:trapped_chest");
        $$0.registerSimple((Map)$$12, "minecraft:ender_chest");
        $$0.register((Map)$$12, "minecraft:jukebox", $$1 -> DSL.optionalFields((String)"RecordItem", (TypeTemplate)bgr.t.in($$0)));
        bit.b($$0, $$12, "minecraft:dispenser");
        bit.b($$0, $$12, "minecraft:dropper");
        $$0.registerSimple((Map)$$12, "minecraft:sign");
        $$0.register((Map)$$12, "minecraft:mob_spawner", $$1 -> bgr.F.in($$0));
        $$0.register((Map)$$12, "minecraft:piston", $$1 -> DSL.optionalFields((String)"blockState", (TypeTemplate)bgr.u.in($$0)));
        bit.b($$0, $$12, "minecraft:brewing_stand");
        $$0.registerSimple((Map)$$12, "minecraft:enchanting_table");
        $$0.registerSimple((Map)$$12, "minecraft:end_portal");
        $$0.registerSimple((Map)$$12, "minecraft:beacon");
        $$0.registerSimple((Map)$$12, "minecraft:skull");
        $$0.registerSimple((Map)$$12, "minecraft:daylight_detector");
        bit.b($$0, $$12, "minecraft:hopper");
        $$0.registerSimple((Map)$$12, "minecraft:comparator");
        $$0.registerSimple((Map)$$12, "minecraft:banner");
        $$0.registerSimple((Map)$$12, "minecraft:structure_block");
        $$0.registerSimple((Map)$$12, "minecraft:end_gateway");
        $$0.registerSimple((Map)$$12, "minecraft:command_block");
        bit.b($$0, $$12, "minecraft:shulker_box");
        $$0.registerSimple((Map)$$12, "minecraft:bed");
        return $$12;
    }

    public void registerTypes(Schema $$0, Map<String, Supplier<TypeTemplate>> $$1, Map<String, Supplier<TypeTemplate>> $$2) {
        $$0.registerType(false, bgr.a, DSL::remainder);
        $$0.registerType(false, bgr.J, () -> DSL.constType(bit.a()));
        $$0.registerType(false, bgr.b, () -> DSL.optionalFields((Pair[])new Pair[]{Pair.of((Object)"RootVehicle", (Object)DSL.optionalFields((String)"Entity", (TypeTemplate)bgr.A.in($$0))), Pair.of((Object)"Inventory", (Object)DSL.list((TypeTemplate)bgr.t.in($$0))), Pair.of((Object)"EnderItems", (Object)DSL.list((TypeTemplate)bgr.t.in($$0))), Pair.of((Object)"ShoulderEntityLeft", (Object)bgr.A.in($$0)), Pair.of((Object)"ShoulderEntityRight", (Object)bgr.A.in($$0)), Pair.of((Object)"recipeBook", (Object)DSL.optionalFields((String)"recipes", (TypeTemplate)DSL.list((TypeTemplate)bgr.J.in($$0)), (String)"toBeDisplayed", (TypeTemplate)DSL.list((TypeTemplate)bgr.J.in($$0))))}));
        $$0.registerType(false, bgr.c, () -> DSL.fields((String)"Level", (TypeTemplate)DSL.optionalFields((String)"Entities", (TypeTemplate)DSL.list((TypeTemplate)bgr.A.in($$0)), (String)"TileEntities", (TypeTemplate)DSL.list((TypeTemplate)DSL.or((TypeTemplate)bgr.s.in($$0), (TypeTemplate)DSL.remainder())), (String)"TileTicks", (TypeTemplate)DSL.list((TypeTemplate)DSL.fields((String)"i", (TypeTemplate)bgr.C.in($$0))), (String)"Sections", (TypeTemplate)DSL.list((TypeTemplate)DSL.optionalFields((String)"Palette", (TypeTemplate)DSL.list((TypeTemplate)bgr.u.in($$0)))))));
        $$0.registerType(true, bgr.s, () -> DSL.optionalFields((String)"components", (TypeTemplate)bgr.w.in($$0), (TypeTemplate)DSL.taggedChoiceLazy((String)"id", bit.a(), (Map)$$2)));
        $$0.registerType(true, bgr.A, () -> DSL.optionalFields((String)"Passengers", (TypeTemplate)DSL.list((TypeTemplate)bgr.A.in($$0)), (TypeTemplate)bgr.B.in($$0)));
        $$0.registerType(true, bgr.B, () -> DSL.taggedChoiceLazy((String)"id", bit.a(), (Map)$$1));
        $$0.registerType(true, bgr.t, () -> DSL.hook((TypeTemplate)DSL.optionalFields((String)"id", (TypeTemplate)bgr.D.in($$0), (String)"tag", (TypeTemplate)DSL.optionalFields((Pair[])new Pair[]{Pair.of((Object)"EntityTag", (Object)bgr.A.in($$0)), Pair.of((Object)"BlockEntityTag", (Object)bgr.s.in($$0)), Pair.of((Object)"CanDestroy", (Object)DSL.list((TypeTemplate)bgr.C.in($$0))), Pair.of((Object)"CanPlaceOn", (Object)DSL.list((TypeTemplate)bgr.C.in($$0))), Pair.of((Object)"Items", (Object)DSL.list((TypeTemplate)bgr.t.in($$0))), Pair.of((Object)"ChargedProjectiles", (Object)DSL.list((TypeTemplate)bgr.t.in($$0)))})), (Hook.HookFunction)bll.b, (Hook.HookFunction)Hook.HookFunction.IDENTITY));
        $$0.registerType(false, bgr.d, () -> DSL.compoundList((TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0))));
        $$0.registerType(false, bgr.e, DSL::remainder);
        $$0.registerType(false, bgr.f, () -> DSL.optionalFields((String)"entities", (TypeTemplate)DSL.list((TypeTemplate)DSL.optionalFields((String)"nbt", (TypeTemplate)bgr.A.in($$0))), (String)"blocks", (TypeTemplate)DSL.list((TypeTemplate)DSL.optionalFields((String)"nbt", (TypeTemplate)bgr.s.in($$0))), (String)"palette", (TypeTemplate)DSL.list((TypeTemplate)bgr.u.in($$0))));
        $$0.registerType(false, bgr.C, () -> DSL.constType(bit.a()));
        $$0.registerType(false, bgr.D, () -> DSL.constType(bit.a()));
        $$0.registerType(false, bgr.u, DSL::remainder);
        $$0.registerType(false, bgr.v, DSL::remainder);
        Supplier<TypeTemplate> $$3 = () -> DSL.compoundList((TypeTemplate)bgr.D.in($$0), (TypeTemplate)DSL.constType((Type)DSL.intType()));
        $$0.registerType(false, bgr.g, () -> DSL.optionalFields((String)"stats", (TypeTemplate)DSL.optionalFields((Pair[])new Pair[]{Pair.of((Object)"minecraft:mined", (Object)DSL.compoundList((TypeTemplate)bgr.C.in($$0), (TypeTemplate)DSL.constType((Type)DSL.intType()))), Pair.of((Object)"minecraft:crafted", (Object)((TypeTemplate)$$3.get())), Pair.of((Object)"minecraft:used", (Object)((TypeTemplate)$$3.get())), Pair.of((Object)"minecraft:broken", (Object)((TypeTemplate)$$3.get())), Pair.of((Object)"minecraft:picked_up", (Object)((TypeTemplate)$$3.get())), Pair.of((Object)"minecraft:dropped", (Object)((TypeTemplate)$$3.get())), Pair.of((Object)"minecraft:killed", (Object)DSL.compoundList((TypeTemplate)bgr.z.in($$0), (TypeTemplate)DSL.constType((Type)DSL.intType()))), Pair.of((Object)"minecraft:killed_by", (Object)DSL.compoundList((TypeTemplate)bgr.z.in($$0), (TypeTemplate)DSL.constType((Type)DSL.intType()))), Pair.of((Object)"minecraft:custom", (Object)DSL.compoundList((TypeTemplate)DSL.constType(bit.a()), (TypeTemplate)DSL.constType((Type)DSL.intType())))})));
        $$0.registerType(false, bgr.h, DSL::remainder);
        $$0.registerType(false, bgr.i, DSL::remainder);
        $$0.registerType(false, bgr.j, DSL::remainder);
        $$0.registerType(false, bgr.k, DSL::remainder);
        $$0.registerType(false, bgr.l, DSL::remainder);
        $$0.registerType(false, bgr.m, DSL::remainder);
        $$0.registerType(false, bgr.o, () -> DSL.optionalFields((String)"data", (TypeTemplate)DSL.optionalFields((String)"Objectives", (TypeTemplate)DSL.list((TypeTemplate)bgr.H.in($$0)), (String)"Teams", (TypeTemplate)DSL.list((TypeTemplate)bgr.I.in($$0)))));
        $$0.registerType(false, bgr.n, () -> DSL.optionalFields((String)"data", (TypeTemplate)DSL.optionalFields((String)"Features", (TypeTemplate)DSL.compoundList((TypeTemplate)bgr.G.in($$0)))));
        $$0.registerType(false, bgr.G, DSL::remainder);
        Map<String, Supplier<TypeTemplate>> $$4 = bis.a($$0);
        $$0.registerType(false, bgr.H, () -> DSL.hook((TypeTemplate)DSL.optionalFields((String)"CriteriaType", (TypeTemplate)DSL.taggedChoiceLazy((String)"type", (Type)DSL.string(), (Map)$$4)), (Hook.HookFunction)bis.c, (Hook.HookFunction)bis.d));
        $$0.registerType(false, bgr.I, DSL::remainder);
        $$0.registerType(true, bgr.F, () -> DSL.optionalFields((String)"SpawnPotentials", (TypeTemplate)DSL.list((TypeTemplate)DSL.fields((String)"Entity", (TypeTemplate)bgr.A.in($$0))), (String)"SpawnData", (TypeTemplate)bgr.A.in($$0)));
        $$0.registerType(false, bgr.p, () -> DSL.optionalFields((String)"minecraft:adventure/adventuring_time", (TypeTemplate)DSL.optionalFields((String)"criteria", (TypeTemplate)DSL.compoundList((TypeTemplate)bgr.K.in($$0), (TypeTemplate)DSL.constType((Type)DSL.string()))), (String)"minecraft:adventure/kill_a_mob", (TypeTemplate)DSL.optionalFields((String)"criteria", (TypeTemplate)DSL.compoundList((TypeTemplate)bgr.z.in($$0), (TypeTemplate)DSL.constType((Type)DSL.string()))), (String)"minecraft:adventure/kill_all_mobs", (TypeTemplate)DSL.optionalFields((String)"criteria", (TypeTemplate)DSL.compoundList((TypeTemplate)bgr.z.in($$0), (TypeTemplate)DSL.constType((Type)DSL.string()))), (String)"minecraft:husbandry/bred_all_animals", (TypeTemplate)DSL.optionalFields((String)"criteria", (TypeTemplate)DSL.compoundList((TypeTemplate)bgr.z.in($$0), (TypeTemplate)DSL.constType((Type)DSL.string())))));
        $$0.registerType(false, bgr.K, () -> DSL.constType(bit.a()));
        $$0.registerType(false, bgr.z, () -> DSL.constType(bit.a()));
        $$0.registerType(false, bgr.q, DSL::remainder);
        $$0.registerType(false, bgr.M, DSL::remainder);
        $$0.registerType(false, bgr.r, () -> DSL.optionalFields((String)"Entities", (TypeTemplate)DSL.list((TypeTemplate)bgr.A.in($$0))));
        $$0.registerType(true, bgr.w, DSL::remainder);
        $$0.registerType(true, bgr.x, () -> DSL.optionalFields((String)"buy", (TypeTemplate)bgr.t.in($$0), (String)"buyB", (TypeTemplate)bgr.t.in($$0), (String)"sell", (TypeTemplate)bgr.t.in($$0)));
        $$0.registerType(true, bgr.y, () -> DSL.constType((Type)DSL.string()));
    }
}

