/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DSL
 *  com.mojang.datafixers.DataFix
 *  com.mojang.datafixers.OpticFinder
 *  com.mojang.datafixers.TypeRewriteRule
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.datafixers.types.Type
 *  com.mojang.serialization.Dynamic
 */
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;

public abstract class bem
extends DataFix {
    private final String a;
    private final String b;
    private final String c;

    public bem(Schema $$0, String $$1, String $$2) {
        this($$0, $$1, $$2, $$2);
    }

    public bem(Schema $$0, String $$1, String $$2, String $$3) {
        super($$0, false);
        this.a = $$1;
        this.b = $$2;
        this.c = $$3;
    }

    public final TypeRewriteRule makeRule() {
        Type $$0 = this.getInputSchema().getType(bgr.t);
        OpticFinder $$12 = $$0.findField("components");
        return this.fixTypeEverywhereTyped(this.a, $$0, $$1 -> $$1.updateTyped($$12, $$02 -> $$02.update(DSL.remainderFinder(), $$0 -> $$0.renameAndFixField(this.b, this.c, this::a))));
    }

    protected abstract <T> Dynamic<T> a(Dynamic<T> var1);
}

