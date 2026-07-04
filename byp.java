/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class byp
extends bvh<cmk> {
    public byp() {
        super((Map<ccs<?>, cct>)ImmutableMap.of());
    }

    @Override
    protected boolean a(aqu $$0, cmk $$1, long $$2) {
        return byp.c($$1) || byp.b($$1);
    }

    @Override
    protected void b(aqu $$0, cmk $$1, long $$2) {
        if (byp.c($$1) || byp.b($$1)) {
            buq<cmk> $$3 = $$1.dT();
            if (!$$3.c(com.g)) {
                $$3.b(ccs.t);
                $$3.b(ccs.m);
                $$3.b(ccs.n);
                $$3.b(ccs.r);
                $$3.b(ccs.q);
            }
            $$3.a(com.g);
        }
    }

    @Override
    protected void c(aqu $$0, cmk $$1, long $$2) {
        if ($$2 % 100L == 0L) {
            $$1.a($$0, $$2, 3);
        }
    }

    public static boolean b(btn $$0) {
        return $$0.dT().a(ccs.A);
    }

    public static boolean c(btn $$0) {
        return $$0.dT().a(ccs.x);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (cmk)btn2, l2);
    }
}

