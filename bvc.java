/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class bvc<E extends btw>
extends bvh<E> {
    private static final int c = 100;
    private static final int d = 120;
    private static final int e = 5;
    private static final int f = 4;
    private final float g;
    private final Function<btw, awu<brm>> h;

    public bvc(float $$02) {
        this($$02, $$0 -> awg.F);
    }

    public bvc(float $$0, Function<btw, awu<brm>> $$1) {
        super(Map.of(ccs.Z, cct.c, ccs.x, cct.c), 100, 120);
        this.g = $$0;
        this.h = $$1;
    }

    @Override
    protected boolean a(aqu $$0, E $$12) {
        return ((btn)$$12).dT().c(ccs.x).map($$1 -> $$1.a(this.h.apply((btw)$$12))).orElse(false) != false || ((btn)$$12).dT().a(ccs.Z);
    }

    @Override
    protected boolean a(aqu $$0, E $$1, long $$2) {
        return true;
    }

    @Override
    protected void b(aqu $$0, E $$1, long $$2) {
        ((btn)$$1).dT().a(ccs.Z, true);
        ((btn)$$1).dT().b(ccs.m);
    }

    @Override
    protected void c(aqu $$0, E $$1, long $$2) {
        buq<?> $$3 = ((btn)$$1).dT();
        $$3.b(ccs.Z);
    }

    @Override
    protected void d(aqu $$0, E $$1, long $$2) {
        exc $$3;
        if (((btp)$$1).N().l() && ($$3 = this.a($$1, $$0)) != null) {
            ((btn)$$1).dT().a(ccs.m, new ccv($$3, this.g, 0));
        }
    }

    @Nullable
    private exc a(E $$0, aqu $$1) {
        Optional<exc> $$2;
        if (((bsr)$$0).bR() && ($$2 = this.a((dcc)$$1, (bsr)$$0).map(exc::c)).isPresent()) {
            return $$2.get();
        }
        return cem.a($$0, 5, 4);
    }

    private Optional<jd> a(dcc $$0, bsr $$13) {
        Predicate<jd> $$4;
        jd $$2 = $$13.do();
        if (!$$0.a_($$2).k($$0, $$2).c()) {
            return Optional.empty();
        }
        if (ayo.f($$13.dj()) == 2) {
            Predicate<jd> $$3 = $$12 -> jd.a($$12).allMatch($$1 -> $$0.b_((jd)$$1).a(awk.a));
        } else {
            $$4 = $$1 -> $$0.b_((jd)$$1).a(awk.a);
        }
        return jd.a($$2, 5, 1, $$4);
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.c(aqu2, (E)((btw)btn2), l2);
    }

    @Override
    protected /* synthetic */ void c(aqu aqu2, btn btn2, long l2) {
        this.d(aqu2, (E)((btw)btn2), l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (E)((btw)btn2), l2);
    }
}

