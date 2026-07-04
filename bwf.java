/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.kinds.OptionalBox$Mu
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.commons.lang3.mutable.MutableObject
 */
import com.google.common.collect.Sets;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.kinds.OptionalBox;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import javax.annotation.Nullable;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.commons.lang3.mutable.MutableObject;

public class bwf {
    private static final int a = 20;
    private static final double b = 3.0;
    private static final double c = 2.0;

    public static bvi<btn> a() {
        MutableObject $$0 = new MutableObject(null);
        MutableInt $$1 = new MutableInt(0);
        return byu.a((byu.b<E> $$2) -> $$2.group($$2.b(ccs.t), $$2.a(ccs.v), $$2.a(ccs.g)).apply((Applicative)$$2, ($$3, $$4, $$5) -> ($$62, $$7, $$8) -> {
            die $$18;
            jd $$16;
            dtc $$17;
            eps $$9 = (eps)$$2.b($$3);
            Optional<Set<jl>> $$10 = $$2.a($$4);
            if ($$9.b() || $$9.c()) {
                return false;
            }
            if (Objects.equals($$0.getValue(), $$9.h())) {
                $$1.setValue(20);
            } else if ($$1.decrementAndGet() > 0) {
                return false;
            }
            $$0.setValue((Object)$$9.h());
            epq $$11 = $$9.i();
            epq $$12 = $$9.h();
            jd $$13 = $$11.a();
            dtc $$14 = $$62.a_($$13);
            if ($$14.a(awe.i, $$0 -> $$0.b() instanceof die)) {
                die $$15 = (die)$$14.b();
                if (!$$15.m($$14)) {
                    $$15.a($$7, (dcw)$$62, $$14, $$13, true);
                }
                $$10 = bwf.a($$4, $$10, $$62, $$13);
            }
            if (($$17 = $$62.a_($$16 = $$12.a())).a(awe.i, $$0 -> $$0.b() instanceof die) && !($$18 = (die)$$17.b()).m($$17)) {
                $$18.a($$7, (dcw)$$62, $$17, $$16, true);
                $$10 = bwf.a($$4, $$10, $$62, $$16);
            }
            $$10.ifPresent($$6 -> bwf.a($$62, $$7, $$11, $$12, $$6, $$2.a($$5)));
            return true;
        }));
    }

    public static void a(aqu $$02, btn $$1, @Nullable epq $$2, @Nullable epq $$3, Set<jl> $$4, Optional<List<btn>> $$5) {
        Iterator<jl> $$6 = $$4.iterator();
        while ($$6.hasNext()) {
            jl $$7 = $$6.next();
            jd $$8 = $$7.b();
            if ($$2 != null && $$2.a().equals($$8) || $$3 != null && $$3.a().equals($$8)) continue;
            if (bwf.a($$02, $$1, $$7)) {
                $$6.remove();
                continue;
            }
            dtc $$9 = $$02.a_($$8);
            if (!$$9.a(awe.i, $$0 -> $$0.b() instanceof die)) {
                $$6.remove();
                continue;
            }
            die $$10 = (die)$$9.b();
            if (!$$10.m($$9)) {
                $$6.remove();
                continue;
            }
            if (bwf.a($$1, $$8, $$5)) {
                $$6.remove();
                continue;
            }
            $$10.a($$1, (dcw)$$02, $$9, $$8, false);
            $$6.remove();
        }
    }

    private static boolean a(btn $$0, jd $$12, Optional<List<btn>> $$2) {
        if ($$2.isEmpty()) {
            return false;
        }
        return $$2.get().stream().filter($$1 -> $$1.am() == $$0.am()).filter($$1 -> $$12.a($$1.dm(), 2.0)).anyMatch($$1 -> bwf.a($$1.dT(), $$12));
    }

    private static boolean a(buq<?> $$0, jd $$1) {
        if (!$$0.a(ccs.t)) {
            return false;
        }
        eps $$2 = $$0.c(ccs.t).get();
        if ($$2.c()) {
            return false;
        }
        epq $$3 = $$2.i();
        if ($$3 == null) {
            return false;
        }
        epq $$4 = $$2.h();
        return $$1.equals($$3.a()) || $$1.equals($$4.a());
    }

    private static boolean a(aqu $$0, btn $$1, jl $$2) {
        return $$2.a() != $$0.af() || !$$2.b().a($$1.dm(), 3.0);
    }

    private static Optional<Set<jl>> a(byv<OptionalBox.Mu, Set<jl>> $$0, Optional<Set<jl>> $$12, aqu $$2, jd $$3) {
        jl $$4 = jl.a($$2.af(), $$3);
        return Optional.of($$12.map($$1 -> {
            $$1.add($$4);
            return $$1;
        }).orElseGet(() -> {
            HashSet $$2 = Sets.newHashSet((Object[])new jl[]{$$4});
            $$0.a($$2);
            return $$2;
        }));
    }
}

