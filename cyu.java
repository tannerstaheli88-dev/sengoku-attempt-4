/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 */
import it.unimi.dsi.fastutil.ints.IntArrayList;

public class cyu
extends cyr {
    private static final cyw a = cyw.a(cut.uv);

    public cyu(cyo $$0) {
        super($$0);
    }

    @Override
    public boolean a(cyp $$0, dcw $$1) {
        boolean $$2 = false;
        boolean $$3 = false;
        for (int $$4 = 0; $$4 < $$0.a(); ++$$4) {
            cuq $$5 = $$0.a($$4);
            if ($$5.e()) continue;
            if ($$5.g() instanceof ctj) {
                $$2 = true;
                continue;
            }
            if (a.a($$5)) {
                if ($$3) {
                    return false;
                }
                $$3 = true;
                continue;
            }
            return false;
        }
        return $$3 && $$2;
    }

    @Override
    public cuq a(cyp $$0, jo.a $$1) {
        IntArrayList $$2 = new IntArrayList();
        cuq $$3 = null;
        for (int $$4 = 0; $$4 < $$0.a(); ++$$4) {
            cuq $$5 = $$0.a($$4);
            cul $$6 = $$5.g();
            if ($$6 instanceof ctj) {
                $$2.add(((ctj)$$6).c().f());
                continue;
            }
            if (!a.a($$5)) continue;
            $$3 = $$5.c(1);
        }
        if ($$3 == null || $$2.isEmpty()) {
            return cuq.l;
        }
        $$3.a(kq.U, cxl.a, $$2, cxl::a);
        return $$3;
    }

    @Override
    public boolean a(int $$0, int $$1) {
        return $$0 * $$1 >= 2;
    }

    @Override
    public cze<?> at_() {
        return cze.i;
    }
}

