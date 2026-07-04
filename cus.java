/*
 * Decompiled with CFR 0.152.
 */
public class cus {
    public static bqs<cuq> a(dcw $$0, cmx $$1, bqq $$2) {
        $$1.c($$2);
        return bqs.b($$1.b($$2));
    }

    public static cuq a(cuq $$0, cmx $$1, cuq $$2, boolean $$3) {
        boolean $$4 = $$1.fL();
        if ($$3 && $$4) {
            if (!$$1.fY().i($$2)) {
                $$1.fY().f($$2);
            }
            return $$0;
        }
        $$0.a(1, (btn)$$1);
        if ($$0.e()) {
            return $$2;
        }
        if (!$$1.fY().f($$2)) {
            $$1.a($$2, false);
        }
        return $$0;
    }

    public static cuq a(cuq $$0, cmx $$1, cuq $$2) {
        return cus.a($$0, $$1, $$2, true);
    }

    public static void a(cjh $$0, Iterable<cuq> $$1) {
        dcw $$22 = $$0.dO();
        if ($$22.B) {
            return;
        }
        $$1.forEach($$2 -> $$22.b(new cjh($$22, $$0.dt(), $$0.dv(), $$0.dz(), (cuq)$$2)));
    }
}

