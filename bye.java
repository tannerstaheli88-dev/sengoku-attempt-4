/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 *  org.apache.commons.lang3.mutable.MutableLong
 */
import com.mojang.datafixers.kinds.Applicative;
import org.apache.commons.lang3.mutable.MutableLong;

public class bye {
    private static final int a = 60;

    public static bvi<btw> a(int $$0, float $$1) {
        MutableLong $$2 = new MutableLong(0L);
        return byu.a($$32 -> $$32.group($$32.c(ccs.o), $$32.c(ccs.m), $$32.a(ccs.n)).apply((Applicative)$$32, ($$3, $$4, $$52) -> ($$5, $$6, $$7) -> {
            if (!$$5.b_($$6.do()).a(awk.a)) {
                return false;
            }
            if ($$7 < $$2.getValue()) {
                $$2.setValue($$7 + 60L);
                return true;
            }
            jd $$8 = $$6.do();
            jd.a $$9 = new jd.a();
            exh $$10 = exh.a($$6);
            for (jd $$11 : jd.a($$8, $$0, $$0, $$0)) {
                if ($$11.u() == $$8.u() && $$11.w() == $$8.w()) continue;
                dtc $$12 = $$5.a_($$11);
                dtc $$13 = $$5.a_($$9.a((kh)$$11, ji.a));
                if ($$12.a(dga.G) || !$$5.b_($$11).c() || !$$12.b((dcc)$$5, $$11, $$10).c() || !$$13.d($$5, $$9, ji.b)) continue;
                jd $$14 = $$11.j();
                $$52.a(new bvk($$14));
                $$4.a(new ccv(new bvk($$14), $$1, 1));
                break;
            }
            $$2.setValue($$7 + 60L);
            return true;
        }));
    }
}

