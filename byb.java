/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class byb
extends bvh<btp> {
    private final float c;

    public byb(float $$0) {
        super((Map<ccs<?>, cct>)ImmutableMap.of());
        this.c = $$0;
    }

    public static boolean a(btp $$0) {
        return $$0.bf() && $$0.b(awk.a) > $$0.di() || $$0.bt();
    }

    @Override
    protected boolean a(aqu $$0, btp $$1) {
        return byb.a($$1);
    }

    @Override
    protected boolean a(aqu $$0, btp $$1, long $$2) {
        return this.a($$0, $$1);
    }

    @Override
    protected void b(aqu $$0, btp $$1, long $$2) {
        if ($$1.dR().i() < this.c) {
            $$1.L().a();
        }
    }

    @Override
    protected /* synthetic */ void c(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (btp)btn2, l2);
    }
}

