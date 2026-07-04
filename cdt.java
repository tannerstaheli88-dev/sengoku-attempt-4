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

public class cdt
extends cdy<btn> {
    @Override
    public Set<ccs<?>> a() {
        return ImmutableSet.of(ccs.h, ccs.M, ccs.an);
    }

    @Override
    protected void a(aqu $$02, btn $$1) {
        buq<?> $$2 = $$1.dT();
        ArrayList $$3 = Lists.newArrayList();
        ccu $$4 = $$2.c(ccs.h).orElse(ccu.a());
        Optional<btp> $$5 = $$4.a($$0 -> $$0 instanceof cku || $$0 instanceof ciu).map(btp.class::cast);
        List<btn> $$6 = $$2.c(ccs.g).orElse((List<btn>)ImmutableList.of());
        for (btn $$7 : $$6) {
            if (!($$7 instanceof clm) || !((clm)$$7).gl()) continue;
            $$3.add((clm)$$7);
        }
        $$2.a(ccs.M, $$5);
        $$2.a(ccs.an, $$3);
    }
}

