/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

public class cyt
extends cyr {
    private static final cyw a = cyw.a(cut.qO);
    private static final cyw b = cyw.a(cut.pu);
    private static final cyw c = cyw.a(cut.uv);

    public cyt(cyo $$0) {
        super($$0);
    }

    @Override
    public boolean a(cyp $$0, dcw $$1) {
        boolean $$2 = false;
        int $$3 = 0;
        for (int $$4 = 0; $$4 < $$0.a(); ++$$4) {
            cuq $$5 = $$0.a($$4);
            if ($$5.e()) continue;
            if (a.a($$5)) {
                if ($$2) {
                    return false;
                }
                $$2 = true;
                continue;
            }
            if (!(b.a($$5) ? ++$$3 > 3 : !c.a($$5))) continue;
            return false;
        }
        return $$2 && $$3 >= 1;
    }

    @Override
    public cuq a(cyp $$0, jo.a $$1) {
        ArrayList<cxl> $$2 = new ArrayList<cxl>();
        int $$3 = 0;
        for (int $$4 = 0; $$4 < $$0.a(); ++$$4) {
            cxl $$6;
            cuq $$5 = $$0.a($$4);
            if ($$5.e()) continue;
            if (b.a($$5)) {
                ++$$3;
                continue;
            }
            if (!c.a($$5) || ($$6 = $$5.a(kq.U)) == null) continue;
            $$2.add($$6);
        }
        cuq $$7 = new cuq(cut.uu, 3);
        $$7.b(kq.V, new cxm($$3, $$2));
        return $$7;
    }

    @Override
    public boolean a(int $$0, int $$1) {
        return $$0 * $$1 >= 2;
    }

    @Override
    public cuq a(jo.a $$0) {
        return new cuq(cut.uu);
    }

    @Override
    public cze<?> at_() {
        return cze.g;
    }
}

