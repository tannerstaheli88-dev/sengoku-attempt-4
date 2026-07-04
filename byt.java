/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.List;
import java.util.Optional;

public class byt {
    public static bvi<cmk> a(float $$0) {
        return byu.a((byu.b<E> $$1) -> $$1.group($$1.b(ccs.d), $$1.c(ccs.c), $$1.b(ccs.g), $$1.a(ccs.m), $$1.a(ccs.n)).apply((Applicative)$$1, ($$2, $$3, $$4, $$5, $$6) -> ($$62, $$7, $$8) -> {
            if ($$7.o_()) {
                return false;
            }
            if ($$7.gv().b() != cmn.b) {
                return false;
            }
            jd $$9 = ((jl)$$1.b($$2)).b();
            Optional<jm<cev>> $$10 = $$62.y().c($$9);
            if ($$10.isEmpty()) {
                return true;
            }
            ((List)$$1.b($$4)).stream().filter($$1 -> $$1 instanceof cmk && $$1 != $$7).map($$0 -> (cmk)$$0).filter(btn::bE).filter($$2 -> byt.a((jm)$$10.get(), $$2, $$9)).findFirst().ifPresent($$6 -> {
                $$5.b();
                $$6.b();
                $$2.b();
                if ($$6.dT().c(ccs.c).isEmpty()) {
                    bvj.a((btn)$$6, $$9, $$0, 1);
                    $$6.dT().a(ccs.d, jl.a($$62.af(), $$9));
                    agf.c($$62, $$9);
                }
            });
            return true;
        }));
    }

    private static boolean a(jm<cev> $$0, cmk $$1, jd $$2) {
        boolean $$3 = $$1.dT().c(ccs.d).isPresent();
        if ($$3) {
            return false;
        }
        Optional<jl> $$4 = $$1.dT().c(ccs.c);
        cmn $$5 = $$1.gv().b();
        if ($$5.b().test($$0)) {
            if ($$4.isEmpty()) {
                return byt.a($$1, $$2, $$0.a());
            }
            return $$4.get().b().equals($$2);
        }
        return false;
    }

    private static boolean a(btw $$0, jd $$1, cev $$2) {
        eps $$3 = $$0.N().a($$1, $$2.c());
        return $$3 != null && $$3.j();
    }
}

