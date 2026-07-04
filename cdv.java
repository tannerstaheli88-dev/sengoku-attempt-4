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
import java.util.stream.Collectors;

public class cdv
extends cdy<btn> {
    @Override
    public Set<ccs<?>> a() {
        return ImmutableSet.of(ccs.j, ccs.k, ccs.l);
    }

    @Override
    protected void a(aqu $$0, btn $$12) {
        List $$2 = $$0.x().stream().filter(bsw.f).filter($$1 -> $$12.a((bsr)$$1, 16.0)).sorted(Comparator.comparingDouble($$12::g)).collect(Collectors.toList());
        buq<?> $$3 = $$12.dT();
        $$3.a(ccs.j, $$2);
        List $$4 = $$2.stream().filter($$1 -> cdv.b($$12, $$1)).collect(Collectors.toList());
        $$3.a(ccs.k, $$4.isEmpty() ? null : (cmx)$$4.get(0));
        Optional<cmx> $$5 = $$4.stream().filter($$1 -> cdv.c($$12, $$1)).findFirst();
        $$3.a(ccs.l, $$5);
    }
}

