/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 *  org.apache.commons.lang3.mutable.MutableLong
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;
import org.apache.commons.lang3.mutable.MutableLong;

public class bxy {
    private static final int a = 180;
    private static final int b = 8;
    private static final int c = 6;

    public static bws<btw> a(ccs<jl> $$0, float $$1, int $$2) {
        MutableLong $$3 = new MutableLong(0L);
        return byu.a($$42 -> $$42.group($$42.a(ccs.m), $$42.b($$0)).apply((Applicative)$$42, ($$4, $$5) -> ($$6, $$7, $$8) -> {
            jl $$9 = (jl)$$42.b($$5);
            if ($$6.af() != $$9.a() || !$$9.b().a($$7.dm(), (double)$$2)) {
                return false;
            }
            if ($$8 <= $$3.getValue()) {
                return true;
            }
            Optional<exc> $$10 = Optional.ofNullable(cem.a($$7, 8, 6));
            $$4.a($$10.map($$1 -> new ccv((exc)$$1, $$1, 1)));
            $$3.setValue($$8 + 180L);
            return true;
        }));
    }
}

