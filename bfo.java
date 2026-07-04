/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DSL
 *  com.mojang.datafixers.DSL$TypeReference
 *  com.mojang.datafixers.DataFix
 *  com.mojang.datafixers.OpticFinder
 *  com.mojang.datafixers.RewriteResult
 *  com.mojang.datafixers.TypeRewriteRule
 *  com.mojang.datafixers.Typed
 *  com.mojang.datafixers.View
 *  com.mojang.datafixers.functions.PointFreeRule
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.datafixers.types.Type
 *  com.mojang.serialization.Dynamic
 */
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.RewriteResult;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.View;
import com.mojang.datafixers.functions.PointFreeRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import java.util.BitSet;

public abstract class bfo
extends DataFix {
    private final String a;
    private final String b;
    private final DSL.TypeReference c;

    public bfo(Schema $$0, boolean $$1, String $$2, DSL.TypeReference $$3, String $$4) {
        super($$0, $$1);
        this.a = $$2;
        this.c = $$3;
        this.b = $$4;
    }

    public TypeRewriteRule makeRule() {
        Type $$0 = this.getInputSchema().getType(this.c);
        Type $$1 = this.getInputSchema().getChoiceType(this.c, this.b);
        Type $$2 = this.getOutputSchema().getType(this.c);
        Type $$3 = this.getOutputSchema().getChoiceType(this.c, this.b);
        OpticFinder $$4 = DSL.namedChoice((String)this.b, (Type)$$1);
        Type $$5 = $$1.all(bfo.a($$0, $$2), true, false).view().newType();
        return this.a($$0, $$2, $$4, $$3, $$5);
    }

    private <S, T, A, B> TypeRewriteRule a(Type<S> $$0, Type<T> $$1, OpticFinder<A> $$2, Type<B> $$3, Type<?> $$42) {
        return this.fixTypeEverywhere(this.a, $$0, $$1, $$4 -> $$5 -> {
            Typed $$6 = new Typed($$0, $$4, $$5);
            return $$6.update($$2, $$3, $$3 -> {
                Type<?> $$42 = new Typed($$42, $$4, $$3);
                return ad.a($$42, $$3, this::a).getValue();
            }).getValue();
        });
    }

    private static <A, B> TypeRewriteRule a(Type<A> $$0, Type<B> $$1) {
        RewriteResult $$2 = RewriteResult.create((View)View.create((String)"Patcher", $$0, $$1, $$02 -> $$0 -> {
            throw new UnsupportedOperationException();
        }), (BitSet)new BitSet());
        return TypeRewriteRule.everywhere((TypeRewriteRule)TypeRewriteRule.ifSame($$0, (RewriteResult)$$2), (PointFreeRule)PointFreeRule.nop(), (boolean)true, (boolean)true);
    }

    protected abstract <T> Dynamic<T> a(Dynamic<T> var1);
}

