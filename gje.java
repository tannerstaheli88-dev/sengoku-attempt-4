/*
 * Decompiled with CFR 0.152.
 */
public abstract class gje<T extends ckw, M extends fyc<T>>
extends gla<T, M> {
    private static final akr a = akr.b("textures/entity/zombie/zombie.png");

    protected gje(gkj.a $$0, M $$1, M $$2, M $$3) {
        super($$0, $$1, 0.5f);
        this.a(new gol(this, $$2, $$3, $$0.g()));
    }

    @Override
    public akr a(ckw $$0) {
        return a;
    }

    @Override
    protected boolean b(T $$0) {
        return super.a($$0) || ((ckw)$$0).gr();
    }

    @Override
    protected /* synthetic */ boolean a(btn btn2) {
        return this.b((T)((ckw)btn2));
    }
}

