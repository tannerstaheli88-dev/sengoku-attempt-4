/*
 * Decompiled with CFR 0.152.
 */
class bsd
extends brx {
    protected bsd(bry $$0, int $$1) {
        super($$0, $$1);
    }

    @Override
    public boolean a(btn $$0, int $$1) {
        if ($$0.ew() > 1.0f) {
            $$0.a($$0.dP().p(), 1.0f);
        }
        return true;
    }

    @Override
    public boolean a(int $$0, int $$1) {
        int $$2 = 25 >> $$1;
        if ($$2 > 0) {
            return $$0 % $$2 == 0;
        }
        return true;
    }
}

