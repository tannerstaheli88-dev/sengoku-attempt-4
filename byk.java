/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.function.Predicate;

public class byk {
    private static final int a = 16;

    public static bvi<btn> a(Predicate<jm<cev>> $$0, ccs<jl> $$1) {
        return byu.a($$22 -> $$22.group($$22.b($$1)).apply((Applicative)$$22, $$2 -> ($$3, $$4, $$5) -> {
            jl $$6 = (jl)$$22.b($$2);
            jd $$7 = $$6.b();
            if ($$3.af() != $$6.a() || !$$7.a($$4.dm(), 16.0)) {
                return false;
            }
            aqu $$8 = $$3.o().a($$6.a());
            if ($$8 == null || !$$8.y().a($$7, $$0)) {
                $$2.b();
            } else if (byk.a($$8, $$7, $$4)) {
                $$2.b();
                $$3.y().b($$7);
                agf.c($$3, $$7);
            }
            return true;
        }));
    }

    private static boolean a(aqu $$0, jd $$1, btn $$2) {
        dtc $$3 = $$0.a_($$1);
        return $$3.a(awe.S) && $$3.c(dfr.c) != false && !$$2.fH();
    }
}

