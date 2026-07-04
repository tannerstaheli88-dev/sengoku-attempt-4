/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class cdj
extends cds {
    public static final float a = 10.0f;

    @Override
    protected boolean a(btn $$0, btn $$1) {
        if (!$$0.dT().a(ccs.U) && cdy.c($$0, $$1) && cgy.j($$1) && !this.e($$0, $$1)) {
            return $$1.a((bsr)$$0, 10.0);
        }
        return false;
    }

    private boolean e(btn $$0, btn $$1) {
        List $$2 = $$0.dT().c(ccs.aa).orElseGet(ArrayList::new);
        return $$2.contains($$1.cz());
    }

    @Override
    protected ccs<btn> b() {
        return ccs.B;
    }
}

