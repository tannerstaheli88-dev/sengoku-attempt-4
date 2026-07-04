/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Set;

public class cdl
extends cdy<clh> {
    @Override
    public Set<ccs<?>> a() {
        return ImmutableSet.of(ccs.h, ccs.aw, ccs.aq, ccs.ap, ccs.as, ccs.at, (Object[])new ccs[0]);
    }

    @Override
    protected void a(aqu $$02, clh $$1) {
        buq<clh> $$2 = $$1.dT();
        $$2.a(ccs.aw, this.b($$02, $$1));
        Optional<Object> $$3 = Optional.empty();
        int $$4 = 0;
        ArrayList $$5 = Lists.newArrayList();
        ccu $$6 = $$2.c(ccs.h).orElse(ccu.a());
        for (btn $$7 : $$6.b($$0 -> !$$0.o_() && ($$0 instanceof cln || $$0 instanceof clh))) {
            if ($$7 instanceof cln) {
                cln $$8 = (cln)$$7;
                ++$$4;
                if ($$3.isEmpty()) {
                    $$3 = Optional.of($$8);
                }
            }
            if (!($$7 instanceof clh)) continue;
            clh $$9 = (clh)$$7;
            $$5.add($$9);
        }
        $$2.a(ccs.aq, $$3);
        $$2.a(ccs.ap, $$5);
        $$2.a(ccs.as, Integer.valueOf($$4));
        $$2.a(ccs.at, Integer.valueOf($$5.size()));
    }

    private Optional<jd> b(aqu $$0, clh $$12) {
        return jd.a($$12.do(), 8, 4, $$1 -> $$0.a_((jd)$$1).a(awe.aT));
    }
}

