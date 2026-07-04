/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class la
extends ky {
    @Override
    protected cuq a(ku $$02, cuq $$1) {
        aqu $$2 = $$02.b();
        if (!$$2.x_()) {
            jd $$3 = $$02.c().a($$02.d().c(did.b));
            this.a(la.a($$2, $$3) || la.b($$2, $$3));
            if (this.b()) {
                $$1.a(1, $$2, null, $$0 -> {});
            }
        }
        return $$1;
    }

    private static boolean a(aqu $$02, jd $$1) {
        int $$3;
        dtc $$2 = $$02.a_($$1);
        if ($$2.a(awe.aH, (dtb.a $$0) -> $$0.b(dfs.c) && $$0.b() instanceof dfs) && ($$3 = $$2.c(dfs.c).intValue()) >= 5) {
            $$02.a(null, $$1, avp.bX, avq.e, 1.0f, 1.0f);
            dfs.a($$02, $$1);
            ((dfs)$$2.b()).a((dcw)$$02, $$2, $$1, null, dqe.b.b);
            $$02.a(null, dxz.M, $$1);
            return true;
        }
        return false;
    }

    private static boolean b(aqu $$0, jd $$1) {
        List<bsr> $$2 = $$0.a(btn.class, new ewx($$1), bsw.f);
        for (btn btn2 : $$2) {
            buf $$4;
            if (!(btn2 instanceof buf) || !($$4 = (buf)((Object)btn2)).a()) continue;
            $$4.a(avq.e);
            $$0.a(null, dxz.M, $$1);
            return true;
        }
        return false;
    }
}

