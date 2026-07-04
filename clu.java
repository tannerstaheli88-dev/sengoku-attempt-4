/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class clu {
    public static bws<cln> a() {
        return byu.a((byu.b<E> $$0) -> $$0.group($$0.b(ccs.ak), $$0.c(ccs.ab), $$0.c(ccs.ah), $$0.a(ccs.ao)).apply((Applicative)$$0, ($$1, $$2, $$32, $$42) -> ($$3, $$4, $$5) -> {
            if ($$4.o_() || $$0.a($$42).map($$0 -> $$0.stream().anyMatch(clu::a)).isPresent()) {
                return false;
            }
            clh $$6 = (clh)$$0.b($$1);
            clo.c((clm)$$4, (btn)$$6);
            clo.c((clm)$$4);
            clo.b((clm)$$4, (btn)$$6);
            $$0.a($$42).ifPresent($$0 -> $$0.forEach(clo::c));
            return true;
        }));
    }

    private static boolean a(clm $$0) {
        return $$0.dT().a(ccs.ah);
    }
}

