/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.DSL
 *  com.mojang.datafixers.DataFixUtils
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.datafixers.types.Type
 *  com.mojang.datafixers.types.templates.Hook$HookFunction
 *  com.mojang.datafixers.types.templates.TypeTemplate
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  org.slf4j.Logger
 */
import com.google.common.collect.Maps;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.Hook;
import com.mojang.datafixers.types.templates.TypeTemplate;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import org.slf4j.Logger;

public class bln
extends Schema {
    private static final Logger c = LogUtils.getLogger();
    static final Map<String, String> d = (Map)DataFixUtils.make((Object)Maps.newHashMap(), $$0 -> {
        $$0.put("minecraft:furnace", "Furnace");
        $$0.put("minecraft:lit_furnace", "Furnace");
        $$0.put("minecraft:chest", "Chest");
        $$0.put("minecraft:trapped_chest", "Chest");
        $$0.put("minecraft:ender_chest", "EnderChest");
        $$0.put("minecraft:jukebox", "RecordPlayer");
        $$0.put("minecraft:dispenser", "Trap");
        $$0.put("minecraft:dropper", "Dropper");
        $$0.put("minecraft:sign", "Sign");
        $$0.put("minecraft:mob_spawner", "MobSpawner");
        $$0.put("minecraft:noteblock", "Music");
        $$0.put("minecraft:brewing_stand", "Cauldron");
        $$0.put("minecraft:enhanting_table", "EnchantTable");
        $$0.put("minecraft:command_block", "CommandBlock");
        $$0.put("minecraft:beacon", "Beacon");
        $$0.put("minecraft:skull", "Skull");
        $$0.put("minecraft:daylight_detector", "DLDetector");
        $$0.put("minecraft:hopper", "Hopper");
        $$0.put("minecraft:banner", "Banner");
        $$0.put("minecraft:flower_pot", "FlowerPot");
        $$0.put("minecraft:repeating_command_block", "CommandBlock");
        $$0.put("minecraft:chain_command_block", "CommandBlock");
        $$0.put("minecraft:standing_sign", "Sign");
        $$0.put("minecraft:wall_sign", "Sign");
        $$0.put("minecraft:piston_head", "Piston");
        $$0.put("minecraft:daylight_detector_inverted", "DLDetector");
        $$0.put("minecraft:unpowered_comparator", "Comparator");
        $$0.put("minecraft:powered_comparator", "Comparator");
        $$0.put("minecraft:wall_banner", "Banner");
        $$0.put("minecraft:standing_banner", "Banner");
        $$0.put("minecraft:structure_block", "Structure");
        $$0.put("minecraft:end_portal", "Airportal");
        $$0.put("minecraft:end_gateway", "EndGateway");
        $$0.put("minecraft:shield", "Banner");
    });
    public static final Map<String, String> a = Map.of("minecraft:armor_stand", "ArmorStand", "minecraft:painting", "Painting");
    protected static final Hook.HookFunction b = new Hook.HookFunction(){

        public <T> T apply(DynamicOps<T> $$0, T $$1) {
            return bln.a(new Dynamic($$0, $$1), d, a);
        }
    };

    public bln(int $$0, Schema $$1) {
        super($$0, $$1);
    }

    protected static TypeTemplate a(Schema $$0) {
        return DSL.optionalFields((String)"Equipment", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0)));
    }

    protected static void a(Schema $$0, Map<String, Supplier<TypeTemplate>> $$1, String $$2) {
        $$0.register($$1, $$2, () -> bln.a($$0));
    }

    protected static void b(Schema $$0, Map<String, Supplier<TypeTemplate>> $$1, String $$2) {
        $$0.register($$1, $$2, () -> DSL.optionalFields((String)"inTile", (TypeTemplate)bgr.C.in($$0)));
    }

    protected static void c(Schema $$0, Map<String, Supplier<TypeTemplate>> $$1, String $$2) {
        $$0.register($$1, $$2, () -> DSL.optionalFields((String)"DisplayTile", (TypeTemplate)bgr.C.in($$0)));
    }

    protected static void d(Schema $$0, Map<String, Supplier<TypeTemplate>> $$1, String $$2) {
        $$0.register($$1, $$2, () -> DSL.optionalFields((String)"Items", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0))));
    }

    public Map<String, Supplier<TypeTemplate>> registerEntities(Schema $$0) {
        HashMap $$12 = Maps.newHashMap();
        $$0.register((Map)$$12, "Item", $$1 -> DSL.optionalFields((String)"Item", (TypeTemplate)bgr.t.in($$0)));
        $$0.registerSimple((Map)$$12, "XPOrb");
        bln.b($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "ThrownEgg");
        $$0.registerSimple((Map)$$12, "LeashKnot");
        $$0.registerSimple((Map)$$12, "Painting");
        $$0.register((Map)$$12, "Arrow", $$1 -> DSL.optionalFields((String)"inTile", (TypeTemplate)bgr.C.in($$0)));
        $$0.register((Map)$$12, "TippedArrow", $$1 -> DSL.optionalFields((String)"inTile", (TypeTemplate)bgr.C.in($$0)));
        $$0.register((Map)$$12, "SpectralArrow", $$1 -> DSL.optionalFields((String)"inTile", (TypeTemplate)bgr.C.in($$0)));
        bln.b($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Snowball");
        bln.b($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Fireball");
        bln.b($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "SmallFireball");
        bln.b($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "ThrownEnderpearl");
        $$0.registerSimple((Map)$$12, "EyeOfEnderSignal");
        $$0.register((Map)$$12, "ThrownPotion", $$1 -> DSL.optionalFields((String)"inTile", (TypeTemplate)bgr.C.in($$0), (String)"Potion", (TypeTemplate)bgr.t.in($$0)));
        bln.b($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "ThrownExpBottle");
        $$0.register((Map)$$12, "ItemFrame", $$1 -> DSL.optionalFields((String)"Item", (TypeTemplate)bgr.t.in($$0)));
        bln.b($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "WitherSkull");
        $$0.registerSimple((Map)$$12, "PrimedTnt");
        $$0.register((Map)$$12, "FallingSand", $$1 -> DSL.optionalFields((String)"Block", (TypeTemplate)bgr.C.in($$0), (String)"TileEntityData", (TypeTemplate)bgr.s.in($$0)));
        $$0.register((Map)$$12, "FireworksRocketEntity", $$1 -> DSL.optionalFields((String)"FireworksItem", (TypeTemplate)bgr.t.in($$0)));
        $$0.registerSimple((Map)$$12, "Boat");
        $$0.register((Map)$$12, "Minecart", () -> DSL.optionalFields((String)"DisplayTile", (TypeTemplate)bgr.C.in($$0), (String)"Items", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0))));
        bln.c($$0, $$12, "MinecartRideable");
        $$0.register((Map)$$12, "MinecartChest", $$1 -> DSL.optionalFields((String)"DisplayTile", (TypeTemplate)bgr.C.in($$0), (String)"Items", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0))));
        bln.c($$0, $$12, "MinecartFurnace");
        bln.c($$0, $$12, "MinecartTNT");
        $$0.register((Map)$$12, "MinecartSpawner", () -> DSL.optionalFields((String)"DisplayTile", (TypeTemplate)bgr.C.in($$0), (TypeTemplate)bgr.F.in($$0)));
        $$0.register((Map)$$12, "MinecartHopper", $$1 -> DSL.optionalFields((String)"DisplayTile", (TypeTemplate)bgr.C.in($$0), (String)"Items", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0))));
        bln.c($$0, $$12, "MinecartCommandBlock");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "ArmorStand");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Creeper");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Skeleton");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Spider");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Giant");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Zombie");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Slime");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Ghast");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "PigZombie");
        $$0.register((Map)$$12, "Enderman", $$1 -> DSL.optionalFields((String)"carried", (TypeTemplate)bgr.C.in($$0), (TypeTemplate)bln.a($$0)));
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "CaveSpider");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Silverfish");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Blaze");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "LavaSlime");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "EnderDragon");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "WitherBoss");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Bat");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Witch");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Endermite");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Guardian");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Pig");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Sheep");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Cow");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Chicken");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Squid");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Wolf");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "MushroomCow");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "SnowMan");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Ozelot");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "VillagerGolem");
        $$0.register((Map)$$12, "EntityHorse", $$1 -> DSL.optionalFields((String)"Items", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0)), (String)"ArmorItem", (TypeTemplate)bgr.t.in($$0), (String)"SaddleItem", (TypeTemplate)bgr.t.in($$0), (TypeTemplate)bln.a($$0)));
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Rabbit");
        $$0.register((Map)$$12, "Villager", $$1 -> DSL.optionalFields((String)"Inventory", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0)), (String)"Offers", (TypeTemplate)DSL.optionalFields((String)"Recipes", (TypeTemplate)DSL.list((TypeTemplate)bgr.x.in($$0))), (TypeTemplate)bln.a($$0)));
        $$0.registerSimple((Map)$$12, "EnderCrystal");
        $$0.register((Map)$$12, "AreaEffectCloud", $$1 -> DSL.optionalFields((String)"Particle", (TypeTemplate)bgr.y.in($$0)));
        $$0.registerSimple((Map)$$12, "ShulkerBullet");
        $$0.registerSimple((Map)$$12, "DragonFireball");
        bln.a($$0, (Map<String, Supplier<TypeTemplate>>)$$12, "Shulker");
        return $$12;
    }

    public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema $$0) {
        HashMap $$12 = Maps.newHashMap();
        bln.d($$0, $$12, "Furnace");
        bln.d($$0, $$12, "Chest");
        $$0.registerSimple((Map)$$12, "EnderChest");
        $$0.register((Map)$$12, "RecordPlayer", $$1 -> DSL.optionalFields((String)"RecordItem", (TypeTemplate)bgr.t.in($$0)));
        bln.d($$0, $$12, "Trap");
        bln.d($$0, $$12, "Dropper");
        $$0.registerSimple((Map)$$12, "Sign");
        $$0.register((Map)$$12, "MobSpawner", $$1 -> bgr.F.in($$0));
        $$0.registerSimple((Map)$$12, "Music");
        $$0.registerSimple((Map)$$12, "Piston");
        bln.d($$0, $$12, "Cauldron");
        $$0.registerSimple((Map)$$12, "EnchantTable");
        $$0.registerSimple((Map)$$12, "Airportal");
        $$0.registerSimple((Map)$$12, "Control");
        $$0.registerSimple((Map)$$12, "Beacon");
        $$0.registerSimple((Map)$$12, "Skull");
        $$0.registerSimple((Map)$$12, "DLDetector");
        bln.d($$0, $$12, "Hopper");
        $$0.registerSimple((Map)$$12, "Comparator");
        $$0.register((Map)$$12, "FlowerPot", $$1 -> DSL.optionalFields((String)"Item", (TypeTemplate)DSL.or((TypeTemplate)DSL.constType((Type)DSL.intType()), (TypeTemplate)bgr.D.in($$0))));
        $$0.registerSimple((Map)$$12, "Banner");
        $$0.registerSimple((Map)$$12, "Structure");
        $$0.registerSimple((Map)$$12, "EndGateway");
        return $$12;
    }

    public void registerTypes(Schema $$0, Map<String, Supplier<TypeTemplate>> $$1, Map<String, Supplier<TypeTemplate>> $$2) {
        $$0.registerType(false, bgr.a, DSL::remainder);
        $$0.registerType(false, bgr.b, () -> DSL.optionalFields((String)"Inventory", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0)), (String)"EnderItems", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0))));
        $$0.registerType(false, bgr.c, () -> DSL.fields((String)"Level", (TypeTemplate)DSL.optionalFields((String)"Entities", (TypeTemplate)DSL.list((TypeTemplate)bgr.A.in($$0)), (String)"TileEntities", (TypeTemplate)DSL.list((TypeTemplate)DSL.or((TypeTemplate)bgr.s.in($$0), (TypeTemplate)DSL.remainder())), (String)"TileTicks", (TypeTemplate)DSL.list((TypeTemplate)DSL.fields((String)"i", (TypeTemplate)bgr.C.in($$0))))));
        $$0.registerType(true, bgr.s, () -> DSL.optionalFields((String)"components", (TypeTemplate)bgr.w.in($$0), (TypeTemplate)DSL.taggedChoiceLazy((String)"id", (Type)DSL.string(), (Map)$$2)));
        $$0.registerType(true, bgr.A, () -> DSL.optionalFields((String)"Riding", (TypeTemplate)bgr.A.in($$0), (TypeTemplate)bgr.B.in($$0)));
        $$0.registerType(false, bgr.z, () -> DSL.constType(bid.a()));
        $$0.registerType(true, bgr.B, () -> DSL.taggedChoiceLazy((String)"id", (Type)DSL.string(), (Map)$$1));
        $$0.registerType(true, bgr.t, () -> DSL.hook((TypeTemplate)DSL.optionalFields((String)"id", (TypeTemplate)DSL.or((TypeTemplate)DSL.constType((Type)DSL.intType()), (TypeTemplate)bgr.D.in($$0)), (String)"tag", (TypeTemplate)DSL.optionalFields((Pair[])new Pair[]{Pair.of((Object)"EntityTag", (Object)bgr.A.in($$0)), Pair.of((Object)"BlockEntityTag", (Object)bgr.s.in($$0)), Pair.of((Object)"CanDestroy", (Object)DSL.list((TypeTemplate)bgr.C.in($$0))), Pair.of((Object)"CanPlaceOn", (Object)DSL.list((TypeTemplate)bgr.C.in($$0))), Pair.of((Object)"Items", (Object)DSL.list((TypeTemplate)bgr.t.in($$0))), Pair.of((Object)"ChargedProjectiles", (Object)DSL.list((TypeTemplate)bgr.t.in($$0)))})), (Hook.HookFunction)b, (Hook.HookFunction)Hook.HookFunction.IDENTITY));
        $$0.registerType(false, bgr.e, DSL::remainder);
        $$0.registerType(false, bgr.C, () -> DSL.or((TypeTemplate)DSL.constType((Type)DSL.intType()), (TypeTemplate)DSL.constType(bid.a())));
        $$0.registerType(false, bgr.D, () -> DSL.constType(bid.a()));
        $$0.registerType(false, bgr.g, DSL::remainder);
        $$0.registerType(false, bgr.h, DSL::remainder);
        $$0.registerType(false, bgr.i, DSL::remainder);
        $$0.registerType(false, bgr.j, DSL::remainder);
        $$0.registerType(false, bgr.k, DSL::remainder);
        $$0.registerType(false, bgr.l, DSL::remainder);
        $$0.registerType(false, bgr.m, DSL::remainder);
        $$0.registerType(false, bgr.o, () -> DSL.optionalFields((String)"data", (TypeTemplate)DSL.optionalFields((String)"Objectives", (TypeTemplate)DSL.list((TypeTemplate)bgr.H.in($$0)), (String)"Teams", (TypeTemplate)DSL.list((TypeTemplate)bgr.I.in($$0)))));
        $$0.registerType(false, bgr.n, () -> DSL.optionalFields((String)"data", (TypeTemplate)DSL.optionalFields((String)"Features", (TypeTemplate)DSL.compoundList((TypeTemplate)bgr.G.in($$0)))));
        $$0.registerType(false, bgr.G, DSL::remainder);
        $$0.registerType(false, bgr.H, DSL::remainder);
        $$0.registerType(false, bgr.I, DSL::remainder);
        $$0.registerType(true, bgr.F, DSL::remainder);
        $$0.registerType(false, bgr.q, DSL::remainder);
        $$0.registerType(false, bgr.M, DSL::remainder);
        $$0.registerType(false, bgr.r, () -> DSL.optionalFields((String)"Entities", (TypeTemplate)DSL.list((TypeTemplate)bgr.A.in($$0))));
        $$0.registerType(true, bgr.w, DSL::remainder);
        $$0.registerType(true, bgr.x, () -> DSL.optionalFields((String)"buy", (TypeTemplate)bgr.t.in($$0), (String)"buyB", (TypeTemplate)bgr.t.in($$0), (String)"sell", (TypeTemplate)bgr.t.in($$0)));
        $$0.registerType(true, bgr.y, () -> DSL.constType((Type)DSL.string()));
    }

    protected static <T> T a(Dynamic<T> $$0, Map<String, String> $$1, Map<String, String> $$2) {
        return (T)$$0.update("tag", $$3 -> $$3.update("BlockEntityTag", $$2 -> {
            Object $$3 = $$0.get("id").asString().result().map(bid::a).orElse("minecraft:air");
            if (!"minecraft:air".equals($$3)) {
                String $$4 = (String)$$1.get($$3);
                if ($$4 == null) {
                    c.warn("Unable to resolve BlockEntity for ItemStack: {}", $$3);
                } else {
                    return $$2.set("id", $$0.createString($$4));
                }
            }
            return $$2;
        }).update("EntityTag", $$2 -> {
            if ($$2.get("id").result().isPresent()) {
                return $$2;
            }
            Object $$3 = bid.a($$0.get("id").asString(""));
            String $$4 = (String)$$2.get($$3);
            if ($$4 != null) {
                return $$2.set("id", $$0.createString($$4));
            }
            return $$2;
        })).getValue();
    }
}

