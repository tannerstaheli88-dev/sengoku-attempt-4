/*
 * Decompiled with CFR 0.152.
 */
class bsf
extends brx {
    protected bsf(bry $$0, int $$1) {
        super($$0, $$1);
    }

    @Override
    public boolean a(btn $$0, int $$1) {
        if ($$0.ew() < $$0.eN()) {
            $$0.c(1.0f);
        }
        return true;
    }

    @Override
    public boolean a(int $$0, int $$1) {
        int $$2 = 50 >> $$1;
        if ($$2 > 0) {
            return $$0 % $$2 == 0;
        }
        return true;
    }
}

