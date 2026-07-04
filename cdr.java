/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 */
import com.google.common.collect.ImmutableSet;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class cdr<T extends btn>
extends cdy<T> {
    @Override
    protected void a(aqu $$0, T $$12) {
        ewx $$2 = ((bsr)$$12).cK().c(this.b(), this.c(), this.b());
        List<btn> $$3 = $$0.a(btn.class, $$2, $$1 -> $$1 != $$12 && $$1.bE());
        $$3.sort(Comparator.comparingDouble(arg_0 -> $$12.g(arg_0)));
        buq<?> $$4 = ((btn)$$12).dT();
        $$4.a(ccs.g, $$3);
        $$4.a(ccs.h, new ccu((btn)$$12, $$3));
    }

    protected int b() {
        return 16;
    }

    protected int c() {
        return 16;
    }

    @Override
    public Set<ccs<?>> a() {
        return ImmutableSet.of(ccs.g, ccs.h);
    }
}

