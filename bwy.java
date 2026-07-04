/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class bwy
extends bvh<btp> {
    private final bpw c;
    private final float d;
    private final float e;
    private final float f;

    public bwy(bpw $$0, float $$1, float $$2, float $$3) {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.n, (Object)((Object)cct.b), ccs.Q, (Object)((Object)cct.b)));
        if ($$2 > $$3) {
            throw new IllegalArgumentException("Minimum pitch is larger than maximum pitch! " + $$2 + " > " + $$3);
        }
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3 - $$2;
    }

    protected void a(aqu $$0, btp $$1, long $$2) {
        ayw $$3 = $$1.dR();
        float $$4 = ayo.a($$3.i() * this.f + this.e, -90.0f, 90.0f);
        float $$5 = ayo.g($$1.dE() + 2.0f * $$3.i() * this.d - this.d);
        exc $$6 = exc.a($$4, $$5);
        $$1.dT().a(ccs.n, new bvk($$1.by().e($$6)));
        $$1.dT().a(ccs.Q, Integer.valueOf(this.c.a($$3)));
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.a(aqu2, (btp)btn2, l2);
    }
}

