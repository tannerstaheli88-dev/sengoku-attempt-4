/*
 * Decompiled with CFR 0.152.
 */
public class czy
extends cyr {
    public czy(cyo $$0) {
        super($$0);
    }

    @Override
    public boolean a(cyp $$0, dcw $$1) {
        if ($$0.f() != 3 || $$0.g() != 3) {
            return false;
        }
        for (int $$2 = 0; $$2 < $$0.g(); ++$$2) {
            for (int $$3 = 0; $$3 < $$0.f(); ++$$3) {
                cuq $$4 = $$0.a($$3, $$2);
                if ($$4.e()) {
                    return false;
                }
                if (!($$3 == 1 && $$2 == 1 ? !$$4.a(cut.vr) : !$$4.a(cut.ow))) continue;
                return false;
            }
        }
        return true;
    }

    @Override
    public cuq a(cyp $$0, jo.a $$1) {
        cuq $$2 = $$0.a(1, 1);
        if (!$$2.a(cut.vr)) {
            return cuq.l;
        }
        cuq $$3 = new cuq(cut.vq, 8);
        $$3.b(kq.G, $$2.a(kq.G));
        return $$3;
    }

    @Override
    public boolean a(int $$0, int $$1) {
        return $$0 >= 3 && $$1 >= 3;
    }

    @Override
    public cze<?> at_() {
        return cze.j;
    }
}

