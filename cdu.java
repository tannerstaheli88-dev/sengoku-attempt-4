/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class cdu
extends cdy<btn> {
    @Override
    public Set<ccs<?>> a() {
        return ImmutableSet.of(ccs.h, ccs.g, ccs.M, ccs.am, ccs.au, ccs.ak, (Object[])new ccs[]{ccs.al, ccs.ao, ccs.an, ccs.as, ccs.at, ccs.aw});
    }

    @Override
    protected void a(aqu $$02, btn $$1) {
        buq<?> $$2 = $$1.dT();
        $$2.a(ccs.aw, cdu.c($$02, $$1));
        Optional<Object> $$3 = Optional.empty();
        Optional<Object> $$4 = Optional.empty();
        Optional<Object> $$5 = Optional.empty();
        Optional<Object> $$6 = Optional.empty();
        Optional<Object> $$7 = Optional.empty();
        Optional<Object> $$8 = Optional.empty();
        Optional<Object> $$9 = Optional.empty();
        int $$10 = 0;
        ArrayList $$11 = Lists.newArrayList();
        ArrayList $$12 = Lists.newArrayList();
        ccu $$13 = $$2.c(ccs.h).orElse(ccu.a());
        for (btn $$14 : $$13.b($$0 -> true)) {
            if ($$14 instanceof clh) {
                clh $$15 = (clh)$$14;
                if ($$15.o_() && $$5.isEmpty()) {
                    $$5 = Optional.of($$15);
                    continue;
                }
                if (!$$15.t()) continue;
                ++$$10;
                if (!$$4.isEmpty() || !$$15.gl()) continue;
                $$4 = Optional.of($$15);
                continue;
            }
            if ($$14 instanceof clq) {
                clq $$16 = (clq)$$14;
                $$11.add($$16);
                continue;
            }
            if ($$14 instanceof cln) {
                cln $$17 = (cln)$$14;
                if ($$17.o_() && $$6.isEmpty()) {
                    $$6 = Optional.of($$17);
                    continue;
                }
                if (!$$17.gl()) continue;
                $$11.add($$17);
                continue;
            }
            if ($$14 instanceof cmx) {
                cmx $$18 = (cmx)$$14;
                if ($$8.isEmpty() && !clo.a($$18) && $$1.c($$14)) {
                    $$8 = Optional.of($$18);
                }
                if (!$$9.isEmpty() || $$18.R_() || !clo.b($$18)) continue;
                $$9 = Optional.of($$18);
                continue;
            }
            if ($$3.isEmpty() && ($$14 instanceof cku || $$14 instanceof ciu)) {
                $$3 = Optional.of((btp)$$14);
                continue;
            }
            if (!$$7.isEmpty() || !clo.a($$14.am())) continue;
            $$7 = Optional.of($$14);
        }
        List<btn> $$19 = $$2.c(ccs.g).orElse((List<btn>)ImmutableList.of());
        for (btn $$20 : $$19) {
            clm $$21;
            if (!($$20 instanceof clm) || !($$21 = (clm)$$20).gl()) continue;
            $$12.add($$21);
        }
        $$2.a(ccs.M, $$3);
        $$2.a(ccs.ak, $$4);
        $$2.a(ccs.al, $$5);
        $$2.a(ccs.ar, $$7);
        $$2.a(ccs.am, $$8);
        $$2.a(ccs.au, $$9);
        $$2.a(ccs.an, $$12);
        $$2.a(ccs.ao, $$11);
        $$2.a(ccs.as, Integer.valueOf($$11.size()));
        $$2.a(ccs.at, Integer.valueOf($$10));
    }

    private static Optional<jd> c(aqu $$0, btn $$12) {
        return jd.a($$12.do(), 8, 4, $$1 -> cdu.a($$0, $$1));
    }

    private static boolean a(aqu $$0, jd $$1) {
        dtc $$2 = $$0.a_($$1);
        boolean $$3 = $$2.a(awe.W);
        if ($$3 && $$2.a(dga.oh)) {
            return dgm.g($$2);
        }
        return $$3;
    }
}

