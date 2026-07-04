/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DSL
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.datafixers.types.templates.Hook$HookFunction
 *  com.mojang.datafixers.types.templates.TypeTemplate
 *  com.mojang.datafixers.util.Pair
 */
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.Hook;
import com.mojang.datafixers.types.templates.TypeTemplate;
import com.mojang.datafixers.util.Pair;
import java.util.Map;
import java.util.function.Supplier;

public class bif
extends Schema {
    public bif(int $$0, Schema $$1) {
        super($$0, $$1);
    }

    public void registerTypes(Schema $$0, Map<String, Supplier<TypeTemplate>> $$1, Map<String, Supplier<TypeTemplate>> $$2) {
        super.registerTypes($$0, $$1, $$2);
        $$0.registerType(true, bgr.t, () -> DSL.hook((TypeTemplate)DSL.optionalFields((String)"id", (TypeTemplate)bgr.D.in($$0), (String)"tag", (TypeTemplate)DSL.optionalFields((Pair[])new Pair[]{Pair.of((Object)"EntityTag", (Object)bgr.A.in($$0)), Pair.of((Object)"BlockEntityTag", (Object)bgr.s.in($$0)), Pair.of((Object)"CanDestroy", (Object)DSL.list((TypeTemplate)bgr.C.in($$0))), Pair.of((Object)"CanPlaceOn", (Object)DSL.list((TypeTemplate)bgr.C.in($$0))), Pair.of((Object)"Items", (Object)DSL.list((TypeTemplate)bgr.t.in($$0))), Pair.of((Object)"ChargedProjectiles", (Object)DSL.list((TypeTemplate)bgr.t.in($$0)))})), (Hook.HookFunction)bln.b, (Hook.HookFunction)Hook.HookFunction.IDENTITY));
    }
}

