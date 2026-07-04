/*
 * Decompiled with CFR 0.152.
 */
public class gnd
extends glp<ckr, fxt> {
    private static final akr a = akr.b("textures/entity/illager/vex.png");
    private static final akr i = akr.b("textures/entity/illager/vex_charging.png");

    public gnd(gkj.a $$0) {
        super($$0, new fxt($$0.a(fyj.bP)), 0.3f);
        this.a(new goo<ckr, fxt>(this, $$0.d()));
    }

    @Override
    protected int a(ckr $$0, jd $$1) {
        return 15;
    }

    @Override
    public akr a(ckr $$0) {
        if ($$0.gl()) {
            return i;
        }
        return a;
    }
}

