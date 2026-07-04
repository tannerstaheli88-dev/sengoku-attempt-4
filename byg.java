/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 *  org.apache.commons.lang3.mutable.MutableLong
 */
import com.mojang.datafixers.kinds.Applicative;
import org.apache.commons.lang3.mutable.MutableLong;

public class byg {
    public static bvi<btw> a(int $$0, float $$1) {
        MutableLong $$2 = new MutableLong(0L);
        return byu.a($$32 -> $$32.group($$32.c(ccs.o), $$32.c(ccs.m), $$32.a(ccs.n)).apply((Applicative)$$32, ($$3, $$4, $$52) -> ($$5, $$6, $$7) -> {
            if ($$5.b_($$6.do()).a(awk.a)) {
                return false;
            }
            if ($$7 < $$2.getValue()) {
                $$2.setValue($$7 + 20L + 2L);
                return true;
            }
            jd $$8 = null;
            jd $$9 = null;
            jd $$10 = $$6.do();
            Iterable<jd> $$11 = jd.a($$10, $$0, $$0, $$0);
            for (jd $$12 : $$11) {
                if ($$12.u() == $$10.u() && $$12.w() == $$10.w()) continue;
                dtc $$13 = $$6.dO().a_($$12.d());
                dtc $$14 = $$6.dO().a_($$12);
                if (!$$14.a(dga.G)) continue;
                if ($$13.i()) {
                    $$8 = $$12.j();
                    break;
                }
                if ($$9 != null || $$12.a($$6.dm(), 1.5)) continue;
                $$9 = $$12.j();
            }
            if ($$8 == null) {
                $$8 = $$9;
            }
            if ($$8 != null) {
                $$52.a(new bvk($$8));
                $$4.a(new ccv(new bvk($$8), $$1, 0));
            }
            $$2.setValue($$7 + 40L);
            return true;
        }));
    }
}

