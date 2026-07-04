/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public class fzi
implements ey {
    private final fzg a;
    private final fgo b;
    private int c = -1;
    @Nullable
    private CompletableFuture<Suggestions> d;
    private final Set<String> e = new HashSet<String>();

    public fzi(fzg $$0, fgo $$1) {
        this.a = $$0;
        this.b = $$1;
    }

    @Override
    public Collection<String> q() {
        ArrayList $$0 = Lists.newArrayList();
        for (fzq $$1 : this.a.m()) {
            $$0.add($$1.a().getName());
        }
        return $$0;
    }

    @Override
    public Collection<String> z() {
        if (this.e.isEmpty()) {
            return this.q();
        }
        HashSet<String> $$0 = new HashSet<String>(this.q());
        $$0.addAll(this.e);
        return $$0;
    }

    @Override
    public Collection<String> A() {
        if (this.b.v != null && this.b.v.c() == exa.a.c) {
            return Collections.singleton(((ewz)this.b.v).a().cA());
        }
        return Collections.emptyList();
    }

    @Override
    public Collection<String> r() {
        return this.a.y().f();
    }

    @Override
    public Stream<akr> s() {
        return this.b.aj().d().stream();
    }

    @Override
    public Stream<akr> t() {
        return this.a.j().e();
    }

    @Override
    public boolean c(int $$0) {
        geb $$1 = this.b.s;
        return $$1 != null ? $$1.l($$0) : $$0 == 0;
    }

    @Override
    public CompletableFuture<Suggestions> a(akq<? extends jz<?>> $$0, ey.a $$1, SuggestionsBuilder $$22, CommandContext<?> $$3) {
        return this.v().c($$0).map($$2 -> {
            this.a((jz<?>)$$2, $$1, $$22);
            return $$22.buildFuture();
        }).orElseGet(() -> this.a($$3));
    }

    @Override
    public CompletableFuture<Suggestions> a(CommandContext<?> $$0) {
        if (this.d != null) {
            this.d.cancel(false);
        }
        this.d = new CompletableFuture();
        int $$1 = ++this.c;
        this.a.b(new agu($$1, $$0.getInput()));
        return this.d;
    }

    private static String a(double $$0) {
        return String.format(Locale.ROOT, "%.2f", $$0);
    }

    private static String a(int $$0) {
        return Integer.toString($$0);
    }

    @Override
    public Collection<ey.b> B() {
        exa $$0 = this.b.v;
        if ($$0 == null || $$0.c() != exa.a.b) {
            return ey.super.B();
        }
        jd $$1 = ((ewy)$$0).a();
        return Collections.singleton(new ey.b(fzi.a($$1.u()), fzi.a($$1.v()), fzi.a($$1.w())));
    }

    @Override
    public Collection<ey.b> C() {
        exa $$0 = this.b.v;
        if ($$0 == null || $$0.c() != exa.a.b) {
            return ey.super.C();
        }
        exc $$1 = $$0.e();
        return Collections.singleton(new ey.b(fzi.a($$1.c), fzi.a($$1.d), fzi.a($$1.e)));
    }

    @Override
    public Set<akq<dcw>> u() {
        return this.a.u();
    }

    @Override
    public ka v() {
        return this.a.v();
    }

    @Override
    public cpl w() {
        return this.a.x();
    }

    public void a(int $$0, Suggestions $$1) {
        if ($$0 == this.c) {
            this.d.complete($$1);
            this.d = null;
            this.c = -1;
        }
    }

    public void a(act.a $$0, List<String> $$1) {
        switch ($$0) {
            case a: {
                this.e.addAll($$1);
                break;
            }
            case b: {
                $$1.forEach(this.e::remove);
                break;
            }
            case c: {
                this.e.clear();
                this.e.addAll($$1);
            }
        }
    }
}

