/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.DSL
 *  com.mojang.datafixers.DataFix
 *  com.mojang.datafixers.OpticFinder
 *  com.mojang.datafixers.TypeRewriteRule
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.datafixers.types.Type
 *  com.mojang.datafixers.util.Either
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Dynamic
 */
import com.google.common.collect.Lists;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class bcp
extends DataFix {
    public bcp(Schema $$0, boolean $$1) {
        super($$0, $$1);
    }

    public TypeRewriteRule makeRule() {
        return this.a(this.getInputSchema().getTypeRaw(bgr.t));
    }

    private <IS> TypeRewriteRule a(Type<IS> $$0) {
        Type $$1 = DSL.and((Type)DSL.optional((Type)DSL.field((String)"Equipment", (Type)DSL.list($$0))), (Type)DSL.remainderType());
        Type $$2 = DSL.and((Type)DSL.optional((Type)DSL.field((String)"ArmorItems", (Type)DSL.list($$0))), (Type)DSL.optional((Type)DSL.field((String)"HandItems", (Type)DSL.list($$0))), (Type)DSL.optional((Type)DSL.field((String)"body_armor_item", $$0)), (Type)DSL.remainderType());
        OpticFinder $$3 = DSL.typeFinder((Type)$$1);
        OpticFinder $$42 = DSL.fieldFinder((String)"Equipment", (Type)DSL.list($$0));
        return this.fixTypeEverywhereTyped("EntityEquipmentToArmorAndHandFix", this.getInputSchema().getType(bgr.B), this.getOutputSchema().getType(bgr.B), $$4 -> {
            Either $$5 = Either.right((Object)DSL.unit());
            Either $$6 = Either.right((Object)DSL.unit());
            Either $$7 = Either.right((Object)DSL.unit());
            Dynamic $$8 = (Dynamic)$$4.getOrCreate(DSL.remainderFinder());
            Optional $$9 = $$4.getOptional($$42);
            if ($$9.isPresent()) {
                List $$10 = (List)$$9.get();
                Object $$11 = ((Pair)$$0.read($$8.emptyMap()).result().orElseThrow(() -> new IllegalStateException("Could not parse newly created empty itemstack."))).getFirst();
                if (!$$10.isEmpty()) {
                    $$5 = Either.left((Object)Lists.newArrayList((Object[])new Object[]{$$10.get(0), $$11}));
                }
                if ($$10.size() > 1) {
                    ArrayList $$12 = Lists.newArrayList((Object[])new Object[]{$$11, $$11, $$11, $$11});
                    for (int $$13 = 1; $$13 < Math.min($$10.size(), 5); ++$$13) {
                        $$12.set($$13 - 1, $$10.get($$13));
                    }
                    $$6 = Either.left((Object)$$12);
                }
            }
            Dynamic $$14 = $$8;
            Optional $$15 = $$8.get("DropChances").asStreamOpt().result();
            if ($$15.isPresent()) {
                Iterator $$16 = Stream.concat((Stream)$$15.get(), Stream.generate(() -> $$14.createInt(0))).iterator();
                float $$17 = ((Dynamic)$$16.next()).asFloat(0.0f);
                if ($$8.get("HandDropChances").result().isEmpty()) {
                    Dynamic $$18 = $$8.createList(Stream.of(Float.valueOf($$17), Float.valueOf(0.0f)).map(arg_0 -> ((Dynamic)$$8).createFloat(arg_0)));
                    $$8 = $$8.set("HandDropChances", $$18);
                }
                if ($$8.get("ArmorDropChances").result().isEmpty()) {
                    Dynamic $$19 = $$8.createList(Stream.of(Float.valueOf(((Dynamic)$$16.next()).asFloat(0.0f)), Float.valueOf(((Dynamic)$$16.next()).asFloat(0.0f)), Float.valueOf(((Dynamic)$$16.next()).asFloat(0.0f)), Float.valueOf(((Dynamic)$$16.next()).asFloat(0.0f))).map(arg_0 -> ((Dynamic)$$8).createFloat(arg_0)));
                    $$8 = $$8.set("ArmorDropChances", $$19);
                }
                $$8 = $$8.remove("DropChances");
            }
            return $$4.set($$3, $$2, (Object)Pair.of((Object)$$5, (Object)Pair.of((Object)$$6, (Object)Pair.of((Object)$$7, (Object)$$8))));
        });
    }
}

