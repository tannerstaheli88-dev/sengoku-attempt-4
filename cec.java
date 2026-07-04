/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;

public class cec
extends cds {
    private static final ImmutableMap<bsx<?>, Float> a = ImmutableMap.builder().put(bsx.B, (Object)Float.valueOf(8.0f)).put(bsx.J, (Object)Float.valueOf(12.0f)).put(bsx.ac, (Object)Float.valueOf(8.0f)).put(bsx.ad, (Object)Float.valueOf(12.0f)).put(bsx.aC, (Object)Float.valueOf(15.0f)).put(bsx.aH, (Object)Float.valueOf(12.0f)).put(bsx.bi, (Object)Float.valueOf(8.0f)).put(bsx.bk, (Object)Float.valueOf(10.0f)).put(bsx.bt, (Object)Float.valueOf(10.0f)).put(bsx.bu, (Object)Float.valueOf(8.0f)).put(bsx.bw, (Object)Float.valueOf(8.0f)).build();

    @Override
    protected boolean a(btn $$0, btn $$1) {
        return this.b($$1) && this.e($$0, $$1);
    }

    private boolean e(btn $$0, btn $$1) {
        float $$2 = ((Float)a.get($$1.am())).floatValue();
        return $$1.g((bsr)$$0) <= (double)($$2 * $$2);
    }

    @Override
    protected ccs<btn> b() {
        return ccs.A;
    }

    private boolean b(btn $$0) {
        return a.containsKey($$0.am());
    }
}

