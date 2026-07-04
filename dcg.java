/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Iterables;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import javax.annotation.Nullable;

public interface dcg
extends dcc {
    public dut C_();

    @Nullable
    public dcc c(int var1, int var2);

    default public boolean a(@Nullable bsr $$0, exv $$1) {
        return true;
    }

    default public boolean a(dtc $$0, jd $$1, exh $$2) {
        exv $$3 = $$0.b((dcc)this, $$1, $$2);
        return $$3.c() || this.a(null, $$3.a((double)$$1.u(), (double)$$1.v(), (double)$$1.w()));
    }

    default public boolean f(bsr $$0) {
        return this.a($$0, exs.a($$0.cK()));
    }

    default public boolean b(ewx $$0) {
        return this.a(null, $$0);
    }

    default public boolean g(bsr $$0) {
        return this.a($$0, $$0.cK());
    }

    default public boolean a(@Nullable bsr $$0, ewx $$1) {
        for (exv $$2 : this.e($$0, $$1)) {
            if ($$2.c()) continue;
            return false;
        }
        if (!this.c($$0, $$1).isEmpty()) {
            return false;
        }
        if ($$0 != null) {
            exv $$3 = this.h($$0, $$1);
            return $$3 == null || !exs.c($$3, exs.a($$1), exg.i);
        }
        return true;
    }

    default public boolean b(@Nullable bsr $$0, ewx $$1) {
        for (exv $$2 : this.e($$0, $$1)) {
            if ($$2.c()) continue;
            return false;
        }
        return true;
    }

    public List<exv> c(@Nullable bsr var1, ewx var2);

    default public Iterable<exv> d(@Nullable bsr $$0, ewx $$1) {
        List<exv> $$2 = this.c($$0, $$1);
        Iterable $$3 = this.e($$0, $$1);
        return $$2.isEmpty() ? $$3 : Iterables.concat($$2, $$3);
    }

    default public Iterable<exv> e(@Nullable bsr $$0, ewx $$1) {
        return () -> new dca<exv>(this, $$0, $$1, false, ($$0, $$1) -> $$1);
    }

    @Nullable
    private exv h(bsr $$0, ewx $$1) {
        dut $$2 = this.C_();
        return $$2.a($$0, $$1) ? $$2.c() : null;
    }

    default public boolean f(@Nullable bsr $$02, ewx $$12) {
        dca<exv> $$2 = new dca<exv>(this, $$02, $$12, true, ($$0, $$1) -> $$1);
        while ($$2.hasNext()) {
            if (((exv)$$2.next()).c()) continue;
            return true;
        }
        return false;
    }

    default public Optional<jd> g(bsr $$02, ewx $$12) {
        jd $$2 = null;
        double $$3 = Double.MAX_VALUE;
        dca<jd> $$4 = new dca<jd>(this, $$02, $$12, false, ($$0, $$1) -> $$0);
        while ($$4.hasNext()) {
            jd $$5 = (jd)$$4.next();
            double $$6 = $$5.b($$02.dm());
            if (!($$6 < $$3) && ($$6 != $$3 || $$2 != null && $$2.i($$5) >= 0)) continue;
            $$2 = $$5.j();
            $$3 = $$6;
        }
        return Optional.ofNullable($$2);
    }

    default public Optional<exc> a(@Nullable bsr $$02, exv $$1, exc $$2, double $$32, double $$4, double $$5) {
        if ($$1.c()) {
            return Optional.empty();
        }
        ewx $$6 = $$1.a().c($$32, $$4, $$5);
        exv $$7 = StreamSupport.stream(this.e($$02, $$6).spliterator(), false).filter($$0 -> this.C_() == null || this.C_().a($$0.a())).flatMap($$0 -> $$0.e().stream()).map($$3 -> $$3.c($$32 / 2.0, $$4 / 2.0, $$5 / 2.0)).map(exs::a).reduce(exs.a(), exs::a);
        exv $$8 = exs.a($$1, $$7, exg.e);
        return $$8.a($$2);
    }
}

