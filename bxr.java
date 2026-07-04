/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class bxr
extends bvh<btn> {
    public static final int c = 100;
    private long d;

    public bxr() {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.b, (Object)((Object)cct.a), ccs.I, (Object)((Object)cct.c)));
    }

    @Override
    protected boolean a(aqu $$0, btn $$1) {
        long $$5;
        if ($$1.bS()) {
            return false;
        }
        buq<?> $$2 = $$1.dT();
        jl $$3 = $$2.c(ccs.b).get();
        if ($$0.af() != $$3.a()) {
            return false;
        }
        Optional<Long> $$4 = $$2.c(ccs.I);
        if ($$4.isPresent() && ($$5 = $$0.Z() - $$4.get()) > 0L && $$5 < 100L) {
            return false;
        }
        dtc $$6 = $$0.a_($$3.b());
        return $$3.b().a($$1.dm(), 2.0) && $$6.a(awe.S) && $$6.c(dfr.c) == false;
    }

    @Override
    protected boolean a(aqu $$0, btn $$1, long $$2) {
        Optional<jl> $$3 = $$1.dT().c(ccs.b);
        if ($$3.isEmpty()) {
            return false;
        }
        jd $$4 = $$3.get().b();
        return $$1.dT().c(com.e) && $$1.dv() > (double)$$4.v() + 0.4 && $$4.a($$1.dm(), 1.14);
    }

    @Override
    protected void d(aqu $$0, btn $$1, long $$2) {
        if ($$2 > this.d) {
            buq<Collection<Object>> $$3 = $$1.dT();
            if ($$3.a(ccs.v)) {
                Optional<List<btn>> $$6;
                Set<jl> $$4 = $$3.c(ccs.v).get();
                if ($$3.a(ccs.g)) {
                    Optional<List<btn>> $$5 = $$3.c(ccs.g);
                } else {
                    $$6 = Optional.empty();
                }
                bwf.a($$0, $$1, null, null, $$4, $$6);
            }
            $$1.b($$1.dT().c(ccs.b).get().b());
        }
    }

    @Override
    protected boolean a(long $$0) {
        return false;
    }

    @Override
    protected void b(aqu $$0, btn $$1, long $$2) {
        if ($$1.fH()) {
            $$1.fI();
            this.d = $$2 + 40L;
        }
    }
}

