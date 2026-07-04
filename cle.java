/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class cle
extends bvh<ckz> {
    public cle() {
        super(Map.of(ccs.o, cct.a, ccs.aZ, cct.b, ccs.ba, cct.b, ccs.m, cct.b, ccs.aV, cct.b));
    }

    @Override
    protected boolean a(aqu $$0, ckz $$1) {
        return $$1.bS() || $$1.bf() || $$1.c(bsb.y) != null;
    }

    @Override
    protected boolean a(aqu $$0, ckz $$1, long $$2) {
        return false;
    }

    @Override
    protected void b(aqu $$0, ckz $$1, long $$2) {
        $$1.dT().a(ccs.aV, azs.a, 60L);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (ckz)btn2, l2);
    }
}

