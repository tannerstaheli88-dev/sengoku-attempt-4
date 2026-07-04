/*
 * Decompiled with CFR 0.152.
 */
public interface cmi {
    public static final String e_ = "Inventory";

    public bra x();

    public static void a(btp $$0, cmi $$1, cjh $$2) {
        cuq $$3 = $$2.p();
        if ($$0.k($$3)) {
            bra $$4 = $$1.x();
            boolean $$5 = $$4.c($$3);
            if (!$$5) {
                return;
            }
            $$0.a($$2);
            int $$6 = $$3.H();
            cuq $$7 = $$4.b($$3);
            $$0.a((bsr)$$2, $$6 - $$7.H());
            if ($$7.e()) {
                $$2.aq();
            } else {
                $$3.e($$7.H());
            }
        }
    }

    default public void a(ub $$0, jo.a $$1) {
        if ($$0.b(e_, 9)) {
            this.x().a($$0.c(e_, 10), $$1);
        }
    }

    default public void b(ub $$0, jo.a $$1) {
        $$0.a(e_, this.x().a($$1));
    }
}

