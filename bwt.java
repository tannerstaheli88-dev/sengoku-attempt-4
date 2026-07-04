/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.google.common.collect.Maps;
import com.mojang.datafixers.kinds.Applicative;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class bwt {
    private static final int a = 20;
    private static final int b = 8;
    private static final float c = 0.6f;
    private static final float d = 0.6f;
    private static final int e = 5;
    private static final int f = 10;

    public static bvi<btw> a() {
        return byu.a((byu.b<E> $$0) -> $$0.group($$0.b(ccs.i), $$0.c(ccs.m), $$0.a(ccs.n), $$0.a(ccs.q)).apply((Applicative)$$0, ($$1, $$2, $$3, $$4) -> ($$5, $$6, $$7) -> {
            if ($$5.E_().a(10) != 0) {
                return false;
            }
            List $$8 = (List)$$0.b($$1);
            Optional<btn> $$9 = $$8.stream().filter($$1 -> bwt.a($$6, $$1)).findAny();
            if ($$9.isPresent()) {
                for (int $$10 = 0; $$10 < 10; ++$$10) {
                    exc $$11 = cem.a($$6, 20, 8);
                    if ($$11 == null || !$$5.c(jd.a($$11))) continue;
                    $$2.a(new ccv($$11, 0.6f, 0));
                    break;
                }
                return true;
            }
            Optional<btn> $$122 = bwt.a($$8);
            if ($$122.isPresent()) {
                bwt.a($$4, $$3, $$2, $$122.get());
                return true;
            }
            $$8.stream().findAny().ifPresent($$3 -> bwt.a($$4, $$3, $$2, $$3));
            return true;
        }));
    }

    private static void a(byv<?, btn> $$0, byv<?, bwv> $$1, byv<?, ccv> $$2, btn $$3) {
        $$0.a($$3);
        $$1.a(new bvs($$3, true));
        $$2.a(new ccv(new bvs($$3, false), 0.6f, 1));
    }

    private static Optional<btn> a(List<btn> $$02) {
        Map<btn, Integer> $$1 = bwt.b($$02);
        return $$1.entrySet().stream().sorted(Comparator.comparingInt(Map.Entry::getValue)).filter($$0 -> (Integer)$$0.getValue() > 0 && (Integer)$$0.getValue() <= 5).map(Map.Entry::getKey).findFirst();
    }

    private static Map<btn, Integer> b(List<btn> $$0) {
        HashMap $$1 = Maps.newHashMap();
        $$0.stream().filter(bwt::b).forEach($$12 -> $$1.compute(bwt.a($$12), ($$0, $$1) -> $$1 == null ? 1 : $$1 + 1));
        return $$1;
    }

    private static btn a(btn $$0) {
        return $$0.dT().c(ccs.q).get();
    }

    private static boolean b(btn $$0) {
        return $$0.dT().c(ccs.q).isPresent();
    }

    private static boolean a(btn $$0, btn $$12) {
        return $$12.dT().c(ccs.q).filter($$1 -> $$1 == $$0).isPresent();
    }
}

