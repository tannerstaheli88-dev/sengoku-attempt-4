/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;

public class bwx
extends bvh<che> {
    public static final int c = 200;
    public static final float d = 1.65f;
    private final Function<che, bqc> e;
    private final cef f;
    private final float g;
    private final ToDoubleFunction<che> h;
    private exc i;
    private final Function<che, avo> j;
    private final Function<che, avo> k;

    public bwx(Function<che, bqc> $$0, cef $$1, float $$2, ToDoubleFunction<che> $$3, Function<che, avo> $$4, Function<che, avo> $$5) {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.V, (Object)((Object)cct.b), ccs.W, (Object)((Object)cct.a)), 200);
        this.e = $$0;
        this.f = $$1;
        this.g = $$2;
        this.h = $$3;
        this.j = $$4;
        this.k = $$5;
        this.i = exc.b;
    }

    @Override
    protected boolean a(aqu $$0, che $$1) {
        return $$1.dT().a(ccs.W);
    }

    @Override
    protected boolean a(aqu $$0, che $$1, long $$2) {
        return $$1.dT().a(ccs.W);
    }

    @Override
    protected void b(aqu $$0, che $$1, long $$2) {
        jd $$3 = $$1.do();
        buq<che> $$4 = $$1.dT();
        exc $$5 = $$4.c(ccs.W).get();
        this.i = new exc((double)$$3.u() - $$5.a(), 0.0, (double)$$3.w() - $$5.c()).d();
        $$4.a(ccs.m, new ccv($$5, this.g, 0));
    }

    @Override
    protected void c(aqu $$0, che $$1, long $$2) {
        List<btn> $$3 = $$0.a(btn.class, this.f, $$1, $$1.cK());
        buq<che> $$4 = $$1.dT();
        if (!$$3.isEmpty()) {
            brk $$6;
            btn $$5 = $$3.get(0);
            if ($$5.a($$6 = $$0.aj().c($$1), (float)$$1.g(buw.c))) {
                dae.a($$0, (bsr)$$5, $$6);
            }
            int $$7 = $$1.b(bsb.a) ? $$1.c(bsb.a).e() + 1 : 0;
            int $$8 = $$1.b(bsb.b) ? $$1.c(bsb.b).e() + 1 : 0;
            float $$9 = 0.25f * (float)($$7 - $$8);
            float $$10 = ayo.a($$1.fj() * 1.65f, 0.2f, 3.0f) + $$9;
            float $$11 = $$5.f($$0.aj().b($$1)) ? 0.5f : 1.0f;
            $$5.p((double)($$11 * $$10) * this.h.applyAsDouble($$1), this.i.a(), this.i.c());
            this.b($$0, $$1);
            $$0.a(null, $$1, this.j.apply($$1), avq.g, 1.0f, 1.0f);
        } else if (this.c($$0, $$1)) {
            $$0.a(null, $$1, this.j.apply($$1), avq.g, 1.0f, 1.0f);
            boolean $$12 = $$1.gm();
            if ($$12) {
                $$0.a(null, $$1, this.k.apply($$1), avq.g, 1.0f, 1.0f);
            }
            this.b($$0, $$1);
        } else {
            boolean $$15;
            Optional<ccv> $$13 = $$4.c(ccs.m);
            Optional<exc> $$14 = $$4.c(ccs.W);
            boolean bl2 = $$15 = $$13.isEmpty() || $$14.isEmpty() || $$13.get().a().a().a((jw)$$14.get(), 0.25);
            if ($$15) {
                this.b($$0, $$1);
            }
        }
    }

    private boolean c(aqu $$0, che $$1) {
        exc $$2 = $$1.dr().d(1.0, 0.0, 1.0).d();
        jd $$3 = jd.a($$1.dm().e($$2));
        return $$0.a_($$3).a(awe.cn) || $$0.a_($$3.d()).a(awe.cn);
    }

    protected void b(aqu $$0, che $$1) {
        $$0.a((bsr)$$1, (byte)59);
        $$1.dT().a(ccs.V, Integer.valueOf(this.e.apply($$1).a($$0.z)));
        $$1.dT().b(ccs.W);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (che)btn2, l2);
    }
}

