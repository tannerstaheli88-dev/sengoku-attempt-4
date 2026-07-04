/*
 * Decompiled with CFR 0.152.
 */
public class cyx
extends cyr {
    public cyx(cyo $$0) {
        super($$0);
    }

    @Override
    public boolean a(cyp $$0, dcw $$1) {
        int $$2 = 0;
        cuq $$3 = cuq.l;
        for (int $$4 = 0; $$4 < $$0.a(); ++$$4) {
            cuq $$5 = $$0.a($$4);
            if ($$5.e()) continue;
            if ($$5.a(cut.rU)) {
                if (!$$3.e()) {
                    return false;
                }
                $$3 = $$5;
                continue;
            }
            if ($$5.a(cut.uj)) {
                ++$$2;
                continue;
            }
            return false;
        }
        return !$$3.e() && $$2 > 0;
    }

    @Override
    public cuq a(cyp $$0, jo.a $$1) {
        int $$2 = 0;
        cuq $$3 = cuq.l;
        for (int $$4 = 0; $$4 < $$0.a(); ++$$4) {
            cuq $$5 = $$0.a($$4);
            if ($$5.e()) continue;
            if ($$5.a(cut.rU)) {
                if (!$$3.e()) {
                    return cuq.l;
                }
                $$3 = $$5;
                continue;
            }
            if ($$5.a(cut.uj)) {
                ++$$2;
                continue;
            }
            return cuq.l;
        }
        if ($$3.e() || $$2 < 1) {
            return cuq.l;
        }
        return $$3.c($$2 + 1);
    }

    @Override
    public boolean a(int $$0, int $$1) {
        return $$0 >= 3 && $$1 >= 3;
    }

    @Override
    public cze<?> at_() {
        return cze.e;
    }
}

