/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DSL
 *  com.mojang.datafixers.DataFix
 *  com.mojang.datafixers.DataFixUtils
 *  com.mojang.datafixers.OpticFinder
 *  com.mojang.datafixers.TypeRewriteRule
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.datafixers.types.Type
 *  com.mojang.serialization.Dynamic
 */
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import java.util.Optional;

public class bew
extends DataFix {
    public bew(Schema $$0, boolean $$1) {
        super($$0, $$1);
    }

    public Dynamic<?> a(Dynamic<?> $$0) {
        return $$0.update("pages", $$1 -> (Dynamic)DataFixUtils.orElse((Optional)$$1.asStreamOpt().map($$0 -> $$0.map(azv::b)).map(arg_0 -> ((Dynamic)$$0).createList(arg_0)).result(), (Object)$$0.emptyList()));
    }

    public TypeRewriteRule makeRule() {
        Type $$0 = this.getInputSchema().getType(bgr.t);
        OpticFinder $$12 = $$0.findField("tag");
        return this.fixTypeEverywhereTyped("ItemWrittenBookPagesStrictJsonFix", $$0, $$1 -> $$1.updateTyped($$12, $$0 -> $$0.update(DSL.remainderFinder(), this::a)));
    }
}

