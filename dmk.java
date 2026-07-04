/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dmk
extends dgh {
    public static final MapCodec<dmk> a = dmk.b(dmk::new);
    protected static final float b = 6.0f;
    protected static final exv c = dfy.a(2.0, 0.0, 2.0, 14.0, 13.0, 14.0);

    public MapCodec<dmk> a() {
        return a;
    }

    protected dmk(dtb.d $$0) {
        super($$0);
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return c;
    }

    @Override
    protected boolean b(dtc $$0, dcc $$1, jd $$2) {
        return $$0.a(awe.aM) || $$0.a(dga.dX) || super.b($$0, $$1, $$2);
    }
}

