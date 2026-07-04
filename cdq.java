/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 */
import com.google.common.collect.ImmutableSet;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class cdq
extends cdy<btp> {
    private static final long c = 32L;
    private static final long d = 16L;
    public static final int a = 32;

    @Override
    public Set<ccs<?>> a() {
        return ImmutableSet.of(ccs.L);
    }

    @Override
    protected void a(aqu $$02, btp $$12) {
        buq<?> $$2 = $$12.dT();
        List<cjh> $$3 = $$02.a(cjh.class, $$12.cK().c(32.0, 16.0, 32.0), $$0 -> true);
        $$3.sort(Comparator.comparingDouble($$12::g));
        Optional<cjh> $$4 = $$3.stream().filter($$1 -> $$12.k($$1.p())).filter($$1 -> $$1.a((bsr)$$12, 32.0)).filter($$12::F).findFirst();
        $$2.a(ccs.L, $$4);
    }
}

