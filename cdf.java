/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 */
import com.google.common.collect.ImmutableSet;
import java.util.Optional;
import java.util.Set;

public class cdf
extends cdy<bsl> {
    @Override
    public Set<ccs<?>> a() {
        return ImmutableSet.of(ccs.K, ccs.h);
    }

    @Override
    protected void a(aqu $$0, bsl $$12) {
        $$12.dT().c(ccs.h).ifPresent($$1 -> this.a($$12, (ccu)$$1));
    }

    private void a(bsl $$0, ccu $$12) {
        Optional<bsl> $$2 = $$12.a($$1 -> $$1.am() == $$0.am() && !$$1.o_()).map(bsl.class::cast);
        $$0.dT().a(ccs.K, $$2);
    }
}

