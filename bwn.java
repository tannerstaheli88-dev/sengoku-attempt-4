/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class bwn
extends bvh<btp> {
    public bwn(int $$0, int $$1) {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.n, (Object)((Object)cct.a)), $$0, $$1);
    }

    @Override
    protected boolean a(aqu $$0, btp $$12, long $$2) {
        return $$12.dT().c(ccs.n).filter($$1 -> $$1.a($$12)).isPresent();
    }

    @Override
    protected void b(aqu $$0, btp $$1, long $$2) {
        $$1.dT().b(ccs.n);
    }

    @Override
    protected void c(aqu $$0, btp $$12, long $$2) {
        $$12.dT().c(ccs.n).ifPresent($$1 -> $$12.I().a($$1.a()));
    }
}

