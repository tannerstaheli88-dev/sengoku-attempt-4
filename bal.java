/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DSL
 *  com.mojang.datafixers.DataFix
 *  com.mojang.datafixers.OpticFinder
 *  com.mojang.datafixers.TypeRewriteRule
 *  com.mojang.datafixers.Typed
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.datafixers.types.Type
 *  com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.OptionalDynamic
 */
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.TaggedChoice;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.OptionalDynamic;
import java.util.Map;

public class bal
extends DataFix {
    public bal(Schema $$0) {
        super($$0, false);
    }

    public TypeRewriteRule makeRule() {
        Type $$0 = this.getInputSchema().getType(bgr.s);
        TaggedChoice.TaggedChoiceType $$1 = this.getInputSchema().findChoiceType(bgr.s);
        OpticFinder $$22 = $$0.findField("components");
        return this.fixTypeEverywhereTyped("Banner entity custom_name to item_name component fix", $$0, $$2 -> {
            Object $$3 = ((Pair)$$2.get($$1.finder())).getFirst();
            return $$3.equals("minecraft:banner") ? this.a((Typed<?>)$$2, (OpticFinder<?>)$$22) : $$2;
        });
    }

    private Typed<?> a(Typed<?> $$02, OpticFinder<?> $$12) {
        Dynamic $$2 = (Dynamic)$$02.getOptional(DSL.remainderFinder()).orElseThrow();
        OptionalDynamic $$3 = $$2.get("CustomName");
        boolean $$4 = $$3.asString().result().flatMap(azv::a).filter($$0 -> $$0.equals("block.minecraft.ominous_banner")).isPresent();
        if ($$4) {
            Typed $$5 = $$02.getOrCreateTyped($$12).update(DSL.remainderFinder(), $$1 -> $$1.set("minecraft:item_name", (Dynamic)$$3.result().get()).set("minecraft:hide_additional_tooltip", $$1.createMap(Map.of())));
            return $$02.set($$12, $$5).set(DSL.remainderFinder(), (Object)$$2.remove("CustomName"));
        }
        return $$02;
    }
}

