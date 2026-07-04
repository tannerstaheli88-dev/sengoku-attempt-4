/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class byh {
    public static bvi<btn> a(dfy $$0) {
        return byu.a((byu.b<E> $$12) -> $$12.group($$12.c(ccs.o), $$12.b(ccs.m), $$12.b(ccs.Y)).apply((Applicative)$$12, ($$1, $$22, $$32) -> ($$2, $$3, $$4) -> {
            if ($$3.bf() || !$$3.aF()) {
                return false;
            }
            jd $$5 = $$3.do().e();
            for (ji $$6 : ji.c.a) {
                jd $$8;
                jd $$7 = $$5.a($$6);
                if (!$$2.a_($$7).k($$2, $$7).a(ji.b).c() || !$$2.b_($$7).b(epf.c) || !$$2.a_($$8 = $$7.d()).i()) continue;
                dtc $$9 = $$0.o();
                $$2.a($$8, $$9, 3);
                $$2.a(dxz.i, $$8, dxz.a.a($$3, $$9));
                $$2.a(null, $$3, avp.jP, avq.e, 1.0f, 1.0f);
                $$32.b();
                return true;
            }
            return true;
        }));
    }
}

