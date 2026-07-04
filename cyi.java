/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;

public class cyi
extends cyr {
    public cyi(cyo $$0) {
        super($$0);
    }

    @Override
    public boolean a(cyp $$0, dcw $$1) {
        cuq $$2 = cuq.l;
        ArrayList $$3 = Lists.newArrayList();
        for (int $$4 = 0; $$4 < $$0.a(); ++$$4) {
            cuq $$5 = $$0.a($$4);
            if ($$5.e()) continue;
            if ($$5.a(awn.bx)) {
                if (!$$2.e()) {
                    return false;
                }
                $$2 = $$5;
                continue;
            }
            if ($$5.g() instanceof ctj) {
                $$3.add($$5);
                continue;
            }
            return false;
        }
        return !$$2.e() && !$$3.isEmpty();
    }

    @Override
    public cuq a(cyp $$0, jo.a $$1) {
        ArrayList $$2 = Lists.newArrayList();
        cuq $$3 = cuq.l;
        for (int $$4 = 0; $$4 < $$0.a(); ++$$4) {
            cuq $$5 = $$0.a($$4);
            if ($$5.e()) continue;
            if ($$5.a(awn.bx)) {
                if (!$$3.e()) {
                    return cuq.l;
                }
                $$3 = $$5.s();
                continue;
            }
            cul cul2 = $$5.g();
            if (cul2 instanceof ctj) {
                ctj $$6 = (ctj)cul2;
                $$2.add($$6);
                continue;
            }
            return cuq.l;
        }
        if ($$3.e() || $$2.isEmpty()) {
            return cuq.l;
        }
        return cxk.a($$3, $$2);
    }

    @Override
    public boolean a(int $$0, int $$1) {
        return $$0 * $$1 >= 2;
    }

    @Override
    public cze<?> at_() {
        return cze.c;
    }
}

