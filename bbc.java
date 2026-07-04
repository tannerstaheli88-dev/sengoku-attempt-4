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

public class bbc
extends bfn {
    public bbc(Schema $$0, boolean $$1) {
        super($$0, $$1, "BlockEntitySignTextStrictJsonFix", bgr.s, "Sign");
    }

    private Dynamic<?> a(Dynamic<?> $$0, String $$1) {
        return $$0.update($$1, azv::b);
    }

    @Override
    protected Typed<?> a(Typed<?> $$02) {
        return $$02.update(DSL.remainderFinder(), $$0 -> {
            $$0 = this.a((Dynamic<?>)$$0, "Text1");
            $$0 = this.a((Dynamic<?>)$$0, "Text2");
            $$0 = this.a((Dynamic<?>)$$0, "Text3");
            $$0 = this.a((Dynamic<?>)$$0, "Text4");
            return $$0;
        });
    }
}

