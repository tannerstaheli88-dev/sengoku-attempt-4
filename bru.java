/*
 * Decompiled with CFR 0.152.
 */
class bru
extends brx {
    protected bru(bry $$0, int $$1) {
        super($$0, $$1);
    }

    @Override
    public boolean a(btn $$0, int $$1) {
        if ($$0 instanceof cmx) {
            cmx $$2 = (cmx)$$0;
            $$2.E(0.005f * (float)($$1 + 1));
        }
        return true;
    }

    @Override
    public boolean a(int $$0, int $$1) {
        return true;
    }
}

