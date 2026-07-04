/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Lists
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

public class bwk<E extends btp>
extends bvh<E> {
    protected static final int c = 20;
    private static final int m = 40;
    protected static final int d = 8;
    private static final int n = 200;
    private static final List<Integer> o = Lists.newArrayList((Object[])new Integer[]{65, 70, 75, 80});
    private final bqc p;
    protected final int e;
    protected final int f;
    protected final float g;
    protected List<a> h = Lists.newArrayList();
    protected Optional<exc> i = Optional.empty();
    @Nullable
    protected exc j;
    protected int k;
    protected long l;
    private final Function<E, avo> q;
    private final BiPredicate<E, jd> r;

    public bwk(bqc $$0, int $$1, int $$2, float $$3, Function<E, avo> $$4) {
        this($$0, $$1, $$2, $$3, $$4, bwk::a);
    }

    public static <E extends btp> boolean a(E $$0, jd $$1) {
        jd $$3;
        dcw $$2 = $$0.dO();
        return $$2.a_($$3 = $$1.e()).i($$2, $$3) && $$0.a(eqa.b($$0, $$1)) == 0.0f;
    }

    public bwk(bqc $$0, int $$1, int $$2, float $$3, Function<E, avo> $$4, BiPredicate<E, jd> $$5) {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.n, (Object)((Object)cct.c), ccs.S, (Object)((Object)cct.b), ccs.T, (Object)((Object)cct.b)), 200);
        this.p = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
        this.q = $$4;
        this.r = $$5;
    }

    @Override
    protected boolean a(aqu $$0, btp $$1) {
        boolean $$2;
        boolean bl2 = $$2 = $$1.aF() && !$$1.bf() && !$$1.bt() && !$$0.a_($$1.do()).a(dga.pg);
        if (!$$2) {
            $$1.dT().a(ccs.S, Integer.valueOf(this.p.a($$0.z) / 2));
        }
        return $$2;
    }

    protected boolean b(aqu $$0, btp $$1, long $$2) {
        boolean $$3;
        boolean bl2 = $$3 = this.i.isPresent() && this.i.get().equals($$1.dm()) && this.k > 0 && !$$1.bi() && (this.j != null || !this.h.isEmpty());
        if (!$$3 && $$1.dT().c(ccs.T).isEmpty()) {
            $$1.dT().a(ccs.S, Integer.valueOf(this.p.a($$0.z) / 2));
            $$1.dT().b(ccs.n);
        }
        return $$3;
    }

    protected void a(aqu $$0, E $$12, long $$2) {
        this.j = null;
        this.k = 20;
        this.i = Optional.of(((bsr)$$12).dm());
        jd $$3 = ((bsr)$$12).do();
        int $$4 = $$3.u();
        int $$5 = $$3.v();
        int $$6 = $$3.w();
        this.h = jd.a($$4 - this.f, $$5 - this.e, $$6 - this.f, $$4 + this.f, $$5 + this.e, $$6 + this.f).filter($$1 -> !$$1.equals($$3)).map($$1 -> new a($$1.j(), ayo.c($$3.j((kh)$$1)))).collect(Collectors.toCollection(Lists::newArrayList));
    }

    @Override
    protected void c(aqu $$0, E $$1, long $$2) {
        if (this.j != null) {
            if ($$2 - this.l >= 40L) {
                ((bsr)$$1).t(((btp)$$1).aY);
                ((btn)$$1).r(true);
                double $$3 = this.j.f();
                double $$4 = $$3 + (double)((btn)$$1).fe();
                ((bsr)$$1).i(this.j.a($$4 / $$3));
                ((btn)$$1).dT().a(ccs.T, true);
                $$0.a(null, (bsr)$$1, this.q.apply($$1), avq.g, 1.0f, 1.0f);
            }
        } else {
            --this.k;
            this.d($$0, $$1, $$2);
        }
    }

    @Override
    protected void d(aqu $$0, E $$1, long $$2) {
        while (!this.h.isEmpty()) {
            exc $$6;
            exc $$7;
            a $$4;
            jd $$5;
            Optional<a> $$3 = this.a($$0);
            if ($$3.isEmpty() || !this.a($$0, $$1, $$5 = ($$4 = $$3.get()).b()) || ($$7 = this.a((btp)$$1, $$6 = exc.b($$5))) == null) continue;
            ((btn)$$1).dT().a(ccs.n, new bvk($$5));
            cda $$8 = ((btp)$$1).N();
            eps $$9 = $$8.a($$5, 0, 8);
            if ($$9 != null && $$9.j()) continue;
            this.j = $$7;
            this.l = $$2;
            return;
        }
    }

    protected Optional<a> a(aqu $$0) {
        Optional<a> $$1 = bpe.a($$0.z, this.h);
        $$1.ifPresent(this.h::remove);
        return $$1;
    }

    private boolean a(aqu $$0, E $$1, jd $$2) {
        jd $$3 = ((bsr)$$1).do();
        int $$4 = $$3.u();
        int $$5 = $$3.w();
        if ($$4 == $$2.u() && $$5 == $$2.w()) {
            return false;
        }
        return this.r.test($$1, $$2);
    }

    @Nullable
    protected exc a(btp $$0, exc $$1) {
        ArrayList $$2 = Lists.newArrayList(o);
        Collections.shuffle($$2);
        float $$3 = (float)($$0.g(buw.o) * (double)this.g);
        Iterator iterator = $$2.iterator();
        while (iterator.hasNext()) {
            int $$4 = (Integer)iterator.next();
            Optional<exc> $$5 = bwl.a($$0, $$1, $$3, $$4, true);
            if (!$$5.isPresent()) continue;
            return $$5.get();
        }
        return null;
    }

    @Override
    protected /* synthetic */ boolean a(aqu aqu2, btn btn2, long l2) {
        return this.b(aqu2, (btp)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.a(aqu2, (E)((btp)btn2), l2);
    }

    public static class a
    extends bpd.a {
        private final jd a;

        public a(jd $$0, int $$1) {
            super($$1);
            this.a = $$0;
        }

        public jd b() {
            return this.a;
        }
    }
}

