/*
 * Decompiled with CFR 0.152.
 */
public class cvk
extends cwe {
    public cvk(dfy $$0, dfy $$1, cul.a $$2) {
        super($$0, $$1, $$2, ji.a);
    }

    @Override
    public wz n(cuq $$0) {
        cxu $$1 = $$0.a(kq.W);
        if ($$1 != null && $$1.c().isPresent()) {
            return wz.a(this.a() + ".named", new Object[]{$$1.c().get()});
        }
        return super.n($$0);
    }

    @Override
    public void m(cuq $$0) {
        cxu $$12 = $$0.a(kq.W);
        if ($$12 != null && !$$12.b()) {
            $$12.a().thenAcceptAsync($$1 -> $$0.b(kq.W, $$1), dru.a);
        }
    }
}

