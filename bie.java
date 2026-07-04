/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DSL
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.datafixers.types.templates.TypeTemplate
 */
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import java.util.Map;
import java.util.function.Supplier;

public class bie
extends Schema {
    public bie(int $$0, Schema $$1) {
        super($$0, $$1);
    }

    protected static TypeTemplate a(Schema $$0) {
        return DSL.optionalFields((String)"ArmorItems", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0)), (String)"HandItems", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0)), (String)"body_armor_item", (TypeTemplate)bgr.t.in($$0));
    }

    protected static void a(Schema $$0, Map<String, Supplier<TypeTemplate>> $$1, String $$2) {
        $$0.register($$1, $$2, () -> bie.a($$0));
    }

    public Map<String, Supplier<TypeTemplate>> registerEntities(Schema $$0) {
        Map $$12 = super.registerEntities($$0);
        bie.a($$0, $$12, "ArmorStand");
        bie.a($$0, $$12, "Creeper");
        bie.a($$0, $$12, "Skeleton");
        bie.a($$0, $$12, "Spider");
        bie.a($$0, $$12, "Giant");
        bie.a($$0, $$12, "Zombie");
        bie.a($$0, $$12, "Slime");
        bie.a($$0, $$12, "Ghast");
        bie.a($$0, $$12, "PigZombie");
        $$0.register($$12, "Enderman", $$1 -> DSL.optionalFields((String)"carried", (TypeTemplate)bgr.C.in($$0), (TypeTemplate)bie.a($$0)));
        bie.a($$0, $$12, "CaveSpider");
        bie.a($$0, $$12, "Silverfish");
        bie.a($$0, $$12, "Blaze");
        bie.a($$0, $$12, "LavaSlime");
        bie.a($$0, $$12, "EnderDragon");
        bie.a($$0, $$12, "WitherBoss");
        bie.a($$0, $$12, "Bat");
        bie.a($$0, $$12, "Witch");
        bie.a($$0, $$12, "Endermite");
        bie.a($$0, $$12, "Guardian");
        bie.a($$0, $$12, "Pig");
        bie.a($$0, $$12, "Sheep");
        bie.a($$0, $$12, "Cow");
        bie.a($$0, $$12, "Chicken");
        bie.a($$0, $$12, "Squid");
        bie.a($$0, $$12, "Wolf");
        bie.a($$0, $$12, "MushroomCow");
        bie.a($$0, $$12, "SnowMan");
        bie.a($$0, $$12, "Ozelot");
        bie.a($$0, $$12, "VillagerGolem");
        $$0.register($$12, "EntityHorse", $$1 -> DSL.optionalFields((String)"Items", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0)), (String)"ArmorItem", (TypeTemplate)bgr.t.in($$0), (String)"SaddleItem", (TypeTemplate)bgr.t.in($$0), (TypeTemplate)bie.a($$0)));
        bie.a($$0, $$12, "Rabbit");
        $$0.register($$12, "Villager", $$1 -> DSL.optionalFields((String)"Inventory", (TypeTemplate)DSL.list((TypeTemplate)bgr.t.in($$0)), (String)"Offers", (TypeTemplate)DSL.optionalFields((String)"Recipes", (TypeTemplate)DSL.list((TypeTemplate)bgr.x.in($$0))), (TypeTemplate)bie.a($$0)));
        bie.a($$0, $$12, "Shulker");
        $$0.register($$12, "AreaEffectCloud", $$1 -> DSL.optionalFields((String)"Particle", (TypeTemplate)bgr.y.in($$0)));
        $$0.registerSimple($$12, "ShulkerBullet");
        return $$12;
    }

    public void registerTypes(Schema $$0, Map<String, Supplier<TypeTemplate>> $$1, Map<String, Supplier<TypeTemplate>> $$2) {
        super.registerTypes($$0, $$1, $$2);
        $$0.registerType(false, bgr.f, () -> DSL.optionalFields((String)"entities", (TypeTemplate)DSL.list((TypeTemplate)DSL.optionalFields((String)"nbt", (TypeTemplate)bgr.A.in($$0))), (String)"blocks", (TypeTemplate)DSL.list((TypeTemplate)DSL.optionalFields((String)"nbt", (TypeTemplate)bgr.s.in($$0))), (String)"palette", (TypeTemplate)DSL.list((TypeTemplate)bgr.u.in($$0))));
        $$0.registerType(false, bgr.u, DSL::remainder);
        $$0.registerType(false, bgr.v, DSL::remainder);
    }
}

