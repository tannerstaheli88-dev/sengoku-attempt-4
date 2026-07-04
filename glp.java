/*
 * Decompiled with CFR 0.152.
 */
public abstract class glp<T extends btp, M extends fvk<T>>
extends glk<T, M> {
    public glp(gkj.a $$0, M $$1, float $$2) {
        super($$0, $$1, $$2);
    }

    @Override
    protected boolean a(T $$0) {
        return super.b($$0) && (((btn)$$0).cF() || ((bsr)$$0).ai() && $$0 == this.d.c);
    }

    protected float b(T $$0) {
        return super.f($$0) * ((btn)$$0).ea();
    }

    @Override
    protected /* synthetic */ float f(btn btn2) {
        return this.b((T)((btp)btn2));
    }

    @Override
    protected /* synthetic */ boolean b(btn btn2) {
        return this.a((btp)btn2);
    }

    @Override
    protected /* synthetic */ float c(bsr bsr2) {
        return this.b((T)((btp)bsr2));
    }

    @Override
    protected /* synthetic */ boolean b(bsr bsr2) {
        return this.a((btp)bsr2);
    }
}

