/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Iterables
 */
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

public class ced
extends cdr<cmb> {
    @Override
    public Set<ccs<?>> a() {
        return ImmutableSet.copyOf((Iterable)Iterables.concat(super.a(), List.of(ccs.B)));
    }

    @Override
    protected void a(aqu $$02, cmb $$12) {
        super.a($$02, $$12);
        ced.a($$12, (btn $$0) -> $$0.am() == bsx.by).or(() -> ced.a($$12, (btn $$0) -> $$0.am() != bsx.by)).ifPresentOrElse($$1 -> $$12.dT().a(ccs.B, $$1), () -> $$12.dT().b(ccs.B));
    }

    private static Optional<btn> a(cmb $$0, Predicate<btn> $$1) {
        return $$0.dT().c(ccs.g).stream().flatMap(Collection::stream).filter($$0::c).filter($$1).findFirst();
    }

    @Override
    protected int b() {
        return 24;
    }

    @Override
    protected int c() {
        return 24;
    }
}

