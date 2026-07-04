/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2IntFunction
 */
import it.unimi.dsi.fastutil.ints.Int2IntFunction;

public class ghc<S extends dqh>
implements dif.b<S, Int2IntFunction> {
    @Override
    public Int2IntFunction a(S $$0, S $$1) {
        return $$2 -> {
            int $$3 = gex.a($$0.i(), $$0.aD_());
            int $$4 = gex.a($$1.i(), $$1.aD_());
            int $$5 = gey.a($$3);
            int $$6 = gey.a($$4);
            int $$7 = gey.b($$3);
            int $$8 = gey.b($$4);
            return gey.a(Math.max($$5, $$6), Math.max($$7, $$8));
        };
    }

    @Override
    public Int2IntFunction a(S $$02) {
        return $$0 -> $$0;
    }

    public Int2IntFunction a() {
        return $$0 -> $$0;
    }

    @Override
    public /* synthetic */ Object b() {
        return this.a();
    }
}

