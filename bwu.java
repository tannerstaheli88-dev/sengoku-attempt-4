/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.List;
import java.util.Optional;

public class bwu {
    public static bvi<cmk> a() {
        return byu.a((byu.b<E> $$0) -> $$0.group($$0.b(ccs.c), $$0.b(ccs.g)).apply((Applicative)$$0, ($$1, $$2) -> ($$3, $$42, $$5) -> {
            jl $$6 = (jl)$$0.b($$1);
            $$3.y().c($$6.b()).ifPresent($$4 -> ((List)$$0.b($$2)).stream().filter($$1 -> $$1 instanceof cmk && $$1 != $$42).map($$0 -> (cmk)$$0).filter(btn::bE).filter($$2 -> bwu.a($$6, $$4, $$2)).reduce((cmk)$$42, bwu::a));
            return true;
        }));
    }

    private static cmk a(cmk $$0, cmk $$1) {
        cmk $$5;
        cmk $$4;
        if ($$0.t() > $$1.t()) {
            cmk $$2 = $$0;
            cmk $$3 = $$1;
        } else {
            $$4 = $$1;
            $$5 = $$0;
        }
        $$5.dT().b(ccs.c);
        return $$4;
    }

    private static boolean a(jl $$0, jm<cev> $$1, cmk $$2) {
        Optional<jl> $$3 = $$2.dT().c(ccs.c);
        return $$3.isPresent() && $$0.equals($$3.get()) && bwu.a($$1, $$2.gv().b());
    }

    private static boolean a(jm<cev> $$0, cmn $$1) {
        return $$1.b().test($$0);
    }
}

