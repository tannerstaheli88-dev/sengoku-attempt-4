/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class cdo<T extends btn>
extends cdy<T> {
    private final BiPredicate<T, btn> a;
    private final Predicate<T> c;
    private final ccs<Boolean> d;
    private final int e;

    public cdo(int $$0, BiPredicate<T, btn> $$1, Predicate<T> $$2, ccs<Boolean> $$3, int $$4) {
        super($$0);
        this.a = $$1;
        this.c = $$2;
        this.d = $$3;
        this.e = $$4;
    }

    @Override
    protected void a(aqu $$0, T $$1) {
        if (!this.c.test($$1)) {
            this.c($$1);
        } else {
            this.a($$1);
        }
    }

    @Override
    public Set<ccs<?>> a() {
        return Set.of(ccs.g);
    }

    public void a(T $$0) {
        Optional<List<btn>> $$12 = ((btn)$$0).dT().c(ccs.g);
        if ($$12.isEmpty()) {
            return;
        }
        boolean $$2 = $$12.get().stream().anyMatch($$1 -> this.a.test((btn)$$0, (btn)$$1));
        if ($$2) {
            this.b($$0);
        }
    }

    public void b(T $$0) {
        ((btn)$$0).dT().a(this.d, true, this.e);
    }

    public void c(T $$0) {
        ((btn)$$0).dT().b(this.d);
    }
}

