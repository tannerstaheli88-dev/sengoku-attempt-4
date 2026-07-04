/*
 * Decompiled with CFR 0.152.
 */
class brs
extends brx {
    protected brs(bry $$0, int $$1) {
        super($$0, $$1);
    }

    @Override
    public boolean a(int $$0, int $$1) {
        return true;
    }

    @Override
    public boolean a(btn $$0, int $$1) {
        coi $$4;
        aqu $$3;
        aqv $$2;
        if ($$0 instanceof aqv && !($$2 = (aqv)$$0).R_() && ($$3 = $$2.A()).al() != bqo.a && $$3.c($$2.do()) && (($$4 = $$3.d($$2.do())) == null || $$4.m() < $$4.l())) {
            $$2.b(new brz(bsb.I, 600, $$1));
            $$2.c($$2.do());
            return false;
        }
        return true;
    }
}

