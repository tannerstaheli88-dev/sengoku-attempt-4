/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public interface dcc
extends dcy {
    @Nullable
    public dqh c_(jd var1);

    default public <T extends dqh> Optional<T> a(jd $$0, dqj<T> $$1) {
        dqh $$2 = this.c_($$0);
        if ($$2 == null || $$2.r() != $$1) {
            return Optional.empty();
        }
        return Optional.of($$2);
    }

    public dtc a_(jd var1);

    public epe b_(jd var1);

    default public int i(jd $$0) {
        return this.a_($$0).h();
    }

    default public int Q() {
        return 15;
    }

    default public Stream<dtc> a(ewx $$0) {
        return jd.a($$0).map(this::a_);
    }

    default public ewy a(dce $$02) {
        return dcc.a($$02.b(), $$02.a(), $$02, ($$0, $$1) -> {
            dtc $$2 = this.a_((jd)$$1);
            exc $$3 = $$0.b().d($$0.a());
            return $$0.c().test($$2) ? new ewy($$0.a(), ji.a($$3.c, $$3.d, $$3.e), jd.a($$0.a()), false) : null;
        }, $$0 -> {
            exc $$1 = $$0.b().d($$0.a());
            return ewy.a($$0.a(), ji.a($$1.c, $$1.d, $$1.e), jd.a($$0.a()));
        });
    }

    default public ewy a(dcf $$02) {
        return dcc.a($$02.b(), $$02.a(), $$02, ($$0, $$1) -> {
            dtc $$2 = this.a_((jd)$$1);
            epe $$3 = this.b_((jd)$$1);
            exc $$4 = $$0.b();
            exc $$5 = $$0.a();
            exv $$6 = $$0.a($$2, this, (jd)$$1);
            ewy $$7 = this.a($$4, $$5, (jd)$$1, $$6, $$2);
            exv $$8 = $$0.a($$3, this, (jd)$$1);
            ewy $$9 = $$8.a($$4, $$5, (jd)$$1);
            double $$10 = $$7 == null ? Double.MAX_VALUE : $$0.b().g($$7.e());
            double $$11 = $$9 == null ? Double.MAX_VALUE : $$0.b().g($$9.e());
            return $$10 <= $$11 ? $$7 : $$9;
        }, $$0 -> {
            exc $$1 = $$0.b().d($$0.a());
            return ewy.a($$0.a(), ji.a($$1.c, $$1.d, $$1.e), jd.a($$0.a()));
        });
    }

    @Nullable
    default public ewy a(exc $$0, exc $$1, jd $$2, exv $$3, dtc $$4) {
        ewy $$6;
        ewy $$5 = $$3.a($$0, $$1, $$2);
        if ($$5 != null && ($$6 = $$4.m(this, $$2).a($$0, $$1, $$2)) != null && $$6.e().d($$0).g() < $$5.e().d($$0).g()) {
            return $$5.a($$6.b());
        }
        return $$5;
    }

    default public double a(exv $$0, Supplier<exv> $$1) {
        if (!$$0.c()) {
            return $$0.c(ji.a.b);
        }
        double $$2 = $$1.get().c(ji.a.b);
        if ($$2 >= 1.0) {
            return $$2 - 1.0;
        }
        return Double.NEGATIVE_INFINITY;
    }

    default public double j(jd $$0) {
        return this.a(this.a_($$0).k(this, $$0), () -> {
            jd $$1 = $$0.e();
            return this.a_($$1).k(this, $$1);
        });
    }

    public static <T, C> T a(exc $$0, exc $$1, C $$2, BiFunction<C, jd, T> $$3, Function<C, T> $$4) {
        int $$13;
        int $$12;
        if ($$0.equals($$1)) {
            return $$4.apply($$2);
        }
        double $$5 = ayo.d(-1.0E-7, $$1.c, $$0.c);
        double $$6 = ayo.d(-1.0E-7, $$1.d, $$0.d);
        double $$7 = ayo.d(-1.0E-7, $$1.e, $$0.e);
        double $$8 = ayo.d(-1.0E-7, $$0.c, $$1.c);
        double $$9 = ayo.d(-1.0E-7, $$0.d, $$1.d);
        double $$10 = ayo.d(-1.0E-7, $$0.e, $$1.e);
        int $$11 = ayo.a($$8);
        jd.a $$14 = new jd.a($$11, $$12 = ayo.a($$9), $$13 = ayo.a($$10));
        T $$15 = $$3.apply($$2, $$14);
        if ($$15 != null) {
            return $$15;
        }
        double $$16 = $$5 - $$8;
        double $$17 = $$6 - $$9;
        double $$18 = $$7 - $$10;
        int $$19 = ayo.j($$16);
        int $$20 = ayo.j($$17);
        int $$21 = ayo.j($$18);
        double $$22 = $$19 == 0 ? Double.MAX_VALUE : (double)$$19 / $$16;
        double $$23 = $$20 == 0 ? Double.MAX_VALUE : (double)$$20 / $$17;
        double $$24 = $$21 == 0 ? Double.MAX_VALUE : (double)$$21 / $$18;
        double $$25 = $$22 * ($$19 > 0 ? 1.0 - ayo.e($$8) : ayo.e($$8));
        double $$26 = $$23 * ($$20 > 0 ? 1.0 - ayo.e($$9) : ayo.e($$9));
        double $$27 = $$24 * ($$21 > 0 ? 1.0 - ayo.e($$10) : ayo.e($$10));
        while ($$25 <= 1.0 || $$26 <= 1.0 || $$27 <= 1.0) {
            T $$28;
            if ($$25 < $$26) {
                if ($$25 < $$27) {
                    $$11 += $$19;
                    $$25 += $$22;
                } else {
                    $$13 += $$21;
                    $$27 += $$24;
                }
            } else if ($$26 < $$27) {
                $$12 += $$20;
                $$26 += $$23;
            } else {
                $$13 += $$21;
                $$27 += $$24;
            }
            if (($$28 = $$3.apply($$2, $$14.d($$11, $$12, $$13))) == null) continue;
            return $$28;
        }
        return $$4.apply($$2);
    }
}

