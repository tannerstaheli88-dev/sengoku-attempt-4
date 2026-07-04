/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.MapCodec
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import org.slf4j.Logger;

public class dij
extends did {
    private static final Logger f = LogUtils.getLogger();
    public static final MapCodec<dij> e = dij.b(dij::new);
    private static final kx g = new kw();

    public MapCodec<dij> a() {
        return e;
    }

    public dij(dtb.d $$0) {
        super($$0);
    }

    @Override
    protected kx a(dcw $$0, cuq $$1) {
        return g;
    }

    @Override
    public dqh a(jd $$0, dtc $$1) {
        return new drb($$0, $$1);
    }

    @Override
    protected void a(aqu $$0, dtc $$1, jd $$2) {
        cuq $$10;
        dra $$3 = $$0.a($$2, dqj.g).orElse(null);
        if ($$3 == null) {
            f.warn("Ignoring dispensing attempt for Dropper without matching block entity at {}", (Object)$$2);
            return;
        }
        ku $$4 = new ku($$0, $$2, $$1, $$3);
        int $$5 = $$3.a($$0.z);
        if ($$5 < 0) {
            $$0.c(1001, $$2, 0);
            return;
        }
        cuq $$6 = $$3.a($$5);
        if ($$6.e()) {
            return;
        }
        ji $$7 = $$0.a_($$2).c(b);
        bqk $$8 = drh.a((dcw)$$0, $$2.a($$7));
        if ($$8 == null) {
            cuq $$9 = g.dispense($$4, $$6);
        } else {
            $$10 = drh.a((bqk)$$3, $$8, $$6.c(1), $$7.g());
            if ($$10.e()) {
                $$10 = $$6.s();
                $$10.h(1);
            } else {
                $$10 = $$6.s();
            }
        }
        $$3.a($$5, $$10);
    }
}

