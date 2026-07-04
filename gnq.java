/*
 * Decompiled with CFR 0.152.
 */
public class gnq
extends gla<ckx, fyd<ckx>> {
    private static final akr a = akr.b("textures/entity/zombie_villager/zombie_villager.png");

    public gnq(gkj.a $$0) {
        super($$0, new fyd($$0.a(fyj.cl)), 0.5f);
        this.a(new gol(this, new fyd($$0.a(fyj.cm)), new fyd($$0.a(fyj.cn)), $$0.g()));
        this.a(new gpg<ckx, fyd<ckx>>(this, $$0.e(), "zombie_villager"));
    }

    @Override
    public akr a(ckx $$0) {
        return a;
    }

    @Override
    protected boolean b(ckx $$0) {
        return super.a($$0) || $$0.gu();
    }

    @Override
    protected /* synthetic */ boolean a(btn btn2) {
        return this.b((ckx)btn2);
    }
}

