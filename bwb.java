/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.function.Predicate;

public class bwb {
    public static bvi<btn> a(float $$02, boolean $$1, int $$2) {
        return bwb.a($$0 -> true, $$02, $$1, $$2);
    }

    public static <E extends btn> bvi<E> a(Predicate<E> $$0, float $$1, boolean $$2, int $$3) {
        return byu.a((byu.b<E> $$42) -> {
            byu $$52 = $$2 ? $$42.a(ccs.m) : $$42.c(ccs.m);
            return $$42.group($$42.a(ccs.n), $$52, $$42.b(ccs.L), $$42.a(ccs.aP)).apply((Applicative)$$42, ($$4, $$5, $$6, $$7) -> ($$8, $$9, $$10) -> {
                cjh $$11 = (cjh)$$42.b($$6);
                if ($$42.a($$7).isEmpty() && $$0.test($$9) && $$11.a((bsr)$$9, (double)$$3) && $$9.dO().C_().a($$11.do())) {
                    ccv $$12 = new ccv(new bvs($$11, false), $$1, 0);
                    $$4.a(new bvs($$11, true));
                    $$5.a($$12);
                    return true;
                }
                return false;
            });
        });
    }
}

