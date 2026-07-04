/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Optional;

public class bvz
extends bvh<cmk> {
    private static final int d = 1200;
    final float c;

    public bvz(float $$0) {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.d, (Object)((Object)cct.a)), 1200);
        this.c = $$0;
    }

    @Override
    protected boolean a(aqu $$02, cmk $$1) {
        return $$1.dT().g().map($$0 -> $$0 == com.b || $$0 == com.c || $$0 == com.d).orElse(true);
    }

    @Override
    protected boolean a(aqu $$0, cmk $$1, long $$2) {
        return $$1.dT().a(ccs.d);
    }

    @Override
    protected void b(aqu $$0, cmk $$1, long $$2) {
        bvj.a((btn)$$1, $$1.dT().c(ccs.d).get().b(), this.c, 1);
    }

    @Override
    protected void c(aqu $$0, cmk $$12, long $$2) {
        Optional<jl> $$3 = $$12.dT().c(ccs.d);
        $$3.ifPresent($$1 -> {
            jd $$2 = $$1.b();
            aqu $$3 = $$0.o().a($$1.a());
            if ($$3 == null) {
                return;
            }
            ces $$4 = $$3.y();
            if ($$4.a($$2, (jm<cev> $$0) -> true)) {
                $$4.b($$2);
            }
            agf.c($$0, $$2);
        });
        $$12.dT().b(ccs.d);
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.c(aqu2, (cmk)btn2, l2);
    }

    @Override
    protected /* synthetic */ void c(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (cmk)btn2, l2);
    }
}

