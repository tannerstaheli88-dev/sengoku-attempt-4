/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class bvu
extends bvh<btw> {
    public static final int c = 100;
    public static final double d = 2.5;
    public static final double e = 3.5;
    private final Function<btn, Float> f;
    private final Function<btn, Double> g;

    public bvu(Function<btn, Float> $$02) {
        this($$02, $$0 -> 2.5);
    }

    public bvu(Function<btn, Float> $$0, Function<btn, Double> $$1) {
        super((Map)ad.a(() -> {
            ImmutableMap.Builder $$0 = ImmutableMap.builder();
            $$0.put(ccs.n, (Object)cct.c);
            $$0.put(ccs.m, (Object)cct.c);
            $$0.put(ccs.P, (Object)cct.b);
            $$0.put(ccs.R, (Object)cct.c);
            $$0.put(ccs.O, (Object)cct.a);
            $$0.put(ccs.r, (Object)cct.b);
            $$0.put(ccs.Z, (Object)cct.b);
            return $$0.build();
        }));
        this.f = $$0;
        this.g = $$1;
    }

    protected float a(btw $$0) {
        return this.f.apply($$0).floatValue();
    }

    private Optional<cmx> b(btw $$0) {
        return $$0.dT().c(ccs.O);
    }

    @Override
    protected boolean a(long $$0) {
        return false;
    }

    @Override
    protected boolean a(aqu $$0, btw $$1, long $$2) {
        return this.b($$1).isPresent() && !$$1.dT().a(ccs.r) && !$$1.dT().a(ccs.Z);
    }

    @Override
    protected void b(aqu $$0, btw $$1, long $$2) {
        $$1.dT().a(ccs.R, true);
    }

    @Override
    protected void c(aqu $$0, btw $$1, long $$2) {
        buq<?> $$3 = $$1.dT();
        $$3.a(ccs.P, Integer.valueOf(100));
        $$3.a(ccs.R, false);
        $$3.b(ccs.m);
        $$3.b(ccs.n);
    }

    @Override
    protected void d(aqu $$0, btw $$1, long $$2) {
        cmx $$3 = this.b($$1).get();
        buq<?> $$4 = $$1.dT();
        $$4.a(ccs.n, new bvs($$3, true));
        double $$5 = this.g.apply($$1);
        if ($$1.g((bsr)$$3) < ayo.k($$5)) {
            $$4.b(ccs.m);
        } else {
            $$4.a(ccs.m, new ccv(new bvs($$3, false), this.a($$1), 2));
        }
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.c(aqu2, (btw)btn2, l2);
    }

    @Override
    protected /* synthetic */ void c(aqu aqu2, btn btn2, long l2) {
        this.d(aqu2, (btw)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (btw)btn2, l2);
    }
}

