/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 *  org.apache.commons.lang3.mutable.MutableLong
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableLong;

public class bya {
    public static bvi<cmk> a(ccs<List<jl>> $$0, float $$1, int $$2, int $$3, ccs<jl> $$4) {
        MutableLong $$5 = new MutableLong(0L);
        return byu.a($$62 -> $$62.group($$62.a(ccs.m), $$62.b($$0), $$62.b($$4)).apply((Applicative)$$62, ($$5, $$6, $$7) -> ($$8, $$9, $$10) -> {
            List $$11 = (List)$$62.b($$6);
            jl $$12 = (jl)$$62.b($$7);
            if ($$11.isEmpty()) {
                return false;
            }
            jl $$13 = (jl)$$11.get($$8.E_().a($$11.size()));
            if ($$13 == null || $$8.af() != $$13.a() || !$$12.b().a($$9.dm(), (double)$$3)) {
                return false;
            }
            if ($$10 > $$5.getValue()) {
                $$5.a(new ccv($$13.b(), $$1, $$2));
                $$5.setValue($$10 + 100L);
            }
            return true;
        }));
    }
}

