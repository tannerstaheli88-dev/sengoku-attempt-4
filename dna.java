/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.Optional;
import javax.annotation.Nullable;

public interface dna
extends dgf,
dkp {
    @Override
    default public boolean a(@Nullable cmx $$0, dcc $$1, jd $$2, dtc $$3, epd $$4) {
        return $$4 == epf.c;
    }

    @Override
    default public boolean a(dcx $$0, jd $$1, dtc $$2, epe $$3) {
        if (!$$2.c(dts.C).booleanValue() && $$3.a() == epf.c) {
            if (!$$0.x_()) {
                $$0.a($$1, (dtc)$$2.a(dts.C, true), 3);
                $$0.a($$1, $$3.a(), $$3.a().a($$0));
            }
            return true;
        }
        return false;
    }

    @Override
    default public cuq a(@Nullable cmx $$0, dcx $$1, jd $$2, dtc $$3) {
        if ($$3.c(dts.C).booleanValue()) {
            $$1.a($$2, (dtc)$$3.a(dts.C, false), 3);
            if (!$$3.a($$1, $$2)) {
                $$1.b($$2, true);
            }
            return new cuq(cut.qz);
        }
        return cuq.l;
    }

    @Override
    default public Optional<avo> aw_() {
        return epf.c.j();
    }
}

