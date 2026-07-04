/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DSL
 *  com.mojang.datafixers.Typed
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.serialization.Dynamic
 */
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;

public class bcx
extends bfn {
    public bcx(Schema $$0) {
        super($$0, false, "EntityPaintingFieldsRenameFix", bgr.B, "minecraft:painting");
    }

    public Dynamic<?> a(Dynamic<?> $$0) {
        return $$0.renameField("Motive", "variant").renameField("Facing", "facing");
    }

    @Override
    protected Typed<?> a(Typed<?> $$0) {
        return $$0.update(DSL.remainderFinder(), this::a);
    }
}

