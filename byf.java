/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 *  org.apache.commons.lang3.mutable.MutableLong
 */
import com.mojang.datafixers.kinds.Applicative;
import org.apache.commons.lang3.mutable.MutableLong;

public class byf {
    public static bvi<btw> a(int $$0, float $$1) {
        MutableLong $$2 = new MutableLong(0L);
        return byu.a($$32 -> $$32.group($$32.c(ccs.o), $$32.c(ccs.m), $$32.a(ccs.n)).apply((Applicative)$$32, ($$3, $$4, $$52) -> ($$5, $$6, $$7) -> {
            if ($$5.b_($$6.do()).a(awk.a)) {
                return false;
            }
            if ($$7 < $$2.getValue()) {
                $$2.setValue($$7 + 40L);
                return true;
            }
            exh $$8 = exh.a($$6);
            jd $$9 = $$6.do();
            jd.a $$10 = new jd.a();
            block0: for (jd $$11 : jd.a($$9, $$0, $$0, $$0)) {
                if ($$11.u() == $$9.u() && $$11.w() == $$9.w() || !$$5.a_($$11).b((dcc)$$5, $$11, $$8).c() || $$5.a_($$10.a((kh)$$11, ji.a)).b((dcc)$$5, $$11, $$8).c()) continue;
                for (ji $$12 : ji.c.a) {
                    $$10.a((kh)$$11, $$12);
                    if (!$$5.a_($$10).i() || !$$5.a_($$10.c(ji.a)).a(dga.G)) continue;
                    $$52.a(new bvk($$11));
                    $$4.a(new ccv(new bvk($$11), $$1, 0));
                    break block0;
                }
            }
            $$2.setValue($$7 + 40L);
            return true;
        }));
    }
}

