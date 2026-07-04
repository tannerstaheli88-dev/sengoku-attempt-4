/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.google.common.collect.Lists
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public interface dcn {
    public List<bsr> a(@Nullable bsr var1, ewx var2, Predicate<? super bsr> var3);

    public <T extends bsr> List<T> a(dxn<bsr, T> var1, ewx var2, Predicate<? super T> var3);

    default public <T extends bsr> List<T> a(Class<T> $$0, ewx $$1, Predicate<? super T> $$2) {
        return this.a((dxn<bsr, T>)dxn.a($$0), $$1, $$2);
    }

    public List<? extends cmx> x();

    default public List<bsr> a_(@Nullable bsr $$0, ewx $$1) {
        return this.a($$0, $$1, bsw.f);
    }

    default public boolean a(@Nullable bsr $$0, exv $$1) {
        if ($$1.c()) {
            return true;
        }
        for (bsr $$2 : this.a_($$0, $$1.a())) {
            if ($$2.dJ() || !$$2.J || $$0 != null && $$2.y($$0) || !exs.c($$1, exs.a($$2.cK()), exg.i)) continue;
            return false;
        }
        return true;
    }

    default public <T extends bsr> List<T> a(Class<T> $$0, ewx $$1) {
        return this.a($$0, $$1, bsw.f);
    }

    default public List<exv> c(@Nullable bsr $$0, ewx $$1) {
        if ($$1.a() < 1.0E-7) {
            return List.of();
        }
        Predicate<bsr> $$2 = $$0 == null ? bsw.g : bsw.f.and($$0::i);
        List<bsr> $$3 = this.a($$0, $$1.g(1.0E-7), $$2);
        if ($$3.isEmpty()) {
            return List.of();
        }
        ImmutableList.Builder $$4 = ImmutableList.builderWithExpectedSize((int)$$3.size());
        for (bsr $$5 : $$3) {
            $$4.add((Object)exs.a($$5.cK()));
        }
        return $$4.build();
    }

    @Nullable
    default public cmx a(double $$0, double $$1, double $$2, double $$3, @Nullable Predicate<bsr> $$4) {
        double $$5 = -1.0;
        cmx $$6 = null;
        for (cmx cmx2 : this.x()) {
            if ($$4 != null && !$$4.test(cmx2)) continue;
            double $$8 = cmx2.i($$0, $$1, $$2);
            if (!($$3 < 0.0) && !($$8 < $$3 * $$3) || $$5 != -1.0 && !($$8 < $$5)) continue;
            $$5 = $$8;
            $$6 = cmx2;
        }
        return $$6;
    }

    @Nullable
    default public cmx a(bsr $$0, double $$1) {
        return this.a($$0.dt(), $$0.dv(), $$0.dz(), $$1, false);
    }

    @Nullable
    default public cmx a(double $$0, double $$1, double $$2, double $$3, boolean $$4) {
        Predicate<bsr> $$5 = $$4 ? bsw.e : bsw.f;
        return this.a($$0, $$1, $$2, $$3, $$5);
    }

    default public boolean a(double $$0, double $$1, double $$2, double $$3) {
        for (cmx cmx2 : this.x()) {
            if (!bsw.f.test(cmx2) || !bsw.b.test(cmx2)) continue;
            double $$5 = cmx2.i($$0, $$1, $$2);
            if (!($$3 < 0.0) && !($$5 < $$3 * $$3)) continue;
            return true;
        }
        return false;
    }

    @Nullable
    default public cmx a(cef $$0, btn $$1) {
        return this.a(this.x(), $$0, $$1, $$1.dt(), $$1.dv(), $$1.dz());
    }

    @Nullable
    default public cmx a(cef $$0, btn $$1, double $$2, double $$3, double $$4) {
        return this.a(this.x(), $$0, $$1, $$2, $$3, $$4);
    }

    @Nullable
    default public cmx a(cef $$0, double $$1, double $$2, double $$3) {
        return this.a(this.x(), $$0, null, $$1, $$2, $$3);
    }

    @Nullable
    default public <T extends btn> T a(Class<? extends T> $$02, cef $$1, @Nullable btn $$2, double $$3, double $$4, double $$5, ewx $$6) {
        return (T)this.a(this.a($$02, $$6, (? super T $$0) -> true), $$1, $$2, $$3, $$4, $$5);
    }

    @Nullable
    default public <T extends btn> T a(List<? extends T> $$0, cef $$1, @Nullable btn $$2, double $$3, double $$4, double $$5) {
        double $$6 = -1.0;
        btn $$7 = null;
        for (btn $$8 : $$0) {
            if (!$$1.a($$2, $$8)) continue;
            double $$9 = $$8.i($$3, $$4, $$5);
            if ($$6 != -1.0 && !($$9 < $$6)) continue;
            $$6 = $$9;
            $$7 = $$8;
        }
        return (T)$$7;
    }

    default public List<cmx> a(cef $$0, btn $$1, ewx $$2) {
        ArrayList $$3 = Lists.newArrayList();
        for (cmx cmx2 : this.x()) {
            if (!$$2.e(cmx2.dt(), cmx2.dv(), cmx2.dz()) || !$$0.a($$1, cmx2)) continue;
            $$3.add(cmx2);
        }
        return $$3;
    }

    default public <T extends btn> List<T> a(Class<T> $$02, cef $$1, btn $$2, ewx $$3) {
        List<btn> $$4 = this.a($$02, $$3, (? super T $$0) -> true);
        ArrayList $$5 = Lists.newArrayList();
        for (btn $$6 : $$4) {
            if (!$$1.a($$2, $$6)) continue;
            $$5.add($$6);
        }
        return $$5;
    }

    @Nullable
    default public cmx b(UUID $$0) {
        for (int $$1 = 0; $$1 < this.x().size(); ++$$1) {
            cmx $$2 = this.x().get($$1);
            if (!$$0.equals($$2.cz())) continue;
            return $$2;
        }
        return null;
    }
}

