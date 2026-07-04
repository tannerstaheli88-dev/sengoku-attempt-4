/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Optional;

public class bys
extends bvh<cmk> {
    private static final int c = 300;
    private static final double d = 1.73;
    private long e;

    public bys() {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.c, (Object)((Object)cct.a), ccs.n, (Object)((Object)cct.c)));
    }

    protected boolean b(aqu $$0, cmk $$1) {
        if ($$0.Z() - this.e < 300L) {
            return false;
        }
        if ($$0.z.a(2) != 0) {
            return false;
        }
        this.e = $$0.Z();
        jl $$2 = $$1.dT().c(ccs.c).get();
        return $$2.a() == $$0.af() && $$2.b().a($$1.dm(), 1.73);
    }

    protected void a(aqu $$0, cmk $$12, long $$2) {
        buq<cmk> $$3 = $$12.dT();
        $$3.a(ccs.J, Long.valueOf($$2));
        $$3.c(ccs.c).ifPresent($$1 -> $$3.a(ccs.n, new bvk($$1.b())));
        $$12.gz();
        this.a($$0, $$12);
        if ($$12.gy()) {
            $$12.gx();
        }
    }

    protected void a(aqu $$0, cmk $$1) {
    }

    protected boolean b(aqu $$0, cmk $$1, long $$2) {
        Optional<jl> $$3 = $$1.dT().c(ccs.c);
        if ($$3.isEmpty()) {
            return false;
        }
        jl $$4 = $$3.get();
        return $$4.a() == $$0.af() && $$4.b().a($$1.dm(), 1.73);
    }

    @Override
    protected /* synthetic */ boolean a(aqu aqu2, btn btn2) {
        return this.b(aqu2, (cmk)btn2);
    }

    @Override
    protected /* synthetic */ boolean a(aqu aqu2, btn btn2, long l2) {
        return this.b(aqu2, (cmk)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.a(aqu2, (cmk)btn2, l2);
    }
}

