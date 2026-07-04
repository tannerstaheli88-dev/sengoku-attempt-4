/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.util.Map;

public class ctj
extends cul
implements cvv {
    private static final Map<cti, ctj> a = Maps.newEnumMap(cti.class);
    private final cti b;

    public ctj(cti $$0, cul.a $$1) {
        super($$1);
        this.b = $$0;
        a.put($$0, this);
    }

    @Override
    public bqr a(cuq $$0, cmx $$1, btn $$2, bqq $$3) {
        cga $$4;
        if ($$2 instanceof cga && ($$4 = (cga)$$2).bE() && !$$4.x() && $$4.t() != this.b) {
            $$4.dO().a($$1, $$4, avp.hM, avq.h, 1.0f, 1.0f);
            if (!$$1.dO().B) {
                $$4.b(this.b);
                $$0.h(1);
            }
            return bqr.a($$1.dO().B);
        }
        return bqr.e;
    }

    public cti c() {
        return this.b;
    }

    public static ctj a(cti $$0) {
        return a.get($$0);
    }

    @Override
    public boolean a(dcw $$02, drs $$1, boolean $$2, cmx $$3) {
        if ($$1.a($$0 -> $$0.a(this.c()), $$2)) {
            $$02.a(null, $$1.aD_(), avp.hM, avq.e, 1.0f, 1.0f);
            return true;
        }
        return false;
    }
}

