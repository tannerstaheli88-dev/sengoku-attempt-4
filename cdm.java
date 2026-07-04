/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 */
import com.google.common.collect.ImmutableSet;
import java.util.Set;

public class cdm
extends cdy<btn> {
    @Override
    public Set<ccs<?>> a() {
        return ImmutableSet.of(ccs.x, ccs.y);
    }

    @Override
    protected void a(aqu $$0, btn $$1) {
        buq<?> $$22 = $$1.dT();
        brk $$3 = $$1.ey();
        if ($$3 != null) {
            $$22.a(ccs.x, $$1.ey());
            bsr $$4 = $$3.d();
            if ($$4 instanceof btn) {
                $$22.a(ccs.y, (btn)$$4);
            }
        } else {
            $$22.b(ccs.x);
        }
        $$22.c(ccs.y).ifPresent($$2 -> {
            if (!$$2.bE() || $$2.dO() != $$0) {
                $$22.b(ccs.y);
            }
        });
    }
}

