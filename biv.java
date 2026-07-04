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

public class biv
extends bid {
    public biv(int $$0, Schema $$1) {
        super($$0, $$1);
    }

    protected static void a(Schema $$0, Map<String, Supplier<TypeTemplate>> $$1, String $$2) {
        $$0.register($$1, $$2, () -> bie.a($$0));
    }

    public Map<String, Supplier<TypeTemplate>> registerEntities(Schema $$0) {
        Map $$12 = super.registerEntities($$0);
        biv.a($$0, $$12, "minecraft:turtle");
        biv.a($$0, $$12, "minecraft:cod_mob");
        biv.a($$0, $$12, "minecraft:tropical_fish");
        biv.a($$0, $$12, "minecraft:salmon_mob");
        biv.a($$0, $$12, "minecraft:puffer_fish");
        biv.a($$0, $$12, "minecraft:phantom");
        biv.a($$0, $$12, "minecraft:dolphin");
        biv.a($$0, $$12, "minecraft:drowned");
        $$0.register($$12, "minecraft:trident", $$1 -> DSL.optionalFields((String)"inBlockState", (TypeTemplate)bgr.u.in($$0), (String)"Trident", (TypeTemplate)bgr.t.in($$0)));
        return $$12;
    }
}

