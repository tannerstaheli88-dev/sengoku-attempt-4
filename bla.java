/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DSL
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.datafixers.types.templates.TypeTemplate
 *  com.mojang.datafixers.util.Pair
 */
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import com.mojang.datafixers.util.Pair;
import java.util.Map;
import java.util.function.Supplier;

public class bla
extends bid {
    public bla(int $$0, Schema $$1) {
        super($$0, $$1);
    }

    public void registerTypes(Schema $$0, Map<String, Supplier<TypeTemplate>> $$1, Map<String, Supplier<TypeTemplate>> $$2) {
        super.registerTypes($$0, $$1, $$2);
        $$0.registerType(true, bgr.w, () -> DSL.optionalFields((Pair[])new Pair[]{Pair.of((Object)"minecraft:bees", (Object)DSL.list((TypeTemplate)DSL.optionalFields((String)"entity_data", (TypeTemplate)bgr.A.in($$0)))), Pair.of((Object)"minecraft:block_entity_data", (Object)bgr.s.in($$0)), Pair.of((Object)"minecraft:bundle_contents", (Object)DSL.list((TypeTemplate)bgr.t.in($$0))), Pair.of((Object)"minecraft:can_break", (Object)DSL.optionalFields((String)"predicates", (TypeTemplate)DSL.list((TypeTemplate)DSL.optionalFields((String)"blocks", (TypeTemplate)DSL.or((TypeTemplate)bgr.C.in($$0), (TypeTemplate)DSL.list((TypeTemplate)bgr.C.in($$0))))))), Pair.of((Object)"minecraft:can_place_on", (Object)DSL.optionalFields((String)"predicates", (TypeTemplate)DSL.list((TypeTemplate)DSL.optionalFields((String)"blocks", (TypeTemplate)DSL.or((TypeTemplate)bgr.C.in($$0), (TypeTemplate)DSL.list((TypeTemplate)bgr.C.in($$0))))))), Pair.of((Object)"minecraft:charged_projectiles", (Object)DSL.list((TypeTemplate)bgr.t.in($$0))), Pair.of((Object)"minecraft:container", (Object)DSL.list((TypeTemplate)DSL.optionalFields((String)"item", (TypeTemplate)bgr.t.in($$0)))), Pair.of((Object)"minecraft:entity_data", (Object)bgr.A.in($$0)), Pair.of((Object)"minecraft:pot_decorations", (Object)DSL.list((TypeTemplate)bgr.D.in($$0))), Pair.of((Object)"minecraft:food", (Object)DSL.optionalFields((String)"using_converts_to", (TypeTemplate)bgr.t.in($$0)))}));
    }
}

