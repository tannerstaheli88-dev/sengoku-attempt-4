/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class bwi
extends bvh<btp> {
    public static final int c = 100;
    private final bqc d;
    private final avo e;

    public bwi(bqc $$0, avo $$1) {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.n, (Object)((Object)cct.c), ccs.T, (Object)((Object)cct.a)), 100);
        this.d = $$0;
        this.e = $$1;
    }

    @Override
    protected boolean a(aqu $$0, btp $$1, long $$2) {
        return !$$1.aF();
    }

    @Override
    protected void b(aqu $$0, btp $$1, long $$2) {
        $$1.r(true);
        $$1.b(bua.g);
    }

    @Override
    protected void c(aqu $$0, btp $$1, long $$2) {
        if ($$1.aF()) {
            $$1.i($$1.dr().d(0.1f, 1.0, 0.1f));
            $$0.a(null, $$1, this.e, avq.g, 2.0f, 1.0f);
        }
        $$1.r(false);
        $$1.b(bua.a);
        $$1.dT().b(ccs.T);
        $$1.dT().a(ccs.S, Integer.valueOf(this.d.a($$0.z)));
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.c(aqu2, (btp)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (btp)btn2, l2);
    }
}

