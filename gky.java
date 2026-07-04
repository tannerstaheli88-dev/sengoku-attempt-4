/*
 * Decompiled with CFR 0.152.
 */
public class gky
extends glp<clh, fvu<clh>> {
    private static final akr a = akr.b("textures/entity/hoglin/hoglin.png");

    public gky(gkj.a $$0) {
        super($$0, new fvu($$0.a(fyj.ao)), 0.7f);
    }

    @Override
    public akr a(clh $$0) {
        return a;
    }

    @Override
    protected boolean b(clh $$0) {
        return super.a($$0) || $$0.x();
    }

    @Override
    protected /* synthetic */ boolean a(btn btn2) {
        return this.b((clh)btn2);
    }
}

