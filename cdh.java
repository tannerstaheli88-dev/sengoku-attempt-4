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
import java.util.Set;

public class cdh
extends cdr<ckz> {
    public static final int a = 24;

    @Override
    public Set<ccs<?>> a() {
        return ImmutableSet.copyOf((Iterable)Iterables.concat(super.a(), List.of(ccs.B)));
    }

    @Override
    protected void a(aqu $$0, ckz $$12) {
        super.a($$0, $$12);
        $$12.dT().c(ccs.g).stream().flatMap(Collection::stream).filter(bsw.e).filter($$1 -> cdy.c($$12, $$1)).findFirst().ifPresentOrElse($$1 -> $$12.dT().a(ccs.B, $$1), () -> $$12.dT().b(ccs.B));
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

