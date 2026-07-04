/*
 * Decompiled with CFR 0.152.
 */
public class cyl
extends cyr {
    public cyl(cyo $$0) {
        super($$0);
    }

    @Override
    public boolean a(cyp $$0, dcw $$1) {
        int $$2 = 0;
        cuq $$3 = cuq.l;
        for (int $$4 = 0; $$4 < $$0.a(); ++$$4) {
            cuq $$5 = $$0.a($$4);
            if ($$5.e()) continue;
            if ($$5.a(cut.ua)) {
                if (!$$3.e()) {
                    return false;
                }
                $$3 = $$5;
                continue;
            }
            if ($$5.a(cut.tZ)) {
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
            if ($$5.a(cut.ua)) {
                if (!$$3.e()) {
                    return cuq.l;
                }
                $$3 = $$5;
                continue;
            }
            if ($$5.a(cut.tZ)) {
                ++$$2;
                continue;
            }
            return cuq.l;
        }
        cyb $$6 = $$3.a(kq.J);
        if ($$3.e() || $$2 < 1 || $$6 == null) {
            return cuq.l;
        }
        cyb $$7 = $$6.b();
        if ($$7 == null) {
            return cuq.l;
        }
        cuq $$8 = $$3.c($$2);
        $$8.b(kq.J, $$7);
        return $$8;
    }

    @Override
    public jv<cuq> a(cyp $$0) {
        jv<cuq> $$1 = jv.a($$0.a(), cuq.l);
        for (int $$2 = 0; $$2 < $$1.size(); ++$$2) {
            cuq $$3 = $$0.a($$2);
            if ($$3.g().v()) {
                $$1.set($$2, new cuq($$3.g().u()));
                continue;
            }
            if (!($$3.g() instanceof cwr)) continue;
            $$1.set($$2, $$3.c(1));
            break;
        }
        return $$1;
    }

    @Override
    public cze<?> at_() {
        return cze.d;
    }

    @Override
    public boolean a(int $$0, int $$1) {
        return $$0 >= 3 && $$1 >= 3;
    }
}

