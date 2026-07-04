/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicates
 *  javax.annotation.Nullable
 */
import com.google.common.base.Predicates;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public final class bsw {
    public static final Predicate<bsr> a = bsr::bE;
    public static final Predicate<bsr> b = $$0 -> $$0.bE() && $$0 instanceof btn;
    public static final Predicate<bsr> c = $$0 -> $$0.bE() && !$$0.bT() && !$$0.bS();
    public static final Predicate<bsr> d = $$0 -> $$0 instanceof bqk && $$0.bE();
    public static final Predicate<bsr> e = $$0 -> !($$0 instanceof cmx) || !$$0.R_() && !((cmx)$$0).f();
    public static final Predicate<bsr> f = $$0 -> !$$0.R_();
    public static final Predicate<bsr> g = f.and(bsr::bG);

    private bsw() {
    }

    public static Predicate<bsr> a(double $$0, double $$1, double $$2, double $$3) {
        double $$42 = $$3 * $$3;
        return $$4 -> $$4 != null && $$4.i($$0, $$1, $$2) <= $$42;
    }

    public static Predicate<bsr> a(bsr $$0) {
        eyi.a $$2;
        eyb $$1 = $$0.ck();
        eyi.a a2 = $$2 = $$1 == null ? eyi.a.a : ((eyi)$$1).l();
        if ($$2 == eyi.a.b) {
            return Predicates.alwaysFalse();
        }
        return f.and($$3 -> {
            boolean $$6;
            eyi.a $$5;
            if (!$$3.bB()) {
                return false;
            }
            if (!(!$$0.dO().B || $$3 instanceof cmx && ((cmx)$$3).g())) {
                return false;
            }
            eyb $$4 = $$3.ck();
            eyi.a a2 = $$5 = $$4 == null ? eyi.a.a : ((eyi)$$4).l();
            if ($$5 == eyi.a.b) {
                return false;
            }
            boolean bl2 = $$6 = $$1 != null && $$1.a($$4);
            if (($$2 == eyi.a.d || $$5 == eyi.a.d) && $$6) {
                return false;
            }
            return $$2 != eyi.a.c && $$5 != eyi.a.c || $$6;
        });
    }

    public static Predicate<bsr> b(bsr $$0) {
        return $$1 -> {
            while ($$1.bS()) {
                if (($$1 = $$1.dc()) != $$0) continue;
                return false;
            }
            return true;
        };
    }

    public static class a
    implements Predicate<bsr> {
        private final cuq a;

        public a(cuq $$0) {
            this.a = $$0;
        }

        public boolean a(@Nullable bsr $$0) {
            if (!$$0.bE()) {
                return false;
            }
            if (!($$0 instanceof btn)) {
                return false;
            }
            btn $$1 = (btn)$$0;
            return $$1.f(this.a);
        }

        @Override
        public /* synthetic */ boolean test(@Nullable Object object) {
            return this.a((bsr)object);
        }
    }
}

